package io.github.mgoworko.sql

import java.sql.{Array as _, *}

import io.github.mgoworko.jdbc.*

class InterfacesSuite extends munit.FunSuite {
  private val statement = new UnsupportedStatement {}

  test("JDBCType and other enums") {
    assertEquals(JDBCType.valueOf(Types.INTEGER), JDBCType.INTEGER)
    assertEquals(JDBCType.valueOf("TIMESTAMP_WITH_TIMEZONE").getVendorTypeNumber.intValue, 2014)
    assertEquals((JDBCType.VARCHAR.getName, JDBCType.VARCHAR.getVendor), ("VARCHAR", "java.sql"))
    assertEquals(JDBCType.values.length, 39)
    intercept[IllegalArgumentException](JDBCType.valueOf(123456))
    assertEquals(RowIdLifetime.ROWID_UNSUPPORTED.ordinal, 0)
    assertEquals(PseudoColumnUsage.USAGE_UNKNOWN.name, "USAGE_UNKNOWN")
  }

  test("constants of interfaces") {
    assertEquals(Connection.TRANSACTION_SERIALIZABLE, 8)
    assertEquals(ResultSet.TYPE_FORWARD_ONLY, 1003)
    assertEquals(Statement.RETURN_GENERATED_KEYS, 1)
    assertEquals(DatabaseMetaData.columnNullable, 1)
  }

  test("quoting of literals and identifiers") {
    assertEquals(statement.enquoteLiteral("it's"), "'it''s'")
    assertEquals(statement.enquoteNCharLiteral("G'day"), "N'G''day'")
    assertEquals(statement.enquoteIdentifier("Hello", false), "Hello")
    assertEquals(statement.enquoteIdentifier("Hello", true), "\"Hello\"")
    assertEquals(statement.enquoteIdentifier("Bruce Wayne", false), "\"Bruce Wayne\"")
    assertEquals(statement.enquoteIdentifier("\"Bruce Wayne\"", false), "\"Bruce Wayne\"")
    assertEquals(statement.enquoteIdentifier("GoodDay$", false), "\"GoodDay$\"")
    intercept[SQLException](statement.enquoteIdentifier("Hello\"World", false))
    intercept[SQLException](statement.enquoteIdentifier("", false))
    assert(statement.isSimpleIdentifier("a_1"))
    assert(!statement.isSimpleIdentifier("1a"))
    assert(!statement.isSimpleIdentifier("a" * 129))
  }

  test("optional methods have the documented defaults") {
    val connection = new UnsupportedConnection {}
    connection.beginRequest()
    connection.endRequest()
    intercept[SQLFeatureNotSupportedException](connection.setShardingKey(null))
    assertEquals(statement.getLargeMaxRows, 0L)
    intercept[UnsupportedOperationException](statement.setLargeMaxRows(1))
    intercept[UnsupportedOperationException](statement.executeLargeUpdate("x"))
    intercept[UnsupportedOperationException](statement.executeLargeBatch())
    val metaData = new UnsupportedDatabaseMetaData {}
    assertEquals((metaData.supportsRefCursors, metaData.supportsSharding, metaData.getMaxLogicalLobSize), (false, false, 0L))
    intercept[SQLFeatureNotSupportedException](new UnsupportedResultSet {}.updateObject(1, "x", JDBCType.VARCHAR))
  }

  test("the base classes report what is not supported") {
    val ex = intercept[SQLFeatureNotSupportedException](statement.executeQuery("select 1"))
    assertEquals((ex.getMessage, ex.getSQLState), ("Statement.executeQuery", "0A000"))
  }
}
