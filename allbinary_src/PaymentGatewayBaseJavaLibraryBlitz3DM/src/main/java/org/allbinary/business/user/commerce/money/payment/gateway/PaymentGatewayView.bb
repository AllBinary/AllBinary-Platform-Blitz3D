; jpackage org.allbinary.business.user.commerce.money.payment.gateway
; jclass PaymentGatewayView extends Object implements DomNodeInterface
; jfield PaymentGatewayView logUtil commonStrings paymentGatewayInterface
Global PaymentGatewayView__sinit% = 0
Function PaymentGatewayView__clinit%()
    If (PaymentGatewayView__sinit <> 0) Then
        Return 0
    EndIf
    PaymentGatewayView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PaymentGatewayView__initFields%(this%)
    PaymentGatewayView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayView__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGatewayView__init_1%(this%, p_paymentGatewayInterface%)
    Local l_paymentGatewayInterface%
    l_paymentGatewayInterface = p_paymentGatewayInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayView__initFields(this)
    PaymentGatewayView__uset_paymentGatewayInterface(this, l_paymentGatewayInterface)
    Return 0
    Return 0
End Function
Function PaymentGatewayView__new_1%(p_paymentGatewayInterface%)
    Local this%
    PaymentGatewayView__clinit()
    this = jnew(jcid_PaymentGatewayView, jsize_PaymentGatewayView)
    PaymentGatewayView__init_1(this, p_paymentGatewayInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentGatewayView__m_getPaymentGatewayInterface_0%(this%)
    Return PaymentGatewayView__uget_paymentGatewayInterface(this)
    Return 0
    Return 0
End Function
Function PaymentGatewayView__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function PaymentGatewayView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_paymentGatewayNode%, jt_0%, l_e%
    l_document = p_document
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(PaymentGatewayView__uget_logUtil(this), jgetf_START(PaymentGatewayView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_hashMap = jm_toHashMap_0(PaymentGatewayMapping__new_1(PaymentGatewayView__uget_paymentGatewayInterface(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putAll_1__hO(l_hashMap, jm_toHashMap_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_paymentGatewayNode = ModDomHelper__s_createNodeWithValueNodes_3__hOSO(l_document, jm_toString_0(PaymentGatewayData__sget_NAME()), l_hashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_paymentGatewayNode
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_XSLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(PaymentGatewayView__uget_logUtil(this), jgetf_EXCEPTION(PaymentGatewayView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_9bed7bde36131d90 "toXmlNode"

