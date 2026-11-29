; jpackage org.allbinary.business.user.commerce.inventory.item
; jclass Item extends BasicItem implements OrderItemInterface
; jfield Item group tax shippingType shippingCost shippedDate shippingAddress special
Global Item__sinit% = 0
Function Item__clinit%()
    If (Item__sinit <> 0) Then
        Return 0
    EndIf
    Item__sinit = 1
    BasicItem__clinit()
    Return 0
    Return 0
End Function
Function Item__initFields%(this%)
    Return 0
    Return 0
End Function
Function Item__init_1%(this%, p_itemHashMap%)
    Local l_itemHashMap%
    l_itemHashMap = p_itemHashMap
    BasicItem__init_1(this, l_itemHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Item__initFields(this)
    jm_setData_1__hO(this, l_itemHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Item__new_1%(p_itemHashMap%)
    Local this%
    Item__clinit()
    this = jnew(jcid_Item, jsize_Item)
    Item__init_1(this, p_itemHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Item__init_0%(this%)
    Local l_EMPTY%
    BasicItem__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Item__initFields(this)
    l_EMPTY = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Item__uset_group(this, l_EMPTY)
    Item__uset_tax(this, l_EMPTY)
    Item__uset_shippingType(this, l_EMPTY)
    Item__uset_shippingCost(this, l_EMPTY)
    Item__uset_shippingAddress(this, StreetAddress__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Item__new_0%()
    Local this%
    Item__clinit()
    this = jnew(jcid_Item, jsize_Item)
    Item__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Item__m_setData_1__pO%(this%, p_itemHashMap%)
    Local l_itemHashMap%
    l_itemHashMap = p_itemHashMap
    Item__uset_group(this, jm_get_1__hS(l_itemHashMap, ShippingMethodData__sget_GROUP()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Item__uset_tax(this, jm_get_1__hS(l_itemHashMap, OrderHistoryData__sget_TAX()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Item__uset_shippingType(this, jm_get_1__hS(l_itemHashMap, ShippingMethodData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Item__uset_shippingCost(this, jm_get_1__hS(l_itemHashMap, ShippingMethodData__sget_COST()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Item__uset_shippedDate(this, jm_get_1__hS(l_itemHashMap, OrderHistoryData__sget_SHIPPEDDATE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_itemHashMap, StreetAddressData__sget_NAME(), jm_get_1__hS(l_itemHashMap, ShippingAddressData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_itemHashMap, StreetAddressData__sget_STREET(), jm_get_1__hS(l_itemHashMap, ShippingAddressData__sget_STREET()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_itemHashMap, StreetAddressData__sget_CITY(), jm_get_1__hS(l_itemHashMap, ShippingAddressData__sget_CITY()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_itemHashMap, StreetAddressData__sget_STATE(), jm_get_1__hS(l_itemHashMap, ShippingAddressData__sget_STATE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_itemHashMap, StreetAddressData__sget_CODE(), jm_get_1__hS(l_itemHashMap, ShippingAddressData__sget_CODE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_itemHashMap, StreetAddressData__sget_COUNTRY(), jm_get_1__hS(l_itemHashMap, ShippingAddressData__sget_COUNTRY()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Item__uset_shippingAddress(this, StreetAddress__new_1(l_itemHashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Item__m_setGroup_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Item__uset_group(this, l_value)
    Return 0
    Return 0
End Function
Function Item__m_setTax_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Item__uset_tax(this, l_value)
    Return 0
    Return 0
End Function
Function Item__m_setShippingType_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Item__uset_shippingType(this, l_value)
    Return 0
    Return 0
End Function
Function Item__m_setShippingCost_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Item__uset_shippingCost(this, l_value)
    Return 0
    Return 0
End Function
Function Item__m_setShippingAddress_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Item__uset_shippingAddress(this, l_value)
    Return 0
    Return 0
End Function
Function Item__m_setSpecial_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Item__uset_special(this, l_value)
    Return 0
    Return 0
End Function
Function Item__m_getGroup_0%(this%)
    Return Item__uget_group(this)
    Return 0
    Return 0
End Function
Function Item__m_getTax_0%(this%)
    Return Item__uget_tax(this)
    Return 0
    Return 0
End Function
Function Item__m_getShippingType_0%(this%)
    Return Item__uget_shippingType(this)
    Return 0
    Return 0
End Function
Function Item__m_getShippingCost_0%(this%)
    Return Item__uget_shippingCost(this)
    Return 0
    Return 0
End Function
Function Item__m_getShippingAddress_0%(this%)
    Return Item__uget_shippingAddress(this)
    Return 0
    Return 0
End Function
Function Item__m_getSpecial_0%(this%)
    Return Item__uget_special(this)
    Return 0
    Return 0
End Function
Function Item__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = BasicItem__m_toHashMap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, ShippingMethodData__sget_GROUP(), Item__uget_group(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderHistoryData__sget_TAX(), Item__uget_tax(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, ShippingMethodData__sget_NAME(), Item__uget_shippingType(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, ShippingMethodData__sget_COST(), Item__uget_shippingCost(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, OrderHistoryData__sget_SHIPPEDDATE(), Item__uget_shippedDate(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_SPECIAL(EntryData__s_getInstance_0()), Item__uget_special(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function

