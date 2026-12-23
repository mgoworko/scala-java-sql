// The version of a release is its tag, such as v0.1.0-M1. CI passes it here.
val releaseTag = sys.env.get("RELEASE_TAG").filter(_.nonEmpty)

// Built with Scala 3.3 LTS, so that every later Scala 3 can use the artifacts
ThisBuild / scalaVersion  := sys.env.getOrElse("SCALA_VERSION", "3.3.7")
ThisBuild / organization  := "io.github.mgoworko"
ThisBuild / version       := releaseTag.fold("0.1.0-SNAPSHOT")(_.stripPrefix("v"))
ThisBuild / versionScheme := Some("early-semver")
ThisBuild / licenses      := Seq("Apache-2.0" -> url("https://www.apache.org/licenses/LICENSE-2.0"))
ThisBuild / homepage      := Some(url("https://github.com/mgoworko/scala-java-sql"))
ThisBuild / scmInfo := Some(
  ScmInfo(url("https://github.com/mgoworko/scala-java-sql"), "scm:git:https://github.com/mgoworko/scala-java-sql.git")
)
ThisBuild / developers := List(Developer("mgoworko", "Michał Goworko", "", url("https://github.com/mgoworko")))
ThisBuild / scalacOptions ++= Seq("-deprecation", "-feature", "-unchecked")

// `ARTIFACTS_DIR=<directory> sbt publish` writes the artifacts there, in the format of a Maven repository
ThisBuild / publishTo := sys.env.get("ARTIFACTS_DIR").map(directory => MavenCache("static", file(directory)))

val published = Def.settings(
  // Resolvers from the settings of the user would get into the POM
  pomIncludeRepository                   := { _ => false },
  Compile / packageDoc / publishArtifact := false
)

val scalaJavaTimeVersion = "2.6.0"
val munitVersion         = sys.env.getOrElse("MUNIT_VERSION", "1.2.1")

lazy val root = project
  .in(file("."))
  .aggregate(
    javaSql.native,
    javaSql.js,
    jdbcBase.jvm,
    jdbcBase.native,
    jdbcBase.js,
    tests.jvm,
    tests.native,
    tests.js
  )
  .settings(name := "scala-java-sql-root", publish / skip := true)

// java.sql and javax.sql, which the JDK has and Scala Native and Scala.js don't
lazy val javaSql = crossProject(NativePlatform, JSPlatform)
  .crossType(CrossType.Full)
  .in(file("java-sql"))
  .settings(
    published,
    name        := "scala-java-sql",
    description := "java.sql and javax.sql for Scala Native and Scala.js",
    libraryDependencies += "io.github.cquiroz" %%% "scala-java-time" % scalaJavaTimeVersion,
    // Users compile against java.sql of the JDK, only the linker needs these classes
    Compile / packageBin / mappings ~= {
      _.filterNot { case (_, path) => path.endsWith(".class") || path.endsWith(".tasty") }
    },
    exportJars := true
  )

// Base classes for authors of JDBC drivers
lazy val jdbcBase = crossProject(JVMPlatform, NativePlatform, JSPlatform)
  .crossType(CrossType.Full)
  .in(file("jdbc-base"))
  .settings(
    published,
    name        := "scala-jdbc-base",
    description := "Base classes for JDBC drivers, with every method unsupported"
  )
  .nativeConfigure(_.dependsOn(javaSql.native))
  .jsConfigure(_.dependsOn(javaSql.js))

// The same tests run against java.sql of the JDK
lazy val tests = crossProject(JVMPlatform, NativePlatform, JSPlatform)
  .crossType(CrossType.Full)
  .in(file("tests"))
  .dependsOn(jdbcBase)
  .settings(
    publish / skip := true,
    libraryDependencies += "org.scalameta" %%% "munit" % munitVersion % Test
  )
  .platformsSettings(NativePlatform, JSPlatform)(
    libraryDependencies += "io.github.cquiroz" %%% "scala-java-time-tzdb" % scalaJavaTimeVersion % Test
  )
