package io.github.mgoworko.sql

import java.sql.{Array as _, *}

import scala.jdk.CollectionConverters.*

class ExceptionsSuite extends munit.FunSuite {
  test("SQLException has a SQLSTATE, a vendor code and a cause") {
    val cause = new RuntimeException("cause")
    val ex = new SQLException("reason", "42601", 7, cause)
    assertEquals((ex.getMessage, ex.getSQLState, ex.getErrorCode, ex.getCause), ("reason", "42601", 7, cause))
    val onlyCause = new SQLException(cause)
    assertEquals((onlyCause.getMessage, onlyCause.getSQLState), (cause.toString, null))
    assertEquals(new SQLFeatureNotSupportedException().getSQLState, null)
  }

  test("iterating goes through the chain and the causes") {
    val causeOfFirst = new RuntimeException("1a", new RuntimeException("1b"))
    val first = new SQLException("1", causeOfFirst)
    first.setNextException(new SQLException("2"))
    first.setNextException(new SQLException("3", new RuntimeException("3a")))
    assertEquals(first.asScala.map(_.getMessage).toList, List("1", "1a", "1b", "2", "3", "3a"))
    assertEquals(first.getNextException.getNextException.getMessage, "3")
  }

  test("the hierarchy of exceptions") {
    assert((new SQLTimeoutException("x"): SQLException).isInstanceOf[SQLTransientException])
    assert((new SQLSyntaxErrorException("x"): SQLException).isInstanceOf[SQLNonTransientException])
    assert((new DataTruncation(1, true, false, 2, 3): SQLException).isInstanceOf[SQLWarning])
  }

  test("BatchUpdateException has both kinds of counts") {
    val ints = new BatchUpdateException("r", "s", 1, Array(1, 2), null)
    assertEquals(ints.getUpdateCounts.toSeq, Seq(1, 2))
    assertEquals(ints.getLargeUpdateCounts.toSeq, Seq(1L, 2L))
    val longs = new BatchUpdateException("r", "s", 1, Array(1L, Long.MaxValue), null)
    assertEquals(longs.getUpdateCounts.toSeq, Seq(1, -1))
    assertEquals(longs.getLargeUpdateCounts.toSeq, Seq(1L, Long.MaxValue))
    assertEquals(new BatchUpdateException().getUpdateCounts, null)
  }

  test("DataTruncation and SQLClientInfoException") {
    val write = new DataTruncation(1, true, false, 20, 10)
    assertEquals((write.getSQLState, write.getIndex, write.getDataSize, write.getTransferSize), ("22001", 1, 20, 10))
    assertEquals(new DataTruncation(1, true, true, 20, 10).getSQLState, "01004")
    val failed = java.util.Collections.singletonMap("a", ClientInfoStatus.REASON_UNKNOWN_PROPERTY)
    assertEquals(new SQLClientInfoException("r", failed).getFailedProperties.get("a"), ClientInfoStatus.REASON_UNKNOWN_PROPERTY)
  }
}
