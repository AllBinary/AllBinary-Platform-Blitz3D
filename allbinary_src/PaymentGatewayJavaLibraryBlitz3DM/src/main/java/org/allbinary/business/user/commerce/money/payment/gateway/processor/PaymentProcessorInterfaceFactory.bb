; jpackage org.allbinary.business.user.commerce.money.payment.gateway.processor
; jclass PaymentProcessorInterfaceFactory extends Object
; jfield PaymentProcessorInterfaceFactory logUtil
Global PaymentProcessorInterfaceFactory__sinit% = 0
Global PaymentProcessorInterfaceFactory__sv_instance% = 0
Function PaymentProcessorInterfaceFactory__sget_instance%()
    PaymentProcessorInterfaceFactory__clinit()
    Return PaymentProcessorInterfaceFactory__sv_instance
    Return 0
End Function
Function PaymentProcessorInterfaceFactory__sset_instance%(v%)
    PaymentProcessorInterfaceFactory__clinit()
    PaymentProcessorInterfaceFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PaymentProcessorInterfaceFactory__clinit%()
    If (PaymentProcessorInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    PaymentProcessorInterfaceFactory__sinit = 1
    Object__clinit()
    PaymentProcessorInterfaceFactory__sv_instance = PaymentProcessorInterfaceFactory__new_0()
    Return 0
    Return 0
End Function
Function PaymentProcessorInterfaceFactory__initFields%(this%)
    PaymentProcessorInterfaceFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentProcessorInterfaceFactory__s_getInstance_0%()
    PaymentProcessorInterfaceFactory__clinit()
    Return PaymentProcessorInterfaceFactory__sget_instance()
    Return 0
    Return 0
End Function
Function PaymentProcessorInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentProcessorInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentProcessorInterfaceFactory__new_0%()
    Local this%
    PaymentProcessorInterfaceFactory__clinit()
    this = jnew(jcid_PaymentProcessorInterfaceFactory, jsize_PaymentProcessorInterfaceFactory)
    PaymentProcessorInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentProcessorInterfaceFactory__m_getInstance_1__pO%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_paymentTransactionInterface%, l_gatewayName%, l_paymentType%
    Local l_paymentProcessorInterfaceFactoryInterface%, jt_0%, l_e%, l_commonStrings%
    l_transformInfoInterface = p_transformInfoInterface
    Repeat
        l_paymentTransactionInterface = jm_getInstance_1__hO(PaymentTransactionInterfaceRequestFactory__s_getInstance_0(), l_transformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gatewayName = jm_getPaymentMethod_0(jm_getOrderHistory_0(l_paymentTransactionInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_gatewayName) = 0) Then
            l_paymentType = jm_get_1__hS(PaymentTypeUtil__s_getInstance_0(), l_gatewayName)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_paymentProcessorInterfaceFactoryInterface = jm_getPaymentProcessorInterfaceFactoryInterface_0(l_paymentType)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return jm_getInstance_2__hOO(l_paymentProcessorInterfaceFactoryInterface, l_transformInfoInterface, l_paymentTransactionInterface)
        EndIf
        jthrow(Exception__new_1(jr_str(jls_8b204309396ea536)))
        If (jexc <> 0) Then
            Exit
        EndIf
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
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(PaymentProcessorInterfaceFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_8b204309396ea536 "Error Getting PaymentProcessorInterface"

