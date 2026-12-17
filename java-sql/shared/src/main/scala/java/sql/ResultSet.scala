package java.sql

trait ResultSet extends _root_.java.sql.Wrapper with _root_.java.lang.AutoCloseable {
  def absolute(p0: Int): Boolean
  def afterLast(): Unit
  def beforeFirst(): Unit
  def cancelRowUpdates(): Unit
  def clearWarnings(): Unit
  def close(): Unit
  def deleteRow(): Unit
  def findColumn(p0: _root_.java.lang.String): Int
  def first(): Boolean
  def getArray(p0: Int): _root_.java.sql.Array
  def getArray(p0: _root_.java.lang.String): _root_.java.sql.Array
  def getAsciiStream(p0: Int): _root_.java.io.InputStream
  def getAsciiStream(p0: _root_.java.lang.String): _root_.java.io.InputStream
  def getBigDecimal(p0: Int): _root_.java.math.BigDecimal
  def getBigDecimal(p0: _root_.java.lang.String): _root_.java.math.BigDecimal
  def getBigDecimal(p0: Int, p1: Int): _root_.java.math.BigDecimal
  def getBigDecimal(p0: _root_.java.lang.String, p1: Int): _root_.java.math.BigDecimal
  def getBinaryStream(p0: Int): _root_.java.io.InputStream
  def getBinaryStream(p0: _root_.java.lang.String): _root_.java.io.InputStream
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
  def getConcurrency(): Int
  def getCursorName(): _root_.java.lang.String
  def getDate(p0: Int): _root_.java.sql.Date
  def getDate(p0: _root_.java.lang.String): _root_.java.sql.Date
  def getDate(p0: Int, p1: _root_.java.util.Calendar): _root_.java.sql.Date
  def getDate(p0: _root_.java.lang.String, p1: _root_.java.util.Calendar): _root_.java.sql.Date
  def getDouble(p0: Int): Double
  def getDouble(p0: _root_.java.lang.String): Double
  def getFetchDirection(): Int
  def getFetchSize(): Int
  def getFloat(p0: Int): Float
  def getFloat(p0: _root_.java.lang.String): Float
  def getHoldability(): Int
  def getInt(p0: Int): Int
  def getInt(p0: _root_.java.lang.String): Int
  def getLong(p0: Int): Long
  def getLong(p0: _root_.java.lang.String): Long
  def getMetaData(): _root_.java.sql.ResultSetMetaData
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
  def getRow(): Int
  def getRowId(p0: Int): _root_.java.sql.RowId
  def getRowId(p0: _root_.java.lang.String): _root_.java.sql.RowId
  def getSQLXML(p0: Int): _root_.java.sql.SQLXML
  def getSQLXML(p0: _root_.java.lang.String): _root_.java.sql.SQLXML
  def getShort(p0: Int): Short
  def getShort(p0: _root_.java.lang.String): Short
  def getStatement(): _root_.java.sql.Statement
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
  def getType(): Int
  def getURL(p0: Int): _root_.java.net.URL
  def getURL(p0: _root_.java.lang.String): _root_.java.net.URL
  def getUnicodeStream(p0: Int): _root_.java.io.InputStream
  def getUnicodeStream(p0: _root_.java.lang.String): _root_.java.io.InputStream
  def getWarnings(): _root_.java.sql.SQLWarning
  def insertRow(): Unit
  def isAfterLast(): Boolean
  def isBeforeFirst(): Boolean
  def isClosed(): Boolean
  def isFirst(): Boolean
  def isLast(): Boolean
  def last(): Boolean
  def moveToCurrentRow(): Unit
  def moveToInsertRow(): Unit
  def next(): Boolean
  def previous(): Boolean
  def refreshRow(): Unit
  def relative(p0: Int): Boolean
  def rowDeleted(): Boolean
  def rowInserted(): Boolean
  def rowUpdated(): Boolean
  def setFetchDirection(p0: Int): Unit
  def setFetchSize(p0: Int): Unit
  def updateArray(p0: Int, p1: _root_.java.sql.Array): Unit
  def updateArray(p0: _root_.java.lang.String, p1: _root_.java.sql.Array): Unit
  def updateAsciiStream(p0: Int, p1: _root_.java.io.InputStream): Unit
  def updateAsciiStream(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream): Unit
  def updateAsciiStream(p0: Int, p1: _root_.java.io.InputStream, p2: Int): Unit
  def updateAsciiStream(p0: Int, p1: _root_.java.io.InputStream, p2: Long): Unit
  def updateAsciiStream(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream, p2: Int): Unit
  def updateAsciiStream(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream, p2: Long): Unit
  def updateBigDecimal(p0: Int, p1: _root_.java.math.BigDecimal): Unit
  def updateBigDecimal(p0: _root_.java.lang.String, p1: _root_.java.math.BigDecimal): Unit
  def updateBinaryStream(p0: Int, p1: _root_.java.io.InputStream): Unit
  def updateBinaryStream(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream): Unit
  def updateBinaryStream(p0: Int, p1: _root_.java.io.InputStream, p2: Int): Unit
  def updateBinaryStream(p0: Int, p1: _root_.java.io.InputStream, p2: Long): Unit
  def updateBinaryStream(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream, p2: Int): Unit
  def updateBinaryStream(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream, p2: Long): Unit
  def updateBlob(p0: Int, p1: _root_.java.io.InputStream): Unit
  def updateBlob(p0: Int, p1: _root_.java.sql.Blob): Unit
  def updateBlob(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream): Unit
  def updateBlob(p0: _root_.java.lang.String, p1: _root_.java.sql.Blob): Unit
  def updateBlob(p0: Int, p1: _root_.java.io.InputStream, p2: Long): Unit
  def updateBlob(p0: _root_.java.lang.String, p1: _root_.java.io.InputStream, p2: Long): Unit
  def updateBoolean(p0: Int, p1: Boolean): Unit
  def updateBoolean(p0: _root_.java.lang.String, p1: Boolean): Unit
  def updateByte(p0: Int, p1: Byte): Unit
  def updateByte(p0: _root_.java.lang.String, p1: Byte): Unit
  def updateBytes(p0: Int, p1: _root_.scala.Array[Byte]): Unit
  def updateBytes(p0: _root_.java.lang.String, p1: _root_.scala.Array[Byte]): Unit
  def updateCharacterStream(p0: Int, p1: _root_.java.io.Reader): Unit
  def updateCharacterStream(p0: _root_.java.lang.String, p1: _root_.java.io.Reader): Unit
  def updateCharacterStream(p0: Int, p1: _root_.java.io.Reader, p2: Int): Unit
  def updateCharacterStream(p0: Int, p1: _root_.java.io.Reader, p2: Long): Unit
  def updateCharacterStream(p0: _root_.java.lang.String, p1: _root_.java.io.Reader, p2: Int): Unit
  def updateCharacterStream(p0: _root_.java.lang.String, p1: _root_.java.io.Reader, p2: Long): Unit
  def updateClob(p0: Int, p1: _root_.java.io.Reader): Unit
  def updateClob(p0: Int, p1: _root_.java.sql.Clob): Unit
  def updateClob(p0: _root_.java.lang.String, p1: _root_.java.io.Reader): Unit
  def updateClob(p0: _root_.java.lang.String, p1: _root_.java.sql.Clob): Unit
  def updateClob(p0: Int, p1: _root_.java.io.Reader, p2: Long): Unit
  def updateClob(p0: _root_.java.lang.String, p1: _root_.java.io.Reader, p2: Long): Unit
  def updateDate(p0: Int, p1: _root_.java.sql.Date): Unit
  def updateDate(p0: _root_.java.lang.String, p1: _root_.java.sql.Date): Unit
  def updateDouble(p0: Int, p1: Double): Unit
  def updateDouble(p0: _root_.java.lang.String, p1: Double): Unit
  def updateFloat(p0: Int, p1: Float): Unit
  def updateFloat(p0: _root_.java.lang.String, p1: Float): Unit
  def updateInt(p0: Int, p1: Int): Unit
  def updateInt(p0: _root_.java.lang.String, p1: Int): Unit
  def updateLong(p0: Int, p1: Long): Unit
  def updateLong(p0: _root_.java.lang.String, p1: Long): Unit
  def updateNCharacterStream(p0: Int, p1: _root_.java.io.Reader): Unit
  def updateNCharacterStream(p0: _root_.java.lang.String, p1: _root_.java.io.Reader): Unit
  def updateNCharacterStream(p0: Int, p1: _root_.java.io.Reader, p2: Long): Unit
  def updateNCharacterStream(p0: _root_.java.lang.String, p1: _root_.java.io.Reader, p2: Long): Unit
  def updateNClob(p0: Int, p1: _root_.java.io.Reader): Unit
  def updateNClob(p0: Int, p1: _root_.java.sql.NClob): Unit
  def updateNClob(p0: _root_.java.lang.String, p1: _root_.java.io.Reader): Unit
  def updateNClob(p0: _root_.java.lang.String, p1: _root_.java.sql.NClob): Unit
  def updateNClob(p0: Int, p1: _root_.java.io.Reader, p2: Long): Unit
  def updateNClob(p0: _root_.java.lang.String, p1: _root_.java.io.Reader, p2: Long): Unit
  def updateNString(p0: Int, p1: _root_.java.lang.String): Unit
  def updateNString(p0: _root_.java.lang.String, p1: _root_.java.lang.String): Unit
  def updateNull(p0: Int): Unit
  def updateNull(p0: _root_.java.lang.String): Unit
  def updateObject(p0: Int, p1: AnyRef): Unit
  def updateObject(p0: _root_.java.lang.String, p1: AnyRef): Unit
  def updateObject(p0: Int, p1: AnyRef, p2: Int): Unit
  def updateObject(p0: _root_.java.lang.String, p1: AnyRef, p2: Int): Unit
  def updateObject(p0: Int, p1: AnyRef, p2: _root_.java.sql.SQLType): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("ResultSet.updateObject")
  def updateObject(p0: _root_.java.lang.String, p1: AnyRef, p2: _root_.java.sql.SQLType): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("ResultSet.updateObject")
  def updateObject(p0: Int, p1: AnyRef, p2: _root_.java.sql.SQLType, p3: Int): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("ResultSet.updateObject")
  def updateObject(p0: _root_.java.lang.String, p1: AnyRef, p2: _root_.java.sql.SQLType, p3: Int): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("ResultSet.updateObject")
  def updateRef(p0: Int, p1: _root_.java.sql.Ref): Unit
  def updateRef(p0: _root_.java.lang.String, p1: _root_.java.sql.Ref): Unit
  def updateRow(): Unit
  def updateRowId(p0: Int, p1: _root_.java.sql.RowId): Unit
  def updateRowId(p0: _root_.java.lang.String, p1: _root_.java.sql.RowId): Unit
  def updateSQLXML(p0: Int, p1: _root_.java.sql.SQLXML): Unit
  def updateSQLXML(p0: _root_.java.lang.String, p1: _root_.java.sql.SQLXML): Unit
  def updateShort(p0: Int, p1: Short): Unit
  def updateShort(p0: _root_.java.lang.String, p1: Short): Unit
  def updateString(p0: Int, p1: _root_.java.lang.String): Unit
  def updateString(p0: _root_.java.lang.String, p1: _root_.java.lang.String): Unit
  def updateTime(p0: Int, p1: _root_.java.sql.Time): Unit
  def updateTime(p0: _root_.java.lang.String, p1: _root_.java.sql.Time): Unit
  def updateTimestamp(p0: Int, p1: _root_.java.sql.Timestamp): Unit
  def updateTimestamp(p0: _root_.java.lang.String, p1: _root_.java.sql.Timestamp): Unit
  def wasNull(): Boolean
}

object ResultSet {
  final val FETCH_FORWARD = 1000
  final val FETCH_REVERSE = 1001
  final val FETCH_UNKNOWN = 1002
  final val TYPE_FORWARD_ONLY = 1003
  final val TYPE_SCROLL_INSENSITIVE = 1004
  final val TYPE_SCROLL_SENSITIVE = 1005
  final val CONCUR_READ_ONLY = 1007
  final val CONCUR_UPDATABLE = 1008
  final val HOLD_CURSORS_OVER_COMMIT = 1
  final val CLOSE_CURSORS_AT_COMMIT = 2
}
