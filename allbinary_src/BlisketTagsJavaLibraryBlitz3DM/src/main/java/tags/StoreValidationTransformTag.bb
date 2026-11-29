; jpackage tags
; jclass StoreValidationTransformTag extends ValidationTransformTag
; jfield StoreValidationTransformTag logUtil storeName
Global StoreValidationTransformTag__sinit% = 0
Function StoreValidationTransformTag__clinit%()
    If (StoreValidationTransformTag__sinit <> 0) Then
        Return 0
    EndIf
    StoreValidationTransformTag__sinit = 1
    ValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function StoreValidationTransformTag__initFields%(this%)
    StoreValidationTransformTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreValidationTransformTag__init_0%(this%)
    ValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreValidationTransformTag__initFields(this)
    Return 0
    Return 0
End Function
Function StoreValidationTransformTag__new_0%()
    Local this%
    StoreValidationTransformTag__clinit()
    this = jnew(jcid_StoreValidationTransformTag, jsize_StoreValidationTransformTag)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreValidationTransformTag__m_setStoreName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    StoreValidationTransformTag__uset_storeName(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_NAME(StoreFrontData__s_getInstance_0()), StoreValidationTransformTag__uget_storeName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreValidationTransformTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(StoreValidationTransformTag__uget_logUtil(this), jr_str(jls_37ac2e5839d982f1), this, jgetf_DO_START_TAG(StoreValidationTransformTag__uget_tagStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return ValidationTransformTag__m_doStartTag_0(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(StoreValidationTransformTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return StoreValidationTransformTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_37ac2e5839d982f1 "Tag Start"

