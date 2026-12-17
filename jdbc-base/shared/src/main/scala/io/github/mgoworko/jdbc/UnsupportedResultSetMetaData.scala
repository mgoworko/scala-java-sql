package io.github.mgoworko.jdbc

/** Every abstract method of `ResultSetMetaData` throws `SQLFeatureNotSupportedException` until it's overridden. */
abstract class UnsupportedResultSetMetaData extends java.sql.ResultSetMetaData {
  protected def unsupported(what: String): Nothing =
    throw new _root_.java.sql.SQLFeatureNotSupportedException(what, "0A000")

  def getCatalogName(p0: Int): _root_.java.lang.String = unsupported("ResultSetMetaData.getCatalogName")
  def getColumnClassName(p0: Int): _root_.java.lang.String = unsupported("ResultSetMetaData.getColumnClassName")
  def getColumnCount(): Int = unsupported("ResultSetMetaData.getColumnCount")
  def getColumnDisplaySize(p0: Int): Int = unsupported("ResultSetMetaData.getColumnDisplaySize")
  def getColumnLabel(p0: Int): _root_.java.lang.String = unsupported("ResultSetMetaData.getColumnLabel")
  def getColumnName(p0: Int): _root_.java.lang.String = unsupported("ResultSetMetaData.getColumnName")
  def getColumnType(p0: Int): Int = unsupported("ResultSetMetaData.getColumnType")
  def getColumnTypeName(p0: Int): _root_.java.lang.String = unsupported("ResultSetMetaData.getColumnTypeName")
  def getPrecision(p0: Int): Int = unsupported("ResultSetMetaData.getPrecision")
  def getScale(p0: Int): Int = unsupported("ResultSetMetaData.getScale")
  def getSchemaName(p0: Int): _root_.java.lang.String = unsupported("ResultSetMetaData.getSchemaName")
  def getTableName(p0: Int): _root_.java.lang.String = unsupported("ResultSetMetaData.getTableName")
  def isAutoIncrement(p0: Int): Boolean = unsupported("ResultSetMetaData.isAutoIncrement")
  def isCaseSensitive(p0: Int): Boolean = unsupported("ResultSetMetaData.isCaseSensitive")
  def isCurrency(p0: Int): Boolean = unsupported("ResultSetMetaData.isCurrency")
  def isDefinitelyWritable(p0: Int): Boolean = unsupported("ResultSetMetaData.isDefinitelyWritable")
  def isNullable(p0: Int): Int = unsupported("ResultSetMetaData.isNullable")
  def isReadOnly(p0: Int): Boolean = unsupported("ResultSetMetaData.isReadOnly")
  def isSearchable(p0: Int): Boolean = unsupported("ResultSetMetaData.isSearchable")
  def isSigned(p0: Int): Boolean = unsupported("ResultSetMetaData.isSigned")
  def isWrapperFor(p0: _root_.java.lang.Class[?]): Boolean = unsupported("ResultSetMetaData.isWrapperFor")
  def isWritable(p0: Int): Boolean = unsupported("ResultSetMetaData.isWritable")
  def unwrap[T](p0: _root_.java.lang.Class[T]): T = unsupported("ResultSetMetaData.unwrap")
}
