package java.sql

import java.time.{DateTimeException, Instant, LocalDate, LocalDateTime, LocalTime, ZoneId}

private[sql] object DateTime {
  def zone: ZoneId = ZoneId.systemDefault()

  def millis(dateTime: LocalDateTime): Long = dateTime.atZone(zone).toInstant.toEpochMilli

  def local(millis: Long): LocalDateTime = LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), zone)

  /** `java.util.Date` counts years from 1900 and months from 0. */
  def date(year: Int, month: Int, day: Int): LocalDate = LocalDate.of(year + 1900, month + 1, day)

  /** Parses `yyyy-[m]m-[d]d`. */
  def parseDate(s: String): LocalDate = {
    val parts = fields(s, '-')
    if (parts(0).length != 4) invalid(s)
    valid(s)(LocalDate.of(number(s, parts(0), 4), number(s, parts(1), 2), number(s, parts(2), 2)))
  }

  /** Parses `[h]h:[m]m:[s]s`. */
  def parseTime(s: String): LocalTime = {
    val parts = fields(s, ':')
    valid(s)(LocalTime.of(number(s, parts(0), 2), number(s, parts(1), 2), number(s, parts(2), 2)))
  }

  /** Parses a fraction of a second, up to 9 digits. */
  def parseNanos(s: String, fraction: String): Int = number(s, fraction, 9) * pow10(9 - fraction.length)

  def invalid(s: String): Nothing = throw new IllegalArgumentException(s"Invalid date or time: $s")

  def two(n: Int): String = if (n < 10) "0" + n else n.toString

  private def fields(s: String, separator: Char): scala.Array[String] = {
    if (s == null) invalid(s)
    val parts = s.split(separator.toString, -1)
    if (parts.length != 3) invalid(s)
    parts
  }

  private def number(s: String, digits: String, maxLength: Int): Int = {
    if (digits.isEmpty || digits.length > maxLength || !digits.forall(c => c >= '0' && c <= '9')) invalid(s)
    digits.toInt
  }

  private def valid[T](s: String)(value: => T): T =
    try value
    catch { case _: DateTimeException => invalid(s) }

  private def pow10(n: Int): Int = {
    var result = 1
    var i = 0
    while (i < n) { result *= 10; i += 1 }
    result
  }
}

class Date(millis: Long) extends java.util.Date(millis) {
  @deprecated("instead use the constructor Date(long date)", "1.2")
  def this(year: Int, month: Int, day: Int) = this(DateTime.millis(DateTime.date(year, month, day).atStartOfDay()))

  def toLocalDate(): LocalDate = DateTime.local(getTime()).toLocalDate

  /** Always throws, as a `java.sql.Date` has no time. */
  override def toInstant(): Instant = throw new UnsupportedOperationException

  override def getHours(): Int = throw new IllegalArgumentException
  override def getMinutes(): Int = throw new IllegalArgumentException
  override def getSeconds(): Int = throw new IllegalArgumentException
  override def setHours(hours: Int): Unit = throw new IllegalArgumentException
  override def setMinutes(minutes: Int): Unit = throw new IllegalArgumentException
  override def setSeconds(seconds: Int): Unit = throw new IllegalArgumentException

  override def toString(): String = toLocalDate().toString
}
object Date {
  def valueOf(date: LocalDate): Date = new Date(DateTime.millis(date.atStartOfDay()))

  /** Parses `yyyy-[m]m-[d]d`. */
  def valueOf(s: String): Date = valueOf(DateTime.parseDate(s))
}

class Time(millis: Long) extends java.util.Date(millis) {
  @deprecated("Use the constructor that takes a milliseconds value in place of this constructor", "1.2")
  def this(hour: Int, minute: Int, second: Int) =
    this(DateTime.millis(LocalTime.of(hour, minute, second).atDate(LocalDate.ofEpochDay(0))))

  def toLocalTime(): LocalTime = DateTime.local(getTime()).toLocalTime.withNano(0)

  /** Always throws, as a `java.sql.Time` has no date. */
  override def toInstant(): Instant = throw new UnsupportedOperationException

  override def getYear(): Int = throw new IllegalArgumentException
  override def getMonth(): Int = throw new IllegalArgumentException
  override def getDay(): Int = throw new IllegalArgumentException
  override def getDate(): Int = throw new IllegalArgumentException
  override def setYear(year: Int): Unit = throw new IllegalArgumentException
  override def setMonth(month: Int): Unit = throw new IllegalArgumentException
  override def setDate(date: Int): Unit = throw new IllegalArgumentException

