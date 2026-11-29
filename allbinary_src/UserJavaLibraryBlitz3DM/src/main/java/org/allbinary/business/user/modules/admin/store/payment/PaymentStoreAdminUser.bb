; jpackage org.allbinary.business.user.modules.admin.store.payment
; jclass PaymentStoreAdminUser extends User
Global PaymentStoreAdminUser__sinit% = 0
Function PaymentStoreAdminUser__clinit%()
    If (PaymentStoreAdminUser__sinit <> 0) Then
        Return 0
    EndIf
    PaymentStoreAdminUser__sinit = 1
    User__clinit()
    Return 0
    Return 0
End Function
Function PaymentStoreAdminUser__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentStoreAdminUser__init_0%(this%)
    User__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentStoreAdminUser__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentStoreAdminUser__new_0%()
    Local this%
    PaymentStoreAdminUser__clinit()
    this = jnew(jcid_PaymentStoreAdminUser, jsize_PaymentStoreAdminUser)
    PaymentStoreAdminUser__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentStoreAdminUser__init_1%(this%, p_userHashMap%)
    Local l_userHashMap%
    l_userHashMap = p_userHashMap
    User__init_1(this, l_userHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentStoreAdminUser__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentStoreAdminUser__new_1%(p_userHashMap%)
    Local this%
    PaymentStoreAdminUser__clinit()
    this = jnew(jcid_PaymentStoreAdminUser, jsize_PaymentStoreAdminUser)
    PaymentStoreAdminUser__init_1(this, p_userHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentStoreAdminUser__m_validateSession_1__pO%(this%, p_weblisketSession%)
    Local l_weblisketSession%
    l_weblisketSession = p_weblisketSession
    User__m_validateSession_1__hO(this, l_weblisketSession)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateSession_1__hO(this, l_weblisketSession)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentStoreAdminUser__m_updateSession_1__pO%(this%, p_weblisketSession%)
    Local l_weblisketSession%
    l_weblisketSession = p_weblisketSession
    jm_setStoreName_1__hU(l_weblisketSession, jm_getPermissions_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

