package java.sql

import java.util.{Collections, Map as JMap}

class SQLException(reason: String, sqlState: String, vendorCode: Int, cause: Throwable)
    extends Exception(reason, cause)
    with java.lang.Iterable[Throwable] {
  def this() = this(null, null, 0, null)
  def this(reason: String) = this(reason, null, 0, null)
  def this(reason: String, sqlState: String) = this(reason, sqlState, 0, null)
  def this(reason: String, sqlState: String, vendorCode: Int) = this(reason, sqlState, vendorCode, null)
  def this(cause: Throwable) = this(if (cause == null) null else cause.toString, null, 0, cause)
  def this(reason: String, cause: Throwable) = this(reason, null, 0, cause)
  def this(reason: String, sqlState: String, cause: Throwable) = this(reason, sqlState, 0, cause)

  @volatile private var next: SQLException = null

  def getSQLState(): String = sqlState
  def getErrorCode(): Int = vendorCode
  def getNextException(): SQLException = next

  /** Adds an exception to the end of the chain. */
  def setNextException(ex: SQLException): Unit = {
    var last = this
    while (last.next != null) last = last.next
    last.next = ex
  }

  /** Every exception of the chain, each followed by its causes. */
  def iterator(): java.util.Iterator[Throwable] = {
    val all = new java.util.ArrayList[Throwable]
    var ex: SQLException = this
    while (ex != null) {
      all.add(ex)
      var cause = ex.getCause
      while (cause != null) {
        all.add(cause)
        cause = cause.getCause
      }
      ex = ex.next
    }
    Collections.unmodifiableList(all).iterator()
  }
}

class SQLWarning(reason: String, sqlState: String, vendorCode: Int, cause: Throwable)
    extends SQLException(reason, sqlState, vendorCode, cause) {
  def this() = this(null, null, 0, null)
  def this(reason: String) = this(reason, null, 0, null)
  def this(reason: String, sqlState: String) = this(reason, sqlState, 0, null)
  def this(reason: String, sqlState: String, vendorCode: Int) = this(reason, sqlState, vendorCode, null)
  def this(cause: Throwable) = this(if (cause == null) null else cause.toString, null, 0, cause)
  def this(reason: String, cause: Throwable) = this(reason, null, 0, cause)
  def this(reason: String, sqlState: String, cause: Throwable) = this(reason, sqlState, 0, cause)

  def getNextWarning(): SQLWarning = getNextException().asInstanceOf[SQLWarning]
  def setNextWarning(w: SQLWarning): Unit = setNextException(w)
}

class SQLNonTransientException(reason: String, sqlState: String, vendorCode: Int, cause: Throwable)
    extends SQLException(reason, sqlState, vendorCode, cause) {
  def this() = this(null, null, 0, null)
  def this(reason: String) = this(reason, null, 0, null)
  def this(reason: String, sqlState: String) = this(reason, sqlState, 0, null)
  def this(reason: String, sqlState: String, vendorCode: Int) = this(reason, sqlState, vendorCode, null)
  def this(cause: Throwable) = this(if (cause == null) null else cause.toString, null, 0, cause)
  def this(reason: String, cause: Throwable) = this(reason, null, 0, cause)
  def this(reason: String, sqlState: String, cause: Throwable) = this(reason, sqlState, 0, cause)
}

class SQLTransientException(reason: String, sqlState: String, vendorCode: Int, cause: Throwable)
    extends SQLException(reason, sqlState, vendorCode, cause) {
  def this() = this(null, null, 0, null)
  def this(reason: String) = this(reason, null, 0, null)
  def this(reason: String, sqlState: String) = this(reason, sqlState, 0, null)
  def this(reason: String, sqlState: String, vendorCode: Int) = this(reason, sqlState, vendorCode, null)
  def this(cause: Throwable) = this(if (cause == null) null else cause.toString, null, 0, cause)
  def this(reason: String, cause: Throwable) = this(reason, null, 0, cause)
  def this(reason: String, sqlState: String, cause: Throwable) = this(reason, sqlState, 0, cause)
}

