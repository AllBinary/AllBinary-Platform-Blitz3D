; jpackage org.allbinary.business.user.modules.admin.store.order.review
; jclass ReviewOrderStoreAdminUser extends User
Global ReviewOrderStoreAdminUser__sinit% = 0
Function ReviewOrderStoreAdminUser__clinit%()
    If (ReviewOrderStoreAdminUser__sinit <> 0) Then
        Return 0
    EndIf
    ReviewOrderStoreAdminUser__sinit = 1
    User__clinit()
    Return 0
    Return 0
End Function
Function ReviewOrderStoreAdminUser__initFields%(this%)
    Return 0
    Return 0
End Function
Function ReviewOrderStoreAdminUser__init_0%(this%)
    User__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ReviewOrderStoreAdminUser__initFields(this)
    Return 0
    Return 0
End Function
Function ReviewOrderStoreAdminUser__new_0%()
    Local this%
    ReviewOrderStoreAdminUser__clinit()
    this = jnew(jcid_ReviewOrderStoreAdminUser, jsize_ReviewOrderStoreAdminUser)
    ReviewOrderStoreAdminUser__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ReviewOrderStoreAdminUser__init_1%(this%, p_userHashMap%)
    Local l_userHashMap%
    l_userHashMap = p_userHashMap
    User__init_1(this, l_userHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ReviewOrderStoreAdminUser__initFields(this)
    Return 0
    Return 0
End Function
Function ReviewOrderStoreAdminUser__new_1%(p_userHashMap%)
    Local this%
    ReviewOrderStoreAdminUser__clinit()
    this = jnew(jcid_ReviewOrderStoreAdminUser, jsize_ReviewOrderStoreAdminUser)
    ReviewOrderStoreAdminUser__init_1(this, p_userHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ReviewOrderStoreAdminUser__m_validateSession_1__pO%(this%, p_weblisketSession%)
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
Function ReviewOrderStoreAdminUser__m_updateSession_1__pO%(this%, p_weblisketSession%)
    Local l_weblisketSession%
    l_weblisketSession = p_weblisketSession
    jm_setStoreName_1__hU(l_weblisketSession, jm_getPermissions_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

