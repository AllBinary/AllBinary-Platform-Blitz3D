; jpackage tags
; jclass ValidationTransformTag extends TransformTag
; jfield ValidationTransformTag logUtil xslFile logic
Global ValidationTransformTag__sinit% = 0
Function ValidationTransformTag__clinit%()
    If (ValidationTransformTag__sinit <> 0) Then
        Return 0
    EndIf
    ValidationTransformTag__sinit = 1
    TransformTag__clinit()
    Return 0
    Return 0
End Function
Function ValidationTransformTag__initFields%(this%)
    ValidationTransformTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ValidationTransformTag__init_0%(this%)
    TransformTag__init_1(this, ValidatedViewHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ValidationTransformTag__initFields(this)
    ValidationTransformTag__uset_logic(this, 1)
    Return 0
    Return 0
End Function
Function ValidationTransformTag__new_0%()
    Local this%
    ValidationTransformTag__clinit()
    this = jnew(jcid_ValidationTransformTag, jsize_ValidationTransformTag)
    ValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ValidationTransformTag__m_setXsl_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    ValidationTransformTag__uset_xslFile(this, l_value)
    jm_setTemplateFile_1__hS(this, ValidationTransformTag__uget_xslFile(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ValidationTransformTag__m_setLogic_1__pZ%(this%, p_logic%)
    Local l_logic%
    l_logic = p_logic
    ValidationTransformTag__uset_logic(this, l_logic)
    Return 0
    Return 0
End Function
Function ValidationTransformTag__m_isValid_0%(this%)
    Local l_helperClass%, l_method%, l_result%, jt_0%, l_e%
    Repeat
        l_helperClass = jr_classNameOf(jm_getHelper_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jgetf_IS_VALID(ValidationTransformTag__uget_commonStrings(this)), 0)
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
            jm_put_4__hSOSU(ValidationTransformTag__uget_logUtil(this), jgetf_EXCEPTION(ValidationTransformTag__uget_commonStrings(this)), this, jgetf_IS_VALID(ValidationTransformTag__uget_commonStrings(this)), l_e)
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
Function ValidationTransformTag__m_validationInfo_0%(this%)
    Local l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%
    Repeat
        l_addressHelperClass = jr_classNameOf(jm_getHelper_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_a34f2628e4ee4eb6), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hUN(l_method, jm_getHelper_0(this), 0)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ValidationTransformTag__uget_logUtil(this), jgetf_EXCEPTION(ValidationTransformTag__uget_commonStrings(this)), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function ValidationTransformTag__m_doStartTag_0%(this%)
    Local l_stringBuffer%, l_request%, jt_0%, l_e%, jt_1%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_request = jm_getRequest_0(ValidationTransformTag__uget_pageContext(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_34b6e7743b865ecd))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getName_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_cb2ea732bd5e8dba))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hU(l_stringBuffer, jm_getObjectFile_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_1078084d158bf838))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hU(l_stringBuffer, jm_getRequestURI_0(l_request))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(ValidationTransformTag__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_DO_START_TAG(ValidationTransformTag__uget_tagStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_setHelper_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_0(this) <> 0) Then
            TransformTag__m_doStartTag_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_a0a0c9e9e38bb2b0))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hU(l_stringBuffer, jm_getObjectFile_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_c89222417e1a14bf))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendboolean_1__hZ(l_stringBuffer, ValidationTransformTag__uget_logic(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(ValidationTransformTag__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_DO_START_TAG(ValidationTransformTag__uget_tagStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (ValidationTransformTag__uget_logic(this) <> 0) Then
                Return ValidationTransformTag__uget_EVAL_BODY_INCLUDE(this)
            Else
                Return ValidationTransformTag__uget_SKIP_BODY(this)
            EndIf
        Else
            jm_print_1(jm_getOut_0(ValidationTransformTag__uget_pageContext(this)), jr_strOf(jm_validationInfo_0(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_a0a0c9e9e38bb2b0))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hU(l_stringBuffer, jm_getObjectFile_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_dce3c5936ab9def7))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_b3983079309b6057))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendboolean_1__hZ(l_stringBuffer, ValidationTransformTag__uget_logic(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(ValidationTransformTag__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_DO_START_TAG(ValidationTransformTag__uget_tagStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (ValidationTransformTag__uget_logic(this) <> 0) Then
                Return ValidationTransformTag__uget_SKIP_BODY(this)
            Else
                Return ValidationTransformTag__uget_EVAL_BODY_INCLUDE(this)
            EndIf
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
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(ValidationTransformTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return ValidationTransformTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(ValidationTransformTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return ValidationTransformTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ValidationTransformTag__m_doEndTag_0%(this%)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(ValidationTransformTag__uget_logUtil(this), jr_str(jls_bbc388fb6a7f1c0c), this, jr_str(jls_097d532704a04a36))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    ValidationTransformTag__uset_logic(this, 1)
    Return TransformTag__m_doEndTag_0(this)
    Return 0
    Return 0
End Function
; jstr jls_097d532704a04a36 "doEndTag"
; jstr jls_1078084d158bf838 "~000ARequest URI: "
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_34b6e7743b865ecd "ValidationViewTag Start For: "
; jstr jls_a0a0c9e9e38bb2b0 "View File: "
; jstr jls_a34f2628e4ee4eb6 "validationInfo"
; jstr jls_b3983079309b6057 "~000ALogic skips body if true="
; jstr jls_bbc388fb6a7f1c0c "Tag Ended"
; jstr jls_c89222417e1a14bf "~000ALogic includes body if true="
; jstr jls_cb2ea732bd5e8dba "~000AView FIle: "
; jstr jls_dce3c5936ab9def7 "~000AisValid()=false"

