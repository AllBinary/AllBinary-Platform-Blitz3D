; jpackage org.allbinary.business.user.modules.admin.store.payment
; jclass PaymentStoreAdminUserFactory extends Object implements UserFactoryInterface
Global PaymentStoreAdminUserFactory__sinit% = 0
Function PaymentStoreAdminUserFactory__clinit%()
    If (PaymentStoreAdminUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    PaymentStoreAdminUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PaymentStoreAdminUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentStoreAdminUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentStoreAdminUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentStoreAdminUserFactory__new_0%()
    Local this%
    PaymentStoreAdminUserFactory__clinit()
    this = jnew(jcid_PaymentStoreAdminUserFactory, jsize_PaymentStoreAdminUserFactory)
    PaymentStoreAdminUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentStoreAdminUserFactory__m_getInstance_0%(this%)
    Return PaymentStoreAdminUser__new_0()
    Return 0
    Return 0
End Function
Function PaymentStoreAdminUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return PaymentStoreAdminUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

