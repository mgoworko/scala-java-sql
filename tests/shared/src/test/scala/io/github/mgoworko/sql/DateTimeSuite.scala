package io.github.mgoworko.sql

import java.sql.{Date, Time, Timestamp}
import java.time.{Instant, LocalDate, LocalDateTime, LocalTime}

import scala.annotation.nowarn

@nowarn("cat=deprecation")
class DateTimeSuite extends munit.FunSuite {
  test("Timestamp.toString has seconds and at least one digit of the fraction") {
    def string(dateTime: String) = Timestamp.valueOf(LocalDateTime.parse(dateTime)).toString
    assertEquals(string("2024-03-04T05:06:00"), "2024-03-04 05:06:00.0")
    assertEquals(string("2024-03-04T05:06:07.1"), "2024-03-04 05:06:07.1")
    assertEquals(string("2024-03-04T05:06:07.000001"), "2024-03-04 05:06:07.000001")
    assertEquals(string("2024-03-04T05:06:07.123456789"), "2024-03-04 05:06:07.123456789")
  }

  test("Timestamp.valueOf parses its own format") {
    Seq(
      "2024-03-04 05:06:07" -> "2024-03-04 05:06:07.0",
      "2024-3-4 5:6:7.25" -> "2024-03-04 05:06:07.25",
      " 2024-12-31 23:59:59.999999999 " -> "2024-12-31 23:59:59.999999999"
    ).foreach { case (in, out) => assertEquals(Timestamp.valueOf(in).toString, out) }
  }

  test("invalid strings are rejected with IllegalArgumentException") {
    Seq("", "2024-03-04", "2024-03-04T05:06:07", "2024-03-04 05:06", "2024-03-04 05:06:07.", "2024-03-04 05:06:07.1234567890")
      .foreach(s => intercept[IllegalArgumentException](Timestamp.valueOf(s)))
    intercept[IllegalArgumentException](Timestamp.valueOf(null: String))
    Seq("", "2024", "2024-13-01", "24-03-04", "2024-03-", "a-b-c").foreach(s => intercept[IllegalArgumentException](Date.valueOf(s)))
    Seq("", "12", "12:30", "a:b:c").foreach(s => intercept[IllegalArgumentException](Time.valueOf(s)))
  }

  test("Timestamp keeps nanoseconds, also before 1970") {
    Seq("2024-03-04T05:06:07.123456789Z", "1969-12-31T23:59:59.000000001Z", "1900-01-01T00:00:00.999999999Z").foreach { s =>
      val instant = Instant.parse(s)
      val ts = Timestamp.from(instant)
      assertEquals(ts.toInstant, instant)
      assertEquals(ts.getNanos, instant.getNano)
      assertEquals(ts.getTime, instant.toEpochMilli)
    }
    assertEquals(new Timestamp(-1).getNanos, 999000000)
    assertEquals(new Timestamp(-1).getTime, -1L)
  }

  test("Timestamp setters") {
    val ts = new Timestamp(1500)
    ts.setNanos(123456789)
    assertEquals(ts.getTime, 1123L)
    ts.setTime(-1)
    assertEquals(ts.getNanos, 999000000)
    intercept[IllegalArgumentException](ts.setNanos(1000000000))
    intercept[IllegalArgumentException](ts.setNanos(-1))
  }

  test("Timestamp comparisons include nanoseconds") {
    val a = new Timestamp(1000)
    val b = new Timestamp(1000)
    assertEquals(a, b)
    b.setNanos(1)
    assertNotEquals(a, b)
    assert(a.before(b))
    assert(b.after(a))
    assert(a.compareTo(b) < 0)
    assert(a.compareTo(b: java.util.Date) < 0)
    assertEquals(a.compareTo(new java.util.Date(1000)), 0)
    assert(!a.equals(new java.util.Date(1000)))
  }

  test("Date has only a date") {
    assertEquals(Date.valueOf("2024-2-9").toString, "2024-02-09")
    assertEquals(Date.valueOf(LocalDate.of(2024, 2, 29)).toLocalDate, LocalDate.of(2024, 2, 29))
    assertEquals(new Date(124, 1, 29).toString, "2024-02-29")
    intercept[UnsupportedOperationException](Date.valueOf("2024-02-09").toInstant)
    intercept[IllegalArgumentException](Date.valueOf("2024-02-09").getHours)
  }

  test("Time has only a time") {
    assertEquals(Time.valueOf("1:2:3").toString, "01:02:03")
    assertEquals(Time.valueOf(LocalTime.of(23, 59, 58, 5)).toLocalTime, LocalTime.of(23, 59, 58))
    assertEquals(new Time(1, 2, 3).toString, "01:02:03")
    intercept[UnsupportedOperationException](Time.valueOf("01:02:03").toInstant)
    intercept[IllegalArgumentException](Time.valueOf("01:02:03").getYear)
  }
}
