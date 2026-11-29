; jpackage org.allbinary.business.user.commerce.inventory.order
; jclass Order extends Object implements OrderInterface Serializable
; jfield Order basket paymentMethod shippingType storeName special id userComment userCancelComment storeComment storeCancelComment
Global Order__sinit% = 0
Function Order__clinit%()
    If (Order__sinit <> 0) Then
        Return 0
    EndIf
    Order__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Order__initFields%(this%)
    Return 0
    Return 0
End Function
Function Order__init_1%(this%, p_basket%)
    Local l_basket%
    l_basket = p_basket
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Order__initFields(this)
    Order__uset_basket(this, l_basket)
    Order__uset_id(this, 0)
    Order__uset_shippingType(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Order__new_1%(p_basket%)
    Local this%
    Order__clinit()
    this = jnew(jcid_Order, jsize_Order)
    Order__init_1(this, p_basket)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Order__init_6%(this%, p_storeName%, p_basket%, p_id%, p_shippingType%, p_special%, p_paymentMethod%)
    Local l_storeName%, l_basket%, l_id%, l_shippingType%, l_special%, l_paymentMethod%
    l_storeName = p_storeName
    l_basket = p_basket
    l_id = p_id
    l_shippingType = p_shippingType
    l_special = p_special
    l_paymentMethod = p_paymentMethod
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Order__initFields(this)
    Order__uset_storeName(this, l_storeName)
    Order__uset_basket(this, l_basket)
    Order__uset_id(this, l_id)
    Order__uset_shippingType(this, l_shippingType)
    Order__uset_special(this, l_special)
    Order__uset_paymentMethod(this, l_paymentMethod)
    Return 0
    Return 0
End Function
Function Order__new_6%(p_storeName%, p_basket%, p_id%, p_shippingType%, p_special%, p_paymentMethod%)
    Local this%
    Order__clinit()
    this = jnew(jcid_Order, jsize_Order)
    Order__init_6(this, p_storeName, p_basket, p_id, p_shippingType, p_special, p_paymentMethod)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Order__m_isIdValid_0%(this%)
    Local jt_0%, jt_1%, jt_2%
    jt_0 = (jm_getId_0(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_compareTo_1__hS(jm_getId_0(this), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())) = 0)
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (jm_length_0(jm_getId_0(this)) > OrderHistoryData__sget_MAXIDLEN())
    EndIf
    jt_2 = jt_1
    If Not jt_2 Then
        jt_2 = (jm_isNumber_1__hO(StringValidationUtil__s_getInstance_0(), jm_getId_0(this)) = 0)
    EndIf
    If jt_2 Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function Order__m_isValid_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function Order__m_getIdValidationInfo_0%(this%)
    Local l_EMPTY_STRING%, jt_0%, jt_1%, jt_2%
    l_EMPTY_STRING = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_getId_0(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_compareTo_1__hS(jm_getId_0(this), l_EMPTY_STRING) = 0)
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (jm_length_0(jm_getId_0(this)) > OrderHistoryData__sget_MAXIDLEN())
    EndIf
    jt_2 = jt_1
    If Not jt_2 Then
        jt_2 = (jm_isNumber_1__hO(StringValidationUtil__s_getInstance_0(), jm_getId_0(this)) = 0)
    EndIf
    If jt_2 Then
        Return jr_concat(jr_concat(jr_str(jls_126fd5404ff556db), jr_strOfLong(OrderHistoryData__sget_MAXIDLEN())), jr_str(jls_4716eb9a3ed8c733))
    EndIf
    Return l_EMPTY_STRING
    Return 0
    Return 0
End Function
Function Order__m_setShippingMethod_1__pS%(this%, p_shippingType%)
    Local l_shippingType%
    l_shippingType = p_shippingType
    Order__uset_shippingType(this, l_shippingType)
    Return 0
    Return 0
End Function
Function Order__m_setPaymentMethod_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Order__uset_paymentMethod(this, l_value)
    Return 0
    Return 0
End Function
Function Order__m_setSpecial_1__pS%(this%, p_special%)
    Local l_special%
    l_special = p_special
    Order__uset_special(this, l_special)
    Return 0
    Return 0
End Function
Function Order__m_setId_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Order__uset_id(this, l_value)
    Return 0
    Return 0
End Function
Function Order__m_setStoreName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Order__uset_storeName(this, l_value)
    Return 0
    Return 0
End Function
Function Order__m_setUserComments_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Order__uset_userComment(this, l_value)
    Return 0
    Return 0
End Function
Function Order__m_setUserCancelComments_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Order__uset_userCancelComment(this, l_value)
    Return 0
    Return 0
End Function
Function Order__m_setStoreComments_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Order__uset_storeComment(this, l_value)
    Return 0
    Return 0
End Function
Function Order__m_setStoreCancelComments_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Order__uset_storeCancelComment(this, l_value)
    Return 0
    Return 0
End Function
Function Order__m_getBasket_0%(this%)
    Return Order__uget_basket(this)
    Return 0
    Return 0
End Function
Function Order__m_getShippingMethod_0%(this%)
    Return Order__uget_shippingType(this)
    Return 0
    Return 0
End Function
Function Order__m_getPaymentMethod_0%(this%)
    Return Order__uget_paymentMethod(this)
    Return 0
    Return 0
End Function
Function Order__m_getSpecial_0%(this%)
    Return Order__uget_special(this)
    Return 0
    Return 0
End Function
Function Order__m_getId_0%(this%)
    Return Order__uget_id(this)
    Return 0
    Return 0
End Function
Function Order__m_getStoreName_0%(this%)
    Return Order__uget_storeName(this)
    Return 0
    Return 0
End Function
Function Order__m_getUserComments_0%(this%)
    Return Order__uget_userComment(this)
    Return 0
    Return 0
End Function
Function Order__m_getUserCancelComments_0%(this%)
    Return Order__uget_userCancelComment(this)
    Return 0
    Return 0
End Function
Function Order__m_getStoreComments_0%(this%)
    Return Order__uget_storeComment(this)
    Return 0
    Return 0
End Function
Function Order__m_getStoreCancelComments_0%(this%)
    Return Order__uget_storeCancelComment(this)
    Return 0
    Return 0
End Function
Function Order__m_reviewOrder_1__pS%(this%, p_paymentMethod%)
    Local l_paymentMethod%
    l_paymentMethod = p_paymentMethod
    Return jr_str(jls_617e0312384ec0f0)
    Return 0
    Return 0
End Function
Function Order__m_viewOrder_1__pS%(this%, p_paymentMethod%)
    Local l_paymentMethod%
    l_paymentMethod = p_paymentMethod
    Return jr_str(jls_fa4c8f09802968f1)
    Return 0
    Return 0
End Function
Function Order__m_emailOrder_3__pSSO%(this%, p_userName%, p_paymentMethod%, p_storeFrontInterface%)
    Local l_userName%, l_paymentMethod%, l_storeFrontInterface%
    l_userName = p_userName
    l_paymentMethod = p_paymentMethod
    l_storeFrontInterface = p_storeFrontInterface
    Return jr_str(jls_4e71b78ada6cb208)
    Return 0
    Return 0
End Function
Function Order__m_toHashMapOrder_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, PaymentData__sget_METHOD(), Order__uget_paymentMethod(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, ShippingMethodData__sget_NAME(), Order__uget_shippingType(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()), Order__uget_storeName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_SPECIAL(EntryData__s_getInstance_0()), Order__uget_special(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderData__sget_ID(), Order__uget_id(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderData__sget_CUSTOMERCOMMENT(), Order__uget_userComment(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderData__sget_CUSTOMERCANCELCOMMENT(), Order__uget_userCancelComment(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderData__sget_STORECOMMENT(), Order__uget_storeComment(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderData__sget_STORECANCELCOMMENT(), Order__uget_storeCancelComment(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function Order__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_keySet%, l_keyArray%, l_size%, l_node%, l_i%, jfirst_N73811%
    Local l_name%, l_value%
    l_document = p_document
    l_hashMap = jm_toHashMapOrder_0(this)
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
    l_node = jm_createElement_1__hS(l_document, OrderData__sget_ORDER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N73811 = 1
    Repeat
        If (Not jfirst_N73811) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N73811 = 0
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
; jstr jls_126fd5404ff556db "Please enter a valid order Id < "
; jstr jls_4716eb9a3ed8c733 " digits in length.<br>"
; jstr jls_4e71b78ada6cb208 "Create your own Order.emailOrder"
; jstr jls_617e0312384ec0f0 "Create your own Order.reviewOrder"
; jstr jls_fa4c8f09802968f1 "Create your own Order.viewOrder"

