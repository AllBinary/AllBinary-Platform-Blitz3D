; jpackage admin.taghelpers
; jclass UpdateOrderHelper extends TagHelper
; jfield UpdateOrderHelper logUtil request entryId orderId userName storeName shipDate orderDate transDate cancelDate status paymentMethod name type expiration number encryption billingName billingStreet billingCity billingState billingCode billingCountry shippingName shippingStreet shippingCity shippingState shippingCode shippingCountry shippingMethodName subTotal shippingCost tax total special userComment userCancelComment storeComment storeCancelComment
Global UpdateOrderHelper__sinit% = 0
Function UpdateOrderHelper__clinit%()
    If (UpdateOrderHelper__sinit <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__sinit = 1
    TagHelper__clinit()
    Return 0
    Return 0
End Function
Function UpdateOrderHelper__initFields%(this%)
    UpdateOrderHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpdateOrderHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__initFields(this)
    UpdateOrderHelper__uset_request(this, jm_getRequest_0(l_pageContext))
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
Function UpdateOrderHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    UpdateOrderHelper__clinit()
    this = jnew(jcid_UpdateOrderHelper, jsize_UpdateOrderHelper)
    UpdateOrderHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpdateOrderHelper__m_getFormData_0%(this%)
    UpdateOrderHelper__uset_entryId(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), jgetf_ID(EntryData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_orderId(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), OrderData__sget_ID()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_userName(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), UserData__sget_USERNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_storeName(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), jgetf_NAME(StoreFrontData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_shipDate(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), OrderHistoryData__sget_SHIPPEDDATE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_orderDate(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), OrderHistoryData__sget_ORDERDATE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_transDate(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), OrderHistoryData__sget_TRANSDATE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_cancelDate(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), OrderHistoryData__sget_CANCELDATE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_status(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), OrderHistoryData__sget_STATUS()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_paymentMethod(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), PaymentData__sget_METHOD()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_name(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), PaymentData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_type(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), PaymentData__sget_TYPE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_expiration(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), PaymentData__sget_EXPIRATION()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_number(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), PaymentData__sget_NUMBER()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_encryption(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), jgetf_ENCRYPTION(EntryData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_billingName(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), BillingAddressData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_billingStreet(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), BillingAddressData__sget_STREET()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_billingCity(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), BillingAddressData__sget_CITY()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_billingState(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), BillingAddressData__sget_STATE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_billingCode(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), BillingAddressData__sget_CODE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_billingCountry(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), BillingAddressData__sget_COUNTRY()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_shippingName(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), ShippingAddressData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_shippingStreet(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), ShippingAddressData__sget_STREET()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_shippingCity(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), ShippingAddressData__sget_CITY()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_shippingState(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), ShippingAddressData__sget_STATE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_shippingCode(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), ShippingAddressData__sget_CODE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_shippingCountry(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), ShippingAddressData__sget_COUNTRY()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_shippingMethodName(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), ShippingMethodData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_subTotal(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), OrderHistoryData__sget_SUBTOTAL()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_shippingCost(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), OrderHistoryData__sget_SHIPPINGCOST()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_tax(this, jm_getParameter_1__hU(UpdateOrderHelper__uget_request(this), OrderHistoryData__sget_TAX()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_total(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), OrderHistoryData__sget_TOTAL()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_special(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), jgetf_SPECIAL(EntryData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_userComment(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), OrderData__sget_CUSTOMERCOMMENT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_userCancelComment(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), OrderData__sget_CUSTOMERCANCELCOMMENT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_storeComment(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), OrderData__sget_STORECOMMENT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateOrderHelper__uset_storeCancelComment(this, jm_getParameter_1__hS(UpdateOrderHelper__uget_request(this), OrderData__sget_STORECANCELCOMMENT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpdateOrderHelper__m_update_0%(this%)
    Local l_success%, l_orderHashMap%, l_whereHashMap%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_d4eab6753f9f3d4b)
        l_orderHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_whereHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, jgetf_ID(EntryData__s_getInstance_0()), UpdateOrderHelper__uget_entryId(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, OrderData__sget_ID(), UpdateOrderHelper__uget_orderId(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, UserData__sget_USERNAME(), UpdateOrderHelper__uget_userName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()), UpdateOrderHelper__uget_storeName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, OrderHistoryData__sget_SHIPPEDDATE(), UpdateOrderHelper__uget_shipDate(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, OrderHistoryData__sget_ORDERDATE(), UpdateOrderHelper__uget_orderDate(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, OrderHistoryData__sget_TRANSDATE(), UpdateOrderHelper__uget_transDate(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, OrderHistoryData__sget_CANCELDATE(), UpdateOrderHelper__uget_cancelDate(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, OrderHistoryData__sget_STATUS(), UpdateOrderHelper__uget_status(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, PaymentData__sget_METHOD(), UpdateOrderHelper__uget_paymentMethod(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, PaymentData__sget_NAME(), UpdateOrderHelper__uget_name(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, PaymentData__sget_TYPE(), UpdateOrderHelper__uget_type(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, PaymentData__sget_EXPIRATION(), UpdateOrderHelper__uget_expiration(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, BillingAddressData__sget_NAME(), UpdateOrderHelper__uget_billingName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, BillingAddressData__sget_STREET(), UpdateOrderHelper__uget_billingStreet(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, BillingAddressData__sget_CITY(), UpdateOrderHelper__uget_billingCity(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, BillingAddressData__sget_STATE(), UpdateOrderHelper__uget_billingState(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, BillingAddressData__sget_CODE(), UpdateOrderHelper__uget_billingCode(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, BillingAddressData__sget_COUNTRY(), UpdateOrderHelper__uget_billingCountry(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, ShippingAddressData__sget_NAME(), UpdateOrderHelper__uget_shippingName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, ShippingAddressData__sget_STREET(), UpdateOrderHelper__uget_shippingStreet(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, ShippingAddressData__sget_CITY(), UpdateOrderHelper__uget_shippingCity(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, ShippingAddressData__sget_STATE(), UpdateOrderHelper__uget_shippingState(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, ShippingAddressData__sget_CODE(), UpdateOrderHelper__uget_shippingCode(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, ShippingAddressData__sget_COUNTRY(), UpdateOrderHelper__uget_shippingCountry(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, ShippingMethodData__sget_NAME(), UpdateOrderHelper__uget_shippingMethodName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, OrderHistoryData__sget_SUBTOTAL(), UpdateOrderHelper__uget_subTotal(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, OrderHistoryData__sget_SHIPPINGCOST(), UpdateOrderHelper__uget_shippingCost(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hUS(l_orderHashMap, OrderHistoryData__sget_TAX(), UpdateOrderHelper__uget_tax(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, OrderHistoryData__sget_TOTAL(), UpdateOrderHelper__uget_total(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, jgetf_SPECIAL(EntryData__s_getInstance_0()), UpdateOrderHelper__uget_special(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, OrderData__sget_CUSTOMERCOMMENT(), UpdateOrderHelper__uget_userComment(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, OrderData__sget_CUSTOMERCANCELCOMMENT(), UpdateOrderHelper__uget_userCancelComment(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, OrderData__sget_STORECOMMENT(), UpdateOrderHelper__uget_storeComment(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_orderHashMap, OrderData__sget_STORECANCELCOMMENT(), UpdateOrderHelper__uget_storeCancelComment(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereHashMap, OrderData__sget_ID(), UpdateOrderHelper__uget_orderId(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_update_2__hOO(OrderHistoryEntityFactory__s_getInstance_0(), l_whereHashMap, l_orderHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(UpdateOrderHelper__uget_logUtil(this), l_success, this, jr_str(jls_f469e410ff8a1f94))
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
        l_error = jr_str(jls_0bfc952e79784d18)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(UpdateOrderHelper__uget_logUtil(this), jgetf_EXCEPTION(UpdateOrderHelper__uget_commonStrings(this)), this, jr_str(jls_f469e410ff8a1f94), l_e)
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
; jstr jls_0bfc952e79784d18 "Failed to update order table"
; jstr jls_d4eab6753f9f3d4b "Successful update"
; jstr jls_f469e410ff8a1f94 "update()"

