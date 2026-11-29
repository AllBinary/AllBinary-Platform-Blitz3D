; jpackage org.allbinary.logic.communication.http.request.session
; jclass WeblisketSession extends Object implements WeblisketSessionInterface
; jfield WeblisketSession session
Global WeblisketSession__sinit% = 0
Function WeblisketSession__clinit%()
    If (WeblisketSession__sinit <> 0) Then
        Return 0
    EndIf
    WeblisketSession__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function WeblisketSession__initFields%(this%)
    Return 0
    Return 0
End Function
Function WeblisketSession__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    WeblisketSession__init_b_2(this, l_hashMap, jm_getRequest_0(l_pageContext))
    Return 0
    Return 0
End Function
Function WeblisketSession__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    WeblisketSession__clinit()
    this = jnew(jcid_WeblisketSession, jsize_WeblisketSession)
    WeblisketSession__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WeblisketSession__init_b_2%(this%, p_hashMap%, p_httpServletRequest%)
    Local l_hashMap%, l_httpServletRequest%, l_propertiesHashMap%, l_request%
    l_hashMap = p_hashMap
    l_httpServletRequest = p_httpServletRequest
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeblisketSession__initFields(this)
    l_propertiesHashMap = l_hashMap
    l_request = l_httpServletRequest
    WeblisketSession__uset_session(this, jm_getSession_1__hZ(l_request, 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getStoreName_0(this) = 0) Then
        jm_setStoreName_1__hO(this, jm_get_1__hU(l_propertiesHashMap, jgetf_NAME(StoreFrontData__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketSession__new_b_2%(p_hashMap%, p_httpServletRequest%)
    Local this%
    WeblisketSession__clinit()
    this = jnew(jcid_WeblisketSession, jsize_WeblisketSession)
    WeblisketSession__init_b_2(this, p_hashMap, p_httpServletRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WeblisketSession__m_getId_0%(this%)
    Return jm_getId_0(WeblisketSession__uget_session(this))
    Return 0
    Return 0
End Function
Function WeblisketSession__m_setPassword_1__pS%(this%, p_password%)
    Local l_password%
    l_password = p_password
    jm_setAttribute_2__hSS(WeblisketSession__uget_session(this), UserData__sget_PASSWORD(), l_password)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketSession__m_setUserName_1__pS%(this%, p_userName%)
    Local l_userName%
    l_userName = p_userName
    jm_setAttribute_2__hSS(WeblisketSession__uget_session(this), UserData__sget_USERNAME(), l_userName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketSession__m_setPaymentMethod_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_setAttribute_2__hSS(WeblisketSession__uget_session(this), jm_toString_0(PaymentGatewayData__sget_NAME()), l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketSession__m_setAuthenticated_0%(this%)
    jm_setAttribute_2__hSS(WeblisketSession__uget_session(this), WeblisketSessionData__sget_AUTHENTICATED(), jgetf_TRUE_STRING(BooleanFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketSession__m_setRole_1__pO%(this%, p_aRole%)
    Local l_aRole%
    l_aRole = p_aRole
    jm_setAttribute_2__hSO(WeblisketSession__uget_session(this), jm_toString_0(UserRoleData__sget_NAME()), l_aRole)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketSession__m_setAttempts_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_setAttribute_2__hSO(WeblisketSession__uget_session(this), WeblisketSessionData__sget_ATTEMPTS(), l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketSession__m_setTimeout_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_setAttribute_2__hUS(WeblisketSession__uget_session(this), WeblisketSessionData__sget_TIMEOUT(), l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketSession__m_setStoreName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_setAttribute_2__hUS(WeblisketSession__uget_session(this), jgetf_NAME(StoreFrontData__s_getInstance_0()), l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketSession__m_getWebAppPath_0%(this%)
    Return jm_getAttribute_1__hS(WeblisketSession__uget_session(this), GLOBALS2__sget_WEBAPPPATH())
    Return 0
    Return 0
End Function
Function WeblisketSession__m_getUserName_0%(this%)
    Return jm_getAttribute_1__hS(WeblisketSession__uget_session(this), UserData__sget_USERNAME())
    Return 0
    Return 0
End Function
Function WeblisketSession__m_getPassword_0%(this%)
    Return jm_getAttribute_1__hS(WeblisketSession__uget_session(this), UserData__sget_PASSWORD())
    Return 0
    Return 0
End Function
Function WeblisketSession__m_getPaymentMethod_0%(this%)
    Return jm_getAttribute_1__hS(WeblisketSession__uget_session(this), jm_toString_0(PaymentGatewayData__sget_NAME()))
    Return 0
    Return 0
End Function
Function WeblisketSession__m_getAuthentication_0%(this%)
    Return jm_getAttribute_1__hS(WeblisketSession__uget_session(this), WeblisketSessionData__sget_AUTHENTICATED())
    Return 0
    Return 0
End Function
Function WeblisketSession__m_getAttempts_0%(this%)
    Return jm_getAttribute_1__hS(WeblisketSession__uget_session(this), WeblisketSessionData__sget_ATTEMPTS())
    Return 0
    Return 0
End Function
Function WeblisketSession__m_getTimeout_0%(this%)
    Return jm_getAttribute_1__hU(WeblisketSession__uget_session(this), WeblisketSessionData__sget_TIMEOUT())
    Return 0
    Return 0
End Function
Function WeblisketSession__m_getStoreName_0%(this%)
    Return jm_getAttribute_1__hU(WeblisketSession__uget_session(this), jgetf_NAME(StoreFrontData__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function WeblisketSession__m_getRole_0%(this%)
    Local l_userRole%
    l_userRole = jm_getAttribute_1__hS(WeblisketSession__uget_session(this), jm_toString_0(UserRoleData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_userRole <> 0) Then
        Return UserRoleB__s_getRole_1__hU(jm_getRole_0(jm_getBasicUserRole_0(l_userRole)))
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketSession__m_getOrder_0%(this%)
    Local l_storeFrontInterface%, l_basketName%, l_orderInterface%
    l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hO(jm_getStoreName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basketName = jm_getBasketName_0(l_storeFrontInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_basketName) = 0) Then
        l_orderInterface = jm_getAttribute_1__hS(WeblisketSession__uget_session(this), l_basketName)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_orderInterface = 0) Then
            l_orderInterface = Order__new_1(Basket__new_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_setAttribute_2__hSO(WeblisketSession__uget_session(this), l_basketName, l_orderInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_orderInterface
    Else
        jthrow(Exception__new_1(jr_str(jls_aa4e752d0c135496)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketSession__m_setAuthenticated_1__pZ%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_setAttribute_2__hSS(WeblisketSession__uget_session(this), WeblisketSessionData__sget_AUTHENTICATED(), jgetf_FALSE_STRING(BooleanFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketSession__m_clear_0%(this%)
    jm_removeAttribute_1__hS(WeblisketSession__uget_session(this), WeblisketSessionData__sget_AUTHENTICATED())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAttribute_1__hU(WeblisketSession__uget_session(this), WeblisketSessionData__sget_TIMEOUT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAttribute_1__hS(WeblisketSession__uget_session(this), jm_toString_0(UserRoleData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAttribute_1__hS(WeblisketSession__uget_session(this), UserData__sget_USERNAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketSession__m_getCreationTime_0%(this%)
    Return jm_getCreationTime_0(WeblisketSession__uget_session(this))
    Return 0
    Return 0
End Function
Function WeblisketSession__m_getLastAccessedTime_0%(this%)
    Return jm_getLastAccessedTime_0(WeblisketSession__uget_session(this))
    Return 0
    Return 0
End Function
Function WeblisketSession__m_removeBasket_0%(this%)
    Local l_storeFrontInterface%, l_basketName%
    l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hO(jm_getStoreName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basketName = jm_getBasketName_0(l_storeFrontInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_basketName) = 0) Then
        jm_removeAttribute_1__hS(WeblisketSession__uget_session(this), l_basketName)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_aa4e752d0c135496 "Basket Name Not Found"

