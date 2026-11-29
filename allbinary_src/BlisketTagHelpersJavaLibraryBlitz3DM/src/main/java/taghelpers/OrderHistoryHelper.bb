; jpackage taghelpers
; jclass OrderHistoryHelper extends TagHelper
; jfield OrderHistoryHelper logUtil weblisketSession storeFrontInterface propertiesHashMap pageContext request streetAddress id groupId status newStatus
Global OrderHistoryHelper__sinit% = 0
Function OrderHistoryHelper__clinit%()
    If (OrderHistoryHelper__sinit <> 0) Then
        Return 0
    EndIf
    OrderHistoryHelper__sinit = 1
    TagHelper__clinit()
    Return 0
    Return 0
End Function
Function OrderHistoryHelper__initFields%(this%)
    OrderHistoryHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryHelper__init_2%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%, l_storeName%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryHelper__initFields(this)
    OrderHistoryHelper__uset_propertiesHashMap(this, l_propertiesHashMap)
    OrderHistoryHelper__uset_pageContext(this, l_pageContext)
    OrderHistoryHelper__uset_request(this, jm_getRequest_0(l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeName = jm_get_1__hS(l_propertiesHashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryHelper__uset_newStatus(this, jm_get_1__hS(l_propertiesHashMap, OrderHistoryData__sget_STATUS()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_storeName <> 0) Then
        OrderHistoryHelper__uset_storeFrontInterface(this, StoreFrontFactory__s_getInstance_1__hS(l_storeName))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_getFormData_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryHelper__new_2%(p_propertiesHashMap%, p_pageContext%)
    Local this%
    OrderHistoryHelper__clinit()
    this = jnew(jcid_OrderHistoryHelper, jsize_OrderHistoryHelper)
    OrderHistoryHelper__init_2(this, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderHistoryHelper__m_getFormData_0%(this%)
    OrderHistoryHelper__uset_id(this, jm_getParameter_1__hS(OrderHistoryHelper__uget_request(this), OrderData__sget_ID()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryHelper__uset_groupId(this, jm_getParameter_1__hS(OrderHistoryHelper__uget_request(this), ShippingMethodData__sget_GROUP()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (OrderHistoryHelper__uget_newStatus(this) = 0) Then
        OrderHistoryHelper__uset_newStatus(this, jm_getParameter_1__hS(OrderHistoryHelper__uget_request(this), OrderHistoryData__sget_STATUS()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistoryHelper__m_setOrderStatus_0%(this%)
    Local l_success%, l_orderReviewInterface%, l_status%, l_orderHistoryEntityInterface%, jt_0%
    Local l_e%, l_error%
    Repeat
        l_success = jr_concat(jr_str(jls_c2cb3cbd177c5cc4), OrderHistoryHelper__uget_status(this))
        l_orderReviewInterface = OrderHistoryFactory__s_getInstance_1__hS(OrderHistoryHelper__uget_id(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_status = jm_getStatus_0(l_orderReviewInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(l_status, OrderHistoryData__sget_CANCELLED()) = 0) Then
            Return jr_concat(jr_concat(jr_str(jls_733154f7eeee6cd4), OrderHistoryHelper__uget_id(this)), jr_str(jls_c735a509b2ee42c3))
        ElseIf (jm_compareTo_1__hS(l_status, OrderHistoryData__sget_SHIPPED()) = 0) Then
            Return jr_concat(jr_concat(jr_str(jls_733154f7eeee6cd4), OrderHistoryHelper__uget_id(this)), jr_str(jls_c4a895267448cdf0))
        ElseIf (jm_compareTo_1__hS(l_status, OrderHistoryData__sget_PREPROCESSING()) = 0) Then
            Return jr_concat(jr_concat(jr_str(jls_733154f7eeee6cd4), OrderHistoryHelper__uget_id(this)), jr_str(jls_b6228e34c0bfcd4a))
        ElseIf (jm_compareTo_1__hS(l_status, OrderHistoryData__sget_PARTIALLYSHIPPED()) = 0) Then
            Return jr_concat(jr_concat(jr_str(jls_733154f7eeee6cd4), OrderHistoryHelper__uget_id(this)), jr_str(jls_645c1e2e57c60164))
        ElseIf (jm_compareTo_1__hS(l_status, OrderHistoryData__sget_PROCESSING()) = 0) Then
            l_orderHistoryEntityInterface = OrderHistoryEntityFactory__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setStatus_2__hSS(l_orderHistoryEntityInterface, OrderHistoryHelper__uget_id(this), OrderHistoryHelper__uget_newStatus(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return jr_concat(jr_concat(jr_str(jls_733154f7eeee6cd4), OrderHistoryHelper__uget_id(this)), jr_str(jls_b6228e34c0bfcd4a))
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(OrderHistoryHelper__uget_logUtil(this), l_success, this, jr_str(jls_b3f76f4b44336a2c))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jr_str(jls_39b81746cd77d6e9)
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
            jm_put_4__hSOSU(OrderHistoryHelper__uget_logUtil(this), jgetf_EXCEPTION(OrderHistoryHelper__uget_commonStrings(this)), this, jr_str(jls_b3f76f4b44336a2c), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_concat(jr_concat(jr_concat(jr_concat(l_error, jr_str(jls_c5a0e9b5c299ec39)), jr_str(jls_0351423b6e08d795)), jr_strOf(l_e)), jr_str(jls_c5a0e9b5c299ec39))
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0351423b6e08d795 "Exception: "
; jstr jls_1986e41a26d8749c "Failed to set order status"
; jstr jls_39b81746cd77d6e9 "Error Setting Order Status"
; jstr jls_645c1e2e57c60164 " Partially Shipped. You can cancel unshipped items, but not the whole order.<br/>"
; jstr jls_733154f7eeee6cd4 "Order "
; jstr jls_b3f76f4b44336a2c "setOrderStatus()"
; jstr jls_b6228e34c0bfcd4a " has been cancelled.<br/>"
; jstr jls_c2cb3cbd177c5cc4 "Status successfully set to: "
; jstr jls_c4a895267448cdf0 " Already Shipped. You can't cancel a shipped order.<br/>"
; jstr jls_c5a0e9b5c299ec39 "<br/>"
; jstr jls_c735a509b2ee42c3 " Already Cancelled<br/>"

