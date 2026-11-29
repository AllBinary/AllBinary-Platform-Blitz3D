; jpackage org.allbinary.data.tables.user.commerce.money.payment.transaction
; jclass TransactionResultEntityFactory extends Object
; jfield TransactionResultEntityFactory logUtil
Global TransactionResultEntityFactory__sinit% = 0
Global TransactionResultEntityFactory__sv_instance% = 0
Function TransactionResultEntityFactory__sget_instance%()
    TransactionResultEntityFactory__clinit()
    Return TransactionResultEntityFactory__sv_instance
    Return 0
End Function
Function TransactionResultEntityFactory__sset_instance%(v%)
    TransactionResultEntityFactory__clinit()
    TransactionResultEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TransactionResultEntityFactory__clinit%()
    If (TransactionResultEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransactionResultEntityFactory__sinit = 1
    Object__clinit()
    TransactionResultEntityFactory__sv_instance = TransactionResultEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function TransactionResultEntityFactory__initFields%(this%)
    TransactionResultEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransactionResultEntityFactory__s_getInstance_0%()
    TransactionResultEntityFactory__clinit()
    Return TransactionResultEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TransactionResultEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransactionResultEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransactionResultEntityFactory__new_0%()
    Local this%
    TransactionResultEntityFactory__clinit()
    this = jnew(jcid_TransactionResultEntityFactory, jsize_TransactionResultEntityFactory)
    TransactionResultEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransactionResultEntityFactory__m_getTransactionResultEntityInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return TransactionResultEntity__new_0()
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
            jm_put_4__hSOSU(TransactionResultEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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

