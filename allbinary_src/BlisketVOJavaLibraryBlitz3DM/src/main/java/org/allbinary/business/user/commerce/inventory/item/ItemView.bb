; jpackage org.allbinary.business.user.commerce.inventory.item
; jclass ItemView extends Object
; jfield ItemView itemInterface vector
Global ItemView__sinit% = 0
Function ItemView__clinit%()
    If (ItemView__sinit <> 0) Then
        Return 0
    EndIf
    ItemView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ItemView__initFields%(this%)
    Return 0
    Return 0
End Function
Function ItemView__init_2%(this%, p_itemInterface%, p_vector%)
    Local l_itemInterface%, l_vector%
    l_itemInterface = p_itemInterface
    l_vector = p_vector
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ItemView__initFields(this)
    ItemView__uset_itemInterface(this, l_itemInterface)
    ItemView__uset_vector(this, l_vector)
    Return 0
    Return 0
End Function
Function ItemView__new_2%(p_itemInterface%, p_vector%)
    Local this%
    ItemView__clinit()
    this = jnew(jcid_ItemView, jsize_ItemView)
    ItemView__init_2(this, p_itemInterface, p_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ItemView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_keySet%, l_node%, l_basicItemView%, l_stringUtil%, l_nameArray%
    Local l_size%, l_index%, jfirst_N69586%, l_name%, l_value%, l_shippingAddressNode%
    l_document = p_document
    l_hashMap = jm_toHashMap_0(ItemView__uget_itemInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keySet = jm_keySet_0(l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = jm_createElement_1__hS(l_document, ItemData__sget_ITEM())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicItemView = BasicItemView__new_2(ItemView__uget_itemInterface(this), ItemView__uget_vector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_basicItemView, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nameArray = jm_toArray_0(l_keySet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_nameArray)
    l_index = 0
    jfirst_N69586 = 1
    Repeat
        If (Not jfirst_N69586) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69586 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_name = jr_aget(l_nameArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_get_1__hS(l_hashMap, l_name)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_getNonNull_1__hS(l_stringUtil, l_value)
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
    l_shippingAddressNode = jm_createElement_1__hS(l_document, StreetAddressData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_shippingAddressNode, jm_toXmlNode_1__hO(jm_getShippingAddress_0(ItemView__uget_itemInterface(this)), l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

