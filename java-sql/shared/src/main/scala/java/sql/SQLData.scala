package java.sql

trait SQLData {
  def getSQLTypeName(): _root_.java.lang.String
  def readSQL(p0: _root_.java.sql.SQLInput, p1: _root_.java.lang.String): Unit
  def writeSQL(p0: _root_.java.sql.SQLOutput): Unit
}
