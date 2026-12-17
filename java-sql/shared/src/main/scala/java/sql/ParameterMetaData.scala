package java.sql

trait ParameterMetaData extends _root_.java.sql.Wrapper {
  def getParameterClassName(p0: Int): _root_.java.lang.String
  def getParameterCount(): Int
  def getParameterMode(p0: Int): Int
  def getParameterType(p0: Int): Int
  def getParameterTypeName(p0: Int): _root_.java.lang.String
  def getPrecision(p0: Int): Int
  def getScale(p0: Int): Int
  def isNullable(p0: Int): Int
  def isSigned(p0: Int): Boolean
}

object ParameterMetaData {
  final val parameterNoNulls = 0
  final val parameterNullable = 1
  final val parameterNullableUnknown = 2
  final val parameterModeUnknown = 0
  final val parameterModeIn = 1
  final val parameterModeInOut = 2
  final val parameterModeOut = 4
}
