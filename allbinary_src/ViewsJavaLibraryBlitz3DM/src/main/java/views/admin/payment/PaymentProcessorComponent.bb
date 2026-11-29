; jpackage views.admin.payment
; jclass PaymentProcessorComponent extends HttpStoreComponentView
; jfield PaymentProcessorComponent logUtil
Global PaymentProcessorComponent__sinit% = 0
Function PaymentProcessorComponent__clinit%()
    If (PaymentProcessorComponent__sinit <> 0) Then
        Return 0
    EndIf
    PaymentProcessorComponent__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function PaymentProcessorComponent__initFields%(this%)
    PaymentProcessorComponent__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentProcessorComponent__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentProcessorComponent__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentProcessorComponent__new_1%(p_transformInfoInterface%)
    Local this%
    PaymentProcessorComponent__clinit()
    this = jnew(jcid_PaymentProcessorComponent, jsize_PaymentProcessorComponent)
    PaymentProcessorComponent__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentProcessorComponent__m_addDomNodeInterfaces_0%(this%)
    Local l_paymentProcessorInterface%, l_httpTransformInfoInterface%
    l_paymentProcessorInterface = jm_getInstance_1__hU(PaymentProcessorInterfaceFactory__s_getInstance_0(), jm_getTransformInfoInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_process_0(l_paymentProcessorInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_httpTransformInfoInterface = jm_getTransformInfoInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeBasket_0(jm_getWeblisketSession_0(l_httpTransformInfoInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addDomNodeInterface_1__hO(this, l_paymentProcessorInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentProcessorComponent__m_view_0%(this%)
    Local jt_0%, l_e%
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(PaymentProcessorComponent__uget_logUtil(this), jgetf_EXCEPTION(PaymentProcessorComponent__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
; jstr jls_e7d89f033c027be4 "view()"

