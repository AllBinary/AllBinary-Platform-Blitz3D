; jpackage views.admin.payment.gateway
; jclass PaymentGatewayComponent extends HttpStoreComponentView
; jfield PaymentGatewayComponent logUtil paymentGatewayInterface
Global PaymentGatewayComponent__sinit% = 0
Function PaymentGatewayComponent__clinit%()
    If (PaymentGatewayComponent__sinit <> 0) Then
        Return 0
    EndIf
    PaymentGatewayComponent__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function PaymentGatewayComponent__initFields%(this%)
    PaymentGatewayComponent__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGatewayComponent__init_2%(this%, p_transformInfoInterface%, p_paymentGatewayInterface%)
    Local l_transformInfoInterface%, l_paymentGatewayInterface%
    l_transformInfoInterface = p_transformInfoInterface
    l_paymentGatewayInterface = p_paymentGatewayInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayComponent__initFields(this)
    PaymentGatewayComponent__uset_paymentGatewayInterface(this, l_paymentGatewayInterface)
    Return 0
    Return 0
End Function
Function PaymentGatewayComponent__new_2%(p_transformInfoInterface%, p_paymentGatewayInterface%)
    Local this%
    PaymentGatewayComponent__clinit()
    this = jnew(jcid_PaymentGatewayComponent, jsize_PaymentGatewayComponent)
    PaymentGatewayComponent__init_2(this, p_transformInfoInterface, p_paymentGatewayInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentGatewayComponent__m_addDomNodeInterfaces_0%(this%)
    Local l_paymentType%, l_paymentGatewayDomNodeFactoryInterface%, l_domNodeInterface%
    l_paymentType = jm_get_1__hS(BasicPaymentTypeUtil__s_getInstance_0(), jm_getName_0(PaymentGatewayComponent__uget_paymentGatewayInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_paymentGatewayDomNodeFactoryInterface = jm_getPaymentGatewayDomNodeFactoryInterface_0(l_paymentType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_domNodeInterface = jm_getInstance_1__hO(l_paymentGatewayDomNodeFactoryInterface, PaymentGatewayComponent__uget_paymentGatewayInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addDomNodeInterface_1__hO(this, l_domNodeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGatewayComponent__m_view_0%(this%)
    Local jt_0%, l_e%, l_error%
    Repeat
        jm_addDomNodeInterfaces_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return HttpStoreComponentView__m_view_0(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_57e48bd5e4b51d52)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(PaymentGatewayComponent__uget_logUtil(this), jgetf_EXCEPTION(PaymentGatewayComponent__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_57e48bd5e4b51d52 "Failed to view payment gateway"
; jstr jls_e7d89f033c027be4 "view()"

