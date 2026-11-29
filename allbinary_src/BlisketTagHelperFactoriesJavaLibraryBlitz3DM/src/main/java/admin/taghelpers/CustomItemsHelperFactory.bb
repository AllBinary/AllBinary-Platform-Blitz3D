; jpackage admin.taghelpers
; jclass CustomItemsHelperFactory extends TagHelperFactory
; jfield CustomItemsHelperFactory logUtil
Global CustomItemsHelperFactory__sinit% = 0
Function CustomItemsHelperFactory__clinit%()
    If (CustomItemsHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    CustomItemsHelperFactory__sinit = 1
    TagHelperFactory__clinit()
    Return 0
    Return 0
End Function
Function CustomItemsHelperFactory__initFields%(this%)
    CustomItemsHelperFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomItemsHelperFactory__init_0%(this%)
    TagHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomItemsHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CustomItemsHelperFactory__new_0%()
    Local this%
    CustomItemsHelperFactory__clinit()
    this = jnew(jcid_CustomItemsHelperFactory, jsize_CustomItemsHelperFactory)
    CustomItemsHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomItemsHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%, jt_0%, l_e%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Repeat
        Return CustomItemsHelper__new_2(l_hashMap, l_pageContext)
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
            jm_put_4__hSOSU(CustomItemsHelperFactory__uget_logUtil(this), jgetf_EXCEPTION(CustomItemsHelperFactory__uget_commonStrings(this)), this, jgetf_GET_INSTANCE(CustomItemsHelperFactory__uget_commonStrings(this)), l_e)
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

