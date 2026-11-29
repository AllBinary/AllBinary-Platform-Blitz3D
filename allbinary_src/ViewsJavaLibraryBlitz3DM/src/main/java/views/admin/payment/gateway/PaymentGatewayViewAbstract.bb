; jpackage views.admin.payment.gateway
; jclass PaymentGatewayViewAbstract extends TransformInfoHttpComposite
; jfield PaymentGatewayViewAbstract paymentGatewayPrimaryKey
Global PaymentGatewayViewAbstract__sinit% = 0
Function PaymentGatewayViewAbstract__clinit%()
    If (PaymentGatewayViewAbstract__sinit <> 0) Then
        Return 0
    EndIf
    PaymentGatewayViewAbstract__sinit = 1
    TransformInfoHttpComposite__clinit()
    Return 0
    Return 0
End Function
Function PaymentGatewayViewAbstract__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentGatewayViewAbstract__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    TransformInfoHttpComposite__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayViewAbstract__initFields(this)
    jm_getFormData_1__hO(this, jm_getRequest_0(jm_getPageContext_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGatewayViewAbstract__new_1%(p_transformInfoInterface%)
    Local this%
    PaymentGatewayViewAbstract__clinit()
    this = jnew(jcid_PaymentGatewayViewAbstract, jsize_PaymentGatewayViewAbstract)
    PaymentGatewayViewAbstract__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentGatewayViewAbstract__m_getFormData_1__pO%(this%, p_request%)
    Local l_request%, l_storeName%, l_gatewayName%
    l_request = p_request
    l_storeName = jm_getStoreName_0(jm_getWeblisketSession_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gatewayName = jm_getParameter_1__hS(l_request, jm_toString_0(PaymentGatewayData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPaymentGatewayPrimaryKey_1__hO(this, PaymentGatewayPrimaryKey__new_2(l_storeName, l_gatewayName))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGatewayViewAbstract__m_getPaymentGatewayPrimaryKey_0%(this%)
    Return PaymentGatewayViewAbstract__uget_paymentGatewayPrimaryKey(this)
    Return 0
    Return 0
End Function
Function PaymentGatewayViewAbstract__m_setPaymentGatewayPrimaryKey_1__pO%(this%, p_paymentGatewayPrimaryKey%)
    Local l_paymentGatewayPrimaryKey%
    l_paymentGatewayPrimaryKey = p_paymentGatewayPrimaryKey
    PaymentGatewayViewAbstract__uset_paymentGatewayPrimaryKey(this, l_paymentGatewayPrimaryKey)
    Return 0
    Return 0
End Function

