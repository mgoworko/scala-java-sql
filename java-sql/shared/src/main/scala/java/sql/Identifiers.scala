package java.sql

/** The default quoting of `Statement`, which follows SQL:2003. */
private[sql] object Identifiers {
  private final val MaxLength = 128

  def literal(value: String): String = "'" + value.replace("'", "''") + "'"

  def isSimple(identifier: String): Boolean = {
    val length = identifier.length
    length >= 1 && length <= MaxLength && Character.isLetter(identifier.charAt(0)) &&
    identifier.forall(c => Character.isLetterOrDigit(c) || c == '_')
  }

  def enquote(identifier: String, alwaysQuote: Boolean): String = {
    val length = identifier.length
    if (length < 1 || length > MaxLength) throw new SQLException("Invalid name")
    else if (!alwaysQuote && isSimple(identifier)) identifier
    else {
      val name =
        if (length > 2 && identifier.startsWith("\"") && identifier.endsWith("\"")) identifier.substring(1, length - 1)
        else identifier
      if (name.indexOf('"') >= 0 || name.indexOf('\u0000') >= 0) throw new SQLException("Invalid name")
      "\"" + name + "\""
    }
  }
}
