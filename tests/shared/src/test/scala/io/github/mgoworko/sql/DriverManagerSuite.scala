package io.github.mgoworko.sql

import java.sql.{Array as _, *}
import java.util.Properties

import scala.jdk.CollectionConverters.*

import io.github.mgoworko.jdbc.UnsupportedConnection

class DriverManagerSuite extends munit.FunSuite {
  private class TestDriver(prefix: String, open: Properties => Connection) extends Driver {
    def acceptsURL(url: String): Boolean = url.startsWith(prefix)
    def connect(url: String, info: Properties): Connection = if (acceptsURL(url)) open(info) else null
    def getPropertyInfo(url: String, info: Properties): Array[DriverPropertyInfo] = Array.empty
    def getMajorVersion(): Int = 1
    def getMinorVersion(): Int = 0
    def jdbcCompliant(): Boolean = false
    def getParentLogger(): java.util.logging.Logger = throw new SQLFeatureNotSupportedException
  }

  private def withDrivers(drivers: Driver*)(test: => Unit): Unit = {
    drivers.foreach(DriverManager.registerDriver(_))
    try test
    finally drivers.foreach(DriverManager.deregisterDriver(_))
  }

  test("a connection comes from the driver which accepts the URL") {
    var received: Properties = null
    val connection = new UnsupportedConnection {}
    val driver = new TestDriver("jdbc:a:", { info => received = info; connection })
    withDrivers(new TestDriver("jdbc:b:", _ => fail("wrong driver")), driver) {
      assert(DriverManager.getConnection("jdbc:a:x", "me", "secret") eq connection)
      assertEquals((received.getProperty("user"), received.getProperty("password")), ("me", "secret"))
      assert(DriverManager.getDriver("jdbc:a:x") eq driver)
      assert(DriverManager.getDrivers.asScala.contains(driver))
    }
    assert(!DriverManager.getDrivers.asScala.contains(driver))
  }

  test("the first error is thrown if no driver connects") {
    val failing = new TestDriver("jdbc:a:", _ => throw new SQLException("first"))
    val failingToo = new TestDriver("jdbc:a:", _ => throw new SQLException("second"))
    withDrivers(failing, failingToo) {
      assertEquals(intercept[SQLException](DriverManager.getConnection("jdbc:a:x")).getMessage, "first")
      val connection = new UnsupportedConnection {}
      withDrivers(new TestDriver("jdbc:a:", _ => connection)) {
        assert(DriverManager.getConnection("jdbc:a:x") eq connection)
      }
    }
  }

  test("an unknown or missing URL") {
    assertEquals(intercept[SQLException](DriverManager.getConnection("jdbc:unknown:x")).getSQLState, "08001")
    assertEquals(intercept[SQLException](DriverManager.getConnection(null)).getSQLState, "08001")
    assertEquals(intercept[SQLException](DriverManager.getDriver("jdbc:unknown:x")).getSQLState, "08001")
  }

  test("deregistering runs the driver's action") {
    var runs = 0
    val driver = new TestDriver("jdbc:a:", _ => null)
    DriverManager.registerDriver(driver, () => runs += 1)
    DriverManager.deregisterDriver(driver)
    assertEquals(runs, 1)
  }
}
