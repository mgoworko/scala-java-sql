package javax.sql

trait DataSource extends _root_.javax.sql.CommonDataSource with _root_.java.sql.Wrapper {
  def createConnectionBuilder(): _root_.java.sql.ConnectionBuilder = throw new _root_.java.sql.SQLFeatureNotSupportedException("DataSource.createConnectionBuilder")
  def getConnection(): _root_.java.sql.Connection
  def getConnection(p0: _root_.java.lang.String, p1: _root_.java.lang.String): _root_.java.sql.Connection
  def getLogWriter(): _root_.java.io.PrintWriter
  def getLoginTimeout(): Int
  def setLogWriter(p0: _root_.java.io.PrintWriter): Unit
  def setLoginTimeout(p0: Int): Unit
}
