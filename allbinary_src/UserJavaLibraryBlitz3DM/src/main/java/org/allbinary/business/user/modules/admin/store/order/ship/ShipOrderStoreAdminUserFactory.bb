; jpackage org.allbinary.business.user.modules.admin.store.order.ship
; jclass ShipOrderStoreAdminUserFactory extends Object implements UserFactoryInterface
Global ShipOrderStoreAdminUserFactory__sinit% = 0
Function ShipOrderStoreAdminUserFactory__clinit%()
    If (ShipOrderStoreAdminUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    ShipOrderStoreAdminUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ShipOrderStoreAdminUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ShipOrderStoreAdminUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShipOrderStoreAdminUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ShipOrderStoreAdminUserFactory__new_0%()
    Local this%
    ShipOrderStoreAdminUserFactory__clinit()
    this = jnew(jcid_ShipOrderStoreAdminUserFactory, jsize_ShipOrderStoreAdminUserFactory)
    ShipOrderStoreAdminUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShipOrderStoreAdminUserFactory__m_getInstance_0%(this%)
    Return ShipOrderStoreAdminUser__new_0()
    Return 0
    Return 0
End Function
Function ShipOrderStoreAdminUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return ShipOrderStoreAdminUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

