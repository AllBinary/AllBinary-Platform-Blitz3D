; jpackage admin.tags
; jclass StoreFrontsTag extends TableTag
; jfield StoreFrontsTag logUtil
Global StoreFrontsTag__sinit% = 0
Function StoreFrontsTag__clinit%()
    If (StoreFrontsTag__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontsTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontsTag__initFields%(this%)
    StoreFrontsTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontsTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontsTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, StoreFrontsHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, StoreFrontsRequestHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontsTag__new_0%()
    Local this%
    StoreFrontsTag__clinit()
    this = jnew(jcid_StoreFrontsTag, jsize_StoreFrontsTag)
    StoreFrontsTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontsTag__m_generateSelect_0%(this%)
    Local l_anyType%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(jm_getTagHelperFactoryInterface_0(this), jm_getPropertiesHashMap_0(this), StoreFrontsTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(jr_classNameOf(l_anyType), jr_str(jls_169c6c7b692c1097), 0)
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
            l_error = jr_str(jls_f9e611898c0d3de7)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(StoreFrontsTag__uget_logUtil(this), jgetf_EXCEPTION(StoreFrontsTag__uget_commonStrings(this)), this, jr_str(jls_bf256ac7a9936954), l_e)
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
Function StoreFrontsTag__m_install_0%(this%)
    Local l_anyType%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(jm_getTagRequestHelperFactoryInterface_0(this), jm_getPropertiesHashMap_0(this), StoreFrontsTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(jr_classNameOf(l_anyType), jr_str(jls_19ad89bc3e3c9d7e), 0)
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
            l_error = jr_str(jls_f9e611898c0d3de7)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(StoreFrontsTag__uget_logUtil(this), jgetf_EXCEPTION(StoreFrontsTag__uget_commonStrings(this)), this, jr_str(jls_bf256ac7a9936954), l_e)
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
Function StoreFrontsTag__m_sendStoreCreatedEmails_0%(this%)
    Local l_anyType%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(jm_getTagRequestHelperFactoryInterface_0(this), jm_getPropertiesHashMap_0(this), StoreFrontsTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(jr_classNameOf(l_anyType), jr_str(jls_e08dad5125e5e990), 0)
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
            l_error = jr_str(jls_cdbd4d8f853cc5be)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(StoreFrontsTag__uget_logUtil(this), jgetf_EXCEPTION(StoreFrontsTag__uget_commonStrings(this)), this, jr_str(jls_47dd72f38dadae27), l_e)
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
Function StoreFrontsTag__m_doStartTag_0%(this%)
    Local l_storeFrontData%, jt_0%, l_e%, jt_1%
    Repeat
        If (jm_isEnabled_0(this) <> 0) Then
            If (jm_getCommand_0(this) <> 0) Then
                l_storeFrontData = StoreFrontData__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_SELECT(l_storeFrontData)) = 0) Then
                    jm_print_1(jm_getOut_0(StoreFrontsTag__uget_pageContext(this)), jr_strOf(jm_generateSelect_0(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSTALL(l_storeFrontData)) = 0) Then
                    jm_put_2__hSU(jm_getPropertiesHashMap_0(this), jr_str(jls_43b5c9175984c071), jm_getCurrent_0(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_put_2__hSU(jm_getPropertiesHashMap_0(this), jr_str(jls_fbb44b4487415b13), jm_getTotal_0(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_intValue_0(jm_getCurrent_0(this)) = jm_intValue_0(jm_getTotal_0(this))) Then
                        Return TagSupport__sget_EVAL_BODY_INCLUDE()
                    EndIf
                    jm_install_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSTALL_COMPLETE(l_storeFrontData)) = 0) Then
                    jm_sendStoreCreatedEmails_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    Return TableTag__m_doStartTag_0(this)
                EndIf
            EndIf
        EndIf
        Return StoreFrontsTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(StoreFrontsTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return StoreFrontsTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(StoreFrontsTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return StoreFrontsTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_169c6c7b692c1097 "generateSelect"
; jstr jls_19ad89bc3e3c9d7e "install"
; jstr jls_43b5c9175984c071 "current"
; jstr jls_47dd72f38dadae27 "sendStoreCreatedEmails()"
; jstr jls_bf256ac7a9936954 "generateSelect()"
; jstr jls_cdbd4d8f853cc5be "Failed to send email"
; jstr jls_e08dad5125e5e990 "sendStoreCreatedEmails"
; jstr jls_f9e611898c0d3de7 "Failed to generate storefronts select"
; jstr jls_fbb44b4487415b13 "total"

