; jpackage org.allbinary.business.context.modules.storefront.statistics.inventory
; jclass StoreFrontInventoryStatistics extends Object implements StoreFrontInventoryStatisticsInterface
; jfield StoreFrontInventoryStatistics totalNumberOfItems totalInventorySaleValueMoney
Global StoreFrontInventoryStatistics__sinit% = 0
Function StoreFrontInventoryStatistics__clinit%()
    If (StoreFrontInventoryStatistics__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontInventoryStatistics__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontInventoryStatistics__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreFrontInventoryStatistics__init_1%(this%, p_storeFrontInterface%)
    Local l_storeFrontInterface%, l_inventoryEntityInterface%, l_itemVector%, l_size%, l_index%
    Local jfirst_N69906%, l_itemInterface%, l_numberInStock%, l_itemPriceMoney%
    l_storeFrontInterface = p_storeFrontInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontInventoryStatistics__initFields(this)
    StoreFrontInventoryStatistics__uset_totalInventorySaleValueMoney(this, Money__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inventoryEntityInterface = jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_itemVector = jm_getItems_1__hO(l_inventoryEntityInterface, l_storeFrontInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_itemVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69906 = 1
    Repeat
        If (Not jfirst_N69906) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69906 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_itemInterface = jm_get_1__hI(l_itemVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_numberInStock = jm_intValue_0(Integer__s_valueOf_1__hU(jm_getNumber_0(l_itemInterface)))
        If (jexc <> 0) Then
            Exit
        EndIf
        StoreFrontInventoryStatistics__uset_totalNumberOfItems(this, (StoreFrontInventoryStatistics__uget_totalNumberOfItems(this) + l_numberInStock))
        l_itemPriceMoney = jm_getPrice_0(l_itemInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_multiply_1__hI(l_itemPriceMoney, l_numberInStock)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(StoreFrontInventoryStatistics__uget_totalInventorySaleValueMoney(this), jm_toString_0(l_itemPriceMoney))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontInventoryStatistics__new_1%(p_storeFrontInterface%)
    Local this%
    StoreFrontInventoryStatistics__clinit()
    this = jnew(jcid_StoreFrontInventoryStatistics, jsize_StoreFrontInventoryStatistics)
    StoreFrontInventoryStatistics__init_1(this, p_storeFrontInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontInventoryStatistics__m_getNumber_0%(this%)
    Return Long__new_1(StoreFrontInventoryStatistics__uget_totalNumberOfItems(this))
    Return 0
    Return 0
End Function
Function StoreFrontInventoryStatistics__m_getTotal_0%(this%)
    Return StoreFrontInventoryStatistics__uget_totalInventorySaleValueMoney(this)
    Return 0
    Return 0
End Function
Function StoreFrontInventoryStatistics__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_NUMBEROFITEMS(StoreFrontInventoryStatisticsData__s_getInstance_0()), jm_toString_0(jm_getNumber_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_TOTALVALUE(StoreFrontInventoryStatisticsData__s_getInstance_0()), jm_toString_0(jm_getTotal_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function StoreFrontInventoryStatistics__m_toVector_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function StoreFrontInventoryStatistics__m_getKey_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

