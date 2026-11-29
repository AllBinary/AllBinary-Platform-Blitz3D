; jpackage org.allbinary.business.init
; jclass InitSql extends Object
; jfield InitSql stringUtil commonSeps sqlTypeStrings sqlStrings stdUtil INSERT UPDATE databaseConnectionInfoInterface userid password tableName conn useridAndPassword SUCCESS_SQL_STATEMENT FAILED_SQL_STATEMENT INIT_SQL commonStrings EQUAL_QUOTE METHOD_GET_ROW METHOD_UPDATE_WHERE ROW_VALUE_LABEL NO_RESULTS_IN_RESULT_SET INSERT_END
Global InitSql__sinit% = 0
Function InitSql__clinit%()
    If (InitSql__sinit <> 0) Then
        Return 0
    EndIf
    InitSql__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InitSql__initFields%(this%)
    InitSql__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_sqlTypeStrings(this, SqlTypeStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_sqlStrings(this, SqlStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_stdUtil(this, StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_INSERT(this, jr_str(jls_e0df5f3dfd2650ae))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_UPDATE(this, jr_str(jls_3ac340832f29c115))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_SUCCESS_SQL_STATEMENT(this, jr_str(jls_f295f9be579d3ddb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_FAILED_SQL_STATEMENT(this, jr_str(jls_3915cc6c1e7b2aa4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_INIT_SQL(this, jr_str(jls_e4212022cc7aee0f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_EQUAL_QUOTE(this, jr_str(jls_15b400f399c6b999))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_METHOD_GET_ROW(this, jr_str(jls_d21b18ce27fda236))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_METHOD_UPDATE_WHERE(this, jr_str(jls_fccf48a2d7b37c89))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_ROW_VALUE_LABEL(this, jr_str(jls_023f1f751f659cbc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_NO_RESULTS_IN_RESULT_SET(this, jr_str(jls_090da465d10a4602))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__uset_INSERT_END(this, jr_str(jls_0e6e7597cea238ca))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitSql__init_1%(this%, p_databaseConnectionInfoInterface%)
    Local l_databaseConnectionInfoInterface%
    l_databaseConnectionInfoInterface = p_databaseConnectionInfoInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitSql__initFields(this)
    jm_setDatabaseConnectionInfoInterface_1__hO(this, l_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitSql__new_1%(p_databaseConnectionInfoInterface%)
    Local this%
    InitSql__clinit()
    this = jnew(jcid_InitSql, jsize_InitSql)
    InitSql__init_1(this, p_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitSql__m_setTable_1__pS%(this%, p_tableName%)
    Local l_tableName%
    l_tableName = p_tableName
    InitSql__uset_tableName(this, l_tableName)
    Return 0
    Return 0
End Function
Function InitSql__m_setDatabaseConnectionInfoInterface_1__pO%(this%, p_databaseConnectionInfoInterface%)
    Local l_databaseConnectionInfoInterface%
    l_databaseConnectionInfoInterface = p_databaseConnectionInfoInterface
    InitSql__uset_databaseConnectionInfoInterface(this, l_databaseConnectionInfoInterface)
    Return 0
    Return 0
End Function
Function InitSql__m_createTable_1__pS%(this%, p_tableData%)
    Local l_tableData%, l_stringBuffer%, jt_0%, l_e%
    l_tableData = p_tableData
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_60649b4b653b5397))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_tableData)
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSSS(jm_toString_0(l_stringBuffer), InitSql__uget_INIT_SQL(this), jr_str(jls_003227a079bd00aa))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_executeSQLStatement_1__hS(this, l_tableData)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 1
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
            PreLogUtil__s_putOE_4__hSSSU(jgetf_EXCEPTION(InitSql__uget_commonStrings(this)), InitSql__uget_INIT_SQL(this), jr_str(jls_003227a079bd00aa), l_e)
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
Function InitSql__m_dropTable_0%(this%)
    Local l_sqlStatement%, jt_0%, l_e%
    l_sqlStatement = jr_concat(jgetf_DROP_TABLE(InitSql__uget_sqlStrings(this)), InitSql__uget_tableName(this))
    Repeat
        jm_executeSQLStatement_1__hS(this, l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 1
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
            PreLogUtil__s_putOE_4__hSSSU(jgetf_EXCEPTION(InitSql__uget_commonStrings(this)), InitSql__uget_INIT_SQL(this), jr_str(jls_d5219baf30653257), l_e)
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
Function InitSql__m_getRow_1__pO%(this%, p_keysAndValues%)
    Local l_keysAndValues%, l_stringBuffer%, l_result%, l_set%, l_keyArray%, l_size%, l_i%, jfirst_N76551%
    Local l_key%, l_value%, l_sqlStatement%, l_rset%, l_resultSetMetaData%, l_columnCount%, l_index%
    Local jfirst_N77366%, l_columnName%, l_field%, jt_0%, l_e%
    l_keysAndValues = p_keysAndValues
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SELECT_ALL_FROM(InitSql__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, InitSql__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_WHERE(InitSql__uget_sqlStrings(this)))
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
        l_i = 0
        jfirst_N76551 = 1
        Repeat
            If (Not jfirst_N76551) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N76551 = 0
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
            jm_append_1__hS(l_stringBuffer, jgetf_EQUAL_QUOTE(InitSql__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1(l_stringBuffer, jr_strOf(jm_getValue_1__hS(this, l_value)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(InitSql__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_i < (l_size - 1)) Then
                jm_append_1__hS(l_stringBuffer, jgetf_AND(InitSql__uget_sqlStrings(this)))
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
            PreLogUtil__s_put_3__hSSS(jr_concat(jgetf_SQL_STATEMENT_LABEL(InitSql__uget_sqlStrings(this)), l_sqlStatement), InitSql__uget_INIT_SQL(this), InitSql__uget_METHOD_GET_ROW(this))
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
            l_result = jm_createHashMap_0(InitSql__uget_stdUtil(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_columnCount = jm_getColumnCount_0(l_resultSetMetaData)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 1
            jfirst_N77366 = 1
            Repeat
                If (Not jfirst_N77366) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N77366 = 0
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
                PreLogUtil__s_put_3__hSSS(jr_concat(InitSql__uget_ROW_VALUE_LABEL(this), jm_toString_0(l_result)), InitSql__uget_INIT_SQL(this), InitSql__uget_METHOD_GET_ROW(this))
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
            PreLogUtil__s_put_3__hSSS(InitSql__uget_NO_RESULTS_IN_RESULT_SET(this), InitSql__uget_INIT_SQL(this), InitSql__uget_METHOD_GET_ROW(this))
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
            PreLogUtil__s_putOE_4__hSSSU(jr_concat(InitSql__uget_FAILED_SQL_STATEMENT(this), jr_strOf(l_stringBuffer)), InitSql__uget_INIT_SQL(this), InitSql__uget_METHOD_GET_ROW(this), l_e)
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
Function InitSql__m_updateWhere_3__pSSO%(this%, p_key%, p_value%, p_updatedKeyValuePairs%)
    Local l_key%, l_value%, l_updatedKeyValuePairs%, l_stringBuffer%, l_columnArray%, l_size%
    Local l_i%, jfirst_N78372%, l_columnName%, l_columnValue%, l_sqlStatement%, jt_0%, l_e%
    l_key = p_key
    l_value = p_value
    l_updatedKeyValuePairs = p_updatedKeyValuePairs
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_UPDATE(InitSql__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, InitSql__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SET(InitSql__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_columnArray = jm_toArray_0(jm_keySet_0(l_updatedKeyValuePairs))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_columnArray)
        l_i = 0
        jfirst_N78372 = 1
        Repeat
            If (Not jfirst_N78372) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N78372 = 0
            If (Not (l_i < l_size)) Then
                Exit
            EndIf
            l_columnName = jm_toString_0(jr_aget(l_columnArray, l_i))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_SPACE(InitSql__uget_commonSeps(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_columnName)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, InitSql__uget_EQUAL_QUOTE(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_columnValue = jm_get_1__hS(l_updatedKeyValuePairs, l_columnName)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_columnValue = 0) Then
                l_columnValue = jgetf_EMPTY_STRING(InitSql__uget_stringUtil(this))
            Else
            EndIf
            jm_append_1(l_stringBuffer, jr_strOf(jm_getValue_1__hS(this, l_columnValue)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(InitSql__uget_sqlStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_i < (l_size - 1)) Then
                jm_append_1__hS(l_stringBuffer, jgetf_COMMA(InitSql__uget_commonSeps(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_WHERE(InitSql__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_EQUAL_QUOTE(InitSql__uget_sqlStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1(l_stringBuffer, jr_strOf(jm_getValue_1__hS(this, l_value)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_CLOSE_QUOTE(InitSql__uget_sqlStrings(this)))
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
            PreLogUtil__s_put_3__hSSS(jr_concat(InitSql__uget_SUCCESS_SQL_STATEMENT(this), l_sqlStatement), InitSql__uget_INIT_SQL(this), InitSql__uget_METHOD_UPDATE_WHERE(this))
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
            PreLogUtil__s_putOE_4__hSSSU(jr_concat(InitSql__uget_FAILED_SQL_STATEMENT(this), jr_strOf(l_stringBuffer)), InitSql__uget_INIT_SQL(this), InitSql__uget_METHOD_UPDATE_WHERE(this), l_e)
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
Function InitSql__m_insert_1__pO%(this%, p_values%)
    Local l_values%, l_stringBuffer%, l_size%, l_i%, jfirst_N79780%, l_value%, l_sqlStatement%
    Local jt_0%, l_e%
    l_values = p_values
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_INSERT_INTO(InitSql__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, InitSql__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, jgetf_VALUES(InitSql__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_size = jm_size_0(l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_i = 0
        jfirst_N79780 = 1
        Repeat
            If (Not jfirst_N79780) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N79780 = 0
            If (Not (l_i < (l_size - 1))) Then
                Exit
            EndIf
            l_value = jm_getValue_1__hO(this, jm_get_1__hI(l_values, l_i))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_value)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_SINGLE_QUOTE_COMMA_SEP(InitSql__uget_sqlStrings(this)))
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
        jm_append_1__hS(l_stringBuffer, l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, InitSql__uget_INSERT_END(this))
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
            PreLogUtil__s_put_3__hSSS(jr_concat(InitSql__uget_SUCCESS_SQL_STATEMENT(this), l_sqlStatement), InitSql__uget_INIT_SQL(this), InitSql__uget_INSERT(this))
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
            PreLogUtil__s_putOE_4__hSSSU(jr_concat(InitSql__uget_FAILED_SQL_STATEMENT(this), jm_toString_0(l_stringBuffer)), InitSql__uget_INIT_SQL(this), InitSql__uget_INSERT(this), l_e)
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
Function InitSql__m_getValue_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_value) <> 0) Then
        Return jgetf_EMPTY_STRING(InitSql__uget_stringUtil(this))
    Else
        Return l_value
    EndIf
    Return 0
    Return 0
End Function
Function InitSql__m_executeSQLStatement_1__pS%(this%, p_statement%)
    Local l_statement%, l_stmt%, l_rset%, jt_0%, l_e%, jt_1%
    l_statement = p_statement
    Repeat
        If (InitSql__uget_conn(this) = 0) Then
            jm_initialize_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_stmt = jm_createStatement_0(InitSql__uget_conn(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_execute_1__hS(l_stmt, l_statement)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rset = jm_getResultSet_0(l_stmt)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_close_0(l_stmt)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_rset
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_SQLException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            PreLogUtil__s_putOE_4__hSSSU(jgetf_EXCEPTION(InitSql__uget_commonStrings(this)), InitSql__uget_INIT_SQL(this), jr_str(jls_e821a477538f9579), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                PreLogUtil__s_putOE_4__hSSSU(jgetf_EXCEPTION(InitSql__uget_commonStrings(this)), InitSql__uget_INIT_SQL(this), jr_str(jls_e821a477538f9579), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            jthrow(l_e)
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
Function InitSql__m_createConnection_0%(this%)
    Local jt_0%, l_se%
    Repeat
        If (InitSql__uget_useridAndPassword(this) = 1) Then
            InitSql__uset_conn(this, DriverManager__s_getConnection_3__hSSS(jm_getUrl_0(InitSql__uget_databaseConnectionInfoInterface(this)), InitSql__uget_userid(this), InitSql__uget_password(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            InitSql__uset_conn(this, DriverManager__s_getConnection_1__hS(jm_getUrl_0(InitSql__uget_databaseConnectionInfoInterface(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_SQLException))
    EndIf
    If jt_0 Then
        l_se = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSSSU(jgetf_EXCEPTION(InitSql__uget_commonStrings(this)), InitSql__uget_INIT_SQL(this), jr_str(jls_d97037d0e5746e80), l_se)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(l_se)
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
Function InitSql__m_initialize_0%(this%)
    Local l_jdbcDriver%, jt_0%, l_e%, jt_1%, jt_2%, l_se%
    Repeat
        Repeat
            l_jdbcDriver = jm_getJdbcDriver_0(InitSql__uget_databaseConnectionInfoInterface(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            PreLogUtil__s_put_3__hSSS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_5c204c5155438fa1)), jr_classNameOf(InitSql__uget_databaseConnectionInfoInterface(this))), jr_str(jls_43507709cb1d4cc8)), l_jdbcDriver)), InitSql__uget_INIT_SQL(this), jr_str(jls_7e1eb1b920237786))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_newInstance_0(Class__s_forName_1__hS(l_jdbcDriver))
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
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                PreLogUtil__s_putOE_4__hSSSU(jr_concat(jr_str(jls_55dbb21f229cacac), jm_getJdbcDriver_0(InitSql__uget_databaseConnectionInfoInterface(this))), InitSql__uget_INIT_SQL(this), jr_str(jls_7e1eb1b920237786), l_e)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jthrow(l_e)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_1 = (InitSql__uget_userid(this) = 0)
        If jt_1 Then
            jt_1 = (InitSql__uget_password(this) = 0)
        EndIf
        If jt_1 Then
            InitSql__uset_useridAndPassword(this, 1)
        EndIf
        jm_createConnection_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_Exception))
    EndIf
    If jt_2 Then
        l_se = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            PreLogUtil__s_putOE_4__hSSSU(jgetf_EXCEPTION(InitSql__uget_commonStrings(this)), InitSql__uget_INIT_SQL(this), jr_str(jls_7e1eb1b920237786), l_se)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_se)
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
Function InitSql__m_getDatabaseConnectionInfoInterface_0%(this%)
    Return InitSql__uget_databaseConnectionInfoInterface(this)
    Return 0
    Return 0
End Function
; jstr jls_003227a079bd00aa "createTable()"
; jstr jls_023f1f751f659cbc "Row Value: "
; jstr jls_090da465d10a4602 "No Results in ResultSet"
; jstr jls_0e6e7597cea238ca "')"
; jstr jls_15b400f399c6b999 "=~0022"
; jstr jls_3915cc6c1e7b2aa4 "Failed~000ASQL Statement: "
; jstr jls_3ac340832f29c115 "update"
; jstr jls_43507709cb1d4cc8 " Driver: "
; jstr jls_55dbb21f229cacac "LoadDriver Failed: "
; jstr jls_5c204c5155438fa1 "Loading DbConnnectionInfo: "
; jstr jls_60649b4b653b5397 "Creating Table: "
; jstr jls_7e1eb1b920237786 "initialize()"
; jstr jls_d21b18ce27fda236 "getRow()"
; jstr jls_d5219baf30653257 "dropTables()"
; jstr jls_d97037d0e5746e80 "createConnection()"
; jstr jls_e0df5f3dfd2650ae "insert"
; jstr jls_e4212022cc7aee0f "InitSql"
; jstr jls_e821a477538f9579 "executeSQLStatement()"
; jstr jls_f295f9be579d3ddb "Success~000ASQL Statement: "
; jstr jls_fccf48a2d7b37c89 "updateWhere()"

