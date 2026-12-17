package java.sql

import java.io.PrintWriter
import java.util.{Collections, Enumeration, Objects, Properties}
import java.util.concurrent.CopyOnWriteArrayList

class DriverPropertyInfo(_name: String, _value: String) {
  var name: String = _name
  var value: String = _value
  var description: String = null
  var required: Boolean = false
  var choices: scala.Array[String] = null
}

class DriverManager private ()
object DriverManager {
  private final class Registration(val driver: Driver, val action: DriverAction)

  private val registrations: CopyOnWriteArrayList[Registration] = {
    val initial = new CopyOnWriteArrayList[Registration]()
    val found = InitialDrivers.iterator()
    while (found.hasNext) initial.add(new Registration(found.next(), null))
    initial
  }
  @volatile private var loginTimeout = 0
  @volatile private var logWriter: PrintWriter = null

  def registerDriver(driver: Driver): Unit = registerDriver(driver, null)
  def registerDriver(driver: Driver, action: DriverAction): Unit = synchronized {
    Objects.requireNonNull(driver)
    if (find(driver) == null) registrations.add(new Registration(driver, action))
  }

  def deregisterDriver(driver: Driver): Unit = {
    val removed = synchronized {
      val registration = find(driver)
      if (registration != null) registrations.remove(registration)
      registration
    }
    if (removed != null && removed.action != null) removed.action.deregister()
  }

  private def find(driver: Driver): Registration = {
    val all = registrations.iterator()
    var result: Registration = null
    while (result == null && all.hasNext) {
      val registration = all.next()
      if (registration.driver eq driver) result = registration
    }
    result
  }

  private def list(): java.util.ArrayList[Driver] = {
    val result = new java.util.ArrayList[Driver]()
    val all = registrations.iterator()
    while (all.hasNext) result.add(all.next().driver)
    result
  }

  def getDrivers(): Enumeration[Driver] = Collections.enumeration(list())

  /** Scala.js has no `java.util.stream`, so it can't be linked there. */
  def drivers(): java.util.stream.Stream[Driver] = list().stream()

  def getDriver(url: String): Driver = {
    val all = registrations.iterator()
    var result: Driver = null
    while (result == null && all.hasNext) {
      val driver = all.next().driver
      if (driver.acceptsURL(url)) result = driver
    }
    if (result == null) throw new SQLException("No suitable driver", "08001")
    result
  }

  def getConnection(url: String): Connection = getConnection(url, new Properties())
  def getConnection(url: String, user: String, password: String): Connection = {
    val info = new Properties()
    if (user != null) info.setProperty("user", user)
    if (password != null) info.setProperty("password", password)
    getConnection(url, info)
  }

  /** Asks every driver. If none connects, the first error of a driver is thrown. */
  def getConnection(url: String, info: Properties): Connection = {
    if (url == null) throw new SQLException("The url cannot be null", "08001")
    val all = registrations.iterator()
    var connection: Connection = null
    var failure: SQLException = null
    while (connection == null && all.hasNext)
      try connection = all.next().driver.connect(url, info)
      catch { case ex: SQLException => if (failure == null) failure = ex }
    if (connection != null) connection
    else if (failure != null) throw failure
    else throw new SQLException("No suitable driver found for " + url, "08001")
  }

  def setLoginTimeout(seconds: Int): Unit = loginTimeout = seconds
  def getLoginTimeout(): Int = loginTimeout

  def setLogWriter(out: PrintWriter): Unit = logWriter = out
  def getLogWriter(): PrintWriter = logWriter
  def println(message: String): Unit = {
    val out = logWriter
    if (out != null) {
      out.println(message)
      out.flush()
    }
  }
}
