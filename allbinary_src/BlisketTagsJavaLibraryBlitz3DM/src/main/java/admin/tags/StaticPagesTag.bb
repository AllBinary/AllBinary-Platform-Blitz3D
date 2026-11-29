; jpackage admin.tags
; jclass StaticPagesTag extends TableTag
; jfield StaticPagesTag logUtil xslFile
Global StaticPagesTag__sinit% = 0
Function StaticPagesTag__clinit%()
    If (StaticPagesTag__sinit <> 0) Then
        Return 0
    EndIf
    StaticPagesTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function StaticPagesTag__initFields%(this%)
    StaticPagesTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPagesTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticPagesTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, StaticPagesHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, StaticPagesRequestHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPagesTag__new_0%()
    Local this%
    StaticPagesTag__clinit()
    this = jnew(jcid_StaticPagesTag, jsize_StaticPagesTag)
    StaticPagesTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StaticPagesTag__m_setXsl_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    StaticPagesTag__uset_xslFile(this, l_value)
    Return 0
    Return 0
End Function
Function StaticPagesTag__m_generateStaticPages_0%(this%)
    Local l_anyType%, l_helperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(StaticPagesRequestHelperFactory__new_0(), jm_getPropertiesHashMap_0(this), StaticPagesTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_helperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jr_str(jls_1a3507e255a29f0a), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            l_error = jr_str(jls_414711b5eb51f22a)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(StaticPagesTag__uget_logUtil(this), jgetf_EXCEPTION(StaticPagesTag__uget_commonStrings(this)), this, jr_str(jls_b8f29b67813d14d0), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return l_error
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPagesTag__m_makePublic_0%(this%)
    Local l_anyType%, l_helperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(StaticPagesRequestHelperFactory__new_0(), jm_getPropertiesHashMap_0(this), StaticPagesTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_helperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jr_str(jls_6054a14f150c5cac), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            l_error = jr_str(jls_e42823f45ab6e402)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(StaticPagesTag__uget_logUtil(this), jgetf_EXCEPTION(StaticPagesTag__uget_commonStrings(this)), this, jr_str(jls_156b1054dd33dc63), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return l_error
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPagesTag__m_doStartTag_0%(this%)
    Local l_output%, jt_0%, l_e%, jt_1%
    Repeat
        If (jm_isEnabled_0(this) <> 0) Then
            If (jm_getCommand_0(this) <> 0) Then
                If (jm_compareTo_1__hS(jm_getCommand_0(this), SearchData__sget_GENERATESTATICPAGES()) = 0) Then
                    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_TEMPLATEFILENAME(TransformInfoData__s_getInstance_0()), StaticPagesTag__uget_xslFile(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_output = jm_generateStaticPages_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_print_1__hS(jm_getOut_0(StaticPagesTag__uget_pageContext(this)), l_output)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), SearchData__sget_MAKEPUBLIC()) = 0) Then
                    l_output = jm_makePublic_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_print_1__hS(jm_getOut_0(StaticPagesTag__uget_pageContext(this)), l_output)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                Else
                    Return TableTag__m_doStartTag_0(this)
                EndIf
            EndIf
        EndIf
        Return StaticPagesTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(StaticPagesTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return StaticPagesTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(StaticPagesTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return StaticPagesTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_156b1054dd33dc63 "makePublic()"
; jstr jls_1a3507e255a29f0a "generateStaticPages"
; jstr jls_414711b5eb51f22a "Failed to generate staticpages table"
; jstr jls_6054a14f150c5cac "makePublic"
; jstr jls_b8f29b67813d14d0 "generateStaticPages()"
; jstr jls_e42823f45ab6e402 "Failed to makePublic"

