package java.sql

trait Array {
  def free(): Unit
  def getArray(): AnyRef
  def getArray(p0: _root_.java.util.Map[_root_.java.lang.String, _root_.java.lang.Class[?]]): AnyRef
  def getArray(p0: Long, p1: Int): AnyRef
  def getArray(p0: Long, p1: Int, p2: _root_.java.util.Map[_root_.java.lang.String, _root_.java.lang.Class[?]]): AnyRef
  def getBaseType(): Int
  def getBaseTypeName(): _root_.java.lang.String
  def getResultSet(): _root_.java.sql.ResultSet
  def getResultSet(p0: _root_.java.util.Map[_root_.java.lang.String, _root_.java.lang.Class[?]]): _root_.java.sql.ResultSet
  def getResultSet(p0: Long, p1: Int): _root_.java.sql.ResultSet
  def getResultSet(p0: Long, p1: Int, p2: _root_.java.util.Map[_root_.java.lang.String, _root_.java.lang.Class[?]]): _root_.java.sql.ResultSet
}
