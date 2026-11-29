; jpackage org.allbinary.business.installer
; jclass InitDbCrypted extends AbDatabaseManagement
; jfield InitDbCrypted logUtil userDbInitInfo inventoryDbInitInfo historyDbInitInfo staticpagesDbInitInfo logDbInitInfo SQL_FILE
Global InitDbCrypted__sinit% = 0
Function InitDbCrypted__clinit%()
    If (InitDbCrypted__sinit <> 0) Then
        Return 0
    EndIf
    InitDbCrypted__sinit = 1
    AbDatabaseManagement__clinit()
    Return 0
    Return 0
End Function
Function InitDbCrypted__initFields%(this%)
    InitDbCrypted__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitDbCrypted__uset_SQL_FILE(this, jr_str(jls_90643fb3b496d49f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitDbCrypted__init_1%(this%, p_databaseConnectionInfoInterface%)
    Local l_databaseConnectionInfoInterface%
    l_databaseConnectionInfoInterface = p_databaseConnectionInfoInterface
    AbDatabaseManagement__init_1(this, l_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitDbCrypted__initFields(this)
    Return 0
    Return 0
End Function
Function InitDbCrypted__new_1%(p_databaseConnectionInfoInterface%)
    Local this%
    InitDbCrypted__clinit()
    this = jnew(jcid_InitDbCrypted, jsize_InitDbCrypted)
    InitDbCrypted__init_1(this, p_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitDbCrypted__m_addUsers_0%(this%)
    Local l_CUSTOMERDB%, l_CUSTOMERDBUSER%, l_CUSTOMERDBPASSWORD%, l_INVENTORYDB%, l_INVENTORYDBUSER%
    Local l_INVENTORYDBPASSWORD%, l_HISTORYDB%, l_HISTORYDBUSER%, l_HISTORYDBPASSWORD%, l_STATICPAGESDB%
    Local l_STATICPAGESDBUSER%, l_STATICPAGESDBPASSWORD%, l_LOGDB%, l_LOGDBUSER%, l_LOGDBPASSWORD%
    Local jt_0%, l_e%
    Repeat
        jm_putF_3__hSOU(InitDbCrypted__uget_logUtil(this), jgetf_START(InitDbCrypted__uget_commonStrings(this)), this, InitDbCrypted__uget_METHOD_ADD_USERS(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        InitDbCrypted__uset_userDbInitInfo(this, UserDbInitInfo__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        InitDbCrypted__uset_inventoryDbInitInfo(this, InventoryDbInitInfo__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        InitDbCrypted__uset_historyDbInitInfo(this, HistoryDbInitInfo__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        InitDbCrypted__uset_staticpagesDbInitInfo(this, StaticPagesDbInitInfo__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        InitDbCrypted__uset_logDbInitInfo(this, LogDbInitInfo__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_CUSTOMERDB = jm_getName_0(InitDbCrypted__uget_userDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_CUSTOMERDBUSER = jm_getUserName_0(InitDbCrypted__uget_userDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_CUSTOMERDBPASSWORD = jm_getPassword_0(InitDbCrypted__uget_userDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_addDbUser_3__hSSS(this, l_CUSTOMERDB, l_CUSTOMERDBUSER, l_CUSTOMERDBPASSWORD) = 0) Then
            jm_putF_3__hSOU(InitDbCrypted__uget_logUtil(this), jr_concat(jr_strOf(InitDbCrypted__uget_UNABLE_TO_CREATE_USER(this)), l_CUSTOMERDBUSER), this, InitDbCrypted__uget_METHOD_ADD_USERS(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        l_INVENTORYDB = jm_getName_0(InitDbCrypted__uget_inventoryDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_INVENTORYDBUSER = jm_getUserName_0(InitDbCrypted__uget_inventoryDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_INVENTORYDBPASSWORD = jm_getPassword_0(InitDbCrypted__uget_inventoryDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_addDbUser_3__hSSS(this, l_INVENTORYDB, l_INVENTORYDBUSER, l_INVENTORYDBPASSWORD) = 0) Then
            jm_putF_3__hSOU(InitDbCrypted__uget_logUtil(this), jr_concat(jr_strOf(InitDbCrypted__uget_UNABLE_TO_CREATE_USER(this)), l_INVENTORYDBUSER), this, InitDbCrypted__uget_METHOD_ADD_USERS(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        l_HISTORYDB = jm_getName_0(InitDbCrypted__uget_historyDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_HISTORYDBUSER = jm_getUserName_0(InitDbCrypted__uget_historyDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_HISTORYDBPASSWORD = jm_getPassword_0(InitDbCrypted__uget_historyDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_addDbUser_3__hSSS(this, l_HISTORYDB, l_HISTORYDBUSER, l_HISTORYDBPASSWORD) = 0) Then
            jm_putF_3__hSOU(InitDbCrypted__uget_logUtil(this), jr_concat(jr_strOf(InitDbCrypted__uget_UNABLE_TO_CREATE_USER(this)), l_HISTORYDBUSER), this, InitDbCrypted__uget_METHOD_ADD_USERS(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        l_STATICPAGESDB = jm_getName_0(InitDbCrypted__uget_staticpagesDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_STATICPAGESDBUSER = jm_getUserName_0(InitDbCrypted__uget_staticpagesDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_STATICPAGESDBPASSWORD = jm_getPassword_0(InitDbCrypted__uget_staticpagesDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_addDbUser_3__hSSS(this, l_STATICPAGESDB, l_STATICPAGESDBUSER, l_STATICPAGESDBPASSWORD) = 0) Then
            jm_putF_3__hSOU(InitDbCrypted__uget_logUtil(this), jr_concat(jr_strOf(InitDbCrypted__uget_UNABLE_TO_CREATE_USER(this)), l_STATICPAGESDBUSER), this, InitDbCrypted__uget_METHOD_ADD_USERS(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        l_LOGDB = jm_getName_0(InitDbCrypted__uget_logDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_LOGDBUSER = jm_getUserName_0(InitDbCrypted__uget_logDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_LOGDBPASSWORD = jm_getPassword_0(InitDbCrypted__uget_logDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_addDbUser_3__hSSS(this, l_LOGDB, l_LOGDBUSER, l_LOGDBPASSWORD) = 0) Then
            jm_putF_3__hSOU(InitDbCrypted__uget_logUtil(this), jr_concat(jr_strOf(InitDbCrypted__uget_UNABLE_TO_CREATE_USER(this)), l_LOGDBUSER), this, InitDbCrypted__uget_METHOD_ADD_USERS(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        jm_putF_3__hSOU(InitDbCrypted__uget_logUtil(this), jgetf_END(InitDbCrypted__uget_commonStrings(this)), this, InitDbCrypted__uget_METHOD_ADD_USERS(this))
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
        jm_put_4__hSOUU(InitDbCrypted__uget_logUtil(this), jgetf_EXCEPTION(InitDbCrypted__uget_commonStrings(this)), this, InitDbCrypted__uget_METHOD_ADD_USERS(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 1
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitDbCrypted__m_addDatabases_0%(this%)
    Local l_CUSTOMERDB%, l_INVENTORYDB%, l_HISTORYDB%, l_STATICPAGESDB%, l_LOGDB%, l_file%, l_idOutData%
    Local jt_0%, l_e%
    Repeat
        jm_putF_3__hSOU(InitDbCrypted__uget_logUtil(this), jgetf_START(InitDbCrypted__uget_commonStrings(this)), this, InitDbCrypted__uget_METHOD_ADD_DATABASES(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        InitDbCrypted__uset_userDbInitInfo(this, UserDbInitInfo__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        InitDbCrypted__uset_inventoryDbInitInfo(this, InventoryDbInitInfo__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        InitDbCrypted__uset_historyDbInitInfo(this, HistoryDbInitInfo__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        InitDbCrypted__uset_staticpagesDbInitInfo(this, StaticPagesDbInitInfo__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        InitDbCrypted__uset_logDbInitInfo(this, LogDbInitInfo__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_CUSTOMERDB = jm_getName_0(InitDbCrypted__uget_userDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_addDb_1__hS(this, l_CUSTOMERDB) = 0) Then
            jm_putF_3__hSOU(InitDbCrypted__uget_logUtil(this), jr_concat(jr_strOf(InitDbCrypted__uget_UNABLE_TO_CREATE_DATABASE(this)), l_CUSTOMERDB), this, InitDbCrypted__uget_METHOD_ADD_DATABASES(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        l_INVENTORYDB = jm_getName_0(InitDbCrypted__uget_inventoryDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_addDb_1__hS(this, l_INVENTORYDB) = 0) Then
            jm_putF_3__hSOU(InitDbCrypted__uget_logUtil(this), jr_concat(jr_strOf(InitDbCrypted__uget_UNABLE_TO_CREATE_DATABASE(this)), l_INVENTORYDB), this, InitDbCrypted__uget_METHOD_ADD_DATABASES(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        l_HISTORYDB = jm_getName_0(InitDbCrypted__uget_historyDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_addDb_1__hS(this, l_HISTORYDB) = 0) Then
            jm_putF_3__hSOU(InitDbCrypted__uget_logUtil(this), jr_concat(jr_strOf(InitDbCrypted__uget_UNABLE_TO_CREATE_DATABASE(this)), l_HISTORYDB), this, InitDbCrypted__uget_METHOD_ADD_DATABASES(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        l_STATICPAGESDB = jm_getName_0(InitDbCrypted__uget_staticpagesDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_addDb_1__hS(this, l_STATICPAGESDB) = 0) Then
            jm_putF_3__hSOU(InitDbCrypted__uget_logUtil(this), jr_concat(jr_strOf(InitDbCrypted__uget_UNABLE_TO_CREATE_DATABASE(this)), l_STATICPAGESDB), this, InitDbCrypted__uget_METHOD_ADD_DATABASES(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        l_LOGDB = jm_getName_0(InitDbCrypted__uget_logDbInitInfo(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_addDb_1__hS(this, l_LOGDB) = 0) Then
            jm_putF_3__hSOU(InitDbCrypted__uget_logUtil(this), jr_concat(jr_strOf(InitDbCrypted__uget_UNABLE_TO_CREATE_DATABASE(this)), l_LOGDB), this, InitDbCrypted__uget_METHOD_ADD_DATABASES(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        l_file = jm_getInstance_1__hS(FileFactory__s_getInstance_0(), InitDbCrypted__uget_SQL_FILE(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_createNewFile_0(l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_idOutData = jm_getInstanceForAbFile_1__hO(DataOutputStreamFactory__s_getInstance_0(), l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_writeBytes_1__hS(l_idOutData, jm_toString_0(InitDbCrypted__uget_sqlCommandLog(this)))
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
        jm_put_4__hSOUU(InitDbCrypted__uget_logUtil(this), jgetf_EXCEPTION(InitDbCrypted__uget_commonStrings(this)), this, InitDbCrypted__uget_METHOD_ADD_DATABASES(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 1
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitDbCrypted__m_addTables_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOU(InitDbCrypted__uget_logUtil(this), jgetf_START(InitDbCrypted__uget_commonStrings(this)), this, InitDbCrypted__uget_METHOD_ADD_TABLES(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(UserEntityFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(jm_getStoreFrontsEntityInstance_0(StoreFrontsEntityFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(jm_getInstance_1__hS(BillingAddressesEntityFactory__s_getInstance_0(), jgetf_EMPTY_STRING(InitDbCrypted__uget_stringUtil(this)))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(jm_getInstance_1__hS(ShippingAddressesEntityFactory__s_getInstance_0(), jgetf_EMPTY_STRING(InitDbCrypted__uget_stringUtil(this)))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(jm_getPaymentEntityInstance_0(PaymentEntityFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(jm_getQuoteRequestEntityInstance_0(QuoteRequestEntityFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(OrderHistoryEntityFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(OrderItemsEntityFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(jm_getTransactionEntityInstance_0(TransactionEntityFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(jm_getTransactionResultEntityInstance_0(TransactionResultEntityFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(PaymentGatewayEntityFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(InitInfoEntity__new_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(jm_getLogTableEntityInstance_0(LogTableEntityFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(jm_getStaticPagesEntityInstance_0(StaticPagesEntityFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_createTable_0(TransformInfoEntityBuilder__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOU(InitDbCrypted__uget_logUtil(this), jr_concat(jr_strOf(InitDbCrypted__uget_ADD_TABLES_RESULTS_LABEL(this)), jm_toString_0(l_stringBuffer)), this, InitDbCrypted__uget_METHOD_ADD_TABLES(this))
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
        jm_put_4__hSOUU(InitDbCrypted__uget_logUtil(this), jgetf_EXCEPTION(InitDbCrypted__uget_commonStrings(this)), this, InitDbCrypted__uget_METHOD_ADD_TABLES(this), l_e)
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
; jstr jls_90643fb3b496d49f "initWeblisket.sql"

