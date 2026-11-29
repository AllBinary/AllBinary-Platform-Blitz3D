; jpackage org.allbinary.business.user.commerce.inventory.order
; jclass OrderHistoryFactory extends Object
; jfield OrderHistoryFactory logUtil
Global OrderHistoryFactory__sinit% = 0
Function OrderHistoryFactory__clinit%()
    If (OrderHistoryFactory__sinit <> 0) Then
        Return 0
    EndIf
    OrderHistoryFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OrderHistoryFactory__initFields%(this%)
    OrderHistoryFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryFactory__initFields(this)
    Return 0
    Return 0
End Function
Function OrderHistoryFactory__new_0%()
    Local this%
    OrderHistoryFactory__clinit()
    this = jnew(jcid_OrderHistoryFactory, jsize_OrderHistoryFactory)
    OrderHistoryFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderHistoryFactory__s_getInstance_1__pS%(p_id%)
    Local l_id%, l_logUtil%, l_orderHistoryEntityInterface%, jt_0%, l_e%, l_commonStrings%
    OrderHistoryFactory__clinit()
    l_id = p_id
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_orderHistoryEntityInterface = OrderHistoryEntity__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_getOrder_1__hS(l_orderHistoryEntityInterface, l_id)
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
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_789f91169a52eb3e), jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_789f91169a52eb3e "OrderHistoryFactory"

