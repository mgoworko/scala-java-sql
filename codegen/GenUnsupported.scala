//> using scala 3.3.7

// Generates base classes for JDBC interfaces in which every abstract method throws SQLFeatureNotSupportedException.
// Run with JDK 21: scala-cli run codegen/GenUnsupported.scala -- jdbc-base/shared/src/main/scala

import java.lang.reflect.*
import java.nio.file.*

val pkg = "io.github.mgoworko.jdbc"

val targets = List(
  "java.sql.Connection",
  "java.sql.Statement",
  "java.sql.PreparedStatement",
  "java.sql.CallableStatement",
  "java.sql.ResultSet",
  "java.sql.ResultSetMetaData",
  "java.sql.ParameterMetaData",
  "java.sql.DatabaseMetaData"
)

def tpe(t: Type): String = t match
  case c: Class[?] if c.isArray => s"_root_.scala.Array[${tpe(c.getComponentType)}]"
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
    else if c.getTypeParameters.nonEmpty then s"_root_.$n[${c.getTypeParameters.map(_ => "?").mkString(", ")}]"
    else s"_root_.$n"
  case p: ParameterizedType =>
    s"${tpe(p.getRawType).takeWhile(_ != '[')}[${p.getActualTypeArguments.map(tpe).mkString(", ")}]"
  case v: TypeVariable[?] => v.getName
  case w: WildcardType =>
    if w.getLowerBounds.nonEmpty then s"? >: ${tpe(w.getLowerBounds.head)}"
    else if w.getUpperBounds.head == classOf[Object] then "?"
    else s"? <: ${tpe(w.getUpperBounds.head)}"
  case g: GenericArrayType => s"_root_.scala.Array[${tpe(g.getGenericComponentType)}]"

def kw(s: String) = if Set("type", "val", "def", "object", "class", "match", "with", "yield")(s) then s"`$s`" else s

def gen(c: Class[?]): String =
  val methods = c.getMethods.toList
    .filter(m => !Modifier.isStatic(m.getModifiers) && !m.isDefault && Modifier.isAbstract(m.getModifiers))
    .groupBy(m => (m.getName, m.getParameterTypes.toList.map(_.getName)))
    .values.map(_.head).toList
    .sortBy(m => (m.getName, m.getParameterCount, m.toGenericString))
  val body = methods.map { m =>
    val tps = if m.getTypeParameters.isEmpty then "" else m.getTypeParameters.map(_.getName).mkString("[", ", ", "]")
    val ps = m.getGenericParameterTypes.zipWithIndex.map((t, i) => s"p$i: ${tpe(t)}").mkString(", ")
    s"  def ${kw(m.getName)}$tps($ps): ${tpe(m.getGenericReturnType)} = unsupported(\"${c.getSimpleName}.${m.getName}\")"
  }
  s"""package $pkg
     |
     |/** Every abstract method of `${c.getSimpleName}` throws `SQLFeatureNotSupportedException` until it's overridden. */
     |abstract class Unsupported${c.getSimpleName} extends ${c.getName} {
     |  protected def unsupported(what: String): Nothing =
     |    throw new _root_.java.sql.SQLFeatureNotSupportedException(what, "0A000")
     |
     |${body.mkString("\n")}
     |}
     |""".stripMargin

@main def run(out: String) =
  for n <- targets do
    val c = Class.forName(n)
    val f = Paths.get(out, pkg.replace('.', '/'), s"Unsupported${c.getSimpleName}.scala")
    Files.createDirectories(f.getParent)
    Files.writeString(f, gen(c))
    println(s"generated $f")
