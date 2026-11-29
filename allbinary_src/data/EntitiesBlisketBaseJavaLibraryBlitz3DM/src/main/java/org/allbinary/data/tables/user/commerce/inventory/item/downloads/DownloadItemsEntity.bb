; jpackage org.allbinary.data.tables.user.commerce.inventory.item.downloads
; jclass DownloadItemsEntity extends AbSqlBean implements DownloadItemsEntityInterface
; jfield DownloadItemsEntity logUtil basicItemData tableName
Global DownloadItemsEntity__sinit% = 0
Function DownloadItemsEntity__clinit%()
    If (DownloadItemsEntity__sinit <> 0) Then
        Return 0
    EndIf
    DownloadItemsEntity__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function DownloadItemsEntity__initFields%(this%)
    DownloadItemsEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadItemsEntity__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadItemsEntity__uset_tableName(this, jr_str(jls_b781552de91cc11e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadItemsEntity__init_0%(this%)
    AbSqlBean__init_1(this, InventoryDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadItemsEntity__initFields(this)
    jm_setTableName_1__hS(this, DownloadItemsEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadItemsEntity__new_0%()
    Local this%
    DownloadItemsEntity__clinit()
    this = jnew(jcid_DownloadItemsEntity, jsize_DownloadItemsEntity)
    DownloadItemsEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownloadItemsEntity__m_insert_1__pO%(this%, p_values%)
    Local l_values%, jt_0%, l_e%
    l_values = p_values
    Repeat
        AbSqlBean__m_insert_1__hO(this, l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOU(DownloadItemsEntity__uget_logUtil(this), jgetf_SUCCESS(DownloadItemsEntity__uget_commonStrings(this)), this, DownloadItemsEntity__uget_INSERT(this))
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
            jm_put_4__hSOUU(DownloadItemsEntity__uget_logUtil(this), jgetf_FAILURE(DownloadItemsEntity__uget_commonStrings(this)), this, DownloadItemsEntity__uget_INSERT(this), l_e)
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
Function DownloadItemsEntity__m_delete_1__pS%(this%, p_value%)
    Local l_value%, jt_0%, l_e%
    l_value = p_value
    Repeat
        AbSqlBean__m_deleteWhere_2__hSS(this, DownloadItemData__sget_ID(), l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(DownloadItemsEntity__uget_logUtil(this), jgetf_SUCCESS(DownloadItemsEntity__uget_commonStrings(this)), this, jgetf_delete(DownloadItemsEntity__uget_commonStrings(this)))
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
            jm_put_4__hSOSU(DownloadItemsEntity__uget_logUtil(this), jgetf_FAILURE(DownloadItemsEntity__uget_commonStrings(this)), this, jgetf_delete(DownloadItemsEntity__uget_commonStrings(this)), l_e)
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
Function DownloadItemsEntity__m_update_1__pO%(this%, p_updatedValues%)
    Local l_updatedValues%
    l_updatedValues = p_updatedValues
    AbSqlBean__m_updateWhere_3__hSOO(this, DownloadItemData__sget_ID(), jm_get_1__hS(l_updatedValues, DownloadItemData__sget_ID()), l_updatedValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadItemsEntity__m_getForItem_1__pS%(this%, p_id%)
    Local l_id%, l_returnVector%, l_keysAndValues%, l_vector%, l_size%, l_index%, jfirst_N74605%
    Local l_hashMap%
    l_id = p_id
    l_returnVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_keysAndValues, jgetf_ID(DownloadItemsEntity__uget_basicItemData(this)), l_id)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = AbSqlBean__m_getRows_1__hO(this, l_keysAndValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N74605 = 1
    Repeat
        If (Not jfirst_N74605) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74605 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_hashMap = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(l_returnVector, DownloadableItem__new_1(l_hashMap))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(DownloadItemsEntity__uget_logUtil(this), jr_concat(jr_str(jls_843a18230947d84a), jr_strOfLong(l_size)), this, jr_str(jls_bd475678efda5a96))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_returnVector
    Return 0
    Return 0
End Function
Function DownloadItemsEntity__m_getForItem_2__pSS%(this%, p_id%, p_downloadItemId%)
    Local l_id%, l_downloadItemId%, l_returnVector%, l_keysAndValues%, l_vector%, l_size%, l_index%
    Local jfirst_N75244%, l_hashMap%
    l_id = p_id
    l_downloadItemId = p_downloadItemId
    l_returnVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_keysAndValues, jgetf_ID(DownloadItemsEntity__uget_basicItemData(this)), l_id)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_keysAndValues, DownloadItemData__sget_ID(), l_downloadItemId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = AbSqlBean__m_getRows_1__hO(this, l_keysAndValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N75244 = 1
    Repeat
        If (Not jfirst_N75244) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75244 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_hashMap = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(l_returnVector, DownloadableItem__new_1(l_hashMap))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(DownloadItemsEntity__uget_logUtil(this), jr_concat(jr_str(jls_843a18230947d84a), jr_strOfLong(l_size)), this, jr_str(jls_bd475678efda5a96))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_returnVector
    Return 0
    Return 0
End Function
Function DownloadItemsEntity__m_createTableStatement_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jgetf_CREATE_TABLE(DownloadItemsEntity__uget_sqlStrings(this))), DownloadItemsEntity__uget_tableName(this)), jgetf_START(DownloadItemsEntity__uget_sqlStrings(this))), DownloadItemData__sget_ID()), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(DownloadItemsEntity__uget_sqlTypeStrings(this))), jgetf_ID(DownloadItemsEntity__uget_basicItemData(this))), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(DownloadItemsEntity__uget_sqlTypeStrings(this))), jgetf_ENABLE(EntryData__s_getInstance_0())), jgetf_MAX_CHAR_COLUMN_NOT_NULL(DownloadItemsEntity__uget_sqlTypeStrings(this))), DownloadItemData__sget_SPECIAL_NAME()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(DownloadItemsEntity__uget_sqlTypeStrings(this))), DownloadItemData__sget_VERSION()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(DownloadItemsEntity__uget_sqlTypeStrings(this))), DownloadItemData__sget_CHANGES()), jgetf_BLOB_NOT_NULL(DownloadItemsEntity__uget_sqlTypeStrings(this))), DownloadItemData__sget_SYSTEM()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(DownloadItemsEntity__uget_sqlTypeStrings(this))), DownloadItemData__sget_PLATFORM()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(DownloadItemsEntity__uget_sqlTypeStrings(this))), DownloadItemData__sget_LICENSE_FILE()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(DownloadItemsEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hU(l_stringBuffer, DownloadItemData__sget_FILE()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(DownloadItemsEntity__uget_sqlTypeStrings(this))), DownloadItemData__sget_SIZE()), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(DownloadItemsEntity__uget_sqlTypeStrings(this))), DownloadItemData__sget_VALID_TIME()), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(DownloadItemsEntity__uget_sqlTypeStrings(this))), DownloadItemData__sget_RETRIES()), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(DownloadItemsEntity__uget_sqlTypeStrings(this))), jgetf_TIMECREATED(EntryData__s_getInstance_0())), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(DownloadItemsEntity__uget_sqlTypeStrings(this))), jgetf_LASTMODIFIED(EntryData__s_getInstance_0())), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(DownloadItemsEntity__uget_sqlTypeStrings(this))), jgetf_PRIMARY_KEY(DownloadItemsEntity__uget_sqlStrings(this))), DownloadItemData__sget_ID()), jgetf_END(DownloadItemsEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function DownloadItemsEntity__m_createTable_0%(this%)
    Return AbSqlBean__m_createTable_1__hO(this, jm_createTableStatement_0(this))
    Return 0
    Return 0
End Function
Function DownloadItemsEntity__m_dropTable_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
; jstr jls_843a18230947d84a "Found: "
; jstr jls_b781552de91cc11e "downloaditems"
; jstr jls_bd475678efda5a96 "getForItem"

