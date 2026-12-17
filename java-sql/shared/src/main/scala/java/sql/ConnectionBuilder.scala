package java.sql

trait ConnectionBuilder {
  def build(): _root_.java.sql.Connection
  def password(p0: _root_.java.lang.String): _root_.java.sql.ConnectionBuilder
  def shardingKey(p0: _root_.java.sql.ShardingKey): _root_.java.sql.ConnectionBuilder
  def superShardingKey(p0: _root_.java.sql.ShardingKey): _root_.java.sql.ConnectionBuilder
  def user(p0: _root_.java.lang.String): _root_.java.sql.ConnectionBuilder
}
