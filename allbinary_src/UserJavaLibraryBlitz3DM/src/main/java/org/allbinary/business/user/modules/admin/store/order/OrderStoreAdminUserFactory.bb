; jpackage org.allbinary.business.user.modules.admin.store.order
; jclass OrderStoreAdminUserFactory extends Object implements UserFactoryInterface
Global OrderStoreAdminUserFactory__sinit% = 0
Function OrderStoreAdminUserFactory__clinit%()
    If (OrderStoreAdminUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    OrderStoreAdminUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OrderStoreAdminUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OrderStoreAdminUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderStoreAdminUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function OrderStoreAdminUserFactory__new_0%()
    Local this%
    OrderStoreAdminUserFactory__clinit()
    this = jnew(jcid_OrderStoreAdminUserFactory, jsize_OrderStoreAdminUserFactory)
    OrderStoreAdminUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderStoreAdminUserFactory__m_getInstance_0%(this%)
    Return OrderStoreAdminUser__new_0()
    Return 0
    Return 0
End Function
Function OrderStoreAdminUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return OrderStoreAdminUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

