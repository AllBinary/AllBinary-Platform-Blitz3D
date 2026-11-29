; jpackage org.allbinary.business.user.commerce.money.payment
; jclass PaymentFactory extends Object
Global PaymentFactory__sinit% = 0
Function PaymentFactory__clinit%()
    If (PaymentFactory__sinit <> 0) Then
        Return 0
    EndIf
    PaymentFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PaymentFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentFactory__new_0%()
    Local this%
    PaymentFactory__clinit()
    this = jnew(jcid_PaymentFactory, jsize_PaymentFactory)
    PaymentFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentFactory__s_getInstance_1__pO%(p_request%)
    Local l_request%, l_logUtil%, jt_0%, l_e%, l_commonStrings%
    PaymentFactory__clinit()
    l_request = p_request
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        Return Payment__new_1(l_request)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_e09b06294931d5dc), jgetf_GET_INSTANCE(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_e09b06294931d5dc "PaymentFactory"

