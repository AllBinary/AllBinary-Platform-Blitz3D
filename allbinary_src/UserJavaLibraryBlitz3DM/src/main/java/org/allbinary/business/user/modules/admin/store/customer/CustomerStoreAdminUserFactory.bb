; jpackage org.allbinary.business.user.modules.admin.store.customer
; jclass CustomerStoreAdminUserFactory extends Object implements UserFactoryInterface
Global CustomerStoreAdminUserFactory__sinit% = 0
Function CustomerStoreAdminUserFactory__clinit%()
    If (CustomerStoreAdminUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    CustomerStoreAdminUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CustomerStoreAdminUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomerStoreAdminUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomerStoreAdminUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CustomerStoreAdminUserFactory__new_0%()
    Local this%
    CustomerStoreAdminUserFactory__clinit()
    this = jnew(jcid_CustomerStoreAdminUserFactory, jsize_CustomerStoreAdminUserFactory)
    CustomerStoreAdminUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomerStoreAdminUserFactory__m_getInstance_0%(this%)
    Return CustomerStoreAdminUser__new_0()
    Return 0
    Return 0
End Function
Function CustomerStoreAdminUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return CustomerStoreAdminUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

