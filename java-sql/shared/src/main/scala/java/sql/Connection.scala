package java.sql

trait Connection extends _root_.java.sql.Wrapper with _root_.java.lang.AutoCloseable {
  def abort(p0: _root_.java.util.concurrent.Executor): Unit
  def beginRequest(): Unit = ()
  def clearWarnings(): Unit
  def close(): Unit
  def commit(): Unit
  def createArrayOf(p0: _root_.java.lang.String, p1: _root_.scala.Array[AnyRef]): _root_.java.sql.Array
  def createBlob(): _root_.java.sql.Blob
  def createClob(): _root_.java.sql.Clob
  def createNClob(): _root_.java.sql.NClob
  def createSQLXML(): _root_.java.sql.SQLXML
  def createStatement(): _root_.java.sql.Statement
  def createStatement(p0: Int, p1: Int): _root_.java.sql.Statement
  def createStatement(p0: Int, p1: Int, p2: Int): _root_.java.sql.Statement
  def createStruct(p0: _root_.java.lang.String, p1: _root_.scala.Array[AnyRef]): _root_.java.sql.Struct
  def endRequest(): Unit = ()
  def getAutoCommit(): Boolean
  def getCatalog(): _root_.java.lang.String
  def getClientInfo(): _root_.java.util.Properties
  def getClientInfo(p0: _root_.java.lang.String): _root_.java.lang.String
  def getHoldability(): Int
  def getMetaData(): _root_.java.sql.DatabaseMetaData
  def getNetworkTimeout(): Int
  def getSchema(): _root_.java.lang.String
  def getTransactionIsolation(): Int
  def getTypeMap(): _root_.java.util.Map[_root_.java.lang.String, _root_.java.lang.Class[?]]
  def getWarnings(): _root_.java.sql.SQLWarning
  def isClosed(): Boolean
  def isReadOnly(): Boolean
  def isValid(p0: Int): Boolean
  def nativeSQL(p0: _root_.java.lang.String): _root_.java.lang.String
  def prepareCall(p0: _root_.java.lang.String): _root_.java.sql.CallableStatement
  def prepareCall(p0: _root_.java.lang.String, p1: Int, p2: Int): _root_.java.sql.CallableStatement
  def prepareCall(p0: _root_.java.lang.String, p1: Int, p2: Int, p3: Int): _root_.java.sql.CallableStatement
  def prepareStatement(p0: _root_.java.lang.String): _root_.java.sql.PreparedStatement
  def prepareStatement(p0: _root_.java.lang.String, p1: Int): _root_.java.sql.PreparedStatement
  def prepareStatement(p0: _root_.java.lang.String, p1: _root_.scala.Array[Int]): _root_.java.sql.PreparedStatement
  def prepareStatement(p0: _root_.java.lang.String, p1: _root_.scala.Array[_root_.java.lang.String]): _root_.java.sql.PreparedStatement
  def prepareStatement(p0: _root_.java.lang.String, p1: Int, p2: Int): _root_.java.sql.PreparedStatement
  def prepareStatement(p0: _root_.java.lang.String, p1: Int, p2: Int, p3: Int): _root_.java.sql.PreparedStatement
  def releaseSavepoint(p0: _root_.java.sql.Savepoint): Unit
  def rollback(): Unit
  def rollback(p0: _root_.java.sql.Savepoint): Unit
  def setAutoCommit(p0: Boolean): Unit
  def setCatalog(p0: _root_.java.lang.String): Unit
  def setClientInfo(p0: _root_.java.util.Properties): Unit
  def setClientInfo(p0: _root_.java.lang.String, p1: _root_.java.lang.String): Unit
  def setHoldability(p0: Int): Unit
  def setNetworkTimeout(p0: _root_.java.util.concurrent.Executor, p1: Int): Unit
  def setReadOnly(p0: Boolean): Unit
  def setSavepoint(): _root_.java.sql.Savepoint
  def setSavepoint(p0: _root_.java.lang.String): _root_.java.sql.Savepoint
  def setSchema(p0: _root_.java.lang.String): Unit
  def setShardingKey(p0: _root_.java.sql.ShardingKey): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("Connection.setShardingKey")
  def setShardingKey(p0: _root_.java.sql.ShardingKey, p1: _root_.java.sql.ShardingKey): Unit = throw new _root_.java.sql.SQLFeatureNotSupportedException("Connection.setShardingKey")
  def setShardingKeyIfValid(p0: _root_.java.sql.ShardingKey, p1: Int): Boolean = throw new _root_.java.sql.SQLFeatureNotSupportedException("Connection.setShardingKeyIfValid")
  def setShardingKeyIfValid(p0: _root_.java.sql.ShardingKey, p1: _root_.java.sql.ShardingKey, p2: Int): Boolean = throw new _root_.java.sql.SQLFeatureNotSupportedException("Connection.setShardingKeyIfValid")
  def setTransactionIsolation(p0: Int): Unit
  def setTypeMap(p0: _root_.java.util.Map[_root_.java.lang.String, _root_.java.lang.Class[?]]): Unit
}

object Connection {
  final val TRANSACTION_NONE = 0
  final val TRANSACTION_READ_UNCOMMITTED = 1
  final val TRANSACTION_READ_COMMITTED = 2
  final val TRANSACTION_REPEATABLE_READ = 4
  final val TRANSACTION_SERIALIZABLE = 8
}
