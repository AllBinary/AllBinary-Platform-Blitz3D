; jpackage org.allbinary.logic.communication.http.request.session
; jclass BasicWeblisketSession extends Object
; jfield BasicWeblisketSession session pageContext
Global BasicWeblisketSession__sinit% = 0
Function BasicWeblisketSession__clinit%()
    If (BasicWeblisketSession__sinit <> 0) Then
        Return 0
    EndIf
    BasicWeblisketSession__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__init_1%(this%, p_pageContext%)
    Local l_pageContext%, l_request%
    l_pageContext = p_pageContext
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWeblisketSession__initFields(this)
    BasicWeblisketSession__uset_pageContext(this, l_pageContext)
    l_request = jm_getRequest_0(l_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicWeblisketSession__uset_session(this, jm_getSession_1__hZ(l_request, 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__new_1%(p_pageContext%)
    Local this%
    BasicWeblisketSession__clinit()
    this = jnew(jcid_BasicWeblisketSession, jsize_BasicWeblisketSession)
    BasicWeblisketSession__init_1(this, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicWeblisketSession__m_setRole_1__pO%(this%, p_aRole%)
    Local l_aRole%
    l_aRole = p_aRole
    jm_setAttribute_2__hSO(BasicWeblisketSession__uget_session(this), jm_toString_0(BasicUserRoleData__sget_NAME()), l_aRole)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_getRole_0%(this%)
    Return jm_getAttribute_1__hS(BasicWeblisketSession__uget_session(this), jm_toString_0(BasicUserRoleData__sget_NAME()))
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_setPassword_1__pS%(this%, p_password%)
    Local l_password%
    l_password = p_password
    jm_setAttribute_2__hSS(BasicWeblisketSession__uget_session(this), UserData__sget_PASSWORD(), l_password)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_setUserName_1__pS%(this%, p_userName%)
    Local l_userName%
    l_userName = p_userName
    jm_setAttribute_2__hSS(BasicWeblisketSession__uget_session(this), UserData__sget_USERNAME(), l_userName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_setPaymentMethod_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_setAttribute_2__hSS(BasicWeblisketSession__uget_session(this), jm_toString_0(PaymentGatewayData__sget_NAME()), l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_setAuthenticated_0%(this%)
    jm_setAttribute_2__hSS(BasicWeblisketSession__uget_session(this), WeblisketSessionData__sget_AUTHENTICATED(), jgetf_TRUE_STRING(BooleanFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_setAttempts_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_setAttribute_2__hSO(BasicWeblisketSession__uget_session(this), WeblisketSessionData__sget_ATTEMPTS(), l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_setTimeout_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_setAttribute_2__hUS(BasicWeblisketSession__uget_session(this), WeblisketSessionData__sget_TIMEOUT(), l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_setStoreName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_setAttribute_2__hSS(BasicWeblisketSession__uget_session(this), jgetf_NAME(StoreFrontData__s_getInstance_0()), l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_getWebAppPath_0%(this%)
    Return jm_getAttribute_1__hS(BasicWeblisketSession__uget_session(this), GLOBALS2__sget_WEBAPPPATH())
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_getUserName_0%(this%)
    Return jm_getAttribute_1__hS(BasicWeblisketSession__uget_session(this), UserData__sget_USERNAME())
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_getPassword_0%(this%)
    Return jm_getAttribute_1__hS(BasicWeblisketSession__uget_session(this), UserData__sget_PASSWORD())
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_getPaymentMethod_0%(this%)
    Return jm_getAttribute_1__hS(BasicWeblisketSession__uget_session(this), jm_toString_0(PaymentGatewayData__sget_NAME()))
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_getAuthentication_0%(this%)
    Return jm_getAttribute_1__hS(BasicWeblisketSession__uget_session(this), WeblisketSessionData__sget_AUTHENTICATED())
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_getAttempts_0%(this%)
    Return jm_getAttribute_1__hS(BasicWeblisketSession__uget_session(this), WeblisketSessionData__sget_ATTEMPTS())
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_getTimeout_0%(this%)
    Return jm_getAttribute_1__hU(BasicWeblisketSession__uget_session(this), WeblisketSessionData__sget_TIMEOUT())
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_getStoreName_0%(this%)
    Return jm_getAttribute_1__hS(BasicWeblisketSession__uget_session(this), jgetf_NAME(StoreFrontData__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_setAuthenticated_1__pZ%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_setAttribute_2__hSS(BasicWeblisketSession__uget_session(this), WeblisketSessionData__sget_AUTHENTICATED(), jgetf_FALSE_STRING(BooleanFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_clear_0%(this%)
    jm_removeAttribute_1__hS(BasicWeblisketSession__uget_session(this), WeblisketSessionData__sget_AUTHENTICATED())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAttribute_1__hU(BasicWeblisketSession__uget_session(this), WeblisketSessionData__sget_TIMEOUT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAttribute_1__hS(BasicWeblisketSession__uget_session(this), jm_toString_0(BasicUserRoleData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAttribute_1__hS(BasicWeblisketSession__uget_session(this), UserData__sget_USERNAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_getCreationTime_0%(this%)
    Return jm_getCreationTime_0(BasicWeblisketSession__uget_session(this))
    Return 0
    Return 0
End Function
Function BasicWeblisketSession__m_getLastAccessedTime_0%(this%)
    Local l_lastAccessedTime%
    l_lastAccessedTime = jm_getLastAccessedTime_0(BasicWeblisketSession__uget_session(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_lastAccessedTime
    Return 0
    Return 0
End Function

