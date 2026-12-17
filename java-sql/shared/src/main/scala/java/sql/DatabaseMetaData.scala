package java.sql

trait DatabaseMetaData extends _root_.java.sql.Wrapper {
  def allProceduresAreCallable(): Boolean
  def allTablesAreSelectable(): Boolean
  def autoCommitFailureClosesAllResultSets(): Boolean
  def dataDefinitionCausesTransactionCommit(): Boolean
  def dataDefinitionIgnoredInTransactions(): Boolean
  def deletesAreDetected(p0: Int): Boolean
  def doesMaxRowSizeIncludeBlobs(): Boolean
  def generatedKeyAlwaysReturned(): Boolean
  def getAttributes(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String, p3: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getBestRowIdentifier(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String, p3: Int, p4: Boolean): _root_.java.sql.ResultSet
  def getCatalogSeparator(): _root_.java.lang.String
  def getCatalogTerm(): _root_.java.lang.String
  def getCatalogs(): _root_.java.sql.ResultSet
  def getClientInfoProperties(): _root_.java.sql.ResultSet
  def getColumnPrivileges(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String, p3: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getColumns(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String, p3: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getConnection(): _root_.java.sql.Connection
  def getCrossReference(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String, p3: _root_.java.lang.String, p4: _root_.java.lang.String, p5: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getDatabaseMajorVersion(): Int
  def getDatabaseMinorVersion(): Int
  def getDatabaseProductName(): _root_.java.lang.String
  def getDatabaseProductVersion(): _root_.java.lang.String
  def getDefaultTransactionIsolation(): Int
  def getDriverMajorVersion(): Int
  def getDriverMinorVersion(): Int
  def getDriverName(): _root_.java.lang.String
  def getDriverVersion(): _root_.java.lang.String
  def getExportedKeys(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getExtraNameCharacters(): _root_.java.lang.String
  def getFunctionColumns(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String, p3: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getFunctions(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getIdentifierQuoteString(): _root_.java.lang.String
  def getImportedKeys(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getIndexInfo(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String, p3: Boolean, p4: Boolean): _root_.java.sql.ResultSet
  def getJDBCMajorVersion(): Int
  def getJDBCMinorVersion(): Int
  def getMaxBinaryLiteralLength(): Int
  def getMaxCatalogNameLength(): Int
  def getMaxCharLiteralLength(): Int
  def getMaxColumnNameLength(): Int
  def getMaxColumnsInGroupBy(): Int
  def getMaxColumnsInIndex(): Int
  def getMaxColumnsInOrderBy(): Int
  def getMaxColumnsInSelect(): Int
  def getMaxColumnsInTable(): Int
  def getMaxConnections(): Int
  def getMaxCursorNameLength(): Int
  def getMaxIndexLength(): Int
  def getMaxLogicalLobSize(): Long = 0L
  def getMaxProcedureNameLength(): Int
  def getMaxRowSize(): Int
  def getMaxSchemaNameLength(): Int
  def getMaxStatementLength(): Int
  def getMaxStatements(): Int
  def getMaxTableNameLength(): Int
  def getMaxTablesInSelect(): Int
  def getMaxUserNameLength(): Int
  def getNumericFunctions(): _root_.java.lang.String
  def getPrimaryKeys(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getProcedureColumns(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String, p3: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getProcedureTerm(): _root_.java.lang.String
  def getProcedures(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getPseudoColumns(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String, p3: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getResultSetHoldability(): Int
  def getRowIdLifetime(): _root_.java.sql.RowIdLifetime
  def getSQLKeywords(): _root_.java.lang.String
  def getSQLStateType(): Int
  def getSchemaTerm(): _root_.java.lang.String
  def getSchemas(): _root_.java.sql.ResultSet
  def getSchemas(p0: _root_.java.lang.String, p1: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getSearchStringEscape(): _root_.java.lang.String
  def getStringFunctions(): _root_.java.lang.String
  def getSuperTables(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getSuperTypes(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getSystemFunctions(): _root_.java.lang.String
  def getTablePrivileges(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String): _root_.java.sql.ResultSet
  def getTableTypes(): _root_.java.sql.ResultSet
  def getTables(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String, p3: _root_.scala.Array[_root_.java.lang.String]): _root_.java.sql.ResultSet
  def getTimeDateFunctions(): _root_.java.lang.String
  def getTypeInfo(): _root_.java.sql.ResultSet
  def getUDTs(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String, p3: _root_.scala.Array[Int]): _root_.java.sql.ResultSet
  def getURL(): _root_.java.lang.String
  def getUserName(): _root_.java.lang.String
  def getVersionColumns(p0: _root_.java.lang.String, p1: _root_.java.lang.String, p2: _root_.java.lang.String): _root_.java.sql.ResultSet
  def insertsAreDetected(p0: Int): Boolean
  def isCatalogAtStart(): Boolean
  def isReadOnly(): Boolean
  def locatorsUpdateCopy(): Boolean
  def nullPlusNonNullIsNull(): Boolean
  def nullsAreSortedAtEnd(): Boolean
  def nullsAreSortedAtStart(): Boolean
  def nullsAreSortedHigh(): Boolean
  def nullsAreSortedLow(): Boolean
  def othersDeletesAreVisible(p0: Int): Boolean
  def othersInsertsAreVisible(p0: Int): Boolean
  def othersUpdatesAreVisible(p0: Int): Boolean
  def ownDeletesAreVisible(p0: Int): Boolean
  def ownInsertsAreVisible(p0: Int): Boolean
  def ownUpdatesAreVisible(p0: Int): Boolean
  def storesLowerCaseIdentifiers(): Boolean
  def storesLowerCaseQuotedIdentifiers(): Boolean
  def storesMixedCaseIdentifiers(): Boolean
  def storesMixedCaseQuotedIdentifiers(): Boolean
  def storesUpperCaseIdentifiers(): Boolean
  def storesUpperCaseQuotedIdentifiers(): Boolean
  def supportsANSI92EntryLevelSQL(): Boolean
  def supportsANSI92FullSQL(): Boolean
  def supportsANSI92IntermediateSQL(): Boolean
  def supportsAlterTableWithAddColumn(): Boolean
  def supportsAlterTableWithDropColumn(): Boolean
  def supportsBatchUpdates(): Boolean
  def supportsCatalogsInDataManipulation(): Boolean
  def supportsCatalogsInIndexDefinitions(): Boolean
  def supportsCatalogsInPrivilegeDefinitions(): Boolean
  def supportsCatalogsInProcedureCalls(): Boolean
  def supportsCatalogsInTableDefinitions(): Boolean
  def supportsColumnAliasing(): Boolean
  def supportsConvert(): Boolean
  def supportsConvert(p0: Int, p1: Int): Boolean
  def supportsCoreSQLGrammar(): Boolean
  def supportsCorrelatedSubqueries(): Boolean
  def supportsDataDefinitionAndDataManipulationTransactions(): Boolean
  def supportsDataManipulationTransactionsOnly(): Boolean
  def supportsDifferentTableCorrelationNames(): Boolean
  def supportsExpressionsInOrderBy(): Boolean
  def supportsExtendedSQLGrammar(): Boolean
  def supportsFullOuterJoins(): Boolean
  def supportsGetGeneratedKeys(): Boolean
  def supportsGroupBy(): Boolean
  def supportsGroupByBeyondSelect(): Boolean
  def supportsGroupByUnrelated(): Boolean
  def supportsIntegrityEnhancementFacility(): Boolean
  def supportsLikeEscapeClause(): Boolean
  def supportsLimitedOuterJoins(): Boolean
  def supportsMinimumSQLGrammar(): Boolean
  def supportsMixedCaseIdentifiers(): Boolean
  def supportsMixedCaseQuotedIdentifiers(): Boolean
  def supportsMultipleOpenResults(): Boolean
  def supportsMultipleResultSets(): Boolean
  def supportsMultipleTransactions(): Boolean
  def supportsNamedParameters(): Boolean
  def supportsNonNullableColumns(): Boolean
  def supportsOpenCursorsAcrossCommit(): Boolean
  def supportsOpenCursorsAcrossRollback(): Boolean
  def supportsOpenStatementsAcrossCommit(): Boolean
  def supportsOpenStatementsAcrossRollback(): Boolean
  def supportsOrderByUnrelated(): Boolean
  def supportsOuterJoins(): Boolean
  def supportsPositionedDelete(): Boolean
  def supportsPositionedUpdate(): Boolean
  def supportsRefCursors(): Boolean = false
  def supportsResultSetConcurrency(p0: Int, p1: Int): Boolean
  def supportsResultSetHoldability(p0: Int): Boolean
  def supportsResultSetType(p0: Int): Boolean
  def supportsSavepoints(): Boolean
  def supportsSchemasInDataManipulation(): Boolean
  def supportsSchemasInIndexDefinitions(): Boolean
  def supportsSchemasInPrivilegeDefinitions(): Boolean
  def supportsSchemasInProcedureCalls(): Boolean
  def supportsSchemasInTableDefinitions(): Boolean
  def supportsSelectForUpdate(): Boolean
  def supportsSharding(): Boolean = false
  def supportsStatementPooling(): Boolean
  def supportsStoredFunctionsUsingCallSyntax(): Boolean
  def supportsStoredProcedures(): Boolean
  def supportsSubqueriesInComparisons(): Boolean
  def supportsSubqueriesInExists(): Boolean
  def supportsSubqueriesInIns(): Boolean
  def supportsSubqueriesInQuantifieds(): Boolean
  def supportsTableCorrelationNames(): Boolean
  def supportsTransactionIsolationLevel(p0: Int): Boolean
  def supportsTransactions(): Boolean
  def supportsUnion(): Boolean
  def supportsUnionAll(): Boolean
  def updatesAreDetected(p0: Int): Boolean
  def usesLocalFilePerTable(): Boolean
  def usesLocalFiles(): Boolean
}

object DatabaseMetaData {
  final val procedureResultUnknown = 0
  final val procedureNoResult = 1
  final val procedureReturnsResult = 2
  final val procedureColumnUnknown = 0
  final val procedureColumnIn = 1
  final val procedureColumnInOut = 2
  final val procedureColumnOut = 4
  final val procedureColumnReturn = 5
  final val procedureColumnResult = 3
  final val procedureNoNulls = 0
  final val procedureNullable = 1
  final val procedureNullableUnknown = 2
  final val columnNoNulls = 0
  final val columnNullable = 1
  final val columnNullableUnknown = 2
  final val bestRowTemporary = 0
  final val bestRowTransaction = 1
  final val bestRowSession = 2
  final val bestRowUnknown = 0
  final val bestRowNotPseudo = 1
  final val bestRowPseudo = 2
  final val versionColumnUnknown = 0
  final val versionColumnNotPseudo = 1
  final val versionColumnPseudo = 2
  final val importedKeyCascade = 0
  final val importedKeyRestrict = 1
  final val importedKeySetNull = 2
  final val importedKeyNoAction = 3
  final val importedKeySetDefault = 4
  final val importedKeyInitiallyDeferred = 5
  final val importedKeyInitiallyImmediate = 6
  final val importedKeyNotDeferrable = 7
  final val typeNoNulls = 0
  final val typeNullable = 1
  final val typeNullableUnknown = 2
  final val typePredNone = 0
  final val typePredChar = 1
  final val typePredBasic = 2
  final val typeSearchable = 3
  final val tableIndexStatistic = 0
  final val tableIndexClustered = 1
  final val tableIndexHashed = 2
  final val tableIndexOther = 3
  final val attributeNoNulls = 0
  final val attributeNullable = 1
  final val attributeNullableUnknown = 2
  final val sqlStateXOpen = 1
  final val sqlStateSQL = 2
  final val sqlStateSQL99 = 2
  final val functionColumnUnknown = 0
  final val functionColumnIn = 1
  final val functionColumnInOut = 2
  final val functionColumnOut = 3
  final val functionReturn = 4
  final val functionColumnResult = 5
  final val functionNoNulls = 0
  final val functionNullable = 1
  final val functionNullableUnknown = 2
  final val functionResultUnknown = 0
  final val functionNoTable = 1
  final val functionReturnsTable = 2
}
