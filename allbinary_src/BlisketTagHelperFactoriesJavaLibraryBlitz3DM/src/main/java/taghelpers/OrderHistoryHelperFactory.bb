; jpackage taghelpers
; jclass OrderHistoryHelperFactory extends Object
; jfield OrderHistoryHelperFactory logUtil
Global OrderHistoryHelperFactory__sinit% = 0
Function OrderHistoryHelperFactory__clinit%()
    If (OrderHistoryHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    OrderHistoryHelperFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OrderHistoryHelperFactory__initFields%(this%)
    OrderHistoryHelperFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function OrderHistoryHelperFactory__new_0%()
    Local this%
    OrderHistoryHelperFactory__clinit()
    this = jnew(jcid_OrderHistoryHelperFactory, jsize_OrderHistoryHelperFactory)
    OrderHistoryHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderHistoryHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%, jt_0%, l_e%, l_commonStrings%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Repeat
        Return OrderHistoryHelper__new_2(l_hashMap, l_pageContext)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(OrderHistoryHelperFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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

