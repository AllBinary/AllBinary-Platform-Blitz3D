; jpackage org.allbinary.data.tables.generator
; jclass IdGeneratorEntity extends AbSqlBean implements IdGeneratorEntityInterface
; jfield IdGeneratorEntity logUtil tableName tableData NAME VALUE
Global IdGeneratorEntity__sinit% = 0
Function IdGeneratorEntity__clinit%()
    If (IdGeneratorEntity__sinit <> 0) Then
        Return 0
    EndIf
    IdGeneratorEntity__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function IdGeneratorEntity__initFields%(this%)
    IdGeneratorEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    IdGeneratorEntity__uset_tableName(this, jr_str(jls_240f620cd4da2583))
    If (jexc <> 0) Then
        Return 0
    EndIf
    IdGeneratorEntity__uset_NAME(this, jr_str(jls_ad32e604e17467fc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    IdGeneratorEntity__uset_VALUE(this, jr_str(jls_ecc2e9c313faddb0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IdGeneratorEntity__init_0%(this%)
    AbSqlBean__init_1(this, UserDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    IdGeneratorEntity__initFields(this)
    IdGeneratorEntity__uset_tableData(this, jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_CREATE_TABLE(IdGeneratorEntity__uget_sqlStrings(this))), IdGeneratorEntity__uget_tableName(this)), jgetf_START(IdGeneratorEntity__uget_sqlStrings(this))), IdGeneratorEntity__uget_NAME(this)), jgetf_MAX_CHAR_COLUMN_NOT_NULL(IdGeneratorEntity__uget_sqlTypeStrings(this))), IdGeneratorEntity__uget_VALUE(this)), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(IdGeneratorEntity__uget_sqlTypeStrings(this))), jgetf_PRIMARY_KEY(IdGeneratorEntity__uget_sqlStrings(this))), IdGeneratorEntity__uget_NAME(this)), jgetf_END(IdGeneratorEntity__uget_sqlStrings(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBean__m_setTableName_1__hS(this, IdGeneratorEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IdGeneratorEntity__new_0%()
    Local this%
    IdGeneratorEntity__clinit()
    this = jnew(jcid_IdGeneratorEntity, jsize_IdGeneratorEntity)
    IdGeneratorEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IdGeneratorEntity__m_get_1__pS%(this%, p_name%)
    Local l_name%, l_keysAndValues%, l_hashMap%, l_value%
    l_name = p_name
    l_keysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_keysAndValues, IdGeneratorEntity__uget_NAME(this), l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = AbSqlBean__m_getRow_1__hO(this, l_keysAndValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_compareTo_1__hS((jm_get_1__hS(l_hashMap, IdGeneratorEntity__uget_NAME(this))), l_name) <> 0) Then
        jthrow(Exception__new_1(jr_str(jls_ac65e975e90af341)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_value = jm_get_1__hS(l_hashMap, IdGeneratorEntity__uget_VALUE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Long__s_parseLong_1__hS(l_value)
    Return 0
    Return 0
End Function
Function IdGeneratorEntity__m_insert_1__pO%(this%, p_values%)
    Local l_values%, jt_0%, l_e%
    l_values = p_values
    Repeat
        AbSqlBean__m_insert_1__hO(this, l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOU(IdGeneratorEntity__uget_logUtil(this), jgetf_SUCCESS(IdGeneratorEntity__uget_commonStrings(this)), this, IdGeneratorEntity__uget_INSERT(this))
        If (jexc <> 0) Then
            Exit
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
        jm_put_4__hSOUU(IdGeneratorEntity__uget_logUtil(this), jgetf_FAILURE(IdGeneratorEntity__uget_commonStrings(this)), this, IdGeneratorEntity__uget_INSERT(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IdGeneratorEntity__m_delete_1__pS%(this%, p_value%)
    Local l_value%, jt_0%, l_e%
    l_value = p_value
    Repeat
        AbSqlBean__m_deleteWhere_2__hSS(this, IdGeneratorEntity__uget_NAME(this), l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(IdGeneratorEntity__uget_logUtil(this), jgetf_SUCCESS(IdGeneratorEntity__uget_commonStrings(this)), this, jgetf_delete(IdGeneratorEntity__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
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
        jm_put_4__hSOSU(IdGeneratorEntity__uget_logUtil(this), jgetf_FAILURE(IdGeneratorEntity__uget_commonStrings(this)), this, jgetf_delete(IdGeneratorEntity__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IdGeneratorEntity__m_update_2__pSO%(this%, p_name%, p_value%)
    Local l_name%, l_value%, l_map%
    l_name = p_name
    l_value = p_value
    l_map = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_map, IdGeneratorEntity__uget_NAME(this), l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_map, IdGeneratorEntity__uget_VALUE(this), jm_toString_0(l_value))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_1__hO(this, l_map)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IdGeneratorEntity__m_update_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    AbSqlBean__m_updateWhere_3__hSOO(this, IdGeneratorEntity__uget_NAME(this), jm_get_1__hS(l_hashMap, IdGeneratorEntity__uget_NAME(this)), l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IdGeneratorEntity__m_createTable_0%(this%)
    Local l_returnStr%
    l_returnStr = AbSqlBean__m_createTable_1__hS(this, IdGeneratorEntity__uget_tableData(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_returnStr
    Return 0
    Return 0
End Function
Function IdGeneratorEntity__m_dropTable_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
Function IdGeneratorEntity__m_deleteWhere_2__pSS%(this%, p_key%, p_value%)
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
; jstr jls_240f620cd4da2583 "idgenerator"
; jstr jls_ac65e975e90af341 "results do not match"
; jstr jls_ad32e604e17467fc "NAME"
; jstr jls_ecc2e9c313faddb0 "VALUE"

