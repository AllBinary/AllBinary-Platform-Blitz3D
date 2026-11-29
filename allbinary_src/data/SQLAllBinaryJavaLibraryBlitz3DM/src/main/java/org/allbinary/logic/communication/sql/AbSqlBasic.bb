; jpackage org.allbinary.logic.communication.sql
; jclass AbSqlBasic extends Object
; jfield AbSqlBasic logUtil sqlConnectionPool databaseConnectionInfoInterface connectAttemptCounter conn stringUtil commonStrings commonSeps stdUtil sqlTypeStrings sqlStrings INSERT UPDATE FAILED_SQL_STATEMENT SUCCESS_SQL_STATEMENT METHOD_EXECUTED_SQL_STATEMENT METHOD_CREATE DATABASE_CREATED_LABEL DATABASE_CREATION_FAILED_LABEL SQL_CONNECTION_FAILED SQL_CONNECTION_RETRYING SQL_CONNECTION_RETRY METHOD_CREATE_CONNECTION METHOD_INITIALIZE LOAD_JDBC_DRIVER_FAILED_LABEL
Global AbSqlBasic__sinit% = 0
Function AbSqlBasic__clinit%()
    If (AbSqlBasic__sinit <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbSqlBasic__initFields%(this%)
    AbSqlBasic__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_sqlConnectionPool(this, SqlConnectionPool__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_stdUtil(this, StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_sqlTypeStrings(this, SqlTypeStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_sqlStrings(this, SqlStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_INSERT(this, jr_str(jls_e0df5f3dfd2650ae))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_UPDATE(this, jr_str(jls_3ac340832f29c115))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_FAILED_SQL_STATEMENT(this, jr_str(jls_3915cc6c1e7b2aa4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_SUCCESS_SQL_STATEMENT(this, jr_str(jls_f295f9be579d3ddb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_METHOD_EXECUTED_SQL_STATEMENT(this, jr_str(jls_1ba1706429a45785))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_METHOD_CREATE(this, jr_str(jls_76ea0bebb3c22822))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_DATABASE_CREATED_LABEL(this, jr_str(jls_023038101002898c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_DATABASE_CREATION_FAILED_LABEL(this, jr_str(jls_83033edbfb5b081a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_SQL_CONNECTION_FAILED(this, jr_str(jls_666257ebfd1f83ea))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_SQL_CONNECTION_RETRYING(this, jr_str(jls_36f8addd1ec0d7a6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_SQL_CONNECTION_RETRY(this, jr_str(jls_cd3742825c5d94b1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_METHOD_CREATE_CONNECTION(this, jr_str(jls_d97037d0e5746e80))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_METHOD_INITIALIZE(this, jr_str(jls_30db597822c6e06c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__uset_LOAD_JDBC_DRIVER_FAILED_LABEL(this, jr_str(jls_2de9dec785e82389))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlBasic__init_1%(this%, p_databaseConnectionInfoInterface%)
    Local l_databaseConnectionInfoInterface%
    l_databaseConnectionInfoInterface = p_databaseConnectionInfoInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBasic__initFields(this)
    AbSqlBasic__uset_databaseConnectionInfoInterface(this, l_databaseConnectionInfoInterface)
    AbSqlBasic__uset_connectAttemptCounter(this, 0)
    AbSqlBasic__uset_conn(this, 0)
    Return 0
    Return 0
End Function
Function AbSqlBasic__new_1%(p_databaseConnectionInfoInterface%)
    Local this%
    AbSqlBasic__clinit()
    this = jnew(jcid_AbSqlBasic, jsize_AbSqlBasic)
    AbSqlBasic__init_1(this, p_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbSqlBasic__m_executeSQLStatement_1__pS%(this%, p_statement%)
    Local l_statement%, l_stmt%, l_rset%, l_tempConnection%, jt_0%, l_e%
    l_statement = p_statement
    Repeat
        jm_initialize_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stmt = jm_createStatement_0(AbSqlBasic__uget_conn(this))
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
        l_tempConnection = AbSqlBasic__uget_conn(this)
        AbSqlBasic__uset_conn(this, 0)
        jm_add_2__hSO(AbSqlBasic__uget_sqlConnectionPool(this), jm_getUrl_0(jm_getDatabaseConnectionInfoInterface_0(this)), l_tempConnection)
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
            jm_put_4__hSOSU(AbSqlBasic__uget_logUtil(this), jr_concat(AbSqlBasic__uget_FAILED_SQL_STATEMENT(this), l_statement), this, AbSqlBasic__uget_METHOD_EXECUTED_SQL_STATEMENT(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_close_0(AbSqlBasic__uget_conn(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        AbSqlBasic__uset_conn(this, 0)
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
Function AbSqlBasic__m_create_1__pS%(this%, p_databaseName%)
    Local l_databaseName%, jt_0%, l_e%
    l_databaseName = p_databaseName
    Repeat
        jm_executeSQLStatement_1__hS(this, jr_concat(jgetf_CREATE_DATABASE(AbSqlBasic__uget_sqlStrings(this)), l_databaseName))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AbSqlBasic__uget_logUtil(this), jr_concat(AbSqlBasic__uget_DATABASE_CREATED_LABEL(this), l_databaseName), this, AbSqlBasic__uget_METHOD_CREATE(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jr_concat(l_databaseName, jgetf_CREATE_RETURN(AbSqlBasic__uget_sqlStrings(this)))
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
            jm_put_4__hSOSU(AbSqlBasic__uget_logUtil(this), jr_concat(AbSqlBasic__uget_DATABASE_CREATION_FAILED_LABEL(this), l_databaseName), this, AbSqlBasic__uget_METHOD_CREATE(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_concat(AbSqlBasic__uget_DATABASE_CREATION_FAILED_LABEL(this), l_databaseName)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbSqlBasic__m_createConnection_0%(this%)
    Local jt_0%, l_se%, jt_1%, l_e%
    Repeat
        AbSqlBasic__uset_conn(this, jm_get_1__hS(AbSqlBasic__uget_sqlConnectionPool(this), jm_getUrl_0(jm_getDatabaseConnectionInfoInterface_0(this))))
        If (jexc <> 0) Then
            Exit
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbSqlBasic__uget_logUtil(this), AbSqlBasic__uget_SQL_CONNECTION_RETRYING(this), this, AbSqlBasic__uget_METHOD_CREATE_CONNECTION(this), l_se)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Repeat
            jm_sleep_1__hI(Thread__s_currentThread_0(), 2000)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (AbSqlBasic__uget_connectAttemptCounter(this) < 10) Then
                AbSqlBasic__uset_connectAttemptCounter(this, (AbSqlBasic__uget_connectAttemptCounter(this) + 1))
                jm_initialize_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Exit
        Forever
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(AbSqlBasic__uget_logUtil(this), jr_concat(AbSqlBasic__uget_SQL_CONNECTION_RETRY(this), jm_getMessage_0(l_se)), this, AbSqlBasic__uget_METHOD_CREATE_CONNECTION(this), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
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
Function AbSqlBasic__m_initialize_0%(this%)
    Local l_loader%, l_jdbcDriverClass%, jt_0%, l_e%, jt_1%, l_se%
    Repeat
        Repeat
            l_loader = jm_getContextClassLoader_0(Thread__s_currentThread_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            l_jdbcDriverClass = jm_loadClass_1__hS(l_loader, jm_getJdbcDriver_0(jm_getDatabaseConnectionInfoInterface_0(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_newInstance_0(l_jdbcDriverClass)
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
                jm_put_4__hSOSU(AbSqlBasic__uget_logUtil(this), jr_concat(AbSqlBasic__uget_LOAD_JDBC_DRIVER_FAILED_LABEL(this), jm_getJdbcDriver_0(jm_getDatabaseConnectionInfoInterface_0(this))), this, AbSqlBasic__uget_METHOD_INITIALIZE(this), l_e)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_createConnection_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_se = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AbSqlBasic__uget_logUtil(this), AbSqlBasic__uget_SQL_CONNECTION_FAILED(this), this, AbSqlBasic__uget_METHOD_INITIALIZE(this), l_se)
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
Function AbSqlBasic__m_getDatabaseConnectionInfoInterface_0%(this%)
    Return AbSqlBasic__uget_databaseConnectionInfoInterface(this)
    Return 0
    Return 0
End Function
Function AbSqlBasic__m_setDatabaseConnectionInfoInterface_1__pO%(this%, p_databaseConnectionInfoInterface%)
    Local l_databaseConnectionInfoInterface%
    l_databaseConnectionInfoInterface = p_databaseConnectionInfoInterface
    AbSqlBasic__uset_databaseConnectionInfoInterface(this, l_databaseConnectionInfoInterface)
    Return 0
    Return 0
End Function
; jstr jls_023038101002898c "Database Created: "
; jstr jls_1ba1706429a45785 "executedSQLStatement"
; jstr jls_2de9dec785e82389 "Load JDBC Driver Failed: "
; jstr jls_30db597822c6e06c "initialize"
; jstr jls_36f8addd1ec0d7a6 "SQL Connection Retrying"
; jstr jls_3915cc6c1e7b2aa4 "Failed~000ASQL Statement: "
; jstr jls_3ac340832f29c115 "update"
; jstr jls_666257ebfd1f83ea "SQL Connection Failed"
; jstr jls_76ea0bebb3c22822 "create"
; jstr jls_83033edbfb5b081a "Database Creation Failed: "
; jstr jls_cd3742825c5d94b1 "SQL Connection Retry"
; jstr jls_d97037d0e5746e80 "createConnection()"
; jstr jls_e0df5f3dfd2650ae "insert"
; jstr jls_f295f9be579d3ddb "Success~000ASQL Statement: "

