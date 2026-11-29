; jpackage org.allbinary.data.tables.user.commerce.money.payment.transaction
; jclass TransactionEntityFactory extends Object
; jfield TransactionEntityFactory logUtil
Global TransactionEntityFactory__sinit% = 0
Global TransactionEntityFactory__sv_instance% = 0
Function TransactionEntityFactory__sget_instance%()
    TransactionEntityFactory__clinit()
    Return TransactionEntityFactory__sv_instance
    Return 0
End Function
Function TransactionEntityFactory__sset_instance%(v%)
    TransactionEntityFactory__clinit()
    TransactionEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TransactionEntityFactory__clinit%()
    If (TransactionEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransactionEntityFactory__sinit = 1
    Object__clinit()
    TransactionEntityFactory__sv_instance = TransactionEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function TransactionEntityFactory__initFields%(this%)
    TransactionEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransactionEntityFactory__s_getInstance_0%()
    TransactionEntityFactory__clinit()
    Return TransactionEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TransactionEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransactionEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransactionEntityFactory__new_0%()
    Local this%
    TransactionEntityFactory__clinit()
    this = jnew(jcid_TransactionEntityFactory, jsize_TransactionEntityFactory)
    TransactionEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransactionEntityFactory__m_getTransactionEntityInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return TransactionEntity__new_0()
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
            jm_put_4__hSOSU(TransactionEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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

