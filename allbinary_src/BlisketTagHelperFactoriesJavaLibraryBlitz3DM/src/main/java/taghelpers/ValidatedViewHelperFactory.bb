; jpackage taghelpers
; jclass ValidatedViewHelperFactory extends TagHelperFactory
; jfield ValidatedViewHelperFactory logUtil
Global ValidatedViewHelperFactory__sinit% = 0
Function ValidatedViewHelperFactory__clinit%()
    If (ValidatedViewHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    ValidatedViewHelperFactory__sinit = 1
    TagHelperFactory__clinit()
    Return 0
    Return 0
End Function
Function ValidatedViewHelperFactory__initFields%(this%)
    ValidatedViewHelperFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ValidatedViewHelperFactory__init_0%(this%)
    TagHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ValidatedViewHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ValidatedViewHelperFactory__new_0%()
    Local this%
    ValidatedViewHelperFactory__clinit()
    this = jnew(jcid_ValidatedViewHelperFactory, jsize_ValidatedViewHelperFactory)
    ValidatedViewHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ValidatedViewHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%, jt_0%, l_e%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Repeat
        Return ValidationViewHelper__new_2(l_hashMap, l_pageContext)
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
            jm_put_4__hSOSU(ValidatedViewHelperFactory__uget_logUtil(this), jgetf_EXCEPTION(ValidatedViewHelperFactory__uget_commonStrings(this)), this, jgetf_GET_INSTANCE(ValidatedViewHelperFactory__uget_commonStrings(this)), l_e)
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

