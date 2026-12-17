package java.sql

trait CallableStatement extends _root_.java.sql.PreparedStatement {
  def getArray(p0: Int): _root_.java.sql.Array
  def getArray(p0: _root_.java.lang.String): _root_.java.sql.Array
  def getBigDecimal(p0: Int): _root_.java.math.BigDecimal
  def getBigDecimal(p0: _root_.java.lang.String): _root_.java.math.BigDecimal
  def getBigDecimal(p0: Int, p1: Int): _root_.java.math.BigDecimal
  def getBlob(p0: Int): _root_.java.sql.Blob
  def getBlob(p0: _root_.java.lang.String): _root_.java.sql.Blob
  def getBoolean(p0: Int): Boolean
  def getBoolean(p0: _root_.java.lang.String): Boolean
  def getByte(p0: Int): Byte
  def getByte(p0: _root_.java.lang.String): Byte
  def getBytes(p0: Int): _root_.scala.Array[Byte]
  def getBytes(p0: _root_.java.lang.String): _root_.scala.Array[Byte]
  def getCharacterStream(p0: Int): _root_.java.io.Reader
  def getCharacterStream(p0: _root_.java.lang.String): _root_.java.io.Reader
  def getClob(p0: Int): _root_.java.sql.Clob
  def getClob(p0: _root_.java.lang.String): _root_.java.sql.Clob
  def getDate(p0: Int): _root_.java.sql.Date
  def getDate(p0: _root_.java.lang.String): _root_.java.sql.Date
  def getDate(p0: Int, p1: _root_.java.util.Calendar): _root_.java.sql.Date
  def getDate(p0: _root_.java.lang.String, p1: _root_.java.util.Calendar): _root_.java.sql.Date
  def getDouble(p0: Int): Double
  def getDouble(p0: _root_.java.lang.String): Double
  def getFloat(p0: Int): Float
  def getFloat(p0: _root_.java.lang.String): Float
  def getInt(p0: Int): Int
  def getInt(p0: _root_.java.lang.String): Int
  def getLong(p0: Int): Long
  def getLong(p0: _root_.java.lang.String): Long
  def getNCharacterStream(p0: Int): _root_.java.io.Reader
  def getNCharacterStream(p0: _root_.java.lang.String): _root_.java.io.Reader
  def getNClob(p0: Int): _root_.java.sql.NClob
  def getNClob(p0: _root_.java.lang.String): _root_.java.sql.NClob
  def getNString(p0: Int): _root_.java.lang.String
  def getNString(p0: _root_.java.lang.String): _root_.java.lang.String
  def getObject(p0: Int): AnyRef
  def getObject(p0: _root_.java.lang.String): AnyRef
  def getObject[T](p0: Int, p1: _root_.java.lang.Class[T]): T
  def getObject[T](p0: _root_.java.lang.String, p1: _root_.java.lang.Class[T]): T
  def getObject(p0: Int, p1: _root_.java.util.Map[_root_.java.lang.String, _root_.java.lang.Class[?]]): AnyRef
  def getObject(p0: _root_.java.lang.String, p1: _root_.java.util.Map[_root_.java.lang.String, _root_.java.lang.Class[?]]): AnyRef
  def getRef(p0: Int): _root_.java.sql.Ref
  def getRef(p0: _root_.java.lang.String): _root_.java.sql.Ref
  def getRowId(p0: Int): _root_.java.sql.RowId
  def getRowId(p0: _root_.java.lang.String): _root_.java.sql.RowId
  def getSQLXML(p0: Int): _root_.java.sql.SQLXML
  def getSQLXML(p0: _root_.java.lang.String): _root_.java.sql.SQLXML
  def getShort(p0: Int): Short
  def getShort(p0: _root_.java.lang.String): Short
  def getString(p0: Int): _root_.java.lang.String
  def getString(p0: _root_.java.lang.String): _root_.java.lang.String
  def getTime(p0: Int): _root_.java.sql.Time
  def getTime(p0: _root_.java.lang.String): _root_.java.sql.Time
  def getTime(p0: Int, p1: _root_.java.util.Calendar): _root_.java.sql.Time
  def getTime(p0: _root_.java.lang.String, p1: _root_.java.util.Calendar): _root_.java.sql.Time
  def getTimestamp(p0: Int): _root_.java.sql.Timestamp
  def getTimestamp(p0: _root_.java.lang.String): _root_.java.sql.Timestamp
  def getTimestamp(p0: Int, p1: _root_.java.util.Calendar): _root_.java.sql.Timestamp
  def getTimestamp(p0: _root_.java.lang.String, p1: _root_.java.util.Calendar): _root_.java.sql.Timestamp
  def getURL(p0: Int): _root_.java.net.URL
  def getURL(p0: _root_.java.lang.String): _root_.java.net.URL
  def registerOutParameter(p0: Int, p1: Int): Unit
  def registerOutParameter(p0: _root_.java.lang.String, p1: Int): Unit
  def registerOutParameter(p0: Int, p1: _root_.java.sql.SQLType): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("CallableStatement.registerOutParameter")
  def registerOutParameter(p0: _root_.java.lang.String, p1: _root_.java.sql.SQLType): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("CallableStatement.registerOutParameter")
  def registerOutParameter(p0: Int, p1: Int, p2: Int): Unit
  def registerOutParameter(p0: Int, p1: Int, p2: _root_.java.lang.String): Unit
  def registerOutParameter(p0: _root_.java.lang.String, p1: Int, p2: Int): Unit
  def registerOutParameter(p0: _root_.java.lang.String, p1: Int, p2: _root_.java.lang.String): Unit
  def registerOutParameter(p0: Int, p1: _root_.java.sql.SQLType, p2: Int): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("CallableStatement.registerOutParameter")
  def registerOutParameter(p0: Int, p1: _root_.java.sql.SQLType, p2: _root_.java.lang.String): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("CallableStatement.registerOutParameter")
  def registerOutParameter(p0: _root_.java.lang.String, p1: _root_.java.sql.SQLType, p2: Int): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("CallableStatement.registerOutParameter")
  def registerOutParameter(p0: _root_.java.lang.String, p1: _root_.java.sql.SQLType, p2: _root_.java.lang.String): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("CallableStatement.registerOutParameter")
  def setAsciiStream(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream): Unit
  def setAsciiStream(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream, p2: Int): Unit
  def setAsciiStream(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream, p2: Long): Unit
  def setBigDecimal(p0: _root_.java.lang.String, p1: _root_.java.math.BigDecimal): Unit
  def setBinaryStream(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream): Unit
  def setBinaryStream(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream, p2: Int): Unit
  def setBinaryStream(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream, p2: Long): Unit
  def setBlob(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream): Unit
  def setBlob(p0: _root_.java.lang.String, p1: _root_.java.sql.Blob): Unit
  def setBlob(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream, p2: Long): Unit
  def setBoolean(p0: _root_.java.lang.String, p1: Boolean): Unit
  def setByte(p0: _root_.java.lang.String, p1: Byte): Unit
  def setBytes(p0: _root_.java.lang.String, p1: _root_.scala.Array[Byte]): Unit
  def setCharacterStream(p0: _root_.java.lang.String, p1: _root_.java.io.Reader): Unit
  def setCharacterStream(p0: _root_.java.lang.String, p1: _root_.java.io.Reader, p2: Int): Unit
  def setCharacterStream(p0: _root_.java.lang.String, p1: _root_.java.io.Reader, p2: Long): Unit
  def setClob(p0: _root_.java.lang.String, p1: _root_.java.io.Reader): Unit
  def setClob(p0: _root_.java.lang.String, p1: _root_.java.sql.Clob): Unit
  def setClob(p0: _root_.java.lang.String, p1: _root_.java.io.Reader, p2: Long): Unit
  def setDate(p0: _root_.java.lang.String, p1: _root_.java.sql.Date): Unit
  def setDate(p0: _root_.java.lang.String, p1: _root_.java.sql.Date, p2: _root_.java.util.Calendar): Unit
  def setDouble(p0: _root_.java.lang.String, p1: Double): Unit
  def setFloat(p0: _root_.java.lang.String, p1: Float): Unit
  def setInt(p0: _root_.java.lang.String, p1: Int): Unit
  def setLong(p0: _root_.java.lang.String, p1: Long): Unit
  def setNCharacterStream(p0: _root_.java.lang.String, p1: _root_.java.io.Reader): Unit
  def setNCharacterStream(p0: _root_.java.lang.String, p1: _root_.java.io.Reader, p2: Long): Unit
  def setNClob(p0: _root_.java.lang.String, p1: _root_.java.io.Reader): Unit
  def setNClob(p0: _root_.java.lang.String, p1: _root_.java.sql.NClob): Unit
  def setNClob(p0: _root_.java.lang.String, p1: _root_.java.io.Reader, p2: Long): Unit
  def setNString(p0: _root_.java.lang.String, p1: _root_.java.lang.String): Unit
  def setNull(p0: _root_.java.lang.String, p1: Int): Unit
  def setNull(p0: _root_.java.lang.String, p1: Int, p2: _root_.java.lang.String): Unit
  def setObject(p0: _root_.java.lang.String, p1: AnyRef): Unit
  def setObject(p0: _root_.java.lang.String, p1: AnyRef, p2: Int): Unit
  def setObject(p0: _root_.java.lang.String, p1: AnyRef, p2: _root_.java.sql.SQLType): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("CallableStatement.setObject")
  def setObject(p0: _root_.java.lang.String, p1: AnyRef, p2: Int, p3: Int): Unit
  def setObject(p0: _root_.java.lang.String, p1: AnyRef, p2: _root_.java.sql.SQLType, p3: Int): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("CallableStatement.setObject")
  def setRowId(p0: _root_.java.lang.String, p1: _root_.java.sql.RowId): Unit
  def setSQLXML(p0: _root_.java.lang.String, p1: _root_.java.sql.SQLXML): Unit
  def setShort(p0: _root_.java.lang.String, p1: Short): Unit
  def setString(p0: _root_.java.lang.String, p1: _root_.java.lang.String): Unit
  def setTime(p0: _root_.java.lang.String, p1: _root_.java.sql.Time): Unit
  def setTime(p0: _root_.java.lang.String, p1: _root_.java.sql.Time, p2: _root_.java.util.Calendar): Unit
  def setTimestamp(p0: _root_.java.lang.String, p1: _root_.java.sql.Timestamp): Unit
  def setTimestamp(p0: _root_.java.lang.String, p1: _root_.java.sql.Timestamp, p2: _root_.java.util.Calendar): Unit
  def setURL(p0: _root_.java.lang.String, p1: _root_.java.net.URL): Unit
  def wasNull(): Boolean
}
