; jpackage org.allbinary.business.user.modules.admin.store
; jclass StoreAdminUserFactory extends Object implements UserFactoryInterface
Global StoreAdminUserFactory__sinit% = 0
Function StoreAdminUserFactory__clinit%()
    If (StoreAdminUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    StoreAdminUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StoreAdminUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreAdminUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreAdminUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function StoreAdminUserFactory__new_0%()
    Local this%
    StoreAdminUserFactory__clinit()
    this = jnew(jcid_StoreAdminUserFactory, jsize_StoreAdminUserFactory)
    StoreAdminUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreAdminUserFactory__m_getInstance_0%(this%)
    Return StoreAdminUser__new_0()
    Return 0
    Return 0
End Function
Function StoreAdminUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return StoreAdminUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

