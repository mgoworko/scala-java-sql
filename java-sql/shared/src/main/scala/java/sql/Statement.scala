package java.sql

trait Statement extends _root_.java.sql.Wrapper with _root_.java.lang.AutoCloseable {
  def addBatch(p0: _root_.java.lang.String): Unit
  def cancel(): Unit
  def clearBatch(): Unit
  def clearWarnings(): Unit
  def close(): Unit
  def closeOnCompletion(): Unit
  def enquoteIdentifier(p0: _root_.java.lang.String, p1: Boolean): _root_.java.lang.String = Identifiers.enquote(p0, p1)
  def enquoteLiteral(p0: _root_.java.lang.String): _root_.java.lang.String = Identifiers.literal(p0)
  def enquoteNCharLiteral(p0: _root_.java.lang.String): _root_.java.lang.String = "N" + Identifiers.literal(p0)
  def execute(p0: _root_.java.lang.String): Boolean
  def execute(p0: _root_.java.lang.String, p1: Int): Boolean
  def execute(p0: _root_.java.lang.String, p1: _root_.scala.Array[Int]): Boolean
  def execute(p0: _root_.java.lang.String, p1: _root_.scala.Array[_root_.java.lang.String]): Boolean
  def executeBatch(): _root_.scala.Array[Int]
  def executeLargeBatch(): _root_.scala.Array[Long] = throw new _root_.java.lang.UnsupportedOperationException()
  def executeLargeUpdate(p0: _root_.java.lang.String): Long = throw new _root_.java.lang.UnsupportedOperationException()
  def executeLargeUpdate(p0: _root_.java.lang.String, p1: Int): Long = throw new _root_.java.lang.UnsupportedOperationException()
  def executeLargeUpdate(p0: _root_.java.lang.String, p1: _root_.scala.Array[Int]): Long = throw new _root_.java.lang.UnsupportedOperationException()
  def executeLargeUpdate(p0: _root_.java.lang.String, p1: _root_.scala.Array[_root_.java.lang.String]): Long = throw new _root_.java.lang.UnsupportedOperationException()
  def executeQuery(p0: _root_.java.lang.String): _root_.java.sql.ResultSet
  def executeUpdate(p0: _root_.java.lang.String): Int
  def executeUpdate(p0: _root_.java.lang.String, p1: Int): Int
  def executeUpdate(p0: _root_.java.lang.String, p1: _root_.scala.Array[Int]): Int
  def executeUpdate(p0: _root_.java.lang.String, p1: _root_.scala.Array[_root_.java.lang.String]): Int
  def getConnection(): _root_.java.sql.Connection
  def getFetchDirection(): Int
  def getFetchSize(): Int
  def getGeneratedKeys(): _root_.java.sql.ResultSet
  def getLargeMaxRows(): Long = 0L
  def getLargeUpdateCount(): Long = throw new _root_.java.lang.UnsupportedOperationException()
  def getMaxFieldSize(): Int
  def getMaxRows(): Int
  def getMoreResults(): Boolean
  def getMoreResults(p0: Int): Boolean
  def getQueryTimeout(): Int
  def getResultSet(): _root_.java.sql.ResultSet
  def getResultSetConcurrency(): Int
  def getResultSetHoldability(): Int
  def getResultSetType(): Int
  def getUpdateCount(): Int
  def getWarnings(): _root_.java.sql.SQLWarning
  def isCloseOnCompletion(): Boolean
  def isClosed(): Boolean
  def isPoolable(): Boolean
  def isSimpleIdentifier(p0: _root_.java.lang.String): Boolean = Identifiers.isSimple(p0)
  def setCursorName(p0: _root_.java.lang.String): Unit
  def setEscapeProcessing(p0: Boolean): Unit
  def setFetchDirection(p0: Int): Unit
  def setFetchSize(p0: Int): Unit
  def setLargeMaxRows(p0: Long): Unit = throw new _root_.java.lang.UnsupportedOperationException()
  def setMaxFieldSize(p0: Int): Unit
  def setMaxRows(p0: Int): Unit
  def setPoolable(p0: Boolean): Unit
  def setQueryTimeout(p0: Int): Unit
}

object Statement {
  final val CLOSE_CURRENT_RESULT = 1
  final val KEEP_CURRENT_RESULT = 2
  final val CLOSE_ALL_RESULTS = 3
  final val SUCCESS_NO_INFO = -2
  final val EXECUTE_FAILED = -3
  final val RETURN_GENERATED_KEYS = 1
  final val NO_GENERATED_KEYS = 2
}
