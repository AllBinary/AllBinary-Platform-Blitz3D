; jpackage tags
; jclass XmlValidationTransformTag extends TransformTag
; jfield XmlValidationTransformTag logUtil
Global XmlValidationTransformTag__sinit% = 0
Function XmlValidationTransformTag__clinit%()
    If (XmlValidationTransformTag__sinit <> 0) Then
        Return 0
    EndIf
    XmlValidationTransformTag__sinit = 1
    TransformTag__clinit()
    Return 0
    Return 0
End Function
Function XmlValidationTransformTag__initFields%(this%)
    XmlValidationTransformTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XmlValidationTransformTag__init_0%(this%)
    TransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlValidationTransformTag__initFields(this)
    Return 0
    Return 0
End Function
Function XmlValidationTransformTag__new_0%()
    Local this%
    XmlValidationTransformTag__clinit()
    this = jnew(jcid_XmlValidationTransformTag, jsize_XmlValidationTransformTag)
    XmlValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function XmlValidationTransformTag__m_isValid_0%(this%)
    Local l_helperClass%, l_method%, l_result%, jt_0%, l_e%
    Repeat
        l_helperClass = jr_classNameOf(jm_getHelper_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jgetf_IS_VALID(XmlValidationTransformTag__uget_commonStrings(this)), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hUN(l_method, jm_getHelper_0(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_result)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(XmlValidationTransformTag__uget_logUtil(this), jgetf_EXCEPTION(XmlValidationTransformTag__uget_commonStrings(this)), this, jgetf_IS_VALID(XmlValidationTransformTag__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XmlValidationTransformTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        jm_setHelper_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_0(this) <> 0) Then
            TransformTag__m_doStartTag_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return XmlValidationTransformTag__uget_EVAL_BODY_INCLUDE(this)
        Else
            TransformTag__m_doStartTag_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return XmlValidationTransformTag__uget_SKIP_BODY(this)
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(XmlValidationTransformTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return XmlValidationTransformTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(XmlValidationTransformTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return XmlValidationTransformTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

