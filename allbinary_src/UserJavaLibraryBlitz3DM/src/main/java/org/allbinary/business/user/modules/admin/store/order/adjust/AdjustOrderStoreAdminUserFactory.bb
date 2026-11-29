; jpackage org.allbinary.business.user.modules.admin.store.order.adjust
; jclass AdjustOrderStoreAdminUserFactory extends Object implements UserFactoryInterface
Global AdjustOrderStoreAdminUserFactory__sinit% = 0
Function AdjustOrderStoreAdminUserFactory__clinit%()
    If (AdjustOrderStoreAdminUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    AdjustOrderStoreAdminUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AdjustOrderStoreAdminUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdjustOrderStoreAdminUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdjustOrderStoreAdminUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AdjustOrderStoreAdminUserFactory__new_0%()
    Local this%
    AdjustOrderStoreAdminUserFactory__clinit()
    this = jnew(jcid_AdjustOrderStoreAdminUserFactory, jsize_AdjustOrderStoreAdminUserFactory)
    AdjustOrderStoreAdminUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdjustOrderStoreAdminUserFactory__m_getInstance_0%(this%)
    Return AdjustOrderStoreAdminUser__new_0()
    Return 0
    Return 0
End Function
Function AdjustOrderStoreAdminUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return AdjustOrderStoreAdminUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

