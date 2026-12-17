package java.sql

trait ShardingKeyBuilder {
  def build(): _root_.java.sql.ShardingKey
  def subkey(p0: AnyRef, p1: _root_.java.sql.SQLType): _root_.java.sql.ShardingKeyBuilder
}
