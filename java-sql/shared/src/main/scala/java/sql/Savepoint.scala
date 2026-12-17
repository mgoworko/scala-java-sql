package java.sql

trait Savepoint {
  def getSavepointId(): Int
  def getSavepointName(): _root_.java.lang.String
}
