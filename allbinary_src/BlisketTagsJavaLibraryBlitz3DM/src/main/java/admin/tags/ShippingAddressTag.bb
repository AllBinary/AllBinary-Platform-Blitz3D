; jpackage admin.tags
; jclass ShippingAddressTag extends TableTag
; jfield ShippingAddressTag logUtil value
Global ShippingAddressTag__sinit% = 0
Function ShippingAddressTag__clinit%()
    If (ShippingAddressTag__sinit <> 0) Then
        Return 0
    EndIf
    ShippingAddressTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function ShippingAddressTag__initFields%(this%)
    ShippingAddressTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingAddressTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingAddressTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, ShippingAddressHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, ShippingAddressHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingAddressTag__new_0%()
    Local this%
    ShippingAddressTag__clinit()
    this = jnew(jcid_ShippingAddressTag, jsize_ShippingAddressTag)
    ShippingAddressTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShippingAddressTag__m_setValue_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    ShippingAddressTag__uset_value(this, l_value)
    Return 0
    Return 0
End Function
Function ShippingAddressTag__m_set_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(ShippingAddressHelperFactory__new_0(), jm_getPropertiesHashMap_0(this), ShippingAddressTag__uget_pageContext(this))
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
            l_error = jr_str(jls_6e17d5869f3b9a33)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(ShippingAddressTag__uget_logUtil(this), jgetf_EXCEPTION(ShippingAddressTag__uget_commonStrings(this)), this, jr_str(jls_4d3be1c35a72b936), l_e)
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
Function ShippingAddressTag__m_setToBillingAddress_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(ShippingAddressHelperFactory__new_0(), jm_getPropertiesHashMap_0(this), ShippingAddressTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_a7f9aa5a47bb0e31), 0)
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
            l_error = jr_str(jls_0fdb616d95aef7dc)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(ShippingAddressTag__uget_logUtil(this), jgetf_EXCEPTION(ShippingAddressTag__uget_commonStrings(this)), this, jr_str(jls_424f0d47d0c40991), l_e)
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
Function ShippingAddressTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        If (jm_isEnabled_0(this) <> 0) Then
            If (jm_getCommand_0(this) <> 0) Then
                If (jm_compareTo_1__hS(jm_getCommand_0(this), ShippingAddressData__sget_SELECT()) = 0) Then
                    jm_set_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Return ShippingAddressTag__uget_EVAL_BODY_INCLUDE(this)
                ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), ShippingAddressData__sget_SETTOBILLINGADDRESS()) = 0) Then
                    jm_setToBillingAddress_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    Return TableTag__m_doStartTag_0(this)
                EndIf
            EndIf
        EndIf
        Return ShippingAddressTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(ShippingAddressTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return ShippingAddressTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(ShippingAddressTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return ShippingAddressTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0fdb616d95aef7dc "Failed Setting Shipping address to Billing Address"
; jstr jls_424f0d47d0c40991 "setShippingAddressToBillingAddress()"
; jstr jls_4d3be1c35a72b936 "set()"
; jstr jls_6e17d5869f3b9a33 "Failed to set Shipping Address"
; jstr jls_a7f9aa5a47bb0e31 "setToBillingAddress"
; jstr jls_cdaeeeba9b4a4c5e "set"

