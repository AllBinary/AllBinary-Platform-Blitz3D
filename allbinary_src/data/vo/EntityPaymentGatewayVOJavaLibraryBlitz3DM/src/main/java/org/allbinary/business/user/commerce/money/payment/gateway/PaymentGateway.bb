; jpackage org.allbinary.business.user.commerce.money.payment.gateway
; jclass PaymentGateway extends Object implements PaymentGatewayInterface
; jfield PaymentGateway storeName name enable paymentMethod mode testProtocol testServer testPort testPath serverProtocol server serverPort serverPath timeout userName password proxyProtocol proxyServer proxyPort proxyPath proxyUserName proxyPassword proxyTimeout special1 special2 special3 special4 special5 special6 special7 special8 special9 lastModified timeEntered
Global PaymentGateway__sinit% = 0
Function PaymentGateway__clinit%()
    If (PaymentGateway__sinit <> 0) Then
        Return 0
    EndIf
    PaymentGateway__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PaymentGateway__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentGateway__init_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGateway__initFields(this)
    jm_getFormData_1__hO(this, l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGateway__new_1%(p_hashMap%)
    Local this%
    PaymentGateway__clinit()
    this = jnew(jcid_PaymentGateway, jsize_PaymentGateway)
    PaymentGateway__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentGateway__m_getFormData_1__pO%(this%, p_hashMap%)
    Local l_hashMap%, l_stringUtil%, l_empty%
    l_hashMap = p_hashMap
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_empty = jgetf_EMPTY_STRING(l_stringUtil)
    PaymentGateway__uset_storeName(this, jm_get_1__hS(l_hashMap, jm_toString_0(jgetf_NAME(StoreFrontData__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGateway__uset_name(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_NAME())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGateway__uset_enable(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_hashMap, jm_toString_0(jgetf_ENABLE(EntryData__s_getInstance_0())))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGateway__uset_paymentMethod(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentData__sget_METHOD()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGateway__uset_mode(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_MODE()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGateway__uset_testProtocol(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_TESTPROTOCOL()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGateway__uset_testServer(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_TESTSERVER()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGateway__uset_testPort(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_TESTPORT()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGateway__uset_testPath(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_TESTPATH())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_testPath(this) = 0) Then
        PaymentGateway__uset_testPath(this, l_empty)
    EndIf
    PaymentGateway__uset_serverProtocol(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_SERVERPROTOCOL())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_serverProtocol(this) = 0) Then
        PaymentGateway__uset_serverProtocol(this, l_empty)
    EndIf
    PaymentGateway__uset_server(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_SERVER())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_server(this) = 0) Then
        PaymentGateway__uset_server(this, l_empty)
    EndIf
    PaymentGateway__uset_serverPort(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_SERVERPORT())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_serverPort(this) = 0) Then
        PaymentGateway__uset_serverPort(this, l_empty)
    EndIf
    PaymentGateway__uset_serverPath(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_SERVERPATH())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_serverPath(this) = 0) Then
        PaymentGateway__uset_serverPath(this, l_empty)
    EndIf
    PaymentGateway__uset_userName(this, jm_get_1__hS(l_hashMap, jm_toString_0(UserData__sget_USERNAME())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_userName(this) = 0) Then
        PaymentGateway__uset_userName(this, l_empty)
    EndIf
    PaymentGateway__uset_password(this, jm_get_1__hS(l_hashMap, jm_toString_0(UserData__sget_PASSWORD())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_password(this) = 0) Then
        PaymentGateway__uset_password(this, l_empty)
    EndIf
    PaymentGateway__uset_timeout(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_TIMEOUT())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_timeout(this) = 0) Then
        PaymentGateway__uset_timeout(this, l_empty)
    EndIf
    PaymentGateway__uset_proxyProtocol(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_PROXYPROTOCOL())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_proxyProtocol(this) = 0) Then
        PaymentGateway__uset_proxyProtocol(this, l_empty)
    EndIf
    PaymentGateway__uset_proxyServer(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_PROXYSERVER())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_proxyServer(this) = 0) Then
        PaymentGateway__uset_proxyServer(this, l_empty)
    EndIf
    PaymentGateway__uset_proxyPort(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_PROXYPORT())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_proxyPort(this) = 0) Then
        PaymentGateway__uset_proxyPort(this, l_empty)
    EndIf
    PaymentGateway__uset_proxyPath(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_PROXYPATH())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_proxyPath(this) = 0) Then
        PaymentGateway__uset_proxyPath(this, l_empty)
    EndIf
    PaymentGateway__uset_proxyUserName(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_PROXYUSERNAME())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_proxyUserName(this) = 0) Then
        PaymentGateway__uset_proxyUserName(this, l_empty)
    EndIf
    PaymentGateway__uset_proxyPassword(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_PROXYPASSWORD())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_proxyPassword(this) = 0) Then
        PaymentGateway__uset_proxyPassword(this, l_empty)
    EndIf
    PaymentGateway__uset_proxyTimeout(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_PROXYTIMEOUT())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_proxyTimeout(this) = 0) Then
        PaymentGateway__uset_proxyTimeout(this, l_empty)
    EndIf
    PaymentGateway__uset_special1(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL1())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_special1(this) = 0) Then
        PaymentGateway__uset_special1(this, l_empty)
    EndIf
    PaymentGateway__uset_special2(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL2())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_special2(this) = 0) Then
        PaymentGateway__uset_special2(this, l_empty)
    EndIf
    PaymentGateway__uset_special3(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL3())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_special3(this) = 0) Then
        PaymentGateway__uset_special3(this, l_empty)
    EndIf
    PaymentGateway__uset_special4(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL4())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_special4(this) = 0) Then
        PaymentGateway__uset_special4(this, l_empty)
    EndIf
    PaymentGateway__uset_special5(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL5())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_special5(this) = 0) Then
        PaymentGateway__uset_special5(this, l_empty)
    EndIf
    PaymentGateway__uset_special6(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL6())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_special6(this) = 0) Then
        PaymentGateway__uset_special6(this, l_empty)
    EndIf
    PaymentGateway__uset_special7(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL7())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_special7(this) = 0) Then
        PaymentGateway__uset_special7(this, l_empty)
    EndIf
    PaymentGateway__uset_special8(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL8())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_special8(this) = 0) Then
        PaymentGateway__uset_special8(this, l_empty)
    EndIf
    PaymentGateway__uset_special9(this, jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL9())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_special9(this) = 0) Then
        PaymentGateway__uset_special9(this, l_empty)
    EndIf
    PaymentGateway__uset_lastModified(this, jm_get_1__hS(l_hashMap, jm_toString_0(jgetf_LASTMODIFIED(EntryData__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_lastModified(this) = 0) Then
        PaymentGateway__uset_lastModified(this, l_empty)
    EndIf
    PaymentGateway__uset_timeEntered(this, jm_get_1__hS(l_hashMap, jm_toString_0(jgetf_TIMECREATED(EntryData__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentGateway__uget_timeEntered(this) = 0) Then
        PaymentGateway__uset_timeEntered(this, l_empty)
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getStoreName_0%(this%)
    Return PaymentGateway__uget_storeName(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getName_0%(this%)
    Return PaymentGateway__uget_name(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getEnable_0%(this%)
    Return PaymentGateway__uget_enable(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getPaymentMethod_0%(this%)
    Return PaymentGateway__uget_paymentMethod(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getMode_0%(this%)
    Return PaymentGateway__uget_mode(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getTestProtocol_0%(this%)
    Return PaymentGateway__uget_testProtocol(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getTestServer_0%(this%)
    Return PaymentGateway__uget_testServer(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getTestPort_0%(this%)
    Return PaymentGateway__uget_testPort(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getTestPath_0%(this%)
    Return PaymentGateway__uget_testPath(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getServerProtocol_0%(this%)
    Return PaymentGateway__uget_serverProtocol(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getServer_0%(this%)
    Return PaymentGateway__uget_server(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getServerPort_0%(this%)
    Return PaymentGateway__uget_serverPort(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getServerPath_0%(this%)
    Return PaymentGateway__uget_serverPath(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getUserName_0%(this%)
    Return PaymentGateway__uget_userName(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getPassword_0%(this%)
    Return PaymentGateway__uget_password(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getProxyProtocol_0%(this%)
    Return PaymentGateway__uget_proxyProtocol(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getProxyServer_0%(this%)
    Return PaymentGateway__uget_proxyServer(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getProxyPath_0%(this%)
    Return PaymentGateway__uget_proxyPath(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getProxyPort_0%(this%)
    Return PaymentGateway__uget_proxyPort(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getProxyUserName_0%(this%)
    Return PaymentGateway__uget_proxyUserName(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getProxyPassword_0%(this%)
    Return PaymentGateway__uget_proxyPassword(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getTimeout_0%(this%)
    Return PaymentGateway__uget_timeout(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getProxyTimeout_0%(this%)
    Return PaymentGateway__uget_proxyTimeout(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getSpecial1_0%(this%)
    Return PaymentGateway__uget_special1(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getSpecial2_0%(this%)
    Return PaymentGateway__uget_special2(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getSpecial3_0%(this%)
    Return PaymentGateway__uget_special3(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getSpecial4_0%(this%)
    Return PaymentGateway__uget_special4(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getSpecial5_0%(this%)
    Return PaymentGateway__uget_special5(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getSpecial6_0%(this%)
    Return PaymentGateway__uget_special6(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getSpecial7_0%(this%)
    Return PaymentGateway__uget_special7(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getSpecial8_0%(this%)
    Return PaymentGateway__uget_special8(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getSpecial9_0%(this%)
    Return PaymentGateway__uget_special9(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getLastModified_0%(this%)
    Return PaymentGateway__uget_lastModified(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getTimeEntered_0%(this%)
    Return PaymentGateway__uget_timeEntered(this)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setEnable_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_enable(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setStoreName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_storeName(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_name(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setPaymentMethod_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_paymentMethod(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setMode_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_mode(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setTestProtocol_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_testProtocol(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setTestServer_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_testServer(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setTestPort_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_testPort(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setTestPath_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_testPath(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setServerProtocol_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_serverProtocol(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setServer_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_server(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setServerPort_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_serverPort(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setServerPath_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_serverPath(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setTimeout_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_timeout(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setUserName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_userName(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setPassword_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_password(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setProxyProtocol_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_proxyProtocol(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setProxyServer_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_proxyServer(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setProxyPort_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_proxyPort(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setProxyPath_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_proxyPath(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setProxyUserName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_proxyUserName(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setProxyPassword_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_proxyPassword(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setProxyTimeout_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_proxyTimeout(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setSpecial1_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_special1(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setSpecial2_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_special2(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setSpecial3_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_special3(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setSpecial4_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_special4(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setSpecial5_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_special5(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setSpecial6_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_special6(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setSpecial7_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_special7(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setSpecial8_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_special8(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setSpecial9_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_special9(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setLastModified_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_lastModified(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_setTimeEntered_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    PaymentGateway__uset_timeEntered(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_toHashMap_0%(this%)
    Return jm_toHashMap_1__hZ(this, 1)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_toHashMap_1__pZ%(this%, p_isEncrypted%)
    Local l_isEncrypted%, l_paymentGatewayHashMap%, l_superCrypt%
    l_isEncrypted = p_isEncrypted
    l_paymentGatewayHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jgetf_ENABLE(EntryData__s_getInstance_0()), PaymentGateway__uget_enable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(jgetf_NAME(StoreFrontData__s_getInstance_0())), PaymentGateway__uget_storeName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_NAME()), jm_getName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentData__sget_METHOD()), PaymentGateway__uget_paymentMethod(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_MODE()), PaymentGateway__uget_mode(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_TESTPROTOCOL()), PaymentGateway__uget_testProtocol(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_TESTSERVER()), PaymentGateway__uget_testServer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_TESTPORT()), PaymentGateway__uget_testPort(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_TESTPATH()), PaymentGateway__uget_testPath(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SERVERPROTOCOL()), PaymentGateway__uget_serverProtocol(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SERVER()), PaymentGateway__uget_server(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SERVERPORT()), PaymentGateway__uget_serverPort(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SERVERPATH()), PaymentGateway__uget_serverPath(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_isEncrypted <> 0) Then
        l_superCrypt = SuperCrypt__new_1(PaymentGatewayData__sget_CRYPTNUM())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(UserData__sget_USERNAME()), jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_userName(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(UserData__sget_PASSWORD()), jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_password(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(UserData__sget_USERNAME()), PaymentGateway__uget_userName(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(UserData__sget_PASSWORD()), PaymentGateway__uget_password(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_TIMEOUT()), PaymentGateway__uget_timeout(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_PROXYPROTOCOL()), PaymentGateway__uget_proxyProtocol(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_PROXYSERVER()), PaymentGateway__uget_proxyServer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_PROXYPORT()), PaymentGateway__uget_proxyPort(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_PROXYPATH()), PaymentGateway__uget_proxyPath(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_PROXYUSERNAME()), PaymentGateway__uget_proxyUserName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_PROXYPASSWORD()), PaymentGateway__uget_proxyPassword(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_PROXYTIMEOUT()), PaymentGateway__uget_proxyTimeout(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_isEncrypted <> 0) Then
        l_superCrypt = SuperCrypt__new_1(PaymentGatewayData__sget_CRYPTNUM())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL1()), jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special1(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL2()), jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special2(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL3()), jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special3(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL4()), jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special4(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL5()), jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special5(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL6()), jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special6(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL7()), jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special7(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL8()), jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special8(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL1()), PaymentGateway__uget_special1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL2()), PaymentGateway__uget_special2(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL3()), PaymentGateway__uget_special3(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL4()), PaymentGateway__uget_special4(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL5()), PaymentGateway__uget_special5(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL6()), PaymentGateway__uget_special6(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL7()), PaymentGateway__uget_special7(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL8()), PaymentGateway__uget_special8(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL9()), PaymentGateway__uget_special9(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_put_2__hSS(l_paymentGatewayHashMap, jm_toString_0(jgetf_LASTMODIFIED(EntryData__s_getInstance_0())), PaymentGateway__uget_lastModified(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_paymentGatewayHashMap
    Return 0
    Return 0
End Function
Function PaymentGateway__m_toVector_0%(this%)
    Return jm_toVector_1__hZ(this, 1)
    Return 0
    Return 0
End Function
Function PaymentGateway__m_toVector_1__pZ%(this%, p_isEncrypted%)
    Local l_isEncrypted%, l_updateVector%, l_superCrypt%
    l_isEncrypted = p_isEncrypted
    l_updateVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_enable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_storeName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, jm_getName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_paymentMethod(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_mode(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_testProtocol(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_testServer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_testPort(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_testPath(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_serverProtocol(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_server(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_serverPort(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_serverPath(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_isEncrypted <> 0) Then
        l_superCrypt = SuperCrypt__new_1(PaymentGatewayData__sget_CRYPTNUM())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_updateVector, jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_userName(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_updateVector, jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_password(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_add_1__hS(l_updateVector, PaymentGateway__uget_userName(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hS(l_updateVector, PaymentGateway__uget_password(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_timeout(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_proxyProtocol(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_proxyServer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_proxyPort(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_proxyPath(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_proxyUserName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_proxyPassword(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_updateVector, PaymentGateway__uget_proxyTimeout(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_isEncrypted <> 0) Then
        l_superCrypt = SuperCrypt__new_1(PaymentGatewayData__sget_CRYPTNUM())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_updateVector, jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special1(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_updateVector, jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special2(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_updateVector, jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special3(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_updateVector, jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special4(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_updateVector, jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special5(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_updateVector, jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special6(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_updateVector, jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special7(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_updateVector, jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special8(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_updateVector, jm_encrypt_1__hS(l_superCrypt, PaymentGateway__uget_special9(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_add_1__hS(l_updateVector, PaymentGateway__uget_special1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hS(l_updateVector, PaymentGateway__uget_special2(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hS(l_updateVector, PaymentGateway__uget_special3(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hS(l_updateVector, PaymentGateway__uget_special4(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hS(l_updateVector, PaymentGateway__uget_special5(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hS(l_updateVector, PaymentGateway__uget_special6(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hS(l_updateVector, PaymentGateway__uget_special7(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hS(l_updateVector, PaymentGateway__uget_special8(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hS(l_updateVector, PaymentGateway__uget_special9(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_updateVector
    Return 0
    Return 0
End Function
Function PaymentGateway__m_getKey_0%(this%)
    Return PaymentGatewayPrimaryKey__new_2(jm_getStoreName_0(this), jm_getName_0(this))
    Return 0
    Return 0
End Function

