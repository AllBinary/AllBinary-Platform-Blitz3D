; jpackage org.allbinary.business.user.commerce.money.payment.gateway.transaction
; jclass PaymentTransactionKeys extends Object
; jfield PaymentTransactionKeys key
Global PaymentTransactionKeys__sinit% = 0
Function PaymentTransactionKeys__clinit%()
    If (PaymentTransactionKeys__sinit <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeys__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PaymentTransactionKeys__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentTransactionKeys__init_1%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionKeys__initFields(this)
    PaymentTransactionKeys__uset_key(this, l_value)
    Return 0
    Return 0
End Function
Function PaymentTransactionKeys__new_1%(p_value%)
    Local this%
    PaymentTransactionKeys__clinit()
    this = jnew(jcid_PaymentTransactionKeys, jsize_PaymentTransactionKeys)
    PaymentTransactionKeys__init_1(this, p_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentTransactionKeys__m_toString_0%(this%)
    Return PaymentTransactionKeys__uget_key(this)
    Return 0
    Return 0
End Function

