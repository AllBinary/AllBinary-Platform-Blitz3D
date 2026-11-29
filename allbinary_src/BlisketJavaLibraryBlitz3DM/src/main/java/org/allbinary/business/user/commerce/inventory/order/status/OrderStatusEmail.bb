; jpackage org.allbinary.business.user.commerce.inventory.order.status
; jclass OrderStatusEmail extends Object
; jfield OrderStatusEmail logUtil commonStrings abeClientInformation orderHistory storeFrontInterface user
Global OrderStatusEmail__sinit% = 0
Function OrderStatusEmail__clinit%()
    If (OrderStatusEmail__sinit <> 0) Then
        Return 0
    EndIf
    OrderStatusEmail__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OrderStatusEmail__initFields%(this%)
    OrderStatusEmail__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderStatusEmail__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderStatusEmail__init_2%(this%, p_abeClientInformation%, p_orderHistory%)
    Local l_abeClientInformation%, l_orderHistory%, l_storeName%
    l_abeClientInformation = p_abeClientInformation
    l_orderHistory = p_orderHistory
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderStatusEmail__initFields(this)
    OrderStatusEmail__uset_abeClientInformation(this, l_abeClientInformation)
    OrderStatusEmail__uset_orderHistory(this, l_orderHistory)
    l_storeName = jm_getStoreName_0(l_orderHistory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderStatusEmail__uset_storeFrontInterface(this, StoreFrontFactory__s_getInstance_1__hS(l_storeName))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderStatusEmail__uset_user(this, jm_getUser_1__hS(UserEntityFactory__s_getInstance_0(), jm_getUserName_0(l_orderHistory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderStatusEmail__new_2%(p_abeClientInformation%, p_orderHistory%)
    Local this%
    OrderStatusEmail__clinit()
    this = jnew(jcid_OrderStatusEmail, jsize_OrderStatusEmail)
    OrderStatusEmail__init_2(this, p_abeClientInformation, p_orderHistory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderStatusEmail__m_process_0%(this%)
    jm_notifyStoreAdmin_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_notifyUser_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderStatusEmail__m_notifyStoreAdmin_0%(this%)
    Local l_adminEmailSubject%, l_adminEmailTextBody%, l_adminBasicEmailInfo%, l_storeAdminBasicEmailInfo%
    Local l_storeAdminEmailInfo%, l_adminEmailInfo%, l_userEmailEventNameData%, l_adminUserEmailEventHandler%
    Local l_storeAdminUserEmailEventHandler%, jt_0%, l_e%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(OrderStatusEmail__uget_logUtil(this), jr_str(jls_4e6276145c37c7d2), this, jr_str(jls_003f5ca0ffb2b321))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_adminEmailSubject = jr_concat(jr_concat(jr_str(jls_733154f7eeee6cd4), jm_getStatus_0(OrderStatusEmail__uget_orderHistory(this))), jr_str(jls_99f17bf53d4a8e3e))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_adminEmailTextBody = jr_concat(jr_concat(jr_concat(jr_str(jls_718682d263e2e4f2), jm_getId_0(OrderStatusEmail__uget_orderHistory(this))), jr_str(jls_e293c8e82f1e5a33)), jm_getUserName_0(OrderStatusEmail__uget_user(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_adminBasicEmailInfo = AdminEmailInfo__new_2(l_adminEmailSubject, l_adminEmailTextBody)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeAdminBasicEmailInfo = StoreEmailInfo__new_3(OrderStatusEmail__uget_storeFrontInterface(this), l_adminEmailSubject, l_adminEmailTextBody)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeAdminEmailInfo = EmailInfo__new_1(l_storeAdminBasicEmailInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_adminEmailInfo = EmailInfo__new_1(l_adminBasicEmailInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_userEmailEventNameData = UserEmailEventNameData__s_getInstance_1__hS(jm_getStatus_0(OrderStatusEmail__uget_orderHistory(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_adminUserEmailEventHandler = jm_getInstance_2__hOO(AdminUserEmailEventHandlerSingletons__s_getInstance_0(), OrderStatusEmail__uget_abeClientInformation(this), l_userEmailEventNameData)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeAdminUserEmailEventHandler = jm_getInstance_3__hOOO(StoreAdminUserEmailEventHandlerSingletons__s_getInstance_0(), l_userEmailEventNameData, OrderStatusEmail__uget_abeClientInformation(this), OrderStatusEmail__uget_storeFrontInterface(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_receiveEmailInfo_2__hOO(l_storeAdminUserEmailEventHandler, l_userEmailEventNameData, l_storeAdminEmailInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_receiveEmailInfo_2__hOO(l_adminUserEmailEventHandler, l_userEmailEventNameData, l_adminEmailInfo)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hUOSU(OrderStatusEmail__uget_logUtil(this), jgetf_EXCEPTION(OrderStatusEmail__uget_commonStrings(this)), this, jr_str(jls_5cc59c438af7c433), l_e)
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
Function OrderStatusEmail__m_notifyUser_0%(this%)
    Local l_subject%, l_textBody%, l_basicEmailInfo%, l_emailInfo%, l_userEmailEventNameData%
    Local l_userEmailEventHandler%, jt_0%, l_e%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(OrderStatusEmail__uget_logUtil(this), jr_str(jls_b7349b140e4d7f01), this, jr_str(jls_ea2dc025d9bb2dc3))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_subject = jr_concat(jr_concat(jr_str(jls_733154f7eeee6cd4), jm_getStatus_0(OrderStatusEmail__uget_orderHistory(this))), jr_str(jls_99f17bf53d4a8e3e))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_textBody = jr_concat(jr_concat(jr_concat(jr_str(jls_718682d263e2e4f2), jm_getId_0(OrderStatusEmail__uget_orderHistory(this))), jr_str(jls_e293c8e82f1e5a33)), jm_getUserName_0(OrderStatusEmail__uget_user(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basicEmailInfo = StoreEmailInfo__new_3(OrderStatusEmail__uget_storeFrontInterface(this), l_subject, l_textBody)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_emailInfo = EmailInfo__new_1(l_basicEmailInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_userEmailEventNameData = UserEmailEventNameData__s_getInstance_1__hS(jm_getStatus_0(OrderStatusEmail__uget_orderHistory(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_userEmailEventHandler = jm_getInstance_3__hOOO(UserEmailEventHandlerSingletons__s_getInstance_0(), OrderStatusEmail__uget_abeClientInformation(this), l_userEmailEventNameData, OrderStatusEmail__uget_user(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_receiveEmailInfo_2__hOO(l_userEmailEventHandler, l_userEmailEventNameData, l_emailInfo)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hUOSU(OrderStatusEmail__uget_logUtil(this), jgetf_EXCEPTION(OrderStatusEmail__uget_commonStrings(this)), this, jr_str(jls_d979f8ba892df4a7), l_e)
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
; jstr jls_003f5ca0ffb2b321 "emailStoreAdmin"
; jstr jls_4e6276145c37c7d2 "Order Email"
; jstr jls_5cc59c438af7c433 "emailAdmin"
; jstr jls_718682d263e2e4f2 "Order attempt: "
; jstr jls_733154f7eeee6cd4 "Order "
; jstr jls_99f17bf53d4a8e3e " Attempt"
; jstr jls_b7349b140e4d7f01 "Email User"
; jstr jls_d979f8ba892df4a7 "notifyUser"
; jstr jls_e293c8e82f1e5a33 " Preprocessing by: "
; jstr jls_ea2dc025d9bb2dc3 "notifyUser()"

