package java.sql

trait SQLType {
  def getName(): _root_.java.lang.String
  def getVendor(): _root_.java.lang.String
  def getVendorTypeNumber(): _root_.java.lang.Integer
}
