; jpackage org.allbinary.business.user.modules.admin.store.order.review
; jclass ReviewOrderStoreAdminUserFactory extends Object implements UserFactoryInterface
Global ReviewOrderStoreAdminUserFactory__sinit% = 0
Function ReviewOrderStoreAdminUserFactory__clinit%()
    If (ReviewOrderStoreAdminUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    ReviewOrderStoreAdminUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ReviewOrderStoreAdminUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ReviewOrderStoreAdminUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ReviewOrderStoreAdminUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ReviewOrderStoreAdminUserFactory__new_0%()
    Local this%
    ReviewOrderStoreAdminUserFactory__clinit()
    this = jnew(jcid_ReviewOrderStoreAdminUserFactory, jsize_ReviewOrderStoreAdminUserFactory)
    ReviewOrderStoreAdminUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ReviewOrderStoreAdminUserFactory__m_getInstance_0%(this%)
    Return ReviewOrderStoreAdminUser__new_0()
    Return 0
    Return 0
End Function
Function ReviewOrderStoreAdminUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return ReviewOrderStoreAdminUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

