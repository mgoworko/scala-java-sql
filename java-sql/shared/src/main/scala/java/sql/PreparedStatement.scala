package java.sql

trait PreparedStatement extends _root_.java.sql.Statement {
  def addBatch(): Unit
  def clearParameters(): Unit
  def execute(): Boolean
  def executeLargeUpdate(): Long = throw new _root_.java.lang.UnsupportedOperationException()
  def executeQuery(): _root_.java.sql.ResultSet
  def executeUpdate(): Int
  def getMetaData(): _root_.java.sql.ResultSetMetaData
  def getParameterMetaData(): _root_.java.sql.ParameterMetaData
  def setArray(p0: Int, p1: _root_.java.sql.Array): Unit
  def setAsciiStream(p0: Int, p1: _root_.java.io.InputStream): Unit
  def setAsciiStream(p0: Int, p1: _root_.java.io.InputStream, p2: Int): Unit
  def setAsciiStream(p0: Int, p1: _root_.java.io.InputStream, p2: Long): Unit
  def setBigDecimal(p0: Int, p1: _root_.java.math.BigDecimal): Unit
  def setBinaryStream(p0: Int, p1: _root_.java.io.InputStream): Unit
  def setBinaryStream(p0: Int, p1: _root_.java.io.InputStream, p2: Int): Unit
  def setBinaryStream(p0: Int, p1: _root_.java.io.InputStream, p2: Long): Unit
  def setBlob(p0: Int, p1: _root_.java.io.InputStream): Unit
  def setBlob(p0: Int, p1: _root_.java.sql.Blob): Unit
  def setBlob(p0: Int, p1: _root_.java.io.InputStream, p2: Long): Unit
  def setBoolean(p0: Int, p1: Boolean): Unit
  def setByte(p0: Int, p1: Byte): Unit
  def setBytes(p0: Int, p1: _root_.scala.Array[Byte]): Unit
  def setCharacterStream(p0: Int, p1: _root_.java.io.Reader): Unit
  def setCharacterStream(p0: Int, p1: _root_.java.io.Reader, p2: Int): Unit
  def setCharacterStream(p0: Int, p1: _root_.java.io.Reader, p2: Long): Unit
  def setClob(p0: Int, p1: _root_.java.io.Reader): Unit
  def setClob(p0: Int, p1: _root_.java.sql.Clob): Unit
  def setClob(p0: Int, p1: _root_.java.io.Reader, p2: Long): Unit
  def setDate(p0: Int, p1: _root_.java.sql.Date): Unit
  def setDate(p0: Int, p1: _root_.java.sql.Date, p2: _root_.java.util.Calendar): Unit
  def setDouble(p0: Int, p1: Double): Unit
  def setFloat(p0: Int, p1: Float): Unit
  def setInt(p0: Int, p1: Int): Unit
  def setLong(p0: Int, p1: Long): Unit
  def setNCharacterStream(p0: Int, p1: _root_.java.io.Reader): Unit
  def setNCharacterStream(p0: Int, p1: _root_.java.io.Reader, p2: Long): Unit
  def setNClob(p0: Int, p1: _root_.java.io.Reader): Unit
  def setNClob(p0: Int, p1: _root_.java.sql.NClob): Unit
  def setNClob(p0: Int, p1: _root_.java.io.Reader, p2: Long): Unit
  def setNString(p0: Int, p1: _root_.java.lang.String): Unit
  def setNull(p0: Int, p1: Int): Unit
  def setNull(p0: Int, p1: Int, p2: _root_.java.lang.String): Unit
  def setObject(p0: Int, p1: AnyRef): Unit
  def setObject(p0: Int, p1: AnyRef, p2: Int): Unit
  def setObject(p0: Int, p1: AnyRef, p2: _root_.java.sql.SQLType): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("PreparedStatement.setObject")
  def setObject(p0: Int, p1: AnyRef, p2: Int, p3: Int): Unit
  def setObject(p0: Int, p1: AnyRef, p2: _root_.java.sql.SQLType, p3: Int): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("PreparedStatement.setObject")
  def setRef(p0: Int, p1: _root_.java.sql.Ref): Unit
  def setRowId(p0: Int, p1: _root_.java.sql.RowId): Unit
  def setSQLXML(p0: Int, p1: _root_.java.sql.SQLXML): Unit
  def setShort(p0: Int, p1: Short): Unit
  def setString(p0: Int, p1: _root_.java.lang.String): Unit
  def setTime(p0: Int, p1: _root_.java.sql.Time): Unit
  def setTime(p0: Int, p1: _root_.java.sql.Time, p2: _root_.java.util.Calendar): Unit
  def setTimestamp(p0: Int, p1: _root_.java.sql.Timestamp): Unit
  def setTimestamp(p0: Int, p1: _root_.java.sql.Timestamp, p2: _root_.java.util.Calendar): Unit
  def setURL(p0: Int, p1: _root_.java.net.URL): Unit
  def setUnicodeStream(p0: Int, p1: _root_.java.io.InputStream, p2: Int): Unit
}
