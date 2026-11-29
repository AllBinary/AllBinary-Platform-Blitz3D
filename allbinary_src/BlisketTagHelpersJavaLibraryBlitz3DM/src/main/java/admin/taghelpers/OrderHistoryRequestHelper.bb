; jpackage admin.taghelpers
; jclass OrderHistoryRequestHelper extends TagHelper
; jfield OrderHistoryRequestHelper logUtil abeClientInformation request id groupId status
Global OrderHistoryRequestHelper__sinit% = 0
Function OrderHistoryRequestHelper__clinit%()
    If (OrderHistoryRequestHelper__sinit <> 0) Then
        Return 0
    EndIf
    OrderHistoryRequestHelper__sinit = 1
    TagHelper__clinit()
    Return 0
    Return 0
End Function
Function OrderHistoryRequestHelper__initFields%(this%)
    OrderHistoryRequestHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryRequestHelper__uset_abeClientInformation(this, ServiceClientInformationInterfaceFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryRequestHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryRequestHelper__initFields(this)
    OrderHistoryRequestHelper__uset_request(this, jm_getRequest_0(l_pageContext))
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
Function OrderHistoryRequestHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    OrderHistoryRequestHelper__clinit()
    this = jnew(jcid_OrderHistoryRequestHelper, jsize_OrderHistoryRequestHelper)
    OrderHistoryRequestHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderHistoryRequestHelper__m_getFormData_0%(this%)
    OrderHistoryRequestHelper__uset_id(this, jm_getParameter_1__hS(OrderHistoryRequestHelper__uget_request(this), OrderData__sget_ID()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryRequestHelper__uset_groupId(this, jm_getParameter_1__hS(OrderHistoryRequestHelper__uget_request(this), ShippingMethodData__sget_GROUP()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryRequestHelper__uset_status(this, jm_getParameter_1__hS(OrderHistoryRequestHelper__uget_request(this), OrderHistoryData__sget_STATUS()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryRequestHelper__m_setOrderStatus_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        If (jm_compareTo_1__hS(OrderHistoryRequestHelper__uget_groupId(this), jgetf_ZERO(CommonPhoneStrings__s_getInstance_0())) <> 0) Then
            If (jm_isEverythingShipped_1__hS(OrderItemsEntityFactory__s_getInstance_0(), OrderHistoryRequestHelper__uget_id(this)) <> 0) Then
                OrderHistoryRequestHelper__uset_status(this, OrderHistoryData__sget_SHIPPED())
            Else
                OrderHistoryRequestHelper__uset_status(this, OrderHistoryData__sget_PARTIALLYSHIPPED())
            EndIf
        EndIf
        l_success = jr_concat(jr_str(jls_c2cb3cbd177c5cc4), OrderHistoryRequestHelper__uget_status(this))
        jm_setStatus_2__hSS(OrderHistoryEntityFactory__s_getInstance_0(), OrderHistoryRequestHelper__uget_id(this), OrderHistoryRequestHelper__uget_status(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(OrderHistoryRequestHelper__uget_logUtil(this), jr_str(jls_505a83f220c02df2), this, jr_str(jls_b3f76f4b44336a2c))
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
        l_error = jr_str(jls_1986e41a26d8749c)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(OrderHistoryRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(OrderHistoryRequestHelper__uget_commonStrings(this)), this, jr_str(jls_b3f76f4b44336a2c), l_e)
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
Function OrderHistoryRequestHelper__m_setOrderStatus_1__pS%(this%, p_newStatus%)
    Local l_newStatus%, l_success%, l_orderHistory%, jt_0%, l_e%, l_error%
    l_newStatus = p_newStatus
    Repeat
        If (l_newStatus = 0) Then
            l_newStatus = OrderHistoryRequestHelper__uget_status(this)
        EndIf
        l_success = jr_concat(jr_str(jls_c2cb3cbd177c5cc4), l_newStatus)
        jm_setStatus_2__hSS(OrderHistoryEntityFactory__s_getInstance_0(), OrderHistoryRequestHelper__uget_id(this), l_newStatus)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_orderHistory = jm_getOrder_1__hS(OrderHistoryEntityFactory__s_getInstance_0(), OrderHistoryRequestHelper__uget_id(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_process_0(OrderStatusEmail__new_2(OrderHistoryRequestHelper__uget_abeClientInformation(this), l_orderHistory))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(OrderHistoryRequestHelper__uget_logUtil(this), jr_str(jls_505a83f220c02df2), this, jr_str(jls_b3f76f4b44336a2c))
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
            jm_put_4__hSOSU(OrderHistoryRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(OrderHistoryRequestHelper__uget_commonStrings(this)), this, jr_str(jls_e3d9ba6bd7d18654), l_e)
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
; jstr jls_1986e41a26d8749c "Failed to set order status"
; jstr jls_2f5de80c3b58edd0 "Failed to view order table"
; jstr jls_505a83f220c02df2 "Success"
; jstr jls_b3f76f4b44336a2c "setOrderStatus()"
; jstr jls_c2cb3cbd177c5cc4 "Status successfully set to: "
; jstr jls_e3d9ba6bd7d18654 "setOrderStatus(newStatus)"

