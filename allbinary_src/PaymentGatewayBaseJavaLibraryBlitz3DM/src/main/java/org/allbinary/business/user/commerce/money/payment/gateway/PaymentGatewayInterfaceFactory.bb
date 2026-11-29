; jpackage org.allbinary.business.user.commerce.money.payment.gateway
; jclass PaymentGatewayInterfaceFactory extends Object implements PaymentGatewayInterfaceFactoryInterface
; jfield PaymentGatewayInterfaceFactory logUtil
Global PaymentGatewayInterfaceFactory__sinit% = 0
Function PaymentGatewayInterfaceFactory__clinit%()
    If (PaymentGatewayInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    PaymentGatewayInterfaceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PaymentGatewayInterfaceFactory__initFields%(this%)
    PaymentGatewayInterfaceFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGatewayInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentGatewayInterfaceFactory__new_0%()
    Local this%
    PaymentGatewayInterfaceFactory__clinit()
    this = jnew(jcid_PaymentGatewayInterfaceFactory, jsize_PaymentGatewayInterfaceFactory)
    PaymentGatewayInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentGatewayInterfaceFactory__m_getInstance_1__pO%(this%, p_httpServletRequest%)
    Local l_httpServletRequest%, l_commonStrings%, jt_0%, l_e%
    l_httpServletRequest = p_httpServletRequest
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PAYMENT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(PaymentGatewayInterfaceFactory__uget_logUtil(this), jr_str(jls_6bc3ff763e68baf3), this, jgetf_GET_INSTANCE(l_commonStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jm_getInstance_1__hU(this, jm_toHashMap_0(RequestParams__new_1(l_httpServletRequest)))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PAYMENTERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(PaymentGatewayInterfaceFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_f3df2b4e980ac0f3), l_e)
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
Function PaymentGatewayInterfaceFactory__m_getInstance_1__pO%(this%, p_paymentType%)
    Local l_paymentType%, l_hashMap%
    l_paymentType = p_paymentType
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_NAME()), jm_getName_0(l_paymentType))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getInstance_1__hO(this, l_hashMap)
    Return 0
    Return 0
End Function
Function PaymentGatewayInterfaceFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%, l_commonStrings%, l_gatewayName%, l_paymentType%, l_paymentGatewayInterfaceFactoryInterface%
    Local jt_0%, l_e%
    l_hashMap = p_hashMap
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_gatewayName = jm_get_1__hS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_NAME()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_paymentType = jm_get_1__hS(BasicPaymentTypeUtil__s_getInstance_0(), l_gatewayName)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PAYMENT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(PaymentGatewayInterfaceFactory__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_085ac941b0950b84), jm_getName_0(l_paymentType)), jr_str(jls_4d124200de69a0ba)), jr_strOf(l_hashMap)), this, jgetf_GET_INSTANCE(l_commonStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_paymentGatewayInterfaceFactoryInterface = jm_getPaymentGatewayInterfaceFactoryInterface_0(l_paymentType)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_getInstance_1__hO(l_paymentGatewayInterfaceFactoryInterface, l_hashMap)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PAYMENTERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(PaymentGatewayInterfaceFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_085ac941b0950b84 "Getting PaymentGatewayInterface for PaymentType: "
; jstr jls_4d124200de69a0ba " with: "
; jstr jls_6bc3ff763e68baf3 "Getting"
; jstr jls_f3df2b4e980ac0f3 "getInstance(HttpServletRequest)"

