package java.sql

trait Driver {
  def acceptsURL(p0: _root_.java.lang.String): Boolean
  def connect(p0: _root_.java.lang.String, p1: _root_.java.util.Properties): _root_.java.sql.Connection
  def getMajorVersion(): Int
  def getMinorVersion(): Int
  def getParentLogger(): _root_.java.util.logging.Logger
  def getPropertyInfo(p0: _root_.java.lang.String, p1: _root_.java.util.Properties): _root_.scala.Array[_root_.java.sql.DriverPropertyInfo]
  def jdbcCompliant(): Boolean
}
