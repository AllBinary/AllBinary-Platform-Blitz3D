; jpackage admin.tags
; jclass CategoryTag extends TableTag
; jfield CategoryTag logUtil xsl
Global CategoryTag__sinit% = 0
Function CategoryTag__clinit%()
    If (CategoryTag__sinit <> 0) Then
        Return 0
    EndIf
    CategoryTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function CategoryTag__initFields%(this%)
    CategoryTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, CategoryHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, CategoryRequestHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryTag__new_0%()
    Local this%
    CategoryTag__clinit()
    this = jnew(jcid_CategoryTag, jsize_CategoryTag)
    CategoryTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryTag__m_setXsl_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    CategoryTag__uset_xsl(this, l_value)
    Return 0
    Return 0
End Function
Function CategoryTag__m_viewCategory_0%(this%)
    Local l_anyType%, l_helperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(CategoryRequestHelperFactory__new_0(), jm_getPropertiesHashMap_0(this), CategoryTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_helperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jr_str(jls_ff9b45a6db5e723b), 0)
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
            l_error = jr_str(jls_b0a08539324d6c2e)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(CategoryTag__uget_logUtil(this), jgetf_EXCEPTION(CategoryTag__uget_commonStrings(this)), this, jr_str(jls_be66521c62c444ad), l_e)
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
Function CategoryTag__m_viewCategories_0%(this%)
    Local l_anyType%, l_helperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(CategoryRequestHelperFactory__new_0(), jm_getPropertiesHashMap_0(this), CategoryTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_helperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jr_str(jls_fd4af3b3d8197df1), 0)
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
            l_error = jr_str(jls_b81b3332c9bbc5fc)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(CategoryTag__uget_logUtil(this), jgetf_EXCEPTION(CategoryTag__uget_commonStrings(this)), this, jr_str(jls_b2dd77528585723a), l_e)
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
Function CategoryTag__m_doStartTag_0%(this%)
    Local l_output%, jt_0%, l_e%, jt_1%
    Repeat
        If (jm_isEnabled_0(this) <> 0) Then
            If (jm_getCommand_0(this) <> 0) Then
                jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_TEMPLATEFILENAME(TransformInfoData__s_getInstance_0()), CategoryTag__uget_xsl(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_VIEW(CategoryData__s_getInstance_0())) = 0) Then
                    l_output = jm_viewCategory_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_print_1__hS(jm_getOut_0(CategoryTag__uget_pageContext(this)), l_output)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_VIEW(CategoryData__s_getInstance_0())) = 0) Then
                    l_output = jm_viewCategories_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_print_1__hS(jm_getOut_0(CategoryTag__uget_pageContext(this)), l_output)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                Else
                    Return TableTag__m_doStartTag_0(this)
                EndIf
            EndIf
        EndIf
        Return CategoryTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(CategoryTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return CategoryTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(CategoryTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return CategoryTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_b0a08539324d6c2e "Failed to view a Category"
; jstr jls_b2dd77528585723a "viewCategories()"
; jstr jls_b81b3332c9bbc5fc "Failed to view a Categories"
; jstr jls_be66521c62c444ad "viewCategory()"
; jstr jls_fd4af3b3d8197df1 "viewCategories"
; jstr jls_ff9b45a6db5e723b "viewCategory"

