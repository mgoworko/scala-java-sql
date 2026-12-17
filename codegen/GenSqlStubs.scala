//> using scala 3.3.7

// Generates the interfaces of java.sql and javax.sql from the signatures found by reflection in the running JDK.
// Run with JDK 21: scala-cli run codegen/GenSqlStubs.scala -- java-sql/shared/src/main/scala

import java.lang.reflect.*
import java.nio.file.*


def tpe(t: Type, ownerVars: Set[String]): String = t match
  case c: Class[?] if c.isArray =>
    s"_root_.scala.Array[${tpe(c.getComponentType, ownerVars)}]"
  case c: Class[?] if c.isPrimitive =>
    c.getName match
      case "void" => "Unit"
      case "int" => "Int"
      case "long" => "Long"
      case "short" => "Short"
      case "byte" => "Byte"
      case "boolean" => "Boolean"
      case "double" => "Double"
      case "float" => "Float"
      case "char" => "Char"
  case c: Class[?] =>
    val n = c.getName.replace('$', '.')
    if n == "java.lang.Object" then "AnyRef"
    else if c.getTypeParameters.nonEmpty then
      s"_root_.$n[${c.getTypeParameters.map(_ => "?").mkString(", ")}]"
    else s"_root_.$n"
  case p: ParameterizedType =>
    s"${tpe(p.getRawType, ownerVars).takeWhile(_ != '[')}[${p.getActualTypeArguments.map(tpe(_, ownerVars)).mkString(", ")}]"
  case v: TypeVariable[?] => v.getName
  case w: WildcardType =>
    if w.getLowerBounds.nonEmpty then s"? >: ${tpe(w.getLowerBounds.head, ownerVars)}"
    else if w.getUpperBounds.head == classOf[Object] then "?"
    else s"? <: ${tpe(w.getUpperBounds.head, ownerVars)}"
  case g: GenericArrayType => s"_root_.scala.Array[${tpe(g.getGenericComponentType, ownerVars)}]"

/** Default methods, as the Java SE documentation describes them. The others throw SQLFeatureNotSupportedException. */
val defaultBodies: Map[String, String] = {
  val unsupported = "throw new _root_.java.lang.UnsupportedOperationException()"
  Map(
    "Connection.beginRequest"               -> "()",
    "Connection.endRequest"                 -> "()",
    "DatabaseMetaData.getMaxLogicalLobSize" -> "0L",
    "DatabaseMetaData.supportsRefCursors"   -> "false",
    "DatabaseMetaData.supportsSharding"     -> "false",
    "PreparedStatement.executeLargeUpdate"  -> unsupported,
    "Statement.enquoteIdentifier"           -> "Identifiers.enquote(p0, p1)",
    "Statement.enquoteLiteral"              -> "Identifiers.literal(p0)",
    "Statement.enquoteNCharLiteral"         -> "\"N\" + Identifiers.literal(p0)",
    "Statement.executeLargeBatch"           -> unsupported,
    "Statement.executeLargeUpdate"          -> unsupported,
    "Statement.getLargeMaxRows"             -> "0L",
    "Statement.getLargeUpdateCount"         -> unsupported,
    "Statement.isSimpleIdentifier"          -> "Identifiers.isSimple(p0)",
    "Statement.setLargeMaxRows"             -> unsupported
  )
}

def kw(s: String) =
  if Set("type", "val", "def", "object", "class", "match", "with", "yield", "type").contains(s) then s"`$s`" else s

def gen(c: Class[?]): String =
  val pkg = c.getPackageName
  val parents = c.getGenericInterfaces.toList.map(tpe(_, Set.empty))
  val ext = if parents.isEmpty then "" else parents.mkString(" extends ", " with ", "")
  val tparams = if c.getTypeParameters.isEmpty then "" else c.getTypeParameters.map(_.getName).mkString("[", ", ", "]")
  val methods = c.getDeclaredMethods.toList
    .filter(m => Modifier.isPublic(m.getModifiers) && !m.isSynthetic && !m.isBridge)
    .filterNot(m => Set("equals", "hashCode", "toString")(m.getName))
    .sortBy(m => (m.getName, m.getParameterCount, m.toGenericString))
  val ms = methods.map { m =>
    val tps = if m.getTypeParameters.isEmpty then "" else m.getTypeParameters.map(_.getName).mkString("[", ", ", "]")
    val ps = m.getGenericParameterTypes.zipWithIndex.map((t, i) => s"p$i: ${tpe(t, Set.empty)}").mkString(", ")
    val sig = s"def ${kw(m.getName)}$tps($ps): ${tpe(m.getGenericReturnType, Set.empty)}"
    if Modifier.isStatic(m.getModifiers) then ""
    else if m.isDefault then
      val member = s"${c.getSimpleName}.${m.getName}"
      val body = defaultBodies.getOrElse(member, s"throw new _root_.java.sql.SQLFeatureNotSupportedException(\"$member\")")
      s"  $sig = $body"
    else s"  $sig"
  }.filter(_.nonEmpty)
  val fields = c.getDeclaredFields.toList.filter(f => Modifier.isStatic(f.getModifiers)).map { f =>
    s"  final val ${f.getName} = ${f.get(null) match { case s: String => "\"" + s + "\""; case v => v.toString }}"
  }
  val companion = if fields.isEmpty then "" else s"\nobject ${c.getSimpleName} {\n${fields.mkString("\n")}\n}\n"
  s"package $pkg\n\ntrait ${c.getSimpleName}$tparams$ext {\n${ms.mkString("\n")}\n}\n$companion"

@main def run(out: String) =
  val names = java.lang.module.ModuleFinder.ofSystem().find("java.sql").get().open().list().toArray.toList
    .map(_.toString)
    .filter(s => s.endsWith(".class") && !s.contains("$") && !s.startsWith("module-info"))
    .map(_.stripSuffix(".class").replace('/', '.'))
  val wanted = names.filter(n => n.startsWith("java.sql.") || Set("javax.sql.DataSource", "javax.sql.CommonDataSource")(n))
  for n <- wanted do
    val c = Class.forName(n)
    if c.isInterface && !c.isAnnotation then
      val f = Paths.get(out, n.replace('.', '/') + ".scala")
      Files.createDirectories(f.getParent)
      Files.writeString(f, gen(c))
      println(s"generated $n")