  override def toString(): String = {
    val t = toLocalTime()
    s"${DateTime.two(t.getHour)}:${DateTime.two(t.getMinute)}:${DateTime.two(t.getSecond)}"
  }
}
object Time {
  /** The fraction of a second is lost. */
  def valueOf(time: LocalTime): Time = new Time(DateTime.millis(time.withNano(0).atDate(LocalDate.ofEpochDay(0))))

  /** Parses `hh:mm:ss`. */
  def valueOf(s: String): Time = valueOf(DateTime.parseTime(s))
}

/** The superclass keeps whole seconds, `nanos` the rest. */
class Timestamp(millis: Long) extends java.util.Date(Math.floorDiv(millis, 1000L) * 1000L) {
  @deprecated("instead use the constructor Timestamp(long millis)", "1.2")
  def this(year: Int, month: Int, date: Int, hour: Int, minute: Int, second: Int, nano: Int) = {
    this(DateTime.millis(DateTime.date(year, month, date).atTime(hour, minute, second)))
    setNanos(nano)
  }

  private var nanos: Int = Math.floorMod(millis, 1000L).toInt * 1000000

  private def wholeSeconds: Long = super.getTime()

  override def getTime(): Long = wholeSeconds + nanos / 1000000
  override def setTime(time: Long): Unit = {
    super.setTime(Math.floorDiv(time, 1000L) * 1000L)
    nanos = Math.floorMod(time, 1000L).toInt * 1000000
  }

  def getNanos(): Int = nanos
  def setNanos(n: Int): Unit = {
    if (n < 0 || n > 999999999) throw new IllegalArgumentException("nanos > 999999999 or < 0")
    nanos = n
  }

  override def toInstant(): Instant = Instant.ofEpochSecond(wholeSeconds / 1000L, nanos.toLong)
  def toLocalDateTime(): LocalDateTime = LocalDateTime.ofInstant(toInstant(), DateTime.zone)

  def equals(ts: Timestamp): Boolean = ts != null && wholeSeconds == ts.wholeSeconds && nanos == ts.nanos
  override def equals(other: Any): Boolean = other match {
    case ts: Timestamp => equals(ts)
    case _             => false
  }
  override def hashCode(): Int = super.hashCode()

  def before(ts: Timestamp): Boolean = compareTo(ts) < 0
  def after(ts: Timestamp): Boolean = compareTo(ts) > 0
  def compareTo(ts: Timestamp): Int = {
    val seconds = java.lang.Long.compare(wholeSeconds, ts.wholeSeconds)
    if (seconds != 0) seconds else Integer.compare(nanos, ts.nanos)
  }
  override def compareTo(date: java.util.Date): Int = date match {
    case ts: Timestamp => compareTo(ts)
    case _             => compareTo(new Timestamp(date.getTime()))
  }

  /** `yyyy-mm-dd hh:mm:ss.fffffffff`, without trailing zeros of the fraction but with at least one digit. */
  override def toString(): String = {
    val t = toLocalDateTime()
    val fraction = {
      val digits = (1000000000 + nanos).toString.substring(1)
      var end = digits.length
      while (end > 1 && digits.charAt(end - 1) == '0') end -= 1
      digits.substring(0, end)
    }
    s"${t.toLocalDate} ${DateTime.two(t.getHour)}:${DateTime.two(t.getMinute)}:${DateTime.two(t.getSecond)}.$fraction"
  }
}
object Timestamp {
  def valueOf(dateTime: LocalDateTime): Timestamp = from(dateTime.atZone(DateTime.zone).toInstant)

  /** Parses `yyyy-[m]m-[d]d hh:mm:ss[.f...]`. */
  def valueOf(s: String): Timestamp = {
    if (s == null) DateTime.invalid(s)
    val text = s.trim
    val space = text.indexOf(' ')
    if (space < 0) DateTime.invalid(s)
    val date = DateTime.parseDate(text.substring(0, space))
    val rest = text.substring(space + 1).trim
    val dot = rest.indexOf('.')
    val time = DateTime.parseTime(if (dot < 0) rest else rest.substring(0, dot))
    val nanos = if (dot < 0) 0 else DateTime.parseNanos(s, rest.substring(dot + 1))
    valueOf(LocalDateTime.of(date, time.withNano(nanos)))
  }

  def from(instant: Instant): Timestamp = {
    val ts = new Timestamp(instant.getEpochSecond * 1000L)
    ts.setNanos(instant.getNano)
    ts
  }
}
