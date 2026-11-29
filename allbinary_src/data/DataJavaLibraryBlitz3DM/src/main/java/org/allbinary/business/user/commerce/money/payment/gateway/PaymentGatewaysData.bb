; jpackage org.allbinary.business.user.commerce.money.payment.gateway
; jclass PaymentGatewaysData extends Object
Global PaymentGatewaysData__sinit% = 0
Global PaymentGatewaysData__sv_NAME% = 0
Function PaymentGatewaysData__sget_NAME%()
    PaymentGatewaysData__clinit()
    Return PaymentGatewaysData__sv_NAME
    Return 0
End Function
Function PaymentGatewaysData__sset_NAME%(v%)
    PaymentGatewaysData__clinit()
    PaymentGatewaysData__sv_NAME = v
    Return v
    Return 0
End Function
Function PaymentGatewaysData__clinit%()
    If (PaymentGatewaysData__sinit <> 0) Then
        Return 0
    EndIf
    PaymentGatewaysData__sinit = 1
    Object__clinit()
    PaymentGatewaysData__sv_NAME = jr_str(jls_4a9fcd1f152d65f8)
    Return 0
    Return 0
End Function
Function PaymentGatewaysData__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentGatewaysData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewaysData__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentGatewaysData__new_0%()
    Local this%
    PaymentGatewaysData__clinit()
    this = jnew(jcid_PaymentGatewaysData, jsize_PaymentGatewaysData)
    PaymentGatewaysData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_4a9fcd1f152d65f8 "PAYMENTGATEWAYS_NAME"

