; jpackage views.admin.payment.gateway
; jclass GatewayView extends PaymentGatewayViewAbstract
; jfield GatewayView logUtil
Global GatewayView__sinit% = 0
Function GatewayView__clinit%()
    If (GatewayView__sinit <> 0) Then
        Return 0
    EndIf
    GatewayView__sinit = 1
    PaymentGatewayViewAbstract__clinit()
    Return 0
    Return 0
End Function
Function GatewayView__initFields%(this%)
    GatewayView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GatewayView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    PaymentGatewayViewAbstract__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GatewayView__initFields(this)
    Return 0
    Return 0
End Function
Function GatewayView__new_1%(p_transformInfoInterface%)
    Local this%
    GatewayView__clinit()
    this = jnew(jcid_GatewayView, jsize_GatewayView)
    GatewayView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GatewayView__m_getFormData_1__pO%(this%, p_request%)
    Local l_request%
    l_request = p_request
    PaymentGatewayViewAbstract__m_getFormData_1__hO(this, l_request)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), jm_getName_0(jm_getPaymentGatewayPrimaryKey_0(this))) <> 0) Then
        jm_setName_1__hS(jm_getPaymentGatewayPrimaryKey_0(this), jm_getPaymentMethod_0(jm_getWeblisketSession_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GatewayView__m_view_0%(this%)
    Local l_paymentGatewayInterface%, jt_0%, l_e%
    Repeat
        l_paymentGatewayInterface = jm_getPaymentGatewayInterface_2__hSU(PaymentGatewayEntityFactory__s_getInstance_0(), jm_getStoreName_0(jm_getPaymentGatewayPrimaryKey_0(this)), jm_get_1__hS(BasicPaymentTypeUtil__s_getInstance_0(), jm_getName_0(jm_getPaymentGatewayPrimaryKey_0(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_view_0(PaymentGatewayComponent__new_2(jm_getTransformInfoInterface_0(this), l_paymentGatewayInterface))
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
            jm_put_4__hSOSU(GatewayView__uget_logUtil(this), jgetf_EXCEPTION(GatewayView__uget_commonStrings(this)), this, jr_str(jls_d90e000188d919d6), l_e)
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
; jstr jls_d90e000188d919d6 "edit()"

