package java.sql

/** The drivers enabled with `nativeConfig ~= (_.withServiceProviders(...))`. */
private[sql] object InitialDrivers {
  def iterator(): java.util.Iterator[Driver] = java.util.ServiceLoader.load(classOf[Driver]).iterator()
}
