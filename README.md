# scala-java-sql

[![CI](https://github.com/mgoworko/scala-java-sql/actions/workflows/ci.yml/badge.svg)](https://github.com/mgoworko/scala-java-sql/actions/workflows/ci.yml)

`java.sql` and `javax.sql` for Scala Native and Scala.js, which don't have these packages. JDBC drivers and libraries
written for the JVM can be compiled and linked with it.

| Artifact | Contents | Platforms |
|---|---|---|
| `io.github.mgoworko::scala-java-sql` | the whole `java.sql`, `javax.sql.DataSource` and `CommonDataSource` | Scala Native 0.5, Scala.js 1 |
| `io.github.mgoworko::scala-jdbc-base` | `io.github.mgoworko.jdbc.Unsupported*`, base classes for authors of drivers | JVM, Scala Native 0.5, Scala.js 1 |

The artifacts are built with Scala 3.3 LTS, so every later Scala 3 can use them.

**Experimental:** these are milestones, and anything may change between them. They are published in a repository of
their own, not on Maven Central.

## Usage

```scala
resolvers += "mgoworko" at "https://mgoworko.github.io/artifacts/"
libraryDependencies += "io.github.mgoworko" %%% "scala-java-sql" % "<version>"
```

The versions are in the [releases](https://github.com/mgoworko/scala-java-sql/releases).

There is no driver here. `java.sql` can be on the classpath only once, so this library can't be used together with
another implementation, such as [scala-native-jdbc](https://github.com/lolgab/scala-native-jdbc).

- **Compiling** goes against `java.sql` of the JDK. The artifact has only the files for the linker.
- **Drivers on Scala Native** are found by `DriverManager` if they are enabled as service providers:
  `nativeConfig ~= (_.withServiceProviders(Map("java.sql.Driver" -> Seq("org.example.Driver"))))`.
- **Drivers on Scala.js** have to be registered with `DriverManager.registerDriver`.
- **Time zones** other than UTC need `scala-java-time-tzdb`.

### Writing a driver

Extend the classes of `scala-jdbc-base` and override what the driver supports. The other methods throw
`SQLFeatureNotSupportedException`.

```scala
final class MyConnection extends io.github.mgoworko.jdbc.UnsupportedConnection {
  override def createStatement(): java.sql.Statement = ...
}
```

## Differences from the JDK

- There is no `SQLPermission`, and `DriverManager` has no `getLogStream` and `setLogStream`.
- `DriverManager.drivers()` can't be linked on Scala.js, which has no `java.util.stream`. Use `getDrivers()`.
- `javax.sql` has only `DataSource` and `CommonDataSource`.

## Development

```bash
sbt "all testsJVM/test testsNative/test testsJS/test"
```

Scala Native needs clang (`export LLVM_BIN=/usr/lib/llvm-18/bin` if it isn't on the `PATH`), Scala.js needs Node.js.
The tests on the JVM run against `java.sql` of the JDK, so they check that both behave in the same way.

- `JAVA_HOME=<JDK 21> scripts/check-api.py` lists public members of the JDK's `java.sql` which are missing here.
- The interfaces are generated from the signatures of the JDK, see `codegen/GenSqlStubs.scala`. No code of OpenJDK is
  used: classes are written from the Java SE documentation.
- `ARTIFACTS_DIR=<directory> sbt publish` writes the artifacts to a directory.
- `SCALA_NATIVE_VERSION`, `SCALA_VERSION` and `MUNIT_VERSION` select other versions for the build.

### Releasing

The version comes from the tag, there is nothing to change in the build. Without a tag it is `0.1.0-SNAPSHOT`.

1. Push a tag of a commit on `main`: `git tag -a v0.1.0-M1 -m "0.1.0-M1" && git push origin v0.1.0-M1`.
2. When the tests have passed, approve the job in the environment `release`.

The workflow then adds the artifacts to [mgoworko/artifacts](https://github.com/mgoworko/artifacts) and creates a release.

## License

[Apache License 2.0](LICENSE)
