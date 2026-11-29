; jpackage org.allbinary.business.user.modules.admin.store.product
; jclass ProductStoreAdminUser extends User
Global ProductStoreAdminUser__sinit% = 0
Function ProductStoreAdminUser__clinit%()
    If (ProductStoreAdminUser__sinit <> 0) Then
        Return 0
    EndIf
    ProductStoreAdminUser__sinit = 1
    User__clinit()
    Return 0
    Return 0
End Function
Function ProductStoreAdminUser__initFields%(this%)
    Return 0
    Return 0
End Function
Function ProductStoreAdminUser__init_0%(this%)
    User__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProductStoreAdminUser__initFields(this)
    Return 0
    Return 0
End Function
Function ProductStoreAdminUser__new_0%()
    Local this%
    ProductStoreAdminUser__clinit()
    this = jnew(jcid_ProductStoreAdminUser, jsize_ProductStoreAdminUser)
    ProductStoreAdminUser__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProductStoreAdminUser__init_1%(this%, p_userHashMap%)
    Local l_userHashMap%
    l_userHashMap = p_userHashMap
    User__init_1(this, l_userHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProductStoreAdminUser__initFields(this)
    Return 0
    Return 0
End Function
Function ProductStoreAdminUser__new_1%(p_userHashMap%)
    Local this%
    ProductStoreAdminUser__clinit()
    this = jnew(jcid_ProductStoreAdminUser, jsize_ProductStoreAdminUser)
    ProductStoreAdminUser__init_1(this, p_userHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProductStoreAdminUser__m_validateSession_1__pO%(this%, p_weblisketSession%)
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
Function ProductStoreAdminUser__m_updateSession_1__pO%(this%, p_weblisketSession%)
    Local l_weblisketSession%
    l_weblisketSession = p_weblisketSession
    jm_setStoreName_1__hU(l_weblisketSession, jm_getPermissions_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

