; jpackage tags
; jclass ModifyTag extends HelperTag
; jfield ModifyTag logUtil
Global ModifyTag__sinit% = 0
Function ModifyTag__clinit%()
    If (ModifyTag__sinit <> 0) Then
        Return 0
    EndIf
    ModifyTag__sinit = 1
    HelperTag__clinit()
    Return 0
    Return 0
End Function
Function ModifyTag__initFields%(this%)
    ModifyTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ModifyTag__init_1%(this%, p_tagHelperFactoryInterface%)
    Local l_tagHelperFactoryInterface%
    l_tagHelperFactoryInterface = p_tagHelperFactoryInterface
    HelperTag__init_1(this, l_tagHelperFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ModifyTag__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(ModifyTag__uget_logUtil(this), jgetf_START(ModifyTag__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(ModifyTag__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ModifyTag__new_1%(p_tagHelperFactoryInterface%)
    Local this%
    ModifyTag__clinit()
    this = jnew(jcid_ModifyTag, jsize_ModifyTag)
    ModifyTag__init_1(this, p_tagHelperFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ModifyTag__m_insert_0%(this%)
    Local l_helperClass%, l_method%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_helperClass = jr_classNameOf(jm_getHelper_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jr_str(jls_e0df5f3dfd2650ae), 0)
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
        l_error = jr_str(jls_d741b0eb1bd65dfe)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ModifyTag__uget_logUtil(this), jgetf_EXCEPTION(ModifyTag__uget_commonStrings(this)), this, jr_str(jls_ea737e664d79da12), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ModifyTag__m_delete_0%(this%)
    Local l_helperClass%, l_method%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_helperClass = jr_classNameOf(jm_getHelper_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jgetf_delete(ModifyTag__uget_commonStrings(this)), 0)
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
        l_error = jr_str(jls_e274abcaad0a7fff)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ModifyTag__uget_logUtil(this), jgetf_EXCEPTION(ModifyTag__uget_commonStrings(this)), this, jr_str(jls_8afcdafdfdcc2862), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ModifyTag__m_update_0%(this%)
    Local l_helperClass%, l_method%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_helperClass = jr_classNameOf(jm_getHelper_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jr_str(jls_3ac340832f29c115), 0)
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
        l_error = jr_str(jls_0b14fc13980d925a)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ModifyTag__uget_logUtil(this), jgetf_EXCEPTION(ModifyTag__uget_commonStrings(this)), this, jr_str(jls_f469e410ff8a1f94), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ModifyTag__m_doStartTag_0%(this%)
    Local l_request%, l_stringBuffer%, l_commonStrings%, l_output%, jt_0%, l_e%, jt_1%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_request = jm_getRequest_0(ModifyTag__uget_pageContext(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_963d56efb4916c8d))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hU(l_stringBuffer, jm_getCommand_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_faa7a8be9fa9f0c0))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hU(l_stringBuffer, jm_getRequestURI_0(l_request))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(ModifyTag__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_DO_START_TAG(ModifyTag__uget_tagStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        EndIf
        If (jm_getCommand_0(this) <> 0) Then
            jm_setHelper_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT(l_commonStrings)) = 0) Then
                l_output = jm_insert_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_print_1__hS(jm_getOut_0(ModifyTag__uget_pageContext(this)), jr_concat(l_output, jr_str(jls_9039450fb67fb805)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DELETE(l_commonStrings)) = 0) Then
                l_output = jm_delete_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_print_1__hS(jm_getOut_0(ModifyTag__uget_pageContext(this)), jr_concat(l_output, jr_str(jls_9039450fb67fb805)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_UPDATE(l_commonStrings)) = 0) Then
                l_output = jm_update_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_print_1__hS(jm_getOut_0(ModifyTag__uget_pageContext(this)), jr_concat(l_output, jr_str(jls_9039450fb67fb805)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
        EndIf
        Return ModifyTag__uget_EVAL_BODY_INCLUDE(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(ModifyTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return ModifyTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(ModifyTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return ModifyTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0b14fc13980d925a "Failed to update"
; jstr jls_3ac340832f29c115 "update"
; jstr jls_8afcdafdfdcc2862 "delete()"
; jstr jls_9039450fb67fb805 "<br />"
; jstr jls_963d56efb4916c8d "Command: "
; jstr jls_d741b0eb1bd65dfe "Failed to insert"
; jstr jls_e0df5f3dfd2650ae "insert"
; jstr jls_e274abcaad0a7fff "Failed to delete"
; jstr jls_ea737e664d79da12 "insert()"
; jstr jls_f469e410ff8a1f94 "update()"
; jstr jls_faa7a8be9fa9f0c0 " Request URI: "

