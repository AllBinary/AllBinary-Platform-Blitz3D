; jpackage org.allbinary.business.user.commerce.inventory.order
; jclass OrderProcessorUtil extends Object
; jfield OrderProcessorUtil ORDER_PROCESSED
Global OrderProcessorUtil__sinit% = 0
Global OrderProcessorUtil__sv_instance% = 0
Function OrderProcessorUtil__sget_instance%()
    OrderProcessorUtil__clinit()
    Return OrderProcessorUtil__sv_instance
    Return 0
End Function
Function OrderProcessorUtil__sset_instance%(v%)
    OrderProcessorUtil__clinit()
    OrderProcessorUtil__sv_instance = v
    Return v
    Return 0
End Function
Function OrderProcessorUtil__clinit%()
    If (OrderProcessorUtil__sinit <> 0) Then
        Return 0
    EndIf
    OrderProcessorUtil__sinit = 1
    Object__clinit()
    OrderProcessorUtil__sv_instance = OrderProcessorUtil__new_0()
    Return 0
    Return 0
End Function
Function OrderProcessorUtil__initFields%(this%)
    OrderProcessorUtil__uset_ORDER_PROCESSED(this, jr_str(jls_cfb5ec06b3338c47))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrderProcessorUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OrderProcessorUtil__initFields(this)
    Return 0
End Function
Function OrderProcessorUtil__new_0%()
    Local this%
    OrderProcessorUtil__clinit()
    this = jnew(jcid_OrderProcessorUtil, jsize_OrderProcessorUtil)
    OrderProcessorUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderProcessorUtil__s_getInstance_0%()
    OrderProcessorUtil__clinit()
    Return OrderProcessorUtil__sget_instance()
    Return 0
    Return 0
End Function
Function OrderProcessorUtil__m_process_2__pSO%(this%, p_userName%, p_order%)
    Local l_userName%, l_order%, l_orderItems%, l_orderHistory%
    l_userName = p_userName
    l_order = p_order
    l_orderItems = OrderItemsEntity__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_orderHistory = OrderHistoryEntity__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setId_1__hS(l_order, jm_getNext_0(OrderIdGenerator__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_insert_2(l_orderItems, l_userName, jr_strOf(l_order))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_insert_2(l_orderHistory, l_userName, jr_strOf(l_order))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OrderProcessorUtil__uget_ORDER_PROCESSED(this)
    Return 0
    Return 0
End Function
; jstr jls_cfb5ec06b3338c47 "Order Processed"

