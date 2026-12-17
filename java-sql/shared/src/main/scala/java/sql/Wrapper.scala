package java.sql

trait Wrapper {
  def isWrapperFor(p0: _root_.java.lang.Class[?]): Boolean
  def unwrap[T](p0: _root_.java.lang.Class[T]): T
}
