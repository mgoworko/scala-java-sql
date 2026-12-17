package javax.sql

trait CommonDataSource {
  def createShardingKeyBuilder(): _root_.java.sql.ShardingKeyBuilder = throw new _root_.java.sql.SQLFeatureNotSupportedException("CommonDataSource.createShardingKeyBuilder")
  def getLogWriter(): _root_.java.io.PrintWriter
  def getLoginTimeout(): Int
  def getParentLogger(): _root_.java.util.logging.Logger
  def setLogWriter(p0: _root_.java.io.PrintWriter): Unit
  def setLoginTimeout(p0: Int): Unit
}
