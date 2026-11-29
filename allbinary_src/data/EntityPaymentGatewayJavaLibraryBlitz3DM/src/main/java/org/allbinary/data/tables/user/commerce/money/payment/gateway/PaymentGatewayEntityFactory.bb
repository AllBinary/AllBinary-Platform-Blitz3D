; jpackage org.allbinary.data.tables.user.commerce.money.payment.gateway
; jclass PaymentGatewayEntityFactory extends Object
Global PaymentGatewayEntityFactory__sinit% = 0
Function PaymentGatewayEntityFactory__clinit%()
    If (PaymentGatewayEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    PaymentGatewayEntityFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PaymentGatewayEntityFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentGatewayEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentGatewayEntityFactory__new_0%()
    Local this%
    PaymentGatewayEntityFactory__clinit()
    this = jnew(jcid_PaymentGatewayEntityFactory, jsize_PaymentGatewayEntityFactory)
    PaymentGatewayEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentGatewayEntityFactory__s_getInstance_0%()
    Local l_logUtil%, jt_0%, l_e%, l_commonStrings%
    PaymentGatewayEntityFactory__clinit()
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        Return PaymentGatewayEntity__new_0()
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_be96f385dd8365ca), jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_be96f385dd8365ca "PaymentGatewayEntityFactory"

