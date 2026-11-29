; jpackage org.allbinary.business.user.modules.customer.subscriber
; jclass SubscriberUser extends User
; jfield SubscriberUser subscription
Global SubscriberUser__sinit% = 0
Function SubscriberUser__clinit%()
    If (SubscriberUser__sinit <> 0) Then
        Return 0
    EndIf
    SubscriberUser__sinit = 1
    User__clinit()
    Return 0
    Return 0
End Function
Function SubscriberUser__initFields%(this%)
    Return 0
    Return 0
End Function
Function SubscriberUser__init_0%(this%)
    User__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SubscriberUser__initFields(this)
    SubscriberUser__uset_subscription(this, Subscription__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SubscriberUser__new_0%()
    Local this%
    SubscriberUser__clinit()
    this = jnew(jcid_SubscriberUser, jsize_SubscriberUser)
    SubscriberUser__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SubscriberUser__init_1%(this%, p_userHashMap%)
    Local l_userHashMap%
    l_userHashMap = p_userHashMap
    User__init_1(this, l_userHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SubscriberUser__initFields(this)
    SubscriberUser__uset_subscription(this, Subscription__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SubscriberUser__new_1%(p_userHashMap%)
    Local this%
    SubscriberUser__clinit()
    this = jnew(jcid_SubscriberUser, jsize_SubscriberUser)
    SubscriberUser__init_1(this, p_userHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SubscriberUser__m_validateSession_1__pO%(this%, p_weblisketSession%)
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
Function SubscriberUser__m_updateSession_1__pO%(this%, p_weblisketSession%)
    Local l_weblisketSession%
    l_weblisketSession = p_weblisketSession
    jm_setStoreName_1__hU(l_weblisketSession, jm_getPermissions_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SubscriberUser__m_isSessionValid_0%(this%)
    Return jm_isSubscribed_0(SubscriberUser__uget_subscription(this))
    Return 0
    Return 0
End Function

