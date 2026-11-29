; jpackage org.allbinary.business.user.commerce.inventory.basket
; jclass Basket extends Object implements BasketInterface Serializable
; jfield Basket items
Global Basket__sinit% = 0
Function Basket__clinit%()
    If (Basket__sinit <> 0) Then
        Return 0
    EndIf
    Basket__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Basket__initFields%(this%)
    Basket__uset_items(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Basket__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Basket__initFields(this)
    Return 0
    Return 0
End Function
Function Basket__new_0%()
    Local this%
    Basket__clinit()
    this = jnew(jcid_Basket, jsize_Basket)
    Basket__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Basket__m_addItem_2__pSS%(this%, p_id%, p_num%)
    Local l_id%, l_num%, l_oldNumStr%, l_oldNumInt%, l_numInt%, l_newNumInt%
    l_id = p_id
    l_num = p_num
    If (jm_containsKey_1__hS(Basket__uget_items(this), l_id) <> 0) Then
        l_oldNumStr = jr_newString1(jm_get_1__hS(Basket__uget_items(this), l_id))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_oldNumInt = Integer__s_valueOfString_1(l_oldNumStr)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_numInt = Integer__s_valueOfString_1(l_num)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_newNumInt = Integer__new_1((jm_intValue_0(l_oldNumInt) + jm_intValue_0(l_numInt)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(Basket__uget_items(this), l_id, jm_toString_0(l_newNumInt))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_put_2__hSS(Basket__uget_items(this), l_id, l_num)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Basket__m_removeItem_1__pS%(this%, p_id%)
    Local l_id%
    l_id = p_id
    jm_remove_1__hS(Basket__uget_items(this), l_id)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Basket__m_adjustItem_2__pSS%(this%, p_id%, p_num%)
    Local l_id%, l_num%
    l_id = p_id
    l_num = p_num
    If (jm_intValue_0(Integer__s_valueOfString_1(l_num)) > 0) Then
        jm_put_2__hSS(Basket__uget_items(this), l_id, l_num)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_remove_1__hS(Basket__uget_items(this), l_id)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Basket__m_getTotalWeight_0%(this%)
    Local l_itemsAndNumberInBasket%, l_totalWeight%, l_items%, l_product%, l_weightFloat%, l_itemArray%
    Local l_size%, l_index%, jfirst_N73207%
    l_itemsAndNumberInBasket = jm_getItems_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalWeight = Money__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(l_itemsAndNumberInBasket) > 0) Then
        l_items = jm_keySet_0(l_itemsAndNumberInBasket)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_product = 0
        l_weightFloat = 0
        l_itemArray = jm_toArray_0(l_items)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_size = jr_alen(l_itemArray)
        l_index = 0
        jfirst_N73207 = 1
        Repeat
            If (Not jfirst_N73207) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N73207 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_product = jr_newString1(jr_aget(l_itemArray, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_weightFloat = Float__new_1(jm_getWeight_1__hS(InventoryEntity__new_0(), l_product))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_weightFloat = Float__new_1(jd((jf(jm_floatValue_0(Basket__u_getNumberOf_1__hS(this, l_product))) * jf(jm_floatValue_0(l_weightFloat)))))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_totalWeight, jm_toString_0(l_weightFloat))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toString_0(l_totalWeight)
    Return 0
    Return 0
End Function
Function Basket__m_getNumberOfItems_0%(this%)
    Return Integer__new_1(jm_size_0(Basket__uget_items(this)))
    Return 0
    Return 0
End Function
Function Basket__m_getIds_0%(this%)
    Local l_set%
    l_set = jm_keySet_0(Basket__uget_items(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_set
    Return 0
    Return 0
End Function
Function Basket__m_getItems_0%(this%)
    Return Basket__uget_items(this)
    Return 0
    Return 0
End Function
Function Basket__m_getNumberOf_1__pS%(this%, p_product%)
    Local l_product%, l_numStr%
    l_product = p_product
    l_numStr = jm_get_1__hS(Basket__uget_items(this), l_product)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Integer__s_valueOfString_1(l_numStr)
    Return 0
    Return 0
End Function
Function Basket__m_getSubTotal_0%(this%)
    Local l_itemsAndNumberInBasket%, l_subTotal%, l_items%, l_inventoryEntityFactory%, l_inventoryEntity%
    Local l_itemArray%, l_size%, l_index%, jfirst_N74283%, l_product%, l_itemInterface%, l_productTotal%
    l_itemsAndNumberInBasket = jm_getItems_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_subTotal = Money__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(l_itemsAndNumberInBasket) > 0) Then
        l_items = jm_keySet_0(l_itemsAndNumberInBasket)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_inventoryEntityFactory = InventoryEntityFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_inventoryEntity = jm_getInventoryEntityInstance_0(l_inventoryEntityFactory)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_itemArray = jm_toArray_0(l_items)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_size = jr_alen(l_itemArray)
        l_index = 0
        jfirst_N74283 = 1
        Repeat
            If (Not jfirst_N74283) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N74283 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_product = jr_newString1(jr_aget(l_itemArray, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_itemInterface = jm_getItem_1__hS(l_inventoryEntity, l_product)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_productTotal = jm_getPrice_0(l_itemInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_multiply_1__hI(l_productTotal, jm_intValue_0(Basket__u_getNumberOf_1__hS(this, l_product)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_subTotal, jm_toString_0(l_productTotal))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_subTotal
    Return 0
    Return 0
End Function

