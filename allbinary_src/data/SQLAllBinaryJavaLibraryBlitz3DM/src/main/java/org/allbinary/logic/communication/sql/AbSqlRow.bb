; jpackage org.allbinary.logic.communication.sql
; jclass AbSqlRow extends AbSqlColumn
; jfield AbSqlRow logUtil EQUAL_QUOTE ESCAPE_QUOTES GET_ROW METHOD_GET_ROW METHOD_GET_ROWS METHOD_GET_ALL_ROWS METHOD_UPDATE_WHERE METHOD_GET_ROWS_WHERE_BETWEEN METHOD_DELETE_WHERE ROW_VALUE_LABEL ROW_VALUES_LABEL NO_RESULTS_IN_RESULT_SET COLUMN_NAME_LABEL INSERT_END
Global AbSqlRow__sinit% = 0
Function AbSqlRow__clinit%()
    If (AbSqlRow__sinit <> 0) Then
        Return 0
    EndIf
    AbSqlRow__sinit = 1
    AbSqlColumn__clinit()
    Return 0
    Return 0
End Function
Function AbSqlRow__initFields%(this%)
    AbSqlRow__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlRow__uset_EQUAL_QUOTE(this, jr_str(jls_15b400f399c6b999))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlRow__uset_ESCAPE_QUOTES(this, jr_str(jls_3bd864034f446da1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlRow__uset_GET_ROW(this, jr_str(jls_023f1f751f659cbc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlRow__uset_METHOD_GET_ROW(this, jr_str(jls_d21b18ce27fda236))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlRow__uset_METHOD_GET_ROWS(this, jr_str(jls_5e597af9c055897c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlRow__uset_METHOD_GET_ALL_ROWS(this, jr_str(jls_2391a3e235a9c4cb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlRow__uset_METHOD_UPDATE_WHERE(this, jr_str(jls_fccf48a2d7b37c89))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlRow__uset_METHOD_GET_ROWS_WHERE_BETWEEN(this, jr_str(jls_f6f383acb2130744))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlRow__uset_METHOD_DELETE_WHERE(this, jr_str(jls_23ada3002afbd7be))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlRow__uset_ROW_VALUE_LABEL(this, jr_str(jls_023f1f751f659cbc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlRow__uset_ROW_VALUES_LABEL(this, jr_str(jls_edcfa741056d9ef4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlRow__uset_NO_RESULTS_IN_RESULT_SET(this, jr_str(jls_090da465d10a4602))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlRow__uset_COLUMN_NAME_LABEL(this, jr_str(jls_68009f7d9fec4faa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlRow__uset_INSERT_END(this, jr_str(jls_0e6e7597cea238ca))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlRow__init_1%(this%, p_databaseConnectionInfoInterface%)
    Local l_databaseConnectionInfoInterface%
    l_databaseConnectionInfoInterface = p_databaseConnectionInfoInterface
    AbSqlColumn__init_1(this, l_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlRow__initFields(this)
    Return 0
    Return 0
End Function
Function AbSqlRow__new_1%(p_databaseConnectionInfoInterface%)
    Local this%
    AbSqlRow__clinit()
    this = jnew(jcid_AbSqlRow, jsize_AbSqlRow)
    AbSqlRow__init_1(this, p_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbSqlRow__m_getValue_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_value) <> 0) Then
        Return jgetf_EMPTY_STRING(AbSqlRow__uget_stringUtil(this))
    Else
        Return l_value
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlRow__m_updateWhere_3__pSSO%(this%, p_key%, p_value%, p_updatedKeyValuePairs%)
    Local l_key%, l_value%, l_updatedKeyValuePairs%, l_stringBuffer%, l_keyArray%, l_size%, l_i%
    Local jfirst_N72687%, l_columnName%, l_columnValue%, l_sqlStatement%, jt_0%, l_e%
    l_key = p_key
    l_value = p_value
    l_updatedKeyValuePairs = p_updatedKeyValuePairs
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_UPDATE(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SET(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_keyArray = jm_toArray_0(jm_keySet_0(l_updatedKeyValuePairs))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_keyArray)
        l_i = 0
        jfirst_N72687 = 1
        Repeat
            If (Not jfirst_N72687) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N72687 = 0
            If (Not (l_i < l_size)) Then
                Exit
            EndIf
            l_columnName = jm_toString_0(jr_aget(l_keyArray, l_i))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_SPACE(AbSqlRow__uget_commonSeps(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_columnName)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, AbSqlRow__uget_EQUAL_QUOTE(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_columnValue = jm_get_1__hS(l_updatedKeyValuePairs, l_columnName)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_columnValue = 0) Then
                l_columnValue = jgetf_EMPTY_STRING(AbSqlRow__uget_stringUtil(this))
            Else
                l_columnValue = jm_all_1__hS(Replace__new_2(jgetf_CLOSE_QUOTE(AbSqlRow__uget_sqlStrings(this)), AbSqlRow__uget_ESCAPE_QUOTES(this)), l_columnValue)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_append_1(l_stringBuffer, jr_strOf(jm_getValue_1__hS(this, l_columnValue)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlRow__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_i < (l_size - 1)) Then
                jm_append_1__hS(l_stringBuffer, jgetf_COMMA(AbSqlRow__uget_commonSeps(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_WHERE(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_EQUAL_QUOTE(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1(l_stringBuffer, jr_strOf(jm_getValue_1__hS(this, l_value)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_sqlStatement = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), jr_concat(jr_strOf(AbSqlRow__uget_SUCCESS_SQL_STATEMENT(this)), l_sqlStatement), this, AbSqlRow__uget_METHOD_UPDATE_WHERE(this))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hUOSU(AbSqlRow__uget_logUtil(this), (AbSqlRow__uget_FAILED_SQL_STATEMENT(this) + l_stringBuffer), this, AbSqlRow__uget_METHOD_UPDATE_WHERE(this), l_e)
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
Function AbSqlRow__m_updateWhere_2__pOO%(this%, p_whereKeyValuePairs%, p_updatedKeyValuePairs%)
    Local l_whereKeyValuePairs%, l_updatedKeyValuePairs%, l_stringBuffer%, l_keyArray%, l_size%
    Local l_i%, jfirst_N74271%, l_columnName%, l_columnValue%, l_set%, l_keyArray2%, l_size2%
    Local jfirst_N75220%, l_key%, l_value%, l_sqlStatement%, jt_0%, l_e%
    l_whereKeyValuePairs = p_whereKeyValuePairs
    l_updatedKeyValuePairs = p_updatedKeyValuePairs
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_UPDATE(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SET(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_keyArray = jm_toArray_0(jm_keySet_0(l_updatedKeyValuePairs))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_keyArray)
        l_i = 0
        jfirst_N74271 = 1
        Repeat
            If (Not jfirst_N74271) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N74271 = 0
            If (Not (l_i < l_size)) Then
                Exit
            EndIf
            l_columnName = jm_toString_0(jr_aget(l_keyArray, l_i))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_SPACE(AbSqlRow__uget_commonSeps(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_columnName)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, AbSqlRow__uget_EQUAL_QUOTE(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), jr_concat(AbSqlRow__uget_COLUMN_NAME_LABEL(this), l_columnName), this, AbSqlRow__uget_METHOD_UPDATE_WHERE(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_columnValue = jm_get_1__hS(l_updatedKeyValuePairs, l_columnName)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_columnValue = 0) Then
                l_columnValue = jgetf_EMPTY_STRING(AbSqlRow__uget_stringUtil(this))
            Else
                l_columnValue = jm_all_1__hS(Replace__new_2(jgetf_CLOSE_QUOTE(AbSqlRow__uget_sqlStrings(this)), AbSqlRow__uget_ESCAPE_QUOTES(this)), l_columnValue)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_append_1(l_stringBuffer, jr_strOf(jm_getValue_1__hS(this, l_columnValue)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlRow__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_i < (l_size - 1)) Then
                jm_append_1__hS(l_stringBuffer, jgetf_COMMA(AbSqlRow__uget_commonSeps(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_WHERE(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_set = jm_keySet_0(l_whereKeyValuePairs)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyArray2 = jm_toArray_0(l_set)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size2 = jr_alen(l_keyArray2)
        l_i = 0
        jfirst_N75220 = 1
        Repeat
            If (Not jfirst_N75220) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N75220 = 0
            If (Not (l_i < l_size2)) Then
                Exit
            EndIf
            l_key = jr_aget(l_keyArray2, l_i)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_value = jm_get_1__hS(l_whereKeyValuePairs, l_key)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_key)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_EQUAL_QUOTE(AbSqlRow__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1(l_stringBuffer, jr_strOf(jm_getValue_1__hS(this, l_value)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlRow__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_i < (l_size2 - 1)) Then
                jm_append_1__hS(l_stringBuffer, jgetf_AND(AbSqlRow__uget_sqlStrings(this)))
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
        jm_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), jr_concat(jr_strOf(AbSqlRow__uget_SUCCESS_SQL_STATEMENT(this)), l_sqlStatement), this, AbSqlRow__uget_METHOD_UPDATE_WHERE(this))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hUOSU(AbSqlRow__uget_logUtil(this), (AbSqlRow__uget_FAILED_SQL_STATEMENT(this) + l_stringBuffer), this, AbSqlRow__uget_METHOD_UPDATE_WHERE(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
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
Function AbSqlRow__m_deleteWhere_2__pSS%(this%, p_key%, p_value%)
    Local l_key%, l_value%, l_stringBuffer%, l_sqlStatement%, jt_0%, l_e%
    l_key = p_key
    l_value = p_value
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DELETE(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_FROM(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WHERE(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_EQUAL_QUOTE(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_sqlStatement = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), jr_concat(jr_strOf(AbSqlRow__uget_SUCCESS_SQL_STATEMENT(this)), l_sqlStatement), this, AbSqlRow__uget_METHOD_DELETE_WHERE(this))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbSqlRow__uget_logUtil(this), jr_concat(jr_strOf(AbSqlRow__uget_FAILED_SQL_STATEMENT(this)), jm_toString_0(l_stringBuffer)), this, AbSqlRow__uget_METHOD_DELETE_WHERE(this), l_e)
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
Function AbSqlRow__m_deleteWhere_1__pO%(this%, p_keysAndValues%)
    Local l_keysAndValues%, l_stringBuffer%, l_set%, l_keyArray%, l_size%, l_i%, jfirst_N77340%
    Local l_key%, l_value%, l_sqlStatement%, jt_0%, l_e%
    l_keysAndValues = p_keysAndValues
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DELETE(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_FROM(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WHERE(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_set = jm_keySet_0(l_keysAndValues)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyArray = jm_toArray_0(l_set)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_keyArray)
        l_i = 0
        jfirst_N77340 = 1
        Repeat
            If (Not jfirst_N77340) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N77340 = 0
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
            jm_append_1__hS(l_stringBuffer, jgetf_EQUAL_QUOTE(AbSqlRow__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1(l_stringBuffer, jr_strOf(jm_getValue_1__hS(this, l_value)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlRow__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_i < (l_size - 1)) Then
                jm_append_1__hS(l_stringBuffer, jgetf_AND(AbSqlRow__uget_sqlStrings(this)))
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
        jm_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), jr_concat(jr_strOf(AbSqlRow__uget_SUCCESS_SQL_STATEMENT(this)), l_sqlStatement), this, AbSqlRow__uget_METHOD_DELETE_WHERE(this))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbSqlRow__uget_logUtil(this), jr_concat(jr_strOf(AbSqlRow__uget_FAILED_SQL_STATEMENT(this)), jm_toString_0(l_stringBuffer)), this, AbSqlRow__uget_METHOD_DELETE_WHERE(this), l_e)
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
Function AbSqlRow__m_insert_1__pO%(this%, p_values%)
    Local l_values%, l_stringBuffer%, l_i%, jfirst_N78403%, l_value%, l_sqlStatement%, jt_0%
    Local l_e%
    l_values = p_values
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_INSERT_INTO(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_VALUES(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_i = 0
        jfirst_N78403 = 1
        Repeat
            If (Not jfirst_N78403) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N78403 = 0
            If (Not (l_i < (jm_size_0(l_values) - 1))) Then
                Exit
            EndIf
            l_value = jm_getValue_1__hO(this, jm_get_1__hI(l_values, l_i))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_value = jm_all_1__hS(Replace__new_2(jgetf_ESCAPE(AbSqlRow__uget_sqlStrings(this)), jgetf_DOUBLE_ESCAPE(AbSqlRow__uget_sqlStrings(this))), l_value)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_value)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_SINGLE_QUOTE_COMMA_SEP(AbSqlRow__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_getValue_1__hO(this, jm_get_1__hI(l_values, (jm_size_0(l_values) - 1)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_all_1__hS(Replace__new_2(jgetf_ESCAPE(AbSqlRow__uget_sqlStrings(this)), jgetf_DOUBLE_ESCAPE(AbSqlRow__uget_sqlStrings(this))), l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, AbSqlRow__uget_INSERT_END(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_sqlStatement = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOU(AbSqlRow__uget_logUtil(this), jr_concat(jr_strOf(AbSqlRow__uget_SUCCESS_SQL_STATEMENT(this)), l_sqlStatement), this, AbSqlRow__uget_INSERT(this))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOUU(AbSqlRow__uget_logUtil(this), jr_concat(jr_strOf(AbSqlRow__uget_FAILED_SQL_STATEMENT(this)), jm_toString_0(l_stringBuffer)), this, AbSqlRow__uget_INSERT(this), l_e)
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
Function AbSqlRow__m_getRow_1__pO%(this%, p_keysAndValues%)
    Local l_keysAndValues%, l_stringBuffer%, l_result%, l_set%, l_keyArray%, l_size%, l_index%
    Local jfirst_N79760%, l_key%, l_value%, l_sqlStatement%, l_rset%, l_resultSetMetaData%, l_columnCount%
    Local jfirst_N80608%, l_columnName%, l_field%, jt_0%, l_e%
    l_keysAndValues = p_keysAndValues
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SELECT_ALL_FROM(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WHERE(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_result = 0
        l_set = jm_keySet_0(l_keysAndValues)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyArray = jm_toArray_0(l_set)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_keyArray)
        l_index = 0
        jfirst_N79760 = 1
        Repeat
            If (Not jfirst_N79760) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N79760 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_key = jr_aget(l_keyArray, l_index)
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
            jm_append_1__hS(l_stringBuffer, jgetf_EQUAL_QUOTE(AbSqlRow__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1(l_stringBuffer, jr_strOf(jm_getValue_1__hS(this, l_value)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlRow__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_index < (l_size - 1)) Then
                jm_append_1__hS(l_stringBuffer, jgetf_AND(AbSqlRow__uget_sqlStrings(this)))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), jr_concat(jgetf_SQL_STATEMENT_LABEL(AbSqlRow__uget_sqlStrings(this)), l_sqlStatement), this, AbSqlRow__uget_METHOD_GET_ROW(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_rset = jm_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_resultSetMetaData = jm_getMetaData_0(l_rset)
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_next_0(l_rset) <> 0)
            l_result = jm_createHashMap_0(AbSqlRow__uget_stdUtil(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_columnCount = jm_getColumnCount_0(l_resultSetMetaData)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 1
            jfirst_N80608 = 1
            Repeat
                If (Not jfirst_N80608) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N80608 = 0
                If (Not (l_index <= l_columnCount)) Then
                    Exit
                EndIf
                l_columnName = jm_getColumnName_1__hI(l_resultSetMetaData, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_field = jm_getString_1__hS(l_rset, l_columnName)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_result, l_columnName, l_field)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), jr_concat(AbSqlRow__uget_ROW_VALUE_LABEL(this), jm_toString_0(l_result)), this, AbSqlRow__uget_METHOD_GET_ROW(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return l_result
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), AbSqlRow__uget_NO_RESULTS_IN_RESULT_SET(this), this, AbSqlRow__uget_METHOD_GET_ROW(this))
            If (jexc <> 0) Then
                Exit
            EndIf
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
            jm_put_4__hUOSU(AbSqlRow__uget_logUtil(this), (AbSqlRow__uget_FAILED_SQL_STATEMENT(this) + l_stringBuffer), this, AbSqlRow__uget_METHOD_GET_ROW(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlRow__m_getRows_1__pO%(this%, p_keysAndValues%)
    Local l_keysAndValues%
    l_keysAndValues = p_keysAndValues
    Return jm_getRows_2__hOS(this, l_keysAndValues, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function AbSqlRow__m_getRows_2__pOS%(this%, p_keysAndValues%, p_more%)
    Local l_keysAndValues%, l_more%, l_stringBuffer%, l_rows%, l_set%, l_keyArray%, l_size%
    Local l_index%, jfirst_N81822%, l_key%, l_value%, l_sqlStatement%, l_rset%, l_resultSetMetaData%
    Local l_result%, l_columnCount%, jfirst_N82725%, l_columnName%, l_field%, l_resultAsString%
    Local jt_0%, l_e%
    l_keysAndValues = p_keysAndValues
    l_more = p_more
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SELECT_ALL_FROM(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WHERE(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_rows = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_set = jm_keySet_0(l_keysAndValues)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyArray = jm_toArray_0(l_set)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_keyArray)
        l_index = 0
        jfirst_N81822 = 1
        Repeat
            If (Not jfirst_N81822) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N81822 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_key = jr_aget(l_keyArray, l_index)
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
            jm_append_1__hS(l_stringBuffer, jgetf_EQUAL_QUOTE(AbSqlRow__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1(l_stringBuffer, jr_strOf(jm_getValue_1__hS(this, l_value)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlRow__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_index < (l_size - 1)) Then
                jm_append_1__hS(l_stringBuffer, jgetf_AND(AbSqlRow__uget_sqlStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), jr_concat(jgetf_SQL_STATEMENT_LABEL(AbSqlRow__uget_sqlStrings(this)), jr_strOf(l_stringBuffer)), this, AbSqlRow__uget_METHOD_GET_ROWS(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_append_1__hS(l_stringBuffer, l_more)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_sqlStatement = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rset = jm_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_resultSetMetaData = jm_getMetaData_0(l_rset)
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_next_0(l_rset) <> 0)
            l_result = jm_createHashMap_0(AbSqlRow__uget_stdUtil(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_columnCount = jm_getColumnCount_0(l_resultSetMetaData)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 1
            jfirst_N82725 = 1
            Repeat
                If (Not jfirst_N82725) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N82725 = 0
                If (Not (l_index <= l_columnCount)) Then
                    Exit
                EndIf
                l_columnName = jm_getColumnName_1__hI(l_resultSetMetaData, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_field = jm_getString_1__hS(l_rset, l_columnName)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_result, l_columnName, l_field)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            l_resultAsString = jm_toString_0(l_result)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), jr_concat(AbSqlRow__uget_GET_ROW(this), l_resultAsString), this, AbSqlRow__uget_METHOD_GET_ROWS(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_add_1__hO(l_rows, l_result)
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_rows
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
            jm_put_4__hUOSU(AbSqlRow__uget_logUtil(this), (AbSqlRow__uget_FAILED_SQL_STATEMENT(this) + l_stringBuffer), this, AbSqlRow__uget_METHOD_GET_ROWS(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlRow__m_getAllRows_0%(this%)
    Local l_stringBuffer%, l_rows%, l_sqlStatement%, l_rset%, l_resultSetMetaData%, l_result%
    Local l_columnCount%, l_index%, jfirst_N84028%, l_columnName%, l_field%, jt_0%, l_e%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SELECT_ALL_FROM(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), jr_concat(jgetf_SQL_STATEMENT_LABEL(AbSqlRow__uget_sqlStrings(this)), jr_strOf(l_stringBuffer)), this, AbSqlRow__uget_METHOD_GET_ALL_ROWS(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_rows = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_sqlStatement = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rset = jm_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_resultSetMetaData = jm_getMetaData_0(l_rset)
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_next_0(l_rset) <> 0)
            l_result = jm_createHashMap_0(AbSqlRow__uget_stdUtil(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_columnCount = jm_getColumnCount_0(l_resultSetMetaData)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 1
            jfirst_N84028 = 1
            Repeat
                If (Not jfirst_N84028) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N84028 = 0
                If (Not (l_index <= l_columnCount)) Then
                    Exit
                EndIf
                l_columnName = jm_getColumnName_1__hI(l_resultSetMetaData, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_field = jm_getString_1__hS(l_rset, l_columnName)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_result, l_columnName, l_field)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), jr_concat(AbSqlRow__uget_ROW_VALUES_LABEL(this), jm_toString_0(l_result)), this, AbSqlRow__uget_METHOD_GET_ALL_ROWS(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_add_1__hO(l_rows, l_result)
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_rows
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
            jm_put_4__hUOSU(AbSqlRow__uget_logUtil(this), (AbSqlRow__uget_FAILED_SQL_STATEMENT(this) + l_stringBuffer), this, AbSqlRow__uget_METHOD_GET_ALL_ROWS(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlRow__m_getRowsWhereBetween_4__pOSSS%(this%, p_whereKeyValuePairs%, p_betweenColumn%, p_smallest%, p_largest%)
    Local l_whereKeyValuePairs%, l_betweenColumn%, l_smallest%, l_largest%, l_stringBuffer%
    Local l_rows%, l_set%, l_key%, l_value%, l_keyArray%, l_size%, l_index%, jfirst_N85087%
    Local l_sqlStatement%, l_rset%, l_resultSetMetaData%, l_result%, l_columnNames%, l_columnCount%
    Local l_columnName%, l_field%, jfirst_N86329%, jt_0%, l_e%
    l_whereKeyValuePairs = p_whereKeyValuePairs
    l_betweenColumn = p_betweenColumn
    l_smallest = p_smallest
    l_largest = p_largest
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SELECT_ALL_FROM(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_rows = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_WHERE(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_set = jm_keySet_0(l_whereKeyValuePairs)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_key = 0
        l_value = 0
        l_keyArray = jm_toArray_0(l_set)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_keyArray)
        l_index = 0
        jfirst_N85087 = 1
        Repeat
            If (Not jfirst_N85087) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N85087 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_key = jr_aget(l_keyArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_value = jm_get_1__hS(l_whereKeyValuePairs, l_key)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_key)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_EQUAL_QUOTE(AbSqlRow__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1(l_stringBuffer, jr_strOf(jm_getValue_1__hS(this, l_value)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlRow__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_AND(AbSqlRow__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_betweenColumn)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_MORE_THAN_QUOTE(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_smallest)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_AND(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_betweenColumn)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_LESS_THAN_QUOTE(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_largest)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_sqlStatement = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), jr_concat(jgetf_SQL_STATEMENT_LABEL(AbSqlRow__uget_sqlStrings(this)), l_sqlStatement), this, AbSqlRow__uget_METHOD_GET_ROWS_WHERE_BETWEEN(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_rset = jm_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_resultSetMetaData = jm_getMetaData_0(l_rset)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = 0
        l_columnNames = 0
        l_columnCount = 0
        l_columnName = 0
        l_field = 0
        While (jm_next_0(l_rset) <> 0)
            l_result = jm_createHashMap_0(AbSqlRow__uget_stdUtil(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_columnNames = BasicArrayListD__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_columnCount = jm_getColumnCount_0(l_resultSetMetaData)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 1
            jfirst_N86329 = 1
            Repeat
                If (Not jfirst_N86329) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N86329 = 0
                If (Not (l_index <= l_columnCount)) Then
                    Exit
                EndIf
                l_columnName = jm_getColumnName_1__hI(l_resultSetMetaData, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_field = jm_getString_1__hS(l_rset, l_columnName)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_result, l_columnName, l_field)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), jr_concat(AbSqlRow__uget_ROW_VALUE_LABEL(this), jm_toString_0(l_result)), this, AbSqlRow__uget_METHOD_GET_ROWS_WHERE_BETWEEN(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_add_1__hO(l_rows, l_result)
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_rows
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
            jm_put_4__hUOSU(AbSqlRow__uget_logUtil(this), (AbSqlRow__uget_FAILED_SQL_STATEMENT(this) + l_stringBuffer), this, AbSqlRow__uget_METHOD_GET_ROWS_WHERE_BETWEEN(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlRow__m_getRowsWhereBetween_3__pSSS%(this%, p_betweenColumn%, p_smallest%, p_largest%)
    Local l_betweenColumn%, l_smallest%, l_largest%, l_stringBuffer%, l_rows%, l_sqlStatement%
    Local l_rset%, l_resultSetMetaData%, l_columnName%, l_field%, l_result%, l_columnNames%
    Local l_columnCount%, l_index%, jfirst_N88110%, jt_0%, l_e%
    l_betweenColumn = p_betweenColumn
    l_smallest = p_smallest
    l_largest = p_largest
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SELECT_ALL_FROM(AbSqlRow__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_getTableName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_rows = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_WHERE(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_betweenColumn)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_MORE_THAN_QUOTE(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_smallest)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_AND(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_betweenColumn)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_LESS_THAN_QUOTE(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_largest)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(AbSqlRow__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_sqlStatement = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), jr_concat(jgetf_SQL_STATEMENT_LABEL(AbSqlRow__uget_sqlStrings(this)), l_sqlStatement), this, AbSqlRow__uget_METHOD_GET_ROWS_WHERE_BETWEEN(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_rset = jm_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_resultSetMetaData = jm_getMetaData_0(l_rset)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_columnName = 0
        l_field = 0
        l_result = 0
        l_columnNames = 0
        l_columnCount = 0
        While (jm_next_0(l_rset) <> 0)
            l_result = jm_createHashMap_0(AbSqlRow__uget_stdUtil(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_columnNames = BasicArrayListD__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_columnCount = jm_getColumnCount_0(l_resultSetMetaData)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 1
            jfirst_N88110 = 1
            Repeat
                If (Not jfirst_N88110) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N88110 = 0
                If (Not (l_index <= l_columnCount)) Then
                    Exit
                EndIf
                l_columnName = jm_getColumnName_1__hI(l_resultSetMetaData, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_field = jm_getString_1__hS(l_rset, l_columnName)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_result, l_columnName, l_field)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AbSqlRow__uget_logUtil(this), jr_concat(AbSqlRow__uget_ROW_VALUE_LABEL(this), jm_toString_0(l_result)), this, AbSqlRow__uget_METHOD_GET_ROWS_WHERE_BETWEEN(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_add_1__hO(l_rows, l_result)
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_rows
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
            jm_put_4__hUOSU(AbSqlRow__uget_logUtil(this), (AbSqlRow__uget_FAILED_SQL_STATEMENT(this) + l_stringBuffer), this, AbSqlRow__uget_METHOD_GET_ROWS_WHERE_BETWEEN(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_023f1f751f659cbc "Row Value: "
; jstr jls_090da465d10a4602 "No Results in ResultSet"
; jstr jls_0e6e7597cea238ca "')"
; jstr jls_15b400f399c6b999 "=~0022"
; jstr jls_2391a3e235a9c4cb "getAllRows()"
; jstr jls_23ada3002afbd7be "deleteWhere()"
; jstr jls_3bd864034f446da1 "\~0022"
; jstr jls_5e597af9c055897c "getRows()"
; jstr jls_68009f7d9fec4faa "columnName: "
; jstr jls_d21b18ce27fda236 "getRow()"
; jstr jls_edcfa741056d9ef4 "Row Values: "
; jstr jls_f6f383acb2130744 "getRowsWhereBetween()"
; jstr jls_fccf48a2d7b37c89 "updateWhere()"

