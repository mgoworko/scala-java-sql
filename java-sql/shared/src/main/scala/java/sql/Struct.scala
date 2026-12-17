package java.sql

trait Struct {
  def getAttributes(): _root_.scala.Array[AnyRef]
  def getAttributes(p0: _root_.java.util.Map[_root_.java.lang.String, _root_.java.lang.Class[?]]): _root_.scala.Array[AnyRef]
  def getSQLTypeName(): _root_.java.lang.String
}