class SQLRecoverableException(reason: String, sqlState: String, vendorCode: Int, cause: Throwable)
    extends SQLException(reason, sqlState, vendorCode, cause) {
  def this() = this(null, null, 0, null)
  def this(reason: String) = this(reason, null, 0, null)
  def this(reason: String, sqlState: String) = this(reason, sqlState, 0, null)
  def this(reason: String, sqlState: String, vendorCode: Int) = this(reason, sqlState, vendorCode, null)
  def this(cause: Throwable) = this(if (cause == null) null else cause.toString, null, 0, cause)
  def this(reason: String, cause: Throwable) = this(reason, null, 0, cause)
  def this(reason: String, sqlState: String, cause: Throwable) = this(reason, sqlState, 0, cause)
}

class SQLFeatureNotSupportedException(reason: String, sqlState: String, vendorCode: Int, cause: Throwable)
    extends SQLNonTransientException(reason, sqlState, vendorCode, cause) {
  def this() = this(null, null, 0, null)
  def this(reason: String) = this(reason, null, 0, null)
  def this(reason: String, sqlState: String) = this(reason, sqlState, 0, null)
  def this(reason: String, sqlState: String, vendorCode: Int) = this(reason, sqlState, vendorCode, null)
  def this(cause: Throwable) = this(if (cause == null) null else cause.toString, null, 0, cause)
  def this(reason: String, cause: Throwable) = this(reason, null, 0, cause)
  def this(reason: String, sqlState: String, cause: Throwable) = this(reason, sqlState, 0, cause)
}

class SQLDataException(reason: String, sqlState: String, vendorCode: Int, cause: Throwable)
    extends SQLNonTransientException(reason, sqlState, vendorCode, cause) {
  def this() = this(null, null, 0, null)
  def this(reason: String) = this(reason, null, 0, null)
  def this(reason: String, sqlState: String) = this(reason, sqlState, 0, null)
  def this(reason: String, sqlState: String, vendorCode: Int) = this(reason, sqlState, vendorCode, null)
  def this(cause: Throwable) = this(if (cause == null) null else cause.toString, null, 0, cause)
  def this(reason: String, cause: Throwable) = this(reason, null, 0, cause)
  def this(reason: String, sqlState: String, cause: Throwable) = this(reason, sqlState, 0, cause)
}

class SQLIntegrityConstraintViolationException(reason: String, sqlState: String, vendorCode: Int, cause: Throwable)
    extends SQLNonTransientException(reason, sqlState, vendorCode, cause) {
  def this() = this(null, null, 0, null)
  def this(reason: String) = this(reason, null, 0, null)
  def this(reason: String, sqlState: String) = this(reason, sqlState, 0, null)
  def this(reason: String, sqlState: String, vendorCode: Int) = this(reason, sqlState, vendorCode, null)
  def this(cause: Throwable) = this(if (cause == null) null else cause.toString, null, 0, cause)
  def this(reason: String, cause: Throwable) = this(reason, null, 0, cause)
  def this(reason: String, sqlState: String, cause: Throwable) = this(reason, sqlState, 0, cause)
}

class SQLSyntaxErrorException(reason: String, sqlState: String, vendorCode: Int, cause: Throwable)
    extends SQLNonTransientException(reason, sqlState, vendorCode, cause) {
  def this() = this(null, null, 0, null)
  def this(reason: String) = this(reason, null, 0, null)
  def this(reason: String, sqlState: String) = this(reason, sqlState, 0, null)
  def this(reason: String, sqlState: String, vendorCode: Int) = this(reason, sqlState, vendorCode, null)
  def this(cause: Throwable) = this(if (cause == null) null else cause.toString, null, 0, cause)
  def this(reason: String, cause: Throwable) = this(reason, null, 0, cause)
  def this(reason: String, sqlState: String, cause: Throwable) = this(reason, sqlState, 0, cause)
}

