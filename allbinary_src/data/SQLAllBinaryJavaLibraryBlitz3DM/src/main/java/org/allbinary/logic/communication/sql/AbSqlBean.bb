; jpackage org.allbinary.logic.communication.sql
; jclass AbSqlBean extends AbSqlRow
; jfield AbSqlBean logUtil METHOD_GET_FIELD METHOD_IS_SUBSET_OF_ENTRY
Global AbSqlBean__sinit% = 0
Function AbSqlBean__clinit%()
    If (AbSqlBean__sinit <> 0) Then
        Return 0
    EndIf
    AbSqlBean__sinit = 1
    AbSqlRow__clinit()
    Return 0
    Return 0
End Function
Function AbSqlBean__initFields%(this%)
    AbSqlBean__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBean__uset_METHOD_GET_FIELD(this, jr_str(jls_7b94f2fd54b78c52))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBean__uset_METHOD_IS_SUBSET_OF_ENTRY(this, jr_str(jls_35287649dadd3e6c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlBean__init_1%(this%, p_databaseConnectionInfoInterface%)
    Local l_databaseConnectionInfoInterface%
    l_databaseConnectionInfoInterface = p_databaseConnectionInfoInterface
    AbSqlRow__init_1(this, l_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBean__initFields(this)
    Return 0
    Return 0
End Function
Function AbSqlBean__new_1%(p_databaseConnectionInfoInterface%)
    Local this%
    AbSqlBean__clinit()
    this = jnew(jcid_AbSqlBean, jsize_AbSqlBean)
    AbSqlBean__init_1(this, p_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbSqlBean__m_getField_3__pSSS%(this%, p_key%, p_value%, p_requestedField%)
    Local l_key%, l_value%, l_requestedField%, l_stringBuffer%, l_sqlStatement%, l_field%, l_rset%
    Local jt_0%, l_e%
    l_key = p_key
    l_value = p_value
    l_requestedField = p_requestedField
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SELECT(AbSqlBean__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_requestedField)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_FROM(AbSqlBean__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WHERE(AbSqlBean__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUAL_QUOTE(AbSqlBean__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlBean__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sqlStatement = jm_toString_0(l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_field = jgetf_EMPTY_STRING(AbSqlBean__uget_stringUtil(this))
        l_rset = AbSqlBean__u_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_next_0(l_rset) <> 0)
            l_field = jm_getString_1__hS(l_rset, l_requestedField)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jgetf_SQL_STATEMENT_LABEL(AbSqlBean__uget_sqlStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_sqlStatement)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jgetf_FIELD_VALUE(AbSqlBean__uget_sqlStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_field)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(AbSqlBean__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, AbSqlBean__uget_METHOD_GET_FIELD(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return l_field
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 0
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
            jm_put_4__hSOSU(AbSqlBean__uget_logUtil(this), jr_concat(jr_strOf(AbSqlBean__uget_FAILED_SQL_STATEMENT(this)), l_sqlStatement), this, AbSqlBean__uget_METHOD_GET_FIELD(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_concat(jr_strOf(AbSqlBean__uget_FAILED_SQL_STATEMENT(this)), l_sqlStatement)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlBean__m_getField_2__pOS%(this%, p_keysAndValues%, p_requestedField%)
    Local l_keysAndValues%, l_requestedField%, l_stringBuffer%, l_field%, l_set%, l_keyArray%
    Local l_size%, l_key%, l_value%, l_i%, jfirst_N73321%, l_sqlStatement%, l_rset%, jt_0%, l_e%
    l_keysAndValues = p_keysAndValues
    l_requestedField = p_requestedField
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SELECT(AbSqlBean__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_requestedField)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_FROM(AbSqlBean__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WHERE(AbSqlBean__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_field = jgetf_EMPTY_STRING(AbSqlBean__uget_stringUtil(this))
        l_set = jm_keySet_0(l_keysAndValues)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyArray = jm_toArray_0(l_set)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_keyArray)
        l_key = 0
        l_value = 0
        l_i = 0
        jfirst_N73321 = 1
        Repeat
            If (Not jfirst_N73321) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N73321 = 0
            If (Not (l_i < l_size)) Then
                Exit
            EndIf
            l_key = jr_aget(l_keyArray, l_i)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_value = jr_newString1(jm_get_1__hS(l_keysAndValues, l_key))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_key)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_EQUAL_QUOTE(AbSqlBean__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_value)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlBean__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_i < (l_size - 1)) Then
                jm_append_1__hS(l_stringBuffer, jgetf_AND(AbSqlBean__uget_sqlStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_sqlStatement = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rset = AbSqlBean__u_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_next_0(l_rset) <> 0)
            l_field = jm_getString_1__hS(l_rset, l_requestedField)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jgetf_SQL_STATEMENT_LABEL(AbSqlBean__uget_sqlStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_sqlStatement)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jgetf_FIELD_VALUE(AbSqlBean__uget_sqlStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_field)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(AbSqlBean__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, AbSqlBean__uget_METHOD_GET_FIELD(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return l_field
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 0
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_sqlStatement = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbSqlBean__uget_logUtil(this), jr_concat(jr_strOf(AbSqlBean__uget_FAILED_SQL_STATEMENT(this)), l_sqlStatement), this, AbSqlBean__uget_METHOD_GET_FIELD(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_concat(jr_strOf(AbSqlBean__uget_FAILED_SQL_STATEMENT(this)), l_sqlStatement)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlBean__m_isSubsetOfEntry_3__pSSO%(this%, p_key%, p_value%, p_columnsAndValues%)
    Local l_key%, l_value%, l_columnsAndValues%, l_stringBuffer%, l_keyArray%, l_size%, l_i%
    Local jfirst_N74846%, l_sqlStatement%, l_rset%, l_columnName%, l_field%, l_keyArray2%, l_size2%
    Local jfirst_N75537%, jt_0%, l_e%
    l_key = p_key
    l_value = p_value
    l_columnsAndValues = p_columnsAndValues
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SELECT(AbSqlBean__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_keyArray = jm_toArray_0(jm_keySet_0(l_columnsAndValues))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_keyArray)
        jm_append_1__hS(l_stringBuffer, jgetf_SPACE(AbSqlBean__uget_commonSeps(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_i = 0
        jfirst_N74846 = 1
        Repeat
            If (Not jfirst_N74846) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N74846 = 0
            If (Not (l_i < l_size)) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_SPACE(AbSqlBean__uget_commonSeps(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(jr_aget(l_keyArray, l_i)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_FROM(AbSqlBean__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_WHERE(AbSqlBean__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_EQUAL_QUOTE(AbSqlBean__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlBean__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_sqlStatement = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rset = AbSqlBean__u_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_columnName = 0
        l_field = 0
        While (jm_next_0(l_rset) <> 0)
            l_keyArray2 = jm_toArray_0(jm_keySet_0(l_columnsAndValues))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size2 = jr_alen(l_keyArray2)
            l_i = 0
            jfirst_N75537 = 1
            Repeat
                If (Not jfirst_N75537) Then
                    l_i = (l_i + 1)
                EndIf
                jfirst_N75537 = 0
                If (Not (l_i < l_size2)) Then
                    Exit
                EndIf
                l_columnName = jm_toString_0(jr_aget(l_keyArray2, l_i))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_field = jm_toString_0(jm_getObject_1__hS(l_rset, l_columnName))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_compareTo_1__hO(l_field, jm_get_1__hS(l_columnsAndValues, l_columnName)) <> 0) Then
                    Return GLOBALS2__sget_NOTASUBSET()
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getRow_0(l_rset) <> 1) Then
            Return GLOBALS2__sget_NOTASUBSET()
        Else
            Return GLOBALS2__sget_ISASUBSET()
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
        l_sqlStatement = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbSqlBean__uget_logUtil(this), jr_concat(jr_strOf(AbSqlBean__uget_FAILED_SQL_STATEMENT(this)), l_sqlStatement), this, AbSqlBean__uget_METHOD_IS_SUBSET_OF_ENTRY(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_concat(jr_strOf(AbSqlBean__uget_FAILED_SQL_STATEMENT(this)), l_sqlStatement)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_35287649dadd3e6c "isSubsetOfEntry"
; jstr jls_7b94f2fd54b78c52 "getField"

