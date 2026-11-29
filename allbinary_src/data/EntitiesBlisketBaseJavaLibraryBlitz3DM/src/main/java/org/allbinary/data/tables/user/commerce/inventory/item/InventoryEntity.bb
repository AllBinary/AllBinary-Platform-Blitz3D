; jpackage org.allbinary.data.tables.user.commerce.inventory.item
; jclass InventoryEntity extends AbSqlBean implements InventoryEntityInterface
; jfield InventoryEntity logUtil basicItemData tableName
Global InventoryEntity__sinit% = 0
Function InventoryEntity__clinit%()
    If (InventoryEntity__sinit <> 0) Then
        Return 0
    EndIf
    InventoryEntity__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function InventoryEntity__initFields%(this%)
    InventoryEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryEntity__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryEntity__uset_tableName(this, jr_str(jls_ea8ad45085382a9b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryEntity__init_0%(this%)
    AbSqlBean__init_1(this, InventoryDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryEntity__initFields(this)
    jm_setTableName_1__hS(this, InventoryEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryEntity__new_0%()
    Local this%
    InventoryEntity__clinit()
    this = jnew(jcid_InventoryEntity, jsize_InventoryEntity)
    InventoryEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryEntity__m_insert_1__pO%(this%, p_values%)
    Local l_values%, jt_0%, l_e%
    l_values = p_values
    Repeat
        AbSqlBean__m_insert_1__hO(this, l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOU(InventoryEntity__uget_logUtil(this), jgetf_SUCCESS(InventoryEntity__uget_commonStrings(this)), this, InventoryEntity__uget_INSERT(this))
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
            jm_put_4__hSOUU(InventoryEntity__uget_logUtil(this), jgetf_FAILURE(InventoryEntity__uget_commonStrings(this)), this, InventoryEntity__uget_INSERT(this), l_e)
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
Function InventoryEntity__m_delete_1__pS%(this%, p_value%)
    Local l_value%, jt_0%, l_e%
    l_value = p_value
    Repeat
        AbSqlBean__m_deleteWhere_2__hSS(this, jgetf_ID(InventoryEntity__uget_basicItemData(this)), l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(InventoryEntity__uget_logUtil(this), jgetf_SUCCESS(InventoryEntity__uget_commonStrings(this)), this, jgetf_delete(InventoryEntity__uget_commonStrings(this)))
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
            jm_put_4__hSOSU(InventoryEntity__uget_logUtil(this), jgetf_FAILURE(InventoryEntity__uget_commonStrings(this)), this, jgetf_delete(InventoryEntity__uget_commonStrings(this)), l_e)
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
Function InventoryEntity__m_getItems_1__pO%(this%, p_storeFrontInterface%)
    Local l_storeFrontInterface%, l_itemVector%, l_keysAndValues%, l_itemHashMapVector%, l_size%
    Local l_i%, jfirst_N76006%, l_itemHashMap%, l_category%, jt_0%
    l_storeFrontInterface = p_storeFrontInterface
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(InventoryEntity__uget_logUtil(this), jr_concat(jr_str(jls_8b7336f87b412e9a), jm_getName_0(l_storeFrontInterface)), this, jr_str(jls_7ecad7d01200d52a))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_itemVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_itemHashMapVector = AbSqlBean__m_getRows_1__hO(this, l_keysAndValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_itemHashMapVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N76006 = 1
    Repeat
        If (Not jfirst_N76006) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N76006 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_itemHashMap = jm_get_1__hI(l_itemHashMapVector, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_itemHashMap <> 0) Then
            l_category = jm_get_1__hU(l_itemHashMap, jgetf_CATEGORY(InventoryEntity__uget_basicItemData(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_0 = (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_category) = 0)
            If jt_0 Then
                jt_0 = (jm_startsWith_1__hS(l_category, jm_getCategoryPath_0(l_storeFrontInterface)) <> 0)
            EndIf
            If jt_0 Then
                jm_add_1__hO(l_itemVector, BasicItem__new_1(l_itemHashMap))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_itemVector
    Return 0
    Return 0
End Function
Function InventoryEntity__m_getItem_1__pS%(this%, p_id%)
    Local l_id%, l_keysAndValues%, l_itemHashMap%
    l_id = p_id
    l_keysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_keysAndValues, jgetf_ID(InventoryEntity__uget_basicItemData(this)), l_id)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_itemHashMap = AbSqlBean__m_getRow_1__hO(this, l_keysAndValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_itemHashMap <> 0) Then
        Return BasicItem__new_1(l_itemHashMap)
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryEntity__m_getWeight_1__pS%(this%, p_id%)
    Local l_id%
    l_id = p_id
    Return AbSqlBean__m_getField_3__hSSS(this, jgetf_ID(InventoryEntity__uget_basicItemData(this)), l_id, jgetf_WEIGHT(InventoryEntity__uget_basicItemData(this)))
    Return 0
    Return 0
End Function
Function InventoryEntity__m_createTableStatement_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CREATE_TABLE(InventoryEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, InventoryEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_START(InventoryEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_ID(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NUMBER(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_INBASKETS(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WEIGHT(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_cb472485454e93f0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_ENABLE(EntryData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEWORUSED(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SUMMARY(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DISTRIBUTOR(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_IDUSEDBYDISTRIBUTOR(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_PRODUCEDBY(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_PRODUCTIONDATE(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_STARTPRODUCTIONDATE(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DESCRIPTION(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_BLOB_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_KEYWORDS(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jgetf_CATEGORY(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TYPE(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SMALLIMAGE(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MEDIUMIMAGE(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_LARGEIMAGE(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_LASTMODIFIED(EntryData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TIMECREATED(EntryData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_PRICE(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_cb472485454e93f0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMENT(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_BLOB_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CUSTOMS(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DOWNLOADS(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_GROUPS(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_OPTIONS(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_PERMISSIONS(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPECIALS(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(InventoryEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_PRIMARY_KEY(InventoryEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_ID(InventoryEntity__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_END(InventoryEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function InventoryEntity__m_createTable_0%(this%)
    Return AbSqlBean__m_createTable_1__hO(this, jm_createTableStatement_0(this))
    Return 0
    Return 0
End Function
Function InventoryEntity__m_update_1__pO%(this%, p_updatedValues%)
    Local l_updatedValues%
    l_updatedValues = p_updatedValues
    AbSqlBean__m_updateWhere_3__hSOO(this, jgetf_ID(InventoryEntity__uget_basicItemData(this)), jm_get_1__hS(l_updatedValues, jgetf_ID(InventoryEntity__uget_basicItemData(this))), l_updatedValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryEntity__m_dropTable_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
Function InventoryEntity__m_deleteWhere_2__pSS%(this%, p_key%, p_value%)
    Local l_key%, l_value%
    l_key = p_key
    l_value = p_value
    AbSqlBean__m_deleteWhere_2__hSS(this, l_key, l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_7ecad7d01200d52a "getItems"
; jstr jls_8b7336f87b412e9a "Getting Items For: "
; jstr jls_cb472485454e93f0 " VARCHAR(20) NOT NULL,"
; jstr jls_ea8ad45085382a9b "basicinventory"

