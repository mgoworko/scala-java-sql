package java.sql

trait Ref {
  def getBaseTypeName(): _root_.java.lang.String
  def getObject(): AnyRef
  def getObject(p0: _root_.java.util.Map[_root_.java.lang.String, _root_.java.lang.Class[?]]): AnyRef
  def setObject(p0: AnyRef): Unit
}