class SQLInvalidAuthorizationSpecException(reason: String, sqlState: String, vendorCode: Int, cause: Throwable)
    extends SQLNonTransientException(reason, sqlState, vendorCode, cause) {
  def this() = this(null, null, 0, null)
  def this(reason: String) = this(reason, null, 0, null)
  def this(reason: String, sqlState: String) = this(reason, sqlState, 0, null)
  def this(reason: String, sqlState: String, vendorCode: Int) = this(reason, sqlState, vendorCode, null)
  def this(cause: Throwable) = this(if (cause == null) null else cause.toString, null, 0, cause)
  def this(reason: String, cause: Throwable) = this(reason, null, 0, cause)
  def this(reason: String, sqlState: String, cause: Throwable) = this(reason, sqlState, 0, cause)
}

class SQLNonTransientConnectionException(reason: String, sqlState: String, vendorCode: Int, cause: Throwable)
    extends SQLNonTransientException(reason, sqlState, vendorCode, cause) {
  def this() = this(null, null, 0, null)
  def this(reason: String) = this(reason, null, 0, null)
  def this(reason: String, sqlState: String) = this(reason, sqlState, 0, null)
  def this(reason: String, sqlState: String, vendorCode: Int) = this(reason, sqlState, vendorCode, null)
  def this(cause: Throwable) = this(if (cause == null) null else cause.toString, null, 0, cause)
  def this(reason: String, cause: Throwable) = this(reason, null, 0, cause)
  def this(reason: String, sqlState: String, cause: Throwable) = this(reason, sqlState, 0, cause)
}

class SQLTransactionRollbackException(reason: String, sqlState: String, vendorCode: Int, cause: Throwable)
    extends SQLTransientException(reason, sqlState, vendorCode, cause) {
  def this() = this(null, null, 0, null)
  def this(reason: String) = this(reason, null, 0, null)
  def this(reason: String, sqlState: String) = this(reason, sqlState, 0, null)
  def this(reason: String, sqlState: String, vendorCode: Int) = this(reason, sqlState, vendorCode, null)
  def this(cause: Throwable) = this(if (cause == null) null else cause.toString, null, 0, cause)
  def this(reason: String, cause: Throwable) = this(reason, null, 0, cause)
  def this(reason: String, sqlState: String, cause: Throwable) = this(reason, sqlState, 0, cause)
}

class SQLTimeoutException(reason: String, sqlState: String, vendorCode: Int, cause: Throwable)
    extends SQLTransientException(reason, sqlState, vendorCode, cause) {
  def this() = this(null, null, 0, null)
  def this(reason: String) = this(reason, null, 0, null)
  def this(reason: String, sqlState: String) = this(reason, sqlState, 0, null)
  def this(reason: String, sqlState: String, vendorCode: Int) = this(reason, sqlState, vendorCode, null)
  def this(cause: Throwable) = this(if (cause == null) null else cause.toString, null, 0, cause)
  def this(reason: String, cause: Throwable) = this(reason, null, 0, cause)
  def this(reason: String, sqlState: String, cause: Throwable) = this(reason, sqlState, 0, cause)
}

class SQLTransientConnectionException(reason: String, sqlState: String, vendorCode: Int, cause: Throwable)
    extends SQLTransientException(reason, sqlState, vendorCode, cause) {
  def this() = this(null, null, 0, null)
  def this(reason: String) = this(reason, null, 0, null)
  def this(reason: String, sqlState: String) = this(reason, sqlState, 0, null)
  def this(reason: String, sqlState: String, vendorCode: Int) = this(reason, sqlState, vendorCode, null)
  def this(cause: Throwable) = this(if (cause == null) null else cause.toString, null, 0, cause)
  def this(reason: String, cause: Throwable) = this(reason, null, 0, cause)
  def this(reason: String, sqlState: String, cause: Throwable) = this(reason, sqlState, 0, cause)
}

