; jpackage tags
; jclass TransformTag extends TransformInfoTag
; jfield TransformTag logUtil
Global TransformTag__sinit% = 0
Function TransformTag__clinit%()
    If (TransformTag__sinit <> 0) Then
        Return 0
    EndIf
    TransformTag__sinit = 1
    TransformInfoTag__clinit()
    Return 0
    Return 0
End Function
Function TransformTag__initFields%(this%)
    TransformTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformTag__init_0%(this%)
    TransformInfoTag__init_1(this, ViewHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformTag__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformTag__uget_logUtil(this), jgetf_START(TransformTag__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(TransformTag__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TransformTag__new_0%()
    Local this%
    TransformTag__clinit()
    this = jnew(jcid_TransformTag, jsize_TransformTag)
    TransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformTag__init_1%(this%, p_tagHelperFactoryInterface%)
    Local l_tagHelperFactoryInterface%
    l_tagHelperFactoryInterface = p_tagHelperFactoryInterface
    TransformInfoTag__init_1(this, l_tagHelperFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformTag__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformTag__uget_logUtil(this), jgetf_START(TransformTag__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(TransformTag__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TransformTag__new_1%(p_tagHelperFactoryInterface%)
    Local this%
    TransformTag__clinit()
    this = jnew(jcid_TransformTag, jsize_TransformTag)
    TransformTag__init_1(this, p_tagHelperFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformTag__m_view_0%(this%)
    Local l_result%, jt_0%, l_e%
    Repeat
        l_result = jm_invoke_2__hUN(jm_getMethod_2__hSN(jr_classNameOf(jm_getHelper_0(this)), jr_str(jls_1bda80f2be4d3658), 0), jm_getHelper_0(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TransformTag__uget_logUtil(this), jgetf_EXCEPTION(TransformTag__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
Function TransformTag__m_doStartTag_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%, jt_1%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformTag__uget_logUtil(this), jr_concat(jr_str(jls_dccb6fe655fdbd17), jm_toString_0(jm_getPropertiesHashMap_0(this))), this, jgetf_DO_START_TAG(TransformTag__uget_tagStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_2f63c2d594e18bad))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getName_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_0b268b5ed02a967c))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hU(l_stringBuffer, jm_getObjectFile_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(TransformTag__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_DO_START_TAG(TransformTag__uget_tagStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_setHelper_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_print_1(jm_getOut_0(TransformTag__uget_pageContext(this)), jr_strOf(jm_view_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformTag__uget_logUtil(this), jr_str(jls_eeee1378978fb1bb), this, jgetf_DO_START_TAG(TransformTag__uget_tagStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return TransformTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(TransformTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return TransformTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(TransformTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return TransformTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0b268b5ed02a967c "~000AViewFile: "
; jstr jls_1bda80f2be4d3658 "view"
; jstr jls_2f63c2d594e18bad "ViewTag Start For: "
; jstr jls_dccb6fe655fdbd17 "Creating with: ~000A"
; jstr jls_e7d89f033c027be4 "view()"
; jstr jls_eeee1378978fb1bb "Tag End"

