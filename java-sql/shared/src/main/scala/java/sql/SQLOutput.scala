package java.sql

trait SQLOutput {
  def writeArray(p0: _root_.java.sql.Array): Unit
  def writeAsciiStream(p0: _root_.java.io.InputStream): Unit
  def writeBigDecimal(p0: _root_.java.math.BigDecimal): Unit
  def writeBinaryStream(p0: _root_.java.io.InputStream): Unit
  def writeBlob(p0: _root_.java.sql.Blob): Unit
  def writeBoolean(p0: Boolean): Unit
  def writeByte(p0: Byte): Unit
  def writeBytes(p0: _root_.scala.Array[Byte]): Unit
  def writeCharacterStream(p0: _root_.java.io.Reader): Unit
  def writeClob(p0: _root_.java.sql.Clob): Unit
  def writeDate(p0: _root_.java.sql.Date): Unit
  def writeDouble(p0: Double): Unit
  def writeFloat(p0: Float): Unit
  def writeInt(p0: Int): Unit
  def writeLong(p0: Long): Unit
  def writeNClob(p0: _root_.java.sql.NClob): Unit
  def writeNString(p0: _root_.java.lang.String): Unit
  def writeObject(p0: _root_.java.sql.SQLData): Unit
  def writeObject(p0: AnyRef, p1: _root_.java.sql.SQLType): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("SQLOutput.writeObject")
  def writeRef(p0: _root_.java.sql.Ref): Unit
  def writeRowId(p0: _root_.java.sql.RowId): Unit
  def writeSQLXML(p0: _root_.java.sql.SQLXML): Unit
  def writeShort(p0: Short): Unit
  def writeString(p0: _root_.java.lang.String): Unit
  def writeStruct(p0: _root_.java.sql.Struct): Unit
  def writeTime(p0: _root_.java.sql.Time): Unit
  def writeTimestamp(p0: _root_.java.sql.Timestamp): Unit
  def writeURL(p0: _root_.java.net.URL): Unit
}
