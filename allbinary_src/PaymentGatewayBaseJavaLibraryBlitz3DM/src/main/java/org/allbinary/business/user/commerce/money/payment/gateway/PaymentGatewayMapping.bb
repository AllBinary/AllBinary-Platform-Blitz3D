; jpackage org.allbinary.business.user.commerce.money.payment.gateway
; jclass PaymentGatewayMapping extends Object implements TableMappingInterface
; jfield PaymentGatewayMapping paymentGatewayInterface
Global PaymentGatewayMapping__sinit% = 0
Function PaymentGatewayMapping__clinit%()
    If (PaymentGatewayMapping__sinit <> 0) Then
        Return 0
    EndIf
    PaymentGatewayMapping__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PaymentGatewayMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentGatewayMapping__init_1%(this%, p_paymentGatewayInterface%)
    Local l_paymentGatewayInterface%
    l_paymentGatewayInterface = p_paymentGatewayInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayMapping__initFields(this)
    PaymentGatewayMapping__uset_paymentGatewayInterface(this, l_paymentGatewayInterface)
    Return 0
    Return 0
End Function
Function PaymentGatewayMapping__new_1%(p_paymentGatewayInterface%)
    Local this%
    PaymentGatewayMapping__clinit()
    this = jnew(jcid_PaymentGatewayMapping, jsize_PaymentGatewayMapping)
    PaymentGatewayMapping__init_1(this, p_paymentGatewayInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentGatewayMapping__m_toHashMap_0%(this%)
    Return jm_toHashMap_1__hZ(PaymentGatewayMapping__uget_paymentGatewayInterface(this), 0)
    Return 0
    Return 0
End Function
Function PaymentGatewayMapping__m_toVector_0%(this%)
    Return jm_toVector_1__hZ(PaymentGatewayMapping__uget_paymentGatewayInterface(this), 0)
    Return 0
    Return 0
End Function
Function PaymentGatewayMapping__m_getKey_0%(this%)
    Return jm_getKey_0(PaymentGatewayMapping__uget_paymentGatewayInterface(this))
    Return 0
    Return 0
End Function

