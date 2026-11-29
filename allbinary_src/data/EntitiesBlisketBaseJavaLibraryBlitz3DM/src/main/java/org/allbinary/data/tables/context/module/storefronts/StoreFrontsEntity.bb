; jpackage org.allbinary.data.tables.context.module.storefronts
; jclass StoreFrontsEntity extends AbSqlBean implements StoreFrontsEntityInterface
; jfield StoreFrontsEntity logUtil tableName
Global StoreFrontsEntity__sinit% = 0
Function StoreFrontsEntity__clinit%()
    If (StoreFrontsEntity__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontsEntity__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontsEntity__initFields%(this%)
    StoreFrontsEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontsEntity__uset_tableName(this, jr_str(jls_8b035a2a843122c6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontsEntity__init_0%(this%)
    AbSqlBean__init_1(this, UserDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontsEntity__initFields(this)
    jm_setTableName_1__hS(this, StoreFrontsEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontsEntity__new_0%()
    Local this%
    StoreFrontsEntity__clinit()
    this = jnew(jcid_StoreFrontsEntity, jsize_StoreFrontsEntity)
    StoreFrontsEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontsEntity__m_insert_1__pO%(this%, p_values%)
    Local l_values%, jt_0%, l_e%
    l_values = p_values
    Repeat
        AbSqlBean__m_insert_1__hO(this, l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOU(StoreFrontsEntity__uget_logUtil(this), jgetf_SUCCESS(StoreFrontsEntity__uget_commonStrings(this)), this, StoreFrontsEntity__uget_INSERT(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOUU(StoreFrontsEntity__uget_logUtil(this), jgetf_FAILURE(StoreFrontsEntity__uget_commonStrings(this)), this, StoreFrontsEntity__uget_INSERT(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontsEntity__m_delete_1__pS%(this%, p_value%)
    Local l_value%, jt_0%, l_e%
    l_value = p_value
    Repeat
        AbSqlBean__m_deleteWhere_2__hSS(this, jgetf_NAME(StoreFrontData__s_getInstance_0()), l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(StoreFrontsEntity__uget_logUtil(this), jgetf_SUCCESS(StoreFrontsEntity__uget_commonStrings(this)), this, jgetf_delete(StoreFrontsEntity__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(StoreFrontsEntity__uget_logUtil(this), jgetf_FAILURE(StoreFrontsEntity__uget_commonStrings(this)), this, jgetf_delete(StoreFrontsEntity__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontsEntity__m_getStoreFrontInterface_1__pS%(this%, p_name%)
    Local l_name%, l_keysAndValues%, l_storeHashMap%
    l_name = p_name
    l_keysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_keysAndValues, jgetf_NAME(StoreFrontData__s_getInstance_0()), l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeHashMap = AbSqlBean__m_getRow_1__hO(this, l_keysAndValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_storeHashMap <> 0) Then
        Return StoreFront__new_1(l_storeHashMap)
    Else
        Return StoreFront__new_0()
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontsEntity__m_getStoreFrontNames_0%(this%)
    Local l_storeFrontNames%
    l_storeFrontNames = AbSqlBean__m_getColumn_1__hS(this, jgetf_NAME(StoreFrontData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_storeFrontNames
    Return 0
    Return 0
End Function
Function StoreFrontsEntity__m_update_1__pO%(this%, p_updatedValues%)
    Local l_updatedValues%
    l_updatedValues = p_updatedValues
    AbSqlBean__m_updateWhere_3__hSOO(this, jgetf_NAME(StoreFrontData__s_getInstance_0()), jm_get_1__hS(l_updatedValues, jgetf_NAME(StoreFrontData__s_getInstance_0())), l_updatedValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontsEntity__m_createTableStatement_0%(this%)
    Local l_storeFrontData%, l_stringBuffer%
    l_storeFrontData = StoreFrontData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CREATE_TABLE(StoreFrontsEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, StoreFrontsEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_START(StoreFrontsEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NAME(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SIXTY_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_HOMEHOSTNAME(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_HOMEHOSTNAMEPATH(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_HOSTNAME(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_HOSTNAMEPATH(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TESTHOMEHOSTNAME(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TESTHOMEHOSTNAMEPATH(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TESTHOSTNAME(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TESTHOSTNAMEPATH(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_IMAGEPATH(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_STATICPATH(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CATEGORYPATH(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_INVENTORYCONTROL(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CONFIGURATION(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_BLOB_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SUBSTORES(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TAGLOCATION(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_PACKAGELOCATION(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_FTP(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_FTPPATH(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_FTPUSERNAME(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_FTPPASSWORD(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TESTFTP(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TESTFTPPATH(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TESTFTPUSERNAME(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TESTFTPPASSWORD(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TIMECREATED(EntryData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_LASTMODIFIED(jm_getInstance_0(EntryData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(StoreFrontsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_PRIMARY_KEY(StoreFrontsEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NAME(l_storeFrontData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_END(StoreFrontsEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function StoreFrontsEntity__m_createTable_0%(this%)
    Return AbSqlBean__m_createTable_1__hO(this, jm_createTableStatement_0(this))
    Return 0
    Return 0
End Function
Function StoreFrontsEntity__m_dropTable_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
; jstr jls_8b035a2a843122c6 "storefronts"

