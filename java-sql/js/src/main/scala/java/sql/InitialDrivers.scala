package java.sql

/** Scala.js has no `ServiceLoader`, so drivers have to be registered explicitly. */
private[sql] object InitialDrivers {
  def iterator(): java.util.Iterator[Driver] = java.util.Collections.emptyIterator[Driver]()
}
