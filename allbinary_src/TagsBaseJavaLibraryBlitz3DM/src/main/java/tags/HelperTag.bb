; jpackage tags
; jclass HelperTag extends PropertiesTag
; jfield HelperTag logUtil tagHelperFactoryInterface anyType
Global HelperTag__sinit% = 0
Function HelperTag__clinit%()
    If (HelperTag__sinit <> 0) Then
        Return 0
    EndIf
    HelperTag__sinit = 1
    PropertiesTag__clinit()
    Return 0
    Return 0
End Function
Function HelperTag__initFields%(this%)
    HelperTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HelperTag__init_1%(this%, p_tagHelperFactoryInterface%)
    Local l_tagHelperFactoryInterface%
    l_tagHelperFactoryInterface = p_tagHelperFactoryInterface
    PropertiesTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HelperTag__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(HelperTag__uget_logUtil(this), jgetf_START(HelperTag__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(HelperTag__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    HelperTag__uset_tagHelperFactoryInterface(this, l_tagHelperFactoryInterface)
    Return 0
    Return 0
End Function
Function HelperTag__new_1%(p_tagHelperFactoryInterface%)
    Local this%
    HelperTag__clinit()
    this = jnew(jcid_HelperTag, jsize_HelperTag)
    HelperTag__init_1(this, p_tagHelperFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HelperTag__m_setHelper_0%(this%)
    If (HelperTag__uget_anyType(this) = 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(HelperTag__uget_logUtil(this), jr_concat(jr_str(jls_966c2cf1ba51a7c3), jm_toString_0(jm_getPropertiesHashMap_0(this))), this, jr_str(jls_d192b52fb05b271d))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        HelperTag__uset_anyType(this, jm_getInstance_2__hUU(HelperTag__uget_tagHelperFactoryInterface(this), jm_getPropertiesHashMap_0(this), HelperTag__uget_pageContext(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function HelperTag__m_getHelper_0%(this%)
    Return HelperTag__uget_anyType(this)
    Return 0
    Return 0
End Function
Function HelperTag__m_doEndTag_0%(this%)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(HelperTag__uget_logUtil(this), jr_str(jls_bbc388fb6a7f1c0c), this, jr_str(jls_097d532704a04a36))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    HelperTag__uset_anyType(this, 0)
    Return PropertiesTag__m_doEndTag_0(this)
    Return 0
    Return 0
End Function
; jstr jls_097d532704a04a36 "doEndTag"
; jstr jls_966c2cf1ba51a7c3 "Creating TagHelper with: ~000A"
; jstr jls_bbc388fb6a7f1c0c "Tag Ended"
; jstr jls_d192b52fb05b271d "doStartTag"

