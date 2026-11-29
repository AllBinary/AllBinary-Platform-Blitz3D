; jpackage admin.taghelpers
; jclass ShippingHelper extends TagHelper
; jfield ShippingHelper logUtil weblisketSession storeFrontInterface propertiesHashMap pageContext request shippingType
Global ShippingHelper__sinit% = 0
Function ShippingHelper__clinit%()
    If (ShippingHelper__sinit <> 0) Then
        Return 0
    EndIf
    ShippingHelper__sinit = 1
    TagHelper__clinit()
    Return 0
    Return 0
End Function
Function ShippingHelper__initFields%(this%)
    ShippingHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%, l_storeName%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingHelper__initFields(this)
    ShippingHelper__uset_pageContext(this, l_pageContext)
    ShippingHelper__uset_request(this, jm_getRequest_0(l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeName = jm_get_1__hS(l_hashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_storeName <> 0) Then
        ShippingHelper__uset_storeFrontInterface(this, StoreFrontFactory__s_getInstance_1__hS(l_storeName))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    ShippingHelper__uset_weblisketSession(this, WeblisketSession__new_2(l_hashMap, l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_getFormData_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    ShippingHelper__clinit()
    this = jnew(jcid_ShippingHelper, jsize_ShippingHelper)
    ShippingHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShippingHelper__m_getFormData_0%(this%)
    ShippingHelper__uset_shippingType(this, jm_getParameter_1__hS(ShippingHelper__uget_request(this), ShippingMethodData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingHelper__m_setShippingType_0%(this%)
    Local l_success%, l_order%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_109da7798d67603a)
        l_order = jm_getOrder_0(ShippingHelper__uget_weblisketSession(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setShippingMethod_1__hS(l_order, ShippingHelper__uget_shippingType(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(ShippingHelper__uget_logUtil(this), l_success, this, jr_str(jls_105e72bdc508758e))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_4cef655fad160e0d)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ShippingHelper__uget_logUtil(this), jgetf_EXCEPTION(ShippingHelper__uget_commonStrings(this)), this, jr_str(jls_105e72bdc508758e), l_e)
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
; jstr jls_105e72bdc508758e "setShippingType()"
; jstr jls_109da7798d67603a "Successfully Set Shipping Type"
; jstr jls_4cef655fad160e0d "Failed to view Shipping Type"

