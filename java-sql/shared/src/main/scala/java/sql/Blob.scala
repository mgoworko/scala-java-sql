package java.sql

trait Blob {
  def free(): Unit
  def getBinaryStream(): _root_.java.io.InputStream
  def getBinaryStream(p0: Long, p1: Long): _root_.java.io.InputStream
  def getBytes(p0: Long, p1: Int): _root_.scala.Array[Byte]
  def length(): Long
  def position(p0: _root_.scala.Array[Byte], p1: Long): Long
  def position(p0: _root_.java.sql.Blob, p1: Long): Long
  def setBinaryStream(p0: Long): _root_.java.io.OutputStream
  def setBytes(p0: Long, p1: _root_.scala.Array[Byte]): Int
  def setBytes(p0: Long, p1: _root_.scala.Array[Byte], p2: Int, p3: Int): Int
  def truncate(p0: Long): Unit
}
