; jpackage org.allbinary.data.tables.user.commerce.money.payment
; jclass PaymentEntityFactory extends Object
; jfield PaymentEntityFactory logUtil
Global PaymentEntityFactory__sinit% = 0
Global PaymentEntityFactory__sv_instance% = 0
Function PaymentEntityFactory__sget_instance%()
    PaymentEntityFactory__clinit()
    Return PaymentEntityFactory__sv_instance
    Return 0
End Function
Function PaymentEntityFactory__sset_instance%(v%)
    PaymentEntityFactory__clinit()
    PaymentEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PaymentEntityFactory__clinit%()
    If (PaymentEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    PaymentEntityFactory__sinit = 1
    Object__clinit()
    PaymentEntityFactory__sv_instance = PaymentEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function PaymentEntityFactory__initFields%(this%)
    PaymentEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentEntityFactory__s_getInstance_0%()
    PaymentEntityFactory__clinit()
    Return PaymentEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function PaymentEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentEntityFactory__new_0%()
    Local this%
    PaymentEntityFactory__clinit()
    this = jnew(jcid_PaymentEntityFactory, jsize_PaymentEntityFactory)
    PaymentEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentEntityFactory__m_getPaymentEntityInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return PaymentEntity__new_0()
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
            jm_put_4__hSOSU(PaymentEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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

