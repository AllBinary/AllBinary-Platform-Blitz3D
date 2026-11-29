; jpackage org.allbinary.business.user.modules.admin.store.web
; jclass WebStoreAdminUserFactory extends Object implements UserFactoryInterface
Global WebStoreAdminUserFactory__sinit% = 0
Function WebStoreAdminUserFactory__clinit%()
    If (WebStoreAdminUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    WebStoreAdminUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function WebStoreAdminUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function WebStoreAdminUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WebStoreAdminUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function WebStoreAdminUserFactory__new_0%()
    Local this%
    WebStoreAdminUserFactory__clinit()
    this = jnew(jcid_WebStoreAdminUserFactory, jsize_WebStoreAdminUserFactory)
    WebStoreAdminUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WebStoreAdminUserFactory__m_getInstance_0%(this%)
    Return WebStoreAdminUser__new_0()
    Return 0
    Return 0
End Function
Function WebStoreAdminUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return WebStoreAdminUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

