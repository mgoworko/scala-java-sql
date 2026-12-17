package java.sql

enum JDBCType(number: Int) extends java.lang.Enum[JDBCType] with SQLType {
  case BIT extends JDBCType(Types.BIT)
  case TINYINT extends JDBCType(Types.TINYINT)
  case SMALLINT extends JDBCType(Types.SMALLINT)
  case INTEGER extends JDBCType(Types.INTEGER)
  case BIGINT extends JDBCType(Types.BIGINT)
  case FLOAT extends JDBCType(Types.FLOAT)
  case REAL extends JDBCType(Types.REAL)
  case DOUBLE extends JDBCType(Types.DOUBLE)
  case NUMERIC extends JDBCType(Types.NUMERIC)
  case DECIMAL extends JDBCType(Types.DECIMAL)
  case CHAR extends JDBCType(Types.CHAR)
  case VARCHAR extends JDBCType(Types.VARCHAR)
  case LONGVARCHAR extends JDBCType(Types.LONGVARCHAR)
  case DATE extends JDBCType(Types.DATE)
  case TIME extends JDBCType(Types.TIME)
  case TIMESTAMP extends JDBCType(Types.TIMESTAMP)
  case BINARY extends JDBCType(Types.BINARY)
  case VARBINARY extends JDBCType(Types.VARBINARY)
  case LONGVARBINARY extends JDBCType(Types.LONGVARBINARY)
  case NULL extends JDBCType(Types.NULL)
  case OTHER extends JDBCType(Types.OTHER)
  case JAVA_OBJECT extends JDBCType(Types.JAVA_OBJECT)
  case DISTINCT extends JDBCType(Types.DISTINCT)
  case STRUCT extends JDBCType(Types.STRUCT)
  case ARRAY extends JDBCType(Types.ARRAY)
  case BLOB extends JDBCType(Types.BLOB)
  case CLOB extends JDBCType(Types.CLOB)
  case REF extends JDBCType(Types.REF)
  case DATALINK extends JDBCType(Types.DATALINK)
  case BOOLEAN extends JDBCType(Types.BOOLEAN)
  case ROWID extends JDBCType(Types.ROWID)
  case NCHAR extends JDBCType(Types.NCHAR)
  case NVARCHAR extends JDBCType(Types.NVARCHAR)
  case LONGNVARCHAR extends JDBCType(Types.LONGNVARCHAR)
  case NCLOB extends JDBCType(Types.NCLOB)
  case SQLXML extends JDBCType(Types.SQLXML)
  case REF_CURSOR extends JDBCType(Types.REF_CURSOR)
  case TIME_WITH_TIMEZONE extends JDBCType(Types.TIME_WITH_TIMEZONE)
  case TIMESTAMP_WITH_TIMEZONE extends JDBCType(Types.TIMESTAMP_WITH_TIMEZONE)

  def getName(): String = name()
  def getVendor(): String = "java.sql"
  def getVendorTypeNumber(): java.lang.Integer = number
}
object JDBCType {
  def valueOf(`type`: Int): JDBCType =
    values
      .find(_.getVendorTypeNumber().intValue == `type`)
      .getOrElse(throw new IllegalArgumentException(s"Type:${`type`} is not a valid Types.java value."))
}

enum RowIdLifetime extends java.lang.Enum[RowIdLifetime] {
  case ROWID_UNSUPPORTED, ROWID_VALID_OTHER, ROWID_VALID_SESSION, ROWID_VALID_TRANSACTION, ROWID_VALID_FOREVER
}

enum ClientInfoStatus extends java.lang.Enum[ClientInfoStatus] {
  case REASON_UNKNOWN, REASON_UNKNOWN_PROPERTY, REASON_VALUE_INVALID, REASON_VALUE_TRUNCATED
}

enum PseudoColumnUsage extends java.lang.Enum[PseudoColumnUsage] {
  case SELECT_LIST_ONLY, WHERE_CLAUSE_ONLY, NO_USAGE_RESTRICTIONS, USAGE_UNKNOWN
}
