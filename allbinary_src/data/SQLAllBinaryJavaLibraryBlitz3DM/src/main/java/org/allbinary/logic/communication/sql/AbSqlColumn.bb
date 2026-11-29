; jpackage org.allbinary.logic.communication.sql
; jclass AbSqlColumn extends AbSqlTable
; jfield AbSqlColumn logUtil LARGEST_INT_VALUE_IN_COLUMN METHOD_GET_LARGETS_INTEGER_IN_COLUMN METHOD_GET_COLUMN METHOD_GET_COLUMN_WHERE INVALID_RESULT
Global AbSqlColumn__sinit% = 0
Function AbSqlColumn__clinit%()
    If (AbSqlColumn__sinit <> 0) Then
        Return 0
    EndIf
    AbSqlColumn__sinit = 1
    AbSqlTable__clinit()
    Return 0
    Return 0
End Function
Function AbSqlColumn__initFields%(this%)
    AbSqlColumn__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlColumn__uset_LARGEST_INT_VALUE_IN_COLUMN(this, jr_str(jls_8b902b187f234414))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlColumn__uset_METHOD_GET_LARGETS_INTEGER_IN_COLUMN(this, jr_str(jls_e941fe854675dee6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlColumn__uset_METHOD_GET_COLUMN(this, jr_str(jls_cad0d3d86c900cf2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlColumn__uset_METHOD_GET_COLUMN_WHERE(this, jr_str(jls_460c8a9c4628b8aa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlColumn__uset_INVALID_RESULT(this, jr_str(jls_6bb61e3b7bce0931))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlColumn__init_1%(this%, p_databaseConnectionInfoInterface%)
    Local l_databaseConnectionInfoInterface%
    l_databaseConnectionInfoInterface = p_databaseConnectionInfoInterface
    AbSqlTable__init_1(this, l_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlColumn__initFields(this)
    Return 0
    Return 0
End Function
Function AbSqlColumn__new_1%(p_databaseConnectionInfoInterface%)
    Local this%
    AbSqlColumn__clinit()
    this = jnew(jcid_AbSqlColumn, jsize_AbSqlColumn)
    AbSqlColumn__init_1(this, p_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbSqlColumn__m_getLargestIntegerInColumnWhere_3__pSSS%(this%, p_columnName%, p_key%, p_value%)
    Local l_columnName%, l_key%, l_value%, l_stringBuffer%, l_sqlStatement%, l_largest%, l_rset%
    Local l_intValue%, l_largestAsString%, jt_0%, l_e%
    l_columnName = p_columnName
    l_key = p_key
    l_value = p_value
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SELECT(AbSqlColumn__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_columnName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_FROM(AbSqlColumn__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WHERE(AbSqlColumn__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUAL_QUOTE(AbSqlColumn__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlColumn__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sqlStatement = jm_toString_0(l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_largest = 0
        l_rset = AbSqlColumn__u_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_next_0(l_rset) <> 0)
            l_intValue = jm_getInt_1__hS(l_rset, l_columnName)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_intValue > l_largest) Then
                l_largest = l_intValue
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        l_largestAsString = jm_toString_0(Integer__new_1(l_largest))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_SQL_STATEMENT_LABEL(AbSqlColumn__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_sqlStatement)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, AbSqlColumn__uget_LARGEST_INT_VALUE_IN_COLUMN(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_largestAsString)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(AbSqlColumn__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, AbSqlColumn__uget_METHOD_GET_LARGETS_INTEGER_IN_COLUMN(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_largestAsString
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
            jm_put_4__hSOSU(AbSqlColumn__uget_logUtil(this), jr_concat(jr_strOf(AbSqlColumn__uget_FAILED_SQL_STATEMENT(this)), l_sqlStatement), this, AbSqlColumn__uget_METHOD_GET_LARGETS_INTEGER_IN_COLUMN(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return AbSqlColumn__uget_INVALID_RESULT(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlColumn__m_getColumn_1__pS%(this%, p_columnName%)
    Local l_columnName%, l_column%, l_stringBuffer%, l_sqlStatement%, l_rset%, l_field%, jt_0%
    Local l_e%
    l_columnName = p_columnName
    l_column = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SELECT(AbSqlColumn__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_columnName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_FROM(AbSqlColumn__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sqlStatement = jm_toString_0(l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_rset = AbSqlColumn__u_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_next_0(l_rset) <> 0)
            l_field = jm_toString_0(jm_getObject_1__hS(l_rset, l_columnName))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_column, l_field)
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_SQL_STATEMENT_LABEL(AbSqlColumn__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_sqlStatement)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_COLUMN_VALUE(AbSqlColumn__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_column))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(AbSqlColumn__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, AbSqlColumn__uget_METHOD_GET_COLUMN(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_column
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
            jm_put_4__hSOSU(AbSqlColumn__uget_logUtil(this), jr_concat(jr_strOf(AbSqlColumn__uget_FAILED_SQL_STATEMENT(this)), l_sqlStatement), this, AbSqlColumn__uget_METHOD_GET_COLUMN(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_column
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlColumn__m_getColumnWhere_3__pSSS%(this%, p_columnName%, p_key%, p_value%)
    Local l_columnName%, l_key%, l_value%, l_stringBuffer%, l_sqlStatement%, l_column%, l_rset%
    Local l_field%, jt_0%, l_e%
    l_columnName = p_columnName
    l_key = p_key
    l_value = p_value
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SELECT(AbSqlColumn__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_columnName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_FROM(AbSqlColumn__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WHERE(AbSqlColumn__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUAL_QUOTE(AbSqlColumn__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlColumn__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sqlStatement = jm_toString_0(l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_column = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rset = 0
    l_field = 0
    Repeat
        l_rset = AbSqlColumn__u_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_next_0(l_rset) <> 0)
            l_field = jm_toString_0(jm_getObject_1__hS(l_rset, l_columnName))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_column, l_field)
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_SQL_STATEMENT_LABEL(AbSqlColumn__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_sqlStatement)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_COLUMN_VALUE(AbSqlColumn__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_column))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(AbSqlColumn__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, AbSqlColumn__uget_METHOD_GET_COLUMN_WHERE(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_column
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
            jm_put_4__hSOSU(AbSqlColumn__uget_logUtil(this), jr_concat(jr_strOf(AbSqlColumn__uget_FAILED_SQL_STATEMENT(this)), l_sqlStatement), this, AbSqlColumn__uget_METHOD_GET_COLUMN_WHERE(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_column
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_460c8a9c4628b8aa "getColumnWhere"
; jstr jls_6bb61e3b7bce0931 "-1"
; jstr jls_8b902b187f234414 "~000ALargest Int Value in column: "
; jstr jls_cad0d3d86c900cf2 "getColumn"
; jstr jls_e941fe854675dee6 "getLargestIntegerInColumn"

