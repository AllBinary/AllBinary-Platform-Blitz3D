; jpackage admin.taghelpers
; jclass OrderItemsRequestHelper extends TagHelper
; jfield OrderItemsRequestHelper logUtil request id groupId status
Global OrderItemsRequestHelper__sinit% = 0
Function OrderItemsRequestHelper__clinit%()
    If (OrderItemsRequestHelper__sinit <> 0) Then
        Return 0
    EndIf
    OrderItemsRequestHelper__sinit = 1
    TagHelper__clinit()
    Return 0
    Return 0
End Function
Function OrderItemsRequestHelper__initFields%(this%)
    OrderItemsRequestHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderItemsRequestHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderItemsRequestHelper__initFields(this)
    OrderItemsRequestHelper__uset_request(this, jm_getRequest_0(l_pageContext))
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
Function OrderItemsRequestHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    OrderItemsRequestHelper__clinit()
    this = jnew(jcid_OrderItemsRequestHelper, jsize_OrderItemsRequestHelper)
    OrderItemsRequestHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderItemsRequestHelper__m_getFormData_0%(this%)
    OrderItemsRequestHelper__uset_id(this, jm_getParameter_1__hS(OrderItemsRequestHelper__uget_request(this), OrderData__sget_ID()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderItemsRequestHelper__uset_groupId(this, jm_getParameter_1__hS(OrderItemsRequestHelper__uget_request(this), ShippingMethodData__sget_GROUP()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderItemsRequestHelper__uset_status(this, jm_getParameter_1__hS(OrderItemsRequestHelper__uget_request(this), OrderHistoryData__sget_STATUS()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderItemsRequestHelper__m_setOrderStatus_1__pS%(this%, p_newStatus%)
    Local l_newStatus%, l_success%, jt_0%, l_e%, l_error%
    l_newStatus = p_newStatus
    Repeat
        If (l_newStatus = 0) Then
            l_newStatus = OrderItemsRequestHelper__uget_status(this)
        EndIf
        l_success = jr_concat(jr_str(jls_c2cb3cbd177c5cc4), l_newStatus)
        jm_setStatus_3__hSSS(OrderItemsEntityFactory__s_getInstance_0(), OrderItemsRequestHelper__uget_id(this), OrderItemsRequestHelper__uget_groupId(this), l_newStatus)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(OrderItemsRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_e3d9ba6bd7d18654))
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
        l_error = jr_str(jls_2f5de80c3b58edd0)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(OrderItemsRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(OrderItemsRequestHelper__uget_commonStrings(this)), this, jr_str(jls_e3d9ba6bd7d18654), l_e)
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
Function OrderItemsRequestHelper__m_setOrderStatus_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_concat(jr_str(jls_c2cb3cbd177c5cc4), OrderItemsRequestHelper__uget_status(this))
        jm_setStatus_3__hSSS(OrderItemsEntityFactory__s_getInstance_0(), OrderItemsRequestHelper__uget_id(this), OrderItemsRequestHelper__uget_groupId(this), OrderItemsRequestHelper__uget_status(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(OrderItemsRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_e3d9ba6bd7d18654))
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
        l_error = jr_str(jls_2f5de80c3b58edd0)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(OrderItemsRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(OrderItemsRequestHelper__uget_commonStrings(this)), this, jr_str(jls_e3d9ba6bd7d18654), l_e)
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
; jstr jls_2f5de80c3b58edd0 "Failed to view order table"
; jstr jls_c2cb3cbd177c5cc4 "Status successfully set to: "
; jstr jls_e3d9ba6bd7d18654 "setOrderStatus(newStatus)"

