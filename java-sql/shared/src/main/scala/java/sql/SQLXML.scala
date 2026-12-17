package java.sql

trait SQLXML {
  def free(): Unit
  def getBinaryStream(): _root_.java.io.InputStream
  def getCharacterStream(): _root_.java.io.Reader
  def getSource[T](p0: _root_.java.lang.Class[T]): T
  def getString(): _root_.java.lang.String
  def setBinaryStream(): _root_.java.io.OutputStream
  def setCharacterStream(): _root_.java.io.Writer
  def setResult[T](p0: _root_.java.lang.Class[T]): T
  def setString(p0: _root_.java.lang.String): Unit
}
