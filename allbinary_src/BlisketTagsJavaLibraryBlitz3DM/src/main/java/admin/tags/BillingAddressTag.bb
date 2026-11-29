; jpackage admin.tags
; jclass BillingAddressTag extends TableTag
; jfield BillingAddressTag logUtil value
Global BillingAddressTag__sinit% = 0
Function BillingAddressTag__clinit%()
    If (BillingAddressTag__sinit <> 0) Then
        Return 0
    EndIf
    BillingAddressTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function BillingAddressTag__initFields%(this%)
    BillingAddressTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BillingAddressTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BillingAddressTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, BillingAddressHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, BillingAddressHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BillingAddressTag__new_0%()
    Local this%
    BillingAddressTag__clinit()
    this = jnew(jcid_BillingAddressTag, jsize_BillingAddressTag)
    BillingAddressTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BillingAddressTag__m_setValue_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    BillingAddressTag__uset_value(this, l_value)
    Return 0
    Return 0
End Function
Function BillingAddressTag__m_set_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(BillingAddressHelperFactory__new_0(), jm_getPropertiesHashMap_0(this), BillingAddressTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_cdaeeeba9b4a4c5e), 0)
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
            l_error = jr_str(jls_08dd985d314abfe9)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(BillingAddressTag__uget_logUtil(this), jgetf_EXCEPTION(BillingAddressTag__uget_commonStrings(this)), this, jr_str(jls_4d3be1c35a72b936), l_e)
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
Function BillingAddressTag__m_setToShippingAddress_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(BillingAddressHelperFactory__new_0(), jm_getPropertiesHashMap_0(this), BillingAddressTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_19eea52f1fbc72b6), 0)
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
            l_error = jr_str(jls_263b832cf90d0fbf)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(BillingAddressTag__uget_logUtil(this), jgetf_EXCEPTION(BillingAddressTag__uget_commonStrings(this)), this, jr_str(jls_76b3861735dd99ba), l_e)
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
Function BillingAddressTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        If (jm_isEnabled_0(this) <> 0) Then
            If (jm_getCommand_0(this) <> 0) Then
                If (jm_compareTo_1__hS(jm_getCommand_0(this), BillingAddressData__sget_SELECT()) = 0) Then
                    jm_set_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Return BillingAddressTag__uget_EVAL_BODY_INCLUDE(this)
                ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), BillingAddressData__sget_SETTOSHIPPINGADDRESS()) = 0) Then
                    jm_setToShippingAddress_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    Return TableTag__m_doStartTag_0(this)
                EndIf
            EndIf
        EndIf
        Return BillingAddressTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(BillingAddressTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return BillingAddressTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(BillingAddressTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return BillingAddressTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_08dd985d314abfe9 "Failed to set billing Address"
; jstr jls_19eea52f1fbc72b6 "setToShippingAddress"
; jstr jls_263b832cf90d0fbf "Failed to Set Billing address to Shipping Address"
; jstr jls_4d3be1c35a72b936 "set()"
; jstr jls_76b3861735dd99ba "setToShippingAddress()"
; jstr jls_cdaeeeba9b4a4c5e "set"

