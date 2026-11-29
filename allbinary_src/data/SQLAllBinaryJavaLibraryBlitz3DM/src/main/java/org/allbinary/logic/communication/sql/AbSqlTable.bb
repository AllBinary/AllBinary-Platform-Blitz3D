; jpackage org.allbinary.logic.communication.sql
; jclass AbSqlTable extends AbSqlBasic
; jfield AbSqlTable logUtil tableName METHOD_CREATED_TABLE METHOD_DROP_TABLE TABLE_CREATION_SUCCESS DROPPED_SUCCESS
Global AbSqlTable__sinit% = 0
Function AbSqlTable__clinit%()
    If (AbSqlTable__sinit <> 0) Then
        Return 0
    EndIf
    AbSqlTable__sinit = 1
    AbSqlBasic__clinit()
    Return 0
    Return 0
End Function
Function AbSqlTable__initFields%(this%)
    AbSqlTable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTable__uset_METHOD_CREATED_TABLE(this, jr_str(jls_003227a079bd00aa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTable__uset_METHOD_DROP_TABLE(this, jr_str(jls_79d7b0b7cab4fb88))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTable__uset_TABLE_CREATION_SUCCESS(this, jr_str(jls_71c6d4c41a5d84ce))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTable__uset_DROPPED_SUCCESS(this, jr_str(jls_b413acaf36a80c4a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlTable__init_1%(this%, p_databaseConnectionInfoInterface%)
    Local l_databaseConnectionInfoInterface%
    l_databaseConnectionInfoInterface = p_databaseConnectionInfoInterface
    AbSqlBasic__init_1(this, l_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlTable__initFields(this)
    Return 0
    Return 0
End Function
Function AbSqlTable__new_1%(p_databaseConnectionInfoInterface%)
    Local this%
    AbSqlTable__clinit()
    this = jnew(jcid_AbSqlTable, jsize_AbSqlTable)
    AbSqlTable__init_1(this, p_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbSqlTable__m_setTableName_1__pS%(this%, p_tableName%)
    Local l_tableName%
    l_tableName = p_tableName
    AbSqlTable__uset_tableName(this, l_tableName)
    Return 0
    Return 0
End Function
Function AbSqlTable__m_getTableName_0%(this%)
    Return AbSqlTable__uget_tableName(this)
    Return 0
    Return 0
End Function
Function AbSqlTable__m_createTable_1__pS%(this%, p_data%)
    Local l_data%, jt_0%, l_e%
    l_data = p_data
    Repeat
        jm_executeSQLStatement_1__hS(this, l_data)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbSqlTable__uget_logUtil(this), jr_concat(jr_concat(jr_concat(AbSqlTable__uget_TABLE_CREATION_SUCCESS(this), AbSqlTable__uget_tableName(this)), jr_str(jls_1db73c35146ea9b7)), l_data), this, AbSqlTable__uget_METHOD_CREATED_TABLE(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jr_concat(AbSqlTable__uget_tableName(this), jgetf_CREATE_RETURN(AbSqlTable__uget_sqlStrings(this)))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbSqlTable__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_c9503f238efd8f7a), AbSqlTable__uget_tableName(this)), jr_str(jls_1db73c35146ea9b7)), l_data), this, AbSqlTable__uget_METHOD_CREATED_TABLE(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_concat(jr_concat(jr_str(jls_837605ea68ed45eb), AbSqlTable__uget_tableName(this)), jr_str(jls_df85d15ade12baa6))
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlTable__m_dropTable_0%(this%)
    Local l_sqlStatement%, jt_0%, l_e%
    l_sqlStatement = jr_concat(jgetf_DROP_TABLE(AbSqlTable__uget_sqlStrings(this)), AbSqlTable__uget_tableName(this))
    Repeat
        jm_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbSqlTable__uget_logUtil(this), jr_concat(jr_strOf(AbSqlTable__uget_SUCCESS_SQL_STATEMENT(this)), l_sqlStatement), this, AbSqlTable__uget_METHOD_DROP_TABLE(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jr_concat(AbSqlTable__uget_tableName(this), AbSqlTable__uget_DROPPED_SUCCESS(this))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbSqlTable__uget_logUtil(this), jr_concat(jr_strOf(AbSqlTable__uget_FAILED_SQL_STATEMENT(this)), l_sqlStatement), this, AbSqlTable__uget_METHOD_DROP_TABLE(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_concat(jr_concat(jr_str(jls_f09220326b8598b7), AbSqlTable__uget_tableName(this)), jr_str(jls_df85d15ade12baa6))
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_003227a079bd00aa "createTable()"
; jstr jls_1db73c35146ea9b7 " with statement: "
; jstr jls_71c6d4c41a5d84ce "Table Creation Successful: "
; jstr jls_79d7b0b7cab4fb88 "dropTable()"
; jstr jls_837605ea68ed45eb "Failed to Create "
; jstr jls_b413acaf36a80c4a " Dropped Successfully"
; jstr jls_c9503f238efd8f7a "Table Creation Failed: "
; jstr jls_df85d15ade12baa6 " table."
; jstr jls_f09220326b8598b7 "Failed to Drop "

