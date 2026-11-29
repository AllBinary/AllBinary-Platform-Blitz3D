; jpackage org.allbinary.data.tables.user.commerce.inventory.item.customs
; jclass CustomItemsEntity extends AbSqlBean implements CustomItemsEntityInterface
; jfield CustomItemsEntity logUtil basicItemData tableName
Global CustomItemsEntity__sinit% = 0
Function CustomItemsEntity__clinit%()
    If (CustomItemsEntity__sinit <> 0) Then
        Return 0
    EndIf
    CustomItemsEntity__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function CustomItemsEntity__initFields%(this%)
    CustomItemsEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomItemsEntity__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomItemsEntity__uset_tableName(this, jr_str(jls_a3862b9ed1e4cb5c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomItemsEntity__init_0%(this%)
    AbSqlBean__init_1(this, InventoryDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomItemsEntity__initFields(this)
    jm_setTableName_1__hS(this, CustomItemsEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomItemsEntity__new_0%()
    Local this%
    CustomItemsEntity__clinit()
    this = jnew(jcid_CustomItemsEntity, jsize_CustomItemsEntity)
    CustomItemsEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomItemsEntity__m_insert_1__pO%(this%, p_values%)
    Local l_values%, jt_0%, l_e%
    l_values = p_values
    Repeat
        AbSqlBean__m_insert_1__hO(this, l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOU(CustomItemsEntity__uget_logUtil(this), jgetf_SUCCESS(CustomItemsEntity__uget_commonStrings(this)), this, CustomItemsEntity__uget_INSERT(this))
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
            jm_put_4__hSOUU(CustomItemsEntity__uget_logUtil(this), jgetf_FAILURE(CustomItemsEntity__uget_commonStrings(this)), this, CustomItemsEntity__uget_INSERT(this), l_e)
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
Function CustomItemsEntity__m_delete_1__pS%(this%, p_value%)
    Local l_value%, jt_0%, l_e%
    l_value = p_value
    Repeat
        AbSqlBean__m_deleteWhere_2__hSS(this, jgetf_ID(CustomItemsEntity__uget_basicItemData(this)), l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CustomItemsEntity__uget_logUtil(this), jgetf_SUCCESS(CustomItemsEntity__uget_commonStrings(this)), this, jgetf_delete(CustomItemsEntity__uget_commonStrings(this)))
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
            jm_put_4__hSOSU(CustomItemsEntity__uget_logUtil(this), jgetf_FAILURE(CustomItemsEntity__uget_commonStrings(this)), this, jgetf_delete(CustomItemsEntity__uget_commonStrings(this)), l_e)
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
Function CustomItemsEntity__m_createTableStatement_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jgetf_CREATE_TABLE(CustomItemsEntity__uget_sqlStrings(this))), CustomItemsEntity__uget_tableName(this)), jgetf_START(CustomItemsEntity__uget_sqlStrings(this))), jgetf_ID(CustomItemsEntity__uget_basicItemData(this))), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(CustomItemsEntity__uget_sqlTypeStrings(this))), DynamicObjectData__sget_NAME()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(CustomItemsEntity__uget_sqlTypeStrings(this))), CustomItemData__sget_PACKAGE()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(CustomItemsEntity__uget_sqlTypeStrings(this))), jgetf_TIMECREATED(EntryData__s_getInstance_0())), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(CustomItemsEntity__uget_sqlTypeStrings(this))), jgetf_LASTMODIFIED(EntryData__s_getInstance_0())), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(CustomItemsEntity__uget_sqlTypeStrings(this))), jgetf_PRIMARY_KEY(CustomItemsEntity__uget_sqlStrings(this))), jgetf_ID(CustomItemsEntity__uget_basicItemData(this))), jgetf_END(CustomItemsEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function CustomItemsEntity__m_createTable_0%(this%)
    Return AbSqlBean__m_createTable_1__hO(this, jm_createTableStatement_0(this))
    Return 0
    Return 0
End Function
Function CustomItemsEntity__m_update_1__pO%(this%, p_updatedValues%)
    Local l_updatedValues%
    l_updatedValues = p_updatedValues
    AbSqlBean__m_updateWhere_3__hSOO(this, jgetf_ID(CustomItemsEntity__uget_basicItemData(this)), jm_get_1__hS(l_updatedValues, jgetf_ID(CustomItemsEntity__uget_basicItemData(this))), l_updatedValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomItemsEntity__m_dropTable_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
; jstr jls_a3862b9ed1e4cb5c "customitems"

