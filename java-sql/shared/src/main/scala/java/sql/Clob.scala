package java.sql

trait Clob {
  def free(): Unit
  def getAsciiStream(): _root_.java.io.InputStream
  def getCharacterStream(): _root_.java.io.Reader
  def getCharacterStream(p0: Long, p1: Long): _root_.java.io.Reader
  def getSubString(p0: Long, p1: Int): _root_.java.lang.String
  def length(): Long
  def position(p0: _root_.java.lang.String, p1: Long): Long
  def position(p0: _root_.java.sql.Clob, p1: Long): Long
  def setAsciiStream(p0: Long): _root_.java.io.OutputStream
  def setCharacterStream(p0: Long): _root_.java.io.Writer
  def setString(p0: Long, p1: _root_.java.lang.String): Int
  def setString(p0: Long, p1: _root_.java.lang.String, p2: Int, p3: Int): Int
  def truncate(p0: Long): Unit
}
