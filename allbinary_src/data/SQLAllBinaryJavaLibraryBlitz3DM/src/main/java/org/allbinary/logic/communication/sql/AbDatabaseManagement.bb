; jpackage org.allbinary.logic.communication.sql
; jclass AbDatabaseManagement extends AbSqlBean
; jfield AbDatabaseManagement logUtil commonStrings sqlCommandLog GRANT_ALL DOT_STAR TO AT_LOCALHOST IDENTIFIED_BY WITH_GRANT_OPTION FAILED GET_HOST_NAME METHOD_ADD_USER METHOD_ADD_USERS METHOD_ADD_DB METHOD_ADD_DATABASES METHOD_ADD_TABLES UNABLE_TO_CREATE_USER UNABLE_TO_CREATE_DATABASE UNABLE_TO_CREATE_TABLES ADD_TABLES_RESULTS_LABEL
Global AbDatabaseManagement__sinit% = 0
Function AbDatabaseManagement__clinit%()
    If (AbDatabaseManagement__sinit <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function AbDatabaseManagement__initFields%(this%)
    AbDatabaseManagement__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_sqlCommandLog(this, StringMaker__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_GRANT_ALL(this, jr_str(jls_88941a105bfb130b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_DOT_STAR(this, jr_str(jls_4fd4a56c435d5c26))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_TO(this, jr_str(jls_93152b4b521bace4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_AT_LOCALHOST(this, jr_str(jls_f3602f29df6cdb36))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_IDENTIFIED_BY(this, jr_str(jls_d77a5beb95ab8f3b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_WITH_GRANT_OPTION(this, jr_str(jls_f0a931c15c96d421))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_FAILED(this, jr_str(jls_d7c8c85bf79bbe1b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_GET_HOST_NAME(this, jr_str(jls_ded34d146e3c4d1c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_METHOD_ADD_USER(this, jr_str(jls_2cc531364c948c0c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_METHOD_ADD_USERS(this, jr_str(jls_b602c7ebb1b5851c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_METHOD_ADD_DB(this, jr_str(jls_d11ea35cf68ca9ca))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_METHOD_ADD_DATABASES(this, jr_str(jls_833f229e26b93fa1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_METHOD_ADD_TABLES(this, jr_str(jls_d746a3f8ce231a4a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_UNABLE_TO_CREATE_USER(this, jr_str(jls_faa22aa00dce09fe))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_UNABLE_TO_CREATE_DATABASE(this, jr_str(jls_9b492e00d8708874))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_UNABLE_TO_CREATE_TABLES(this, jr_str(jls_0a0255d2fc454dfd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__uset_ADD_TABLES_RESULTS_LABEL(this, jr_str(jls_7f7fea357075f7d1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbDatabaseManagement__init_1%(this%, p_databaseConnectionInfoInterface%)
    Local l_databaseConnectionInfoInterface%
    l_databaseConnectionInfoInterface = p_databaseConnectionInfoInterface
    AbSqlBean__init_1(this, l_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__initFields(this)
    Return 0
    Return 0
End Function
Function AbDatabaseManagement__new_1%(p_databaseConnectionInfoInterface%)
    Local this%
    AbDatabaseManagement__clinit()
    this = jnew(jcid_AbDatabaseManagement, jsize_AbDatabaseManagement)
    AbDatabaseManagement__init_1(this, p_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbDatabaseManagement__init_b_1%(this%, p_connectionInfo%)
    Local l_connectionInfo%
    l_connectionInfo = p_connectionInfo
    AbSqlBean__init_1(this, l_connectionInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbDatabaseManagement__initFields(this)
    Return 0
    Return 0
End Function
Function AbDatabaseManagement__new_b_1%(p_connectionInfo%)
    Local this%
    AbDatabaseManagement__clinit()
    this = jnew(jcid_AbDatabaseManagement, jsize_AbDatabaseManagement)
    AbDatabaseManagement__init_b_1(this, p_connectionInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbDatabaseManagement__m_getHostName_0%(this%)
    Local l_addr%, jt_0%, l_e%
    Repeat
        l_addr = InetAddress__s_getLocalHost_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_getHostName_0(l_addr)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(AbDatabaseManagement__uget_logUtil(this), AbDatabaseManagement__uget_FAILED(this), this, AbDatabaseManagement__uget_GET_HOST_NAME(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbDatabaseManagement__m_addDbUser_4__pSSSS%(this%, p_hostName%, p_db%, p_userName%, p_password%)
    Local l_hostName%, l_db%, l_userName%, l_password%, l_stringBuffer%, l_sqlStatement%
    l_hostName = p_hostName
    l_db = p_db
    l_userName = p_userName
    l_password = p_password
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, AbDatabaseManagement__uget_GRANT_ALL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_db)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, AbDatabaseManagement__uget_DOT_STAR(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, AbDatabaseManagement__uget_TO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_userName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_hostName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, AbDatabaseManagement__uget_IDENTIFIED_BY(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_password)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, AbDatabaseManagement__uget_WITH_GRANT_OPTION(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sqlStatement = jm_toString_0(l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AbDatabaseManagement__uget_sqlCommandLog(this), l_sqlStatement)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(AbDatabaseManagement__uget_sqlCommandLog(this), jgetf_NEW_LINE(AbDatabaseManagement__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbSqlBean__m_executeSQLStatement_1__hS(this, l_sqlStatement)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function AbDatabaseManagement__m_addDbUser_3__pSSS%(this%, p_db%, p_userName%, p_password%)
    Local l_db%, l_userName%, l_password%, l_hostName%, jt_0%, l_e%
    l_db = p_db
    l_userName = p_userName
    l_password = p_password
    Repeat
        jm_addDbUser_4__hSSSS(this, AbDatabaseManagement__uget_AT_LOCALHOST(this), l_db, l_userName, l_password)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_hostName = jm_getHostName_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_hostName <> 0) Then
            jm_addDbUser_4__hSSSS(this, l_hostName, l_db, l_userName, l_password)
            If (jexc <> 0) Then
                Exit
            EndIf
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
        jm_put_4__hSOSU(AbDatabaseManagement__uget_logUtil(this), jr_concat(AbDatabaseManagement__uget_UNABLE_TO_CREATE_USER(this), l_userName), this, AbDatabaseManagement__uget_METHOD_ADD_USER(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbDatabaseManagement__m_addDb_1__pS%(this%, p_db%)
    Local l_db%, l_sqlStatement%, jt_0%, l_e%
    l_db = p_db
    Repeat
        l_sqlStatement = jr_concat(jgetf_CREATE_DATABASE(AbDatabaseManagement__uget_sqlStrings(this)), l_db)
        jm_append_1__hS(AbDatabaseManagement__uget_sqlCommandLog(this), l_sqlStatement)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(AbDatabaseManagement__uget_sqlCommandLog(this), jgetf_NEW_LINE(AbDatabaseManagement__uget_commonSeps(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_executeSQLStatement_1__hS(this, l_sqlStatement)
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
        jm_put_4__hSOSU(AbDatabaseManagement__uget_logUtil(this), jr_concat(AbDatabaseManagement__uget_UNABLE_TO_CREATE_DATABASE(this), l_db), this, AbDatabaseManagement__uget_METHOD_ADD_DB(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0a0255d2fc454dfd "Unable to Create Tables"
; jstr jls_2cc531364c948c0c "addUser()"
; jstr jls_4fd4a56c435d5c26 ".*"
; jstr jls_7f7fea357075f7d1 "Add Table Results: "
; jstr jls_833f229e26b93fa1 "addDatabases()"
; jstr jls_88941a105bfb130b "GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, DROP, INDEX, ALTER ON "
; jstr jls_93152b4b521bace4 " TO "
; jstr jls_9b492e00d8708874 "Unable to Create Database: "
; jstr jls_b602c7ebb1b5851c "addUsers()"
; jstr jls_d11ea35cf68ca9ca "addDb()"
; jstr jls_d746a3f8ce231a4a "addTables()"
; jstr jls_d77a5beb95ab8f3b " IDENTIFIED BY '"
; jstr jls_d7c8c85bf79bbe1b "Failed"
; jstr jls_ded34d146e3c4d1c "getHostName()"
; jstr jls_f0a931c15c96d421 "' WITH GRANT OPTION"
; jstr jls_f3602f29df6cdb36 "@localhost"
; jstr jls_faa22aa00dce09fe "Unable to Create User: "

