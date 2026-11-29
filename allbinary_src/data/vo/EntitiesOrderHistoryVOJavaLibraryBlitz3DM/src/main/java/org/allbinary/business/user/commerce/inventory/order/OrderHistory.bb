; jpackage org.allbinary.business.user.commerce.inventory.order
; jclass OrderHistory extends Order implements OrderHistoryInterface
; jfield OrderHistory userName shippingAddress billingAddress payment shipDate orderDate transDate cancelDate status subTotal shippingCost taxes total
Global OrderHistory__sinit% = 0
Function OrderHistory__clinit%()
    If (OrderHistory__sinit <> 0) Then
        Return 0
    EndIf
    OrderHistory__sinit = 1
    Order__clinit()
    Return 0
    Return 0
End Function
Function OrderHistory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OrderHistory__init_1%(this%, p_basketInterface%)
    Local l_basketInterface%
    l_basketInterface = p_basketInterface
    Order__init_1(this, l_basketInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__initFields(this)
    Return 0
    Return 0
End Function
Function OrderHistory__new_1%(p_basketInterface%)
    Local this%
    OrderHistory__clinit()
    this = jnew(jcid_OrderHistory, jsize_OrderHistory)
    OrderHistory__init_1(this, p_basketInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderHistory__init_2%(this%, p_basketInterface%, p_orderHistory%)
    Local l_basketInterface%, l_orderHistory%
    l_basketInterface = p_basketInterface
    l_orderHistory = p_orderHistory
    Order__init_6(this, jm_getStoreName_0(l_orderHistory), l_basketInterface, jm_getId_0(l_orderHistory), jm_getShippingMethod_0(l_orderHistory), jm_getSpecial_0(l_orderHistory), jm_getPaymentMethod_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__initFields(this)
    OrderHistory__uset_userName(this, jm_getUserName_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_shippingAddress(this, jm_getShippingAddress_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_billingAddress(this, jm_getBillingAddress_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_payment(this, jm_getPaymentInfo_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_shipDate(this, jm_getShipDate_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_orderDate(this, jm_getOrderDate_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_transDate(this, jm_getTransDate_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_cancelDate(this, jm_getCancelDate_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_status(this, jm_getStatus_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_subTotal(this, jm_getSubTotal_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_shippingCost(this, jm_getShippingCost_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_taxes(this, jm_getTaxes_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_total(this, jm_getTotal_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Order__m_setUserComments_1__hO(this, jm_getUserComments_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Order__m_setUserCancelComments_1__hO(this, jm_getUserCancelComments_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Order__m_setStoreComments_1__hO(this, jm_getStoreComments_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Order__m_setStoreCancelComments_1__hO(this, jm_getStoreCancelComments_0(l_orderHistory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistory__new_2%(p_basketInterface%, p_orderHistory%)
    Local this%
    OrderHistory__clinit()
    this = jnew(jcid_OrderHistory, jsize_OrderHistory)
    OrderHistory__init_2(this, p_basketInterface, p_orderHistory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderHistory__init_b_2%(this%, p_basketInterface%, p_orderHistoryHashMap%)
    Local l_basketInterface%, l_orderHistoryHashMap%
    l_basketInterface = p_basketInterface
    l_orderHistoryHashMap = p_orderHistoryHashMap
    Order__init_6(this, jm_get_1__hS(l_orderHistoryHashMap, jgetf_NAME(StoreFrontData__s_getInstance_0())), l_basketInterface, jm_get_1__hS(l_orderHistoryHashMap, OrderData__sget_ID()), jm_get_1__hS(l_orderHistoryHashMap, ShippingMethodData__sget_NAME()), jm_get_1__hS(l_orderHistoryHashMap, jgetf_SPECIAL(EntryData__s_getInstance_0())), jm_get_1__hS(l_orderHistoryHashMap, PaymentData__sget_METHOD()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__initFields(this)
    OrderHistory__uset_shippingAddress(this, StreetAddress__new_6(jm_get_1__hS(l_orderHistoryHashMap, ShippingAddressData__sget_NAME()), jm_get_1__hS(l_orderHistoryHashMap, ShippingAddressData__sget_STREET()), jm_get_1__hS(l_orderHistoryHashMap, ShippingAddressData__sget_CITY()), jm_get_1__hS(l_orderHistoryHashMap, ShippingAddressData__sget_STATE()), jm_get_1__hS(l_orderHistoryHashMap, ShippingAddressData__sget_CODE()), jm_get_1__hS(l_orderHistoryHashMap, ShippingAddressData__sget_COUNTRY())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_billingAddress(this, StreetAddress__new_6(jm_get_1__hS(l_orderHistoryHashMap, BillingAddressData__sget_NAME()), jm_get_1__hS(l_orderHistoryHashMap, BillingAddressData__sget_STREET()), jm_get_1__hS(l_orderHistoryHashMap, BillingAddressData__sget_CITY()), jm_get_1__hS(l_orderHistoryHashMap, BillingAddressData__sget_STATE()), jm_get_1__hS(l_orderHistoryHashMap, BillingAddressData__sget_CODE()), jm_get_1__hS(l_orderHistoryHashMap, BillingAddressData__sget_COUNTRY())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_payment(this, Payment__new_1(l_orderHistoryHashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_userName(this, jm_get_1__hS(l_orderHistoryHashMap, UserData__sget_USERNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_orderDate(this, jm_get_1__hS(l_orderHistoryHashMap, OrderHistoryData__sget_ORDERDATE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_shipDate(this, jm_get_1__hS(l_orderHistoryHashMap, OrderHistoryData__sget_SHIPPEDDATE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_transDate(this, jm_get_1__hS(l_orderHistoryHashMap, OrderHistoryData__sget_TRANSDATE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_cancelDate(this, jm_get_1__hS(l_orderHistoryHashMap, OrderHistoryData__sget_CANCELDATE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_status(this, jm_get_1__hS(l_orderHistoryHashMap, OrderHistoryData__sget_STATUS()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_subTotal(this, Money__new_1(jm_get_1__hS(l_orderHistoryHashMap, OrderHistoryData__sget_SUBTOTAL())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_total(this, Money__new_1(jm_get_1__hS(l_orderHistoryHashMap, OrderHistoryData__sget_TOTAL())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_shippingCost(this, Money__new_1(jm_get_1__hS(l_orderHistoryHashMap, OrderHistoryData__sget_SHIPPINGCOST())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistory__uset_taxes(this, Money__new_1(jm_get_1__hS(l_orderHistoryHashMap, OrderHistoryData__sget_TAX())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Order__m_setUserComments_1__hO(this, jm_get_1__hS(l_orderHistoryHashMap, OrderData__sget_CUSTOMERCOMMENT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Order__m_setUserCancelComments_1__hO(this, jm_get_1__hS(l_orderHistoryHashMap, OrderData__sget_CUSTOMERCANCELCOMMENT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Order__m_setStoreComments_1__hO(this, jm_get_1__hS(l_orderHistoryHashMap, OrderData__sget_STORECOMMENT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Order__m_setStoreCancelComments_1__hO(this, jm_get_1__hS(l_orderHistoryHashMap, OrderData__sget_STORECANCELCOMMENT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderHistory__new_b_2%(p_basketInterface%, p_orderHistoryHashMap%)
    Local this%
    OrderHistory__clinit()
    this = jnew(jcid_OrderHistory, jsize_OrderHistory)
    OrderHistory__init_b_2(this, p_basketInterface, p_orderHistoryHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderHistory__m_setUserName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    OrderHistory__uset_userName(this, l_value)
    Return 0
    Return 0
End Function
Function OrderHistory__m_setDefaultShippingAddress_1__pO%(this%, p_shippingAddress%)
    Local l_shippingAddress%
    l_shippingAddress = p_shippingAddress
    OrderHistory__uset_shippingAddress(this, l_shippingAddress)
    Return 0
    Return 0
End Function
Function OrderHistory__m_setBillingAddress_1__pO%(this%, p_billingAddress%)
    Local l_billingAddress%
    l_billingAddress = p_billingAddress
    OrderHistory__uset_billingAddress(this, l_billingAddress)
    Return 0
    Return 0
End Function
Function OrderHistory__m_setPaymentInfo_1__pO%(this%, p_payment%)
    Local l_payment%
    l_payment = p_payment
    OrderHistory__uset_payment(this, l_payment)
    Return 0
    Return 0
End Function
Function OrderHistory__m_setShipDate_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    OrderHistory__uset_shipDate(this, l_value)
    Return 0
    Return 0
End Function
Function OrderHistory__m_setOrderDate_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    OrderHistory__uset_orderDate(this, l_value)
    Return 0
    Return 0
End Function
Function OrderHistory__m_setTransDate_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    OrderHistory__uset_transDate(this, l_value)
    Return 0
    Return 0
End Function
Function OrderHistory__m_setCancelDate_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    OrderHistory__uset_cancelDate(this, l_value)
    Return 0
    Return 0
End Function
Function OrderHistory__m_setStatus_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    OrderHistory__uset_status(this, l_value)
    Return 0
    Return 0
End Function
Function OrderHistory__m_setSubTotal_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    OrderHistory__uset_subTotal(this, l_value)
    Return 0
    Return 0
End Function
Function OrderHistory__m_setShippingCost_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    OrderHistory__uset_shippingCost(this, l_value)
    Return 0
    Return 0
End Function
Function OrderHistory__m_setTaxes_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    OrderHistory__uset_taxes(this, l_value)
    Return 0
    Return 0
End Function
Function OrderHistory__m_setTotal_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    OrderHistory__uset_total(this, l_value)
    Return 0
    Return 0
End Function
Function OrderHistory__m_getUserName_0%(this%)
    Return OrderHistory__uget_userName(this)
    Return 0
    Return 0
End Function
Function OrderHistory__m_getShippingAddress_0%(this%)
    Return OrderHistory__uget_shippingAddress(this)
    Return 0
    Return 0
End Function
Function OrderHistory__m_getBillingAddress_0%(this%)
    Return OrderHistory__uget_billingAddress(this)
    Return 0
    Return 0
End Function
Function OrderHistory__m_getPaymentInfo_0%(this%)
    Return OrderHistory__uget_payment(this)
    Return 0
    Return 0
End Function
Function OrderHistory__m_getShipDate_0%(this%)
    Return OrderHistory__uget_shipDate(this)
    Return 0
    Return 0
End Function
Function OrderHistory__m_getOrderDate_0%(this%)
    Return OrderHistory__uget_orderDate(this)
    Return 0
    Return 0
End Function
Function OrderHistory__m_getTransDate_0%(this%)
    Return OrderHistory__uget_transDate(this)
    Return 0
    Return 0
End Function
Function OrderHistory__m_getCancelDate_0%(this%)
    Return OrderHistory__uget_cancelDate(this)
    Return 0
    Return 0
End Function
Function OrderHistory__m_getStatus_0%(this%)
    Return OrderHistory__uget_status(this)
    Return 0
    Return 0
End Function
Function OrderHistory__m_getSubTotal_0%(this%)
    Return OrderHistory__uget_subTotal(this)
    Return 0
    Return 0
End Function
Function OrderHistory__m_getShippingCost_0%(this%)
    Return OrderHistory__uget_shippingCost(this)
    Return 0
    Return 0
End Function
Function OrderHistory__m_getTaxes_0%(this%)
    Return OrderHistory__uget_taxes(this)
    Return 0
    Return 0
End Function
Function OrderHistory__m_getTotal_0%(this%)
    Return OrderHistory__uget_total(this)
    Return 0
    Return 0
End Function
Function OrderHistory__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, UserData__sget_USERNAME(), OrderHistory__uget_userName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderHistoryData__sget_ORDERDATE(), OrderHistory__uget_orderDate(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderHistoryData__sget_SHIPPEDDATE(), OrderHistory__uget_shipDate(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderHistoryData__sget_TRANSDATE(), OrderHistory__uget_transDate(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderHistoryData__sget_CANCELDATE(), OrderHistory__uget_cancelDate(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderHistoryData__sget_ORDERDATEFORMATTED(), jm_toString_0(Date__new_1(jm_longValue_0(Long__new_1(OrderHistory__uget_orderDate(this))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderHistoryData__sget_SHIPPEDDATEFORMATTED(), jm_toString_0(Date__new_1(jm_longValue_0(Long__new_1(OrderHistory__uget_shipDate(this))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderHistoryData__sget_TRANSDATEFORMATTED(), jm_toString_0(Date__new_1(jm_longValue_0(Long__new_1(OrderHistory__uget_transDate(this))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderHistoryData__sget_CANCELDATEFORMATTED(), jm_toString_0(Date__new_1(jm_longValue_0(Long__new_1(OrderHistory__uget_cancelDate(this))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderHistoryData__sget_STATUS(), OrderHistory__uget_status(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderHistoryData__sget_SUBTOTAL(), jm_toString_0(OrderHistory__uget_subTotal(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderHistoryData__sget_TOTAL(), jm_toString_0(OrderHistory__uget_total(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderHistoryData__sget_SHIPPINGCOST(), jm_toString_0(OrderHistory__uget_shippingCost(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderHistoryData__sget_TAX(), jm_toString_0(OrderHistory__uget_taxes(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function OrderHistory__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_keySet%, l_keyArray%, l_size%, l_node%, l_billingAddressNode%
    Local l_shippingAddressNode%, l_i%, jfirst_N77759%, l_name%, l_value%
    l_document = p_document
    l_hashMap = jm_toHashMap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keySet = jm_keySet_0(l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keyArray = jm_toArray_0(l_keySet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_keyArray)
    l_node = jm_createElement_1__hS(l_document, OrderHistoryData__sget_ORDERHISTORY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, Order__m_toXmlNode_1__hO(this, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_billingAddressNode = jm_createElement_1__hS(l_document, BillingAddressData__sget_BILLINGADDRESS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_billingAddressNode, jm_toXmlNode_1__hO(OrderHistory__uget_billingAddress(this), l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_shippingAddressNode = jm_createElement_1__hS(l_document, ShippingAddressData__sget_SHIPPINGADDRESS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_shippingAddressNode, jm_toXmlNode_1__hO(OrderHistory__uget_shippingAddress(this), l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_node, l_billingAddressNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_node, l_shippingAddressNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(OrderHistory__uget_payment(this), l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N77759 = 1
    Repeat
        If (Not jfirst_N77759) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N77759 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_name = jr_aget(l_keyArray, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_get_1__hS(l_hashMap, l_name)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_getNonNull_1__hS(StringUtil__s_getInstance_0(), l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, l_name, l_value))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function OrderHistory__m_getPaymentMethod_0%(this%)
    Return Order__m_getPaymentMethod_0(this)
    Return 0
    Return 0
End Function