class BatchUpdateException private (
    reason: String,
    sqlState: String,
    vendorCode: Int,
    counts: scala.Array[Int],
    largeCounts: scala.Array[Long],
    cause: Throwable
) extends SQLException(reason, sqlState, vendorCode, cause) {
  def this(reason: String, sqlState: String, vendorCode: Int, updateCounts: scala.Array[Int], cause: Throwable) =
    this(
      reason,
      sqlState,
      vendorCode,
      if (updateCounts == null) null else updateCounts.clone(),
      if (updateCounts == null) null else updateCounts.map(_.toLong),
      cause
    )
  def this(reason: String, sqlState: String, vendorCode: Int, updateCounts: scala.Array[Long], cause: Throwable) =
    this(
      reason,
      sqlState,
      vendorCode,
      // Counts over Int.MaxValue are only correct in getLargeUpdateCounts
      if (updateCounts == null) null else updateCounts.map(_.toInt),
      if (updateCounts == null) null else updateCounts.clone(),
      cause
    )
  def this(reason: String, sqlState: String, vendorCode: Int, updateCounts: scala.Array[Int]) =
    this(reason, sqlState, vendorCode, updateCounts, null)
  def this(reason: String, sqlState: String, updateCounts: scala.Array[Int]) =
    this(reason, sqlState, 0, updateCounts, null)
  def this(reason: String, updateCounts: scala.Array[Int]) = this(reason, null, 0, updateCounts, null)
  def this(updateCounts: scala.Array[Int]) = this(null, null, 0, updateCounts, null)
  def this() = this(null, null, 0, null: scala.Array[Int], null)
  def this(cause: Throwable) =
    this(if (cause == null) null else cause.toString, null, 0, null: scala.Array[Int], cause)
  def this(updateCounts: scala.Array[Int], cause: Throwable) =
    this(if (cause == null) null else cause.toString, null, 0, updateCounts, cause)
  def this(reason: String, updateCounts: scala.Array[Int], cause: Throwable) =
    this(reason, null, 0, updateCounts, cause)
  def this(reason: String, sqlState: String, updateCounts: scala.Array[Int], cause: Throwable) =
    this(reason, sqlState, 0, updateCounts, cause)

  def getUpdateCounts(): scala.Array[Int] = if (counts == null) null else counts.clone()
  def getLargeUpdateCounts(): scala.Array[Long] = if (largeCounts == null) null else largeCounts.clone()
}

class DataTruncation(
    index: Int,
    parameter: Boolean,
    read: Boolean,
    dataSize: Int,
    transferSize: Int,
    cause: Throwable
) extends SQLWarning("Data truncation", if (read) "01004" else "22001", 0, cause) {
  def this(index: Int, parameter: Boolean, read: Boolean, dataSize: Int, transferSize: Int) =
    this(index, parameter, read, dataSize, transferSize, null)

  def getIndex(): Int = index
  def getParameter(): Boolean = parameter
  def getRead(): Boolean = read
  def getDataSize(): Int = dataSize
  def getTransferSize(): Int = transferSize
}

class SQLClientInfoException(
    reason: String,
    sqlState: String,
    vendorCode: Int,
    failedProperties: JMap[String, ClientInfoStatus],
    cause: Throwable
) extends SQLException(reason, sqlState, vendorCode, cause) {
  def this() = this(null, null, 0, null, null)
  def this(failedProperties: JMap[String, ClientInfoStatus]) = this(null, null, 0, failedProperties, null)
  def this(failedProperties: JMap[String, ClientInfoStatus], cause: Throwable) =
    this(if (cause == null) null else cause.toString, null, 0, failedProperties, cause)
  def this(reason: String, failedProperties: JMap[String, ClientInfoStatus]) =
    this(reason, null, 0, failedProperties, null)
  def this(reason: String, failedProperties: JMap[String, ClientInfoStatus], cause: Throwable) =
    this(reason, null, 0, failedProperties, cause)
  def this(reason: String, sqlState: String, failedProperties: JMap[String, ClientInfoStatus]) =
    this(reason, sqlState, 0, failedProperties, null)
  def this(reason: String, sqlState: String, failedProperties: JMap[String, ClientInfoStatus], cause: Throwable) =
    this(reason, sqlState, 0, failedProperties, cause)
  def this(reason: String, sqlState: String, vendorCode: Int, failedProperties: JMap[String, ClientInfoStatus]) =
    this(reason, sqlState, vendorCode, failedProperties, null)

  def getFailedProperties(): JMap[String, ClientInfoStatus] = failedProperties
}
