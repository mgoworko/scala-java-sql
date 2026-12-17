package java.sql

trait ResultSetMetaData extends _root_.java.sql.Wrapper {
  def getCatalogName(p0: Int): _root_.java.lang.String
  def getColumnClassName(p0: Int): _root_.java.lang.String
  def getColumnCount(): Int
  def getColumnDisplaySize(p0: Int): Int
  def getColumnLabel(p0: Int): _root_.java.lang.String
  def getColumnName(p0: Int): _root_.java.lang.String
  def getColumnType(p0: Int): Int
  def getColumnTypeName(p0: Int): _root_.java.lang.String
  def getPrecision(p0: Int): Int
  def getScale(p0: Int): Int
  def getSchemaName(p0: Int): _root_.java.lang.String
  def getTableName(p0: Int): _root_.java.lang.String
  def isAutoIncrement(p0: Int): Boolean
  def isCaseSensitive(p0: Int): Boolean
  def isCurrency(p0: Int): Boolean
  def isDefinitelyWritable(p0: Int): Boolean
  def isNullable(p0: Int): Int
  def isReadOnly(p0: Int): Boolean
  def isSearchable(p0: Int): Boolean
  def isSigned(p0: Int): Boolean
  def isWritable(p0: Int): Boolean
}

object ResultSetMetaData {
  final val columnNoNulls = 0
  final val columnNullable = 1
  final val columnNullableUnknown = 2
}
