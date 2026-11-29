; jpackage org.allbinary.business.user.commerce.money.payment.gateway
; jclass PaymentGatewayEncryptedMapping extends Object implements TableMappingInterface
; jfield PaymentGatewayEncryptedMapping paymentGatewayInterface
Global PaymentGatewayEncryptedMapping__sinit% = 0
Function PaymentGatewayEncryptedMapping__clinit%()
    If (PaymentGatewayEncryptedMapping__sinit <> 0) Then
        Return 0
    EndIf
    PaymentGatewayEncryptedMapping__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PaymentGatewayEncryptedMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentGatewayEncryptedMapping__init_1%(this%, p_paymentGatewayInterface%)
    Local l_paymentGatewayInterface%
    l_paymentGatewayInterface = p_paymentGatewayInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayEncryptedMapping__initFields(this)
    PaymentGatewayEncryptedMapping__uset_paymentGatewayInterface(this, l_paymentGatewayInterface)
    Return 0
    Return 0
End Function
Function PaymentGatewayEncryptedMapping__new_1%(p_paymentGatewayInterface%)
    Local this%
    PaymentGatewayEncryptedMapping__clinit()
    this = jnew(jcid_PaymentGatewayEncryptedMapping, jsize_PaymentGatewayEncryptedMapping)
    PaymentGatewayEncryptedMapping__init_1(this, p_paymentGatewayInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentGatewayEncryptedMapping__m_toHashMap_0%(this%)
    Return jm_toHashMap_1__hZ(PaymentGatewayEncryptedMapping__uget_paymentGatewayInterface(this), 1)
    Return 0
    Return 0
End Function
Function PaymentGatewayEncryptedMapping__m_toVector_0%(this%)
    Return jm_toVector_1__hZ(PaymentGatewayEncryptedMapping__uget_paymentGatewayInterface(this), 1)
    Return 0
    Return 0
End Function
Function PaymentGatewayEncryptedMapping__m_getKey_0%(this%)
    Return jm_getKey_0(PaymentGatewayEncryptedMapping__uget_paymentGatewayInterface(this))
    Return 0
    Return 0
End Function

