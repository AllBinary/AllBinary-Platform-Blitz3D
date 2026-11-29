; jpackage admin.taghelpers
; jclass QuoteHelper extends BasicTable
; jfield QuoteHelper logUtil abeClientInformation weblisketSession storeFrontInterface portion
Global QuoteHelper__sinit% = 0
Function QuoteHelper__clinit%()
    If (QuoteHelper__sinit <> 0) Then
        Return 0
    EndIf
    QuoteHelper__sinit = 1
    BasicTable__clinit()
    Return 0
    Return 0
End Function
Function QuoteHelper__initFields%(this%)
    QuoteHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteHelper__uset_abeClientInformation(this, ServiceClientInformationInterfaceFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%, l_storeName%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    BasicTable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteHelper__initFields(this)
    l_storeName = jm_get_1__hS(l_hashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_storeName <> 0) Then
        QuoteHelper__uset_storeFrontInterface(this, StoreFrontFactory__s_getInstance_1__hS(l_storeName))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        QuoteHelper__uset_storeFrontInterface(this, StoreFront__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    QuoteHelper__uset_weblisketSession(this, WeblisketSession__new_2(l_hashMap, l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteHelper__uset_portion(this, Portion__new_1(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    QuoteHelper__clinit()
    this = jnew(jcid_QuoteHelper, jsize_QuoteHelper)
    QuoteHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function QuoteHelper__m_emailUser_1__pO%(this%, p_quoteRequest%)
    Local l_quoteRequest%, l_user%, l_userEmailSubject%, l_stringBuffer%, l_userEmailTextBody%
    Local l_basicEmailInfo%, l_emailInfo%, l_userEmailEventHandler%
    l_quoteRequest = p_quoteRequest
    l_user = jm_getUser_1__hS(UserEntityFactory__s_getInstance_0(), jm_getUserName_0(l_quoteRequest))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userEmailSubject = jr_str(jls_649da2f5256bfbca)
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_bcf9664592b35ff4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_329fbe09fcf87dc6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_ed0076d0b2fd3143))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userEmailTextBody = jm_toString_0(l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicEmailInfo = StoreEmailInfo__new_3(QuoteHelper__uget_storeFrontInterface(this), l_userEmailSubject, l_userEmailTextBody)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_emailInfo = EmailInfo__new_1(l_basicEmailInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userEmailEventHandler = jm_getInstance_3__hOUO(UserEmailEventHandlerSingletons__s_getInstance_0(), QuoteHelper__uget_abeClientInformation(this), UserEmailEventNameData__sget_QUOTEREQUEST(), l_user)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_receiveEmailInfo_2__hUO(l_userEmailEventHandler, UserEmailEventNameData__sget_QUOTEREQUEST(), l_emailInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteHelper__m_emailAdmins_1__pO%(this%, p_quoteRequest%)
    Local l_quoteRequest%, l_adminEmailSubject%, l_stringBuffer%, l_adminEmailTextBody%, l_basicEmailInfo%
    Local l_emailInfo%, l_storeAdminUserEmailEventHandler%, l_adminUserEmailEventHandler%
    l_quoteRequest = p_quoteRequest
    l_adminEmailSubject = jr_str(jls_a5e7290a6165ced9)
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_4064d0074b9e66be))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getUserName_0(l_quoteRequest))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_70327e8a74fce987))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getProjectInfo_0(l_quoteRequest))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_0e7c3e6def4d027f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getUserComments_0(l_quoteRequest))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_642f368cad88d0f9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getBudget_0(l_quoteRequest))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_15ba898c1ed00cb0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getTimeFrame_0(l_quoteRequest))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_b2720a8947dd45eb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getComments_0(l_quoteRequest))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_adminEmailTextBody = jm_toString_0(l_stringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicEmailInfo = StoreEmailInfo__new_3(QuoteHelper__uget_storeFrontInterface(this), l_adminEmailSubject, l_adminEmailTextBody)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_emailInfo = EmailInfo__new_1(l_basicEmailInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeAdminUserEmailEventHandler = jm_getInstance_2__hOU(AdminUserEmailEventHandlerSingletons__s_getInstance_0(), QuoteHelper__uget_abeClientInformation(this), UserEmailEventNameData__sget_QUOTEREQUEST())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_adminUserEmailEventHandler = jm_getInstance_3__hUOO(StoreAdminUserEmailEventHandlerSingletons__s_getInstance_0(), UserEmailEventNameData__sget_QUOTEREQUEST(), QuoteHelper__uget_abeClientInformation(this), QuoteHelper__uget_storeFrontInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_receiveEmailInfo_2__hUO(l_storeAdminUserEmailEventHandler, UserEmailEventNameData__sget_QUOTEREQUEST(), l_emailInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_receiveEmailInfo_2__hUO(l_adminUserEmailEventHandler, UserEmailEventNameData__sget_QUOTEREQUEST(), l_emailInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteHelper__m_email_0%(this%)
    Local l_quoteRequestEntity%, l_userName%, l_vector%, l_id%, l_size%, l_index%, jfirst_N79497%
    Local l_nextId%, l_quoteRequest%, jt_0%, l_e%
    Repeat
        l_quoteRequestEntity = jm_getQuoteRequestEntityInstance_0(QuoteRequestEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_userName = jm_getUserName_0(QuoteHelper__uget_weblisketSession(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_vector = jm_getIds_1__hS(l_quoteRequestEntity, l_userName)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_id = 0
        l_size = jm_size_0(l_vector)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N79497 = 1
        Repeat
            If (Not jfirst_N79497) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N79497 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_nextId = jm_intValue_0((jm_get_1__hI(l_vector, l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_id < l_nextId) Then
                l_id = l_nextId
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_quoteRequest = jm_get_2__hSI(l_quoteRequestEntity, l_userName, l_id)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_quoteRequest <> 0) Then
            jm_emailUser_1__hO(this, l_quoteRequest)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_emailAdmins_1__hO(this, l_quoteRequest)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return jr_str(jls_7ec5253df6a55ac0)
        Else
            jthrow(Exception__new_1(jr_str(jls_1ba73dead3643638)))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(QuoteHelper__uget_logUtil(this), jgetf_FAILURE(QuoteHelper__uget_commonStrings(this)), this, jr_str(jls_0c83f57c786a0b4a), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_3197019b2342c813)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteHelper__m_drop_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jm_dropTable_0(jm_getQuoteRequestEntityInstance_0(QuoteRequestEntityFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(QuoteHelper__uget_logUtil(this), l_success, this, jgetf_DROP(QuoteHelper__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_cca27cb1e77527e5)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hUOSU(QuoteHelper__uget_logUtil(this), jgetf_EXCEPTION(QuoteHelper__uget_commonStrings(this)), this, jgetf_DROP(QuoteHelper__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteHelper__m_create_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jm_createTable_0(jm_getQuoteRequestEntityInstance_0(QuoteRequestEntityFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(QuoteHelper__uget_logUtil(this), l_success, this, jr_str(jls_21140cdbfc5adac0))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_fb5983653b98d701)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hUOSU(QuoteHelper__uget_logUtil(this), jgetf_EXCEPTION(QuoteHelper__uget_commonStrings(this)), this, jr_str(jls_21140cdbfc5adac0), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteHelper__m_restore_0%(this%)
    Local l_success%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_6f3446d8579a0665)
        l_result = jm_restoreTable_2__hUO(AbSqlTableUtil__s_getInstance_0(), jm_getQuoteRequestEntityInstance_0(QuoteRequestEntityFactory__s_getInstance_0()), QuoteHelper__uget_portion(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(QuoteHelper__uget_logUtil(this), l_success, this, jr_str(jls_e5c460137a981b96))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_cebbb7bd2c2a91d0)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hUOSU(QuoteHelper__uget_logUtil(this), jgetf_EXCEPTION(QuoteHelper__uget_commonStrings(this)), this, jr_str(jls_e5c460137a981b96), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteHelper__m_backup_0%(this%)
    Local l_success%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_6f3446d8579a0665)
        l_result = jm_backupTable_1__hU(AbSqlTableUtil__s_getInstance_0(), jm_getQuoteRequestEntityInstance_0(QuoteRequestEntityFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(QuoteHelper__uget_logUtil(this), l_success, this, jr_str(jls_a1996b8bdb39c650))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_ab33fe29ae5af91d)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hUOSU(QuoteHelper__uget_logUtil(this), jgetf_EXCEPTION(QuoteHelper__uget_commonStrings(this)), this, jr_str(jls_a1996b8bdb39c650), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0c83f57c786a0b4a "email"
; jstr jls_0e7c3e6def4d027f "~000AUser Comments: ~000A"
; jstr jls_15ba898c1ed00cb0 "~000ATime Frame: ~000A"
; jstr jls_1ba73dead3643638 "No Quote Request"
; jstr jls_21140cdbfc5adac0 "create()"
; jstr jls_3197019b2342c813 "Thank You For Your Business.<p>"
; jstr jls_329fbe09fcf87dc6 "We usually respond to quote request within 24 hours."
; jstr jls_4064d0074b9e66be "~000AUserName: "
; jstr jls_642f368cad88d0f9 "~000ABudget: ~000A"
; jstr jls_649da2f5256bfbca "Quote Request Receipt"
; jstr jls_6f3446d8579a0665 "Restore Successful"
; jstr jls_70327e8a74fce987 "~000AProject Info: ~000A"
; jstr jls_7ec5253df6a55ac0 "Thank You For Your Business.<p/>"
; jstr jls_a1996b8bdb39c650 "backup()"
; jstr jls_a5e7290a6165ced9 "Quote Request"
; jstr jls_ab33fe29ae5af91d "Failed to make backup"
; jstr jls_b2720a8947dd45eb "~000AComments: ~000A"
; jstr jls_bcf9664592b35ff4 "This is just a verification email. "
; jstr jls_cca27cb1e77527e5 "Failed to drop QuoteRequest table"
; jstr jls_cebbb7bd2c2a91d0 "Failed to restore backup"
; jstr jls_e5c460137a981b96 "restore()"
; jstr jls_ed0076d0b2fd3143 "~000A~000AThank You For Your Business."
; jstr jls_fb5983653b98d701 "Failed to create new QuoteRequest table"

