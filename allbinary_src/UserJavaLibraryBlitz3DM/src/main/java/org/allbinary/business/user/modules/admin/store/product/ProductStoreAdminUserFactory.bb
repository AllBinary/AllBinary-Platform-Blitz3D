; jpackage org.allbinary.business.user.modules.admin.store.product
; jclass ProductStoreAdminUserFactory extends Object implements UserFactoryInterface
Global ProductStoreAdminUserFactory__sinit% = 0
Function ProductStoreAdminUserFactory__clinit%()
    If (ProductStoreAdminUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    ProductStoreAdminUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ProductStoreAdminUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ProductStoreAdminUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProductStoreAdminUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ProductStoreAdminUserFactory__new_0%()
    Local this%
    ProductStoreAdminUserFactory__clinit()
    this = jnew(jcid_ProductStoreAdminUserFactory, jsize_ProductStoreAdminUserFactory)
    ProductStoreAdminUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProductStoreAdminUserFactory__m_getInstance_0%(this%)
    Return ProductStoreAdminUser__new_0()
    Return 0
    Return 0
End Function
Function ProductStoreAdminUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return ProductStoreAdminUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

