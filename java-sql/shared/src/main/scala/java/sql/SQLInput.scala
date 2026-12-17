package java.sql

trait SQLInput {
  def readArray(): _root_.java.sql.Array
  def readAsciiStream(): _root_.java.io.InputStream
  def readBigDecimal(): _root_.java.math.BigDecimal
  def readBinaryStream(): _root_.java.io.InputStream
  def readBlob(): _root_.java.sql.Blob
  def readBoolean(): Boolean
  def readByte(): Byte
  def readBytes(): _root_.scala.Array[Byte]
  def readCharacterStream(): _root_.java.io.Reader
  def readClob(): _root_.java.sql.Clob
  def readDate(): _root_.java.sql.Date
  def readDouble(): Double
  def readFloat(): Float
  def readInt(): Int
  def readLong(): Long
  def readNClob(): _root_.java.sql.NClob
  def readNString(): _root_.java.lang.String
  def readObject(): AnyRef
  def readObject[T](p0: _root_.java.lang.Class[T]): T = throw new _root_.java.sql.SQLFeatureNotSupportedException("SQLInput.readObject")
  def readRef(): _root_.java.sql.Ref
  def readRowId(): _root_.java.sql.RowId
  def readSQLXML(): _root_.java.sql.SQLXML
  def readShort(): Short
  def readString(): _root_.java.lang.String
  def readTime(): _root_.java.sql.Time
  def readTimestamp(): _root_.java.sql.Timestamp
  def readURL(): _root_.java.net.URL
  def wasNull(): Boolean
}
