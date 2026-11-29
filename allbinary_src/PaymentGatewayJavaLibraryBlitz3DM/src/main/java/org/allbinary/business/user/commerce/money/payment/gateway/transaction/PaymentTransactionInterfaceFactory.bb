; jpackage org.allbinary.business.user.commerce.money.payment.gateway.transaction
; jclass PaymentTransactionInterfaceFactory extends Object
; jfield PaymentTransactionInterfaceFactory logUtil
Global PaymentTransactionInterfaceFactory__sinit% = 0
Global PaymentTransactionInterfaceFactory__sv_instance% = 0
Function PaymentTransactionInterfaceFactory__sget_instance%()
    PaymentTransactionInterfaceFactory__clinit()
    Return PaymentTransactionInterfaceFactory__sv_instance
    Return 0
End Function
Function PaymentTransactionInterfaceFactory__sset_instance%(v%)
    PaymentTransactionInterfaceFactory__clinit()
    PaymentTransactionInterfaceFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PaymentTransactionInterfaceFactory__clinit%()
    If (PaymentTransactionInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    PaymentTransactionInterfaceFactory__sinit = 1
    Object__clinit()
    PaymentTransactionInterfaceFactory__sv_instance = PaymentTransactionInterfaceFactory__new_0()
    Return 0
    Return 0
End Function
Function PaymentTransactionInterfaceFactory__initFields%(this%)
    PaymentTransactionInterfaceFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentTransactionInterfaceFactory__s_getInstance_0%()
    PaymentTransactionInterfaceFactory__clinit()
    Return PaymentTransactionInterfaceFactory__sget_instance()
    Return 0
    Return 0
End Function
Function PaymentTransactionInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentTransactionInterfaceFactory__new_0%()
    Local this%
    PaymentTransactionInterfaceFactory__clinit()
    this = jnew(jcid_PaymentTransactionInterfaceFactory, jsize_PaymentTransactionInterfaceFactory)
    PaymentTransactionInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentTransactionInterfaceFactory__m_getInstance_1__pO%(this%, p_orderReview%)
    Local l_orderReview%, l_gatewayName%, l_paymentType%, l_paymentTransactionInterfaceFactoryInterface%
    Local l_paymentTransactionInterface%, jt_0%, l_e%, l_commonStrings%
    l_orderReview = p_orderReview
    Repeat
        l_gatewayName = jm_getPaymentMethod_0(l_orderReview)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_gatewayName <> 0) Then
            l_paymentType = jm_get_1__hS(PaymentTypeUtil__s_getInstance_0(), l_gatewayName)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_paymentTransactionInterfaceFactoryInterface = jm_getPaymentTransactionInterfaceFactoryInterface_0(l_paymentType)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_paymentTransactionInterface = jm_getInstance_1__hO(l_paymentTransactionInterfaceFactoryInterface, l_orderReview)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return l_paymentTransactionInterface
        EndIf
        jthrow(Exception__new_1(jr_concat(jr_concat(jr_str(jls_45034f283be274e6), jr_str(jls_a87dedd70150d3da)), l_gatewayName)))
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
            jm_put_4__hSOSU(PaymentTransactionInterfaceFactory__uget_logUtil(this), jr_str(jls_427cd265d2055d1e), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_427cd265d2055d1e "Failed to generate test data"
; jstr jls_45034f283be274e6 "Failed to create PaymentTransactionInterface: "
; jstr jls_a87dedd70150d3da "GatewayName is: "

