; jpackage org.allbinary.business.user.commerce.inventory.basket
; jclass BasketReview extends Object
; jfield BasketReview items
Global BasketReview__sinit% = 0
Function BasketReview__clinit%()
    If (BasketReview__sinit <> 0) Then
        Return 0
    EndIf
    BasketReview__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasketReview__initFields%(this%)
    BasketReview__uset_items(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketReview__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasketReview__initFields(this)
    Return 0
    Return 0
End Function
Function BasketReview__new_0%()
    Local this%
    BasketReview__clinit()
    this = jnew(jcid_BasketReview, jsize_BasketReview)
    BasketReview__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasketReview__m_isValid_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function BasketReview__m_addItem_1__pO%(this%, p_item%)
    Local l_item%
    l_item = p_item
    jm_add_1__hO(BasketReview__uget_items(this), l_item)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketReview__m_getItems_0%(this%)
    Return BasketReview__uget_items(this)
    Return 0
    Return 0
End Function
Function BasketReview__m_removeItem_1__pS%(this%, p_id%)
    Local l_id%, l_itemArray%, l_size%, l_index%, jfirst_N72493%, l_item%
    l_id = p_id
    l_itemArray = jm_toArray_0(BasketReview__uget_items(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_itemArray)
    l_index = 0
    jfirst_N72493 = 1
    Repeat
        If (Not jfirst_N72493) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72493 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jr_aget(l_itemArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getId_0(l_item), l_id) = 0) Then
            jm_remove_1__hO(BasketReview__uget_items(this), l_item)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketReview__m_adjustItem_2__pSS%(this%, p_id%, p_num%)
    Local l_id%, l_num%, l_itemArray%, l_size%, l_index%, jfirst_N72864%, l_item%
    l_id = p_id
    l_num = p_num
    l_itemArray = jm_toArray_0(BasketReview__uget_items(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_itemArray)
    l_index = 0
    jfirst_N72864 = 1
    Repeat
        If (Not jfirst_N72864) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72864 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jr_aget(l_itemArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getId_0(l_item), l_id) = 0) Then
            jm_setNumber_1__hS(l_item, l_num)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasketReview__m_getTotalWeight_0%(this%)
    Local l_weightFloat%, l_itemArray%, l_size%, l_index%, jfirst_N73276%, l_item%
    l_weightFloat = 0
    l_itemArray = jm_toArray_0(BasketReview__uget_items(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_itemArray)
    l_index = 0
    jfirst_N73276 = 1
    Repeat
        If (Not jfirst_N73276) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73276 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jr_aget(l_itemArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_weightFloat = jd((jf(l_weightFloat) + jf(jm_floatValue_0(Float__new_1(jm_getWeight_0(l_item))))))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(Float__new_1(l_weightFloat))
    Return 0
    Return 0
End Function
Function BasketReview__m_getNumberOfItems_0%(this%)
    Return Integer__new_1(jm_size_0(BasketReview__uget_items(this)))
    Return 0
    Return 0
End Function
Function BasketReview__m_getIds_0%(this%)
    Local l_idSet%, l_itemArray%, l_size%, l_index%, jfirst_N73741%, l_item%
    l_idSet = HashSet__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_itemArray = jm_toArray_0(BasketReview__uget_items(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_itemArray)
    l_index = 0
    jfirst_N73741 = 1
    Repeat
        If (Not jfirst_N73741) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73741 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jr_aget(l_itemArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_idSet, jm_getId_0(l_item))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_idSet
    Return 0
    Return 0
End Function
Function BasketReview__m_getNumberOf_1__pS%(this%, p_id%)
    Local l_id%, l_itemArray%, l_size%, l_index%, jfirst_N74071%, l_item%
    l_id = p_id
    l_itemArray = jm_toArray_0(BasketReview__uget_items(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_itemArray)
    l_index = 0
    jfirst_N74071 = 1
    Repeat
        If (Not jfirst_N74071) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74071 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jr_aget(l_itemArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getId_0(l_item), l_id) = 0) Then
            Return Integer__new_1(jm_getNumber_0(l_item))
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Integer__new_1(0)
    Return 0
    Return 0
End Function
Function BasketReview__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_itemArray%, l_size%, l_index%, jfirst_N74533%, l_item%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, BasketData__sget_BASKET())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_itemArray = jm_toArray_0(BasketReview__uget_items(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_itemArray)
    l_index = 0
    jfirst_N74533 = 1
    Repeat
        If (Not jfirst_N74533) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74533 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jr_aget(l_itemArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(ItemView__new_2(l_item, BasicArrayListD__new_0()), l_document))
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

