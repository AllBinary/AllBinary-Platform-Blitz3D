; jpackage admin.taghelpers
; jclass PaymentHelperFactory extends TagHelperFactory
; jfield PaymentHelperFactory logUtil
Global PaymentHelperFactory__sinit% = 0
Function PaymentHelperFactory__clinit%()
    If (PaymentHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    PaymentHelperFactory__sinit = 1
    TagHelperFactory__clinit()
    Return 0
    Return 0
End Function
Function PaymentHelperFactory__initFields%(this%)
    PaymentHelperFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentHelperFactory__init_0%(this%)
    TagHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentHelperFactory__new_0%()
    Local this%
    PaymentHelperFactory__clinit()
    this = jnew(jcid_PaymentHelperFactory, jsize_PaymentHelperFactory)
    PaymentHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%, jt_0%, l_e%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Repeat
        Return PaymentHelper__new_2(l_hashMap, l_pageContext)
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
            jm_put_4__hSOSU(PaymentHelperFactory__uget_logUtil(this), jgetf_EXCEPTION(PaymentHelperFactory__uget_commonStrings(this)), this, jgetf_GET_INSTANCE(PaymentHelperFactory__uget_commonStrings(this)), l_e)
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

