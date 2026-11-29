; jpackage admin.tags
; jclass ShippingTag extends CustomTagSupport
; jfield ShippingTag logUtil command storeName propertiesHashMap
Global ShippingTag__sinit% = 0
Function ShippingTag__clinit%()
    If (ShippingTag__sinit <> 0) Then
        Return 0
    EndIf
    ShippingTag__sinit = 1
    CustomTagSupport__clinit()
    Return 0
    Return 0
End Function
Function ShippingTag__initFields%(this%)
    ShippingTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingTag__init_0%(this%)
    CustomTagSupport__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingTag__initFields(this)
    Return 0
    Return 0
End Function
Function ShippingTag__new_0%()
    Local this%
    ShippingTag__clinit()
    this = jnew(jcid_ShippingTag, jsize_ShippingTag)
    ShippingTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShippingTag__m_setCommand_1__pS%(this%, p_command%)
    Local l_command%
    l_command = p_command
    ShippingTag__uset_command(this, l_command)
    Return 0
    Return 0
End Function
Function ShippingTag__m_setStoreName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    ShippingTag__uset_storeName(this, l_value)
    Return 0
    Return 0
End Function
Function ShippingTag__m_setShippingType_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hOU(ShippingHelperFactory__new_0(), ShippingTag__uget_propertiesHashMap(this), ShippingTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_0a162cbbfe464af4), 0)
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
            l_error = jr_str(jls_4cef655fad160e0d)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(ShippingTag__uget_logUtil(this), jgetf_EXCEPTION(ShippingTag__uget_commonStrings(this)), this, jr_str(jls_105e72bdc508758e), l_e)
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
Function ShippingTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        If (ShippingTag__uget_command(this) <> 0) Then
            ShippingTag__uset_propertiesHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSS(ShippingTag__uget_propertiesHashMap(this), jgetf_NAME(StoreFrontData__s_getInstance_0()), ShippingTag__uget_storeName(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(ShippingTag__uget_command(this), GLOBALS2__sget_SETSHIPPINGTYPE()) = 0) Then
                jm_setShippingType_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Return ShippingTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(ShippingTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return ShippingTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(ShippingTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return ShippingTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0a162cbbfe464af4 "setShippingType"
; jstr jls_105e72bdc508758e "setShippingType()"
; jstr jls_4cef655fad160e0d "Failed to view Shipping Type"

