package io.github.mgoworko.jdbc

/** Every abstract method of `ParameterMetaData` throws `SQLFeatureNotSupportedException` until it's overridden. */
abstract class UnsupportedParameterMetaData extends java.sql.ParameterMetaData {
  protected def unsupported(what: String): Nothing =
    throw new _root_.java.sql.SQLFeatureNotSupportedException(what, "0A000")

  def getParameterClassName(p0: Int): _root_.java.lang.String = unsupported("ParameterMetaData.getParameterClassName")
  def getParameterCount(): Int = unsupported("ParameterMetaData.getParameterCount")
  def getParameterMode(p0: Int): Int = unsupported("ParameterMetaData.getParameterMode")
  def getParameterType(p0: Int): Int = unsupported("ParameterMetaData.getParameterType")
  def getParameterTypeName(p0: Int): _root_.java.lang.String = unsupported("ParameterMetaData.getParameterTypeName")
  def getPrecision(p0: Int): Int = unsupported("ParameterMetaData.getPrecision")
  def getScale(p0: Int): Int = unsupported("ParameterMetaData.getScale")
  def isNullable(p0: Int): Int = unsupported("ParameterMetaData.isNullable")
  def isSigned(p0: Int): Boolean = unsupported("ParameterMetaData.isSigned")
  def isWrapperFor(p0: _root_.java.lang.Class[?]): Boolean = unsupported("ParameterMetaData.isWrapperFor")
  def unwrap[T](p0: _root_.java.lang.Class[T]): T = unsupported("ParameterMetaData.unwrap")
}
