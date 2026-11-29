; jpackage org.allbinary.business.context.modules.storefront.statistics.orders.history
; jclass StoreFrontOrdersHistoryStatistics extends Object implements StoreFrontOrdersHistoryStatisticsInterface
; jfield StoreFrontOrdersHistoryStatistics numberOfOrdersLong subTotalMoney shippingCostMoney taxesMoney totalMoney
Global StoreFrontOrdersHistoryStatistics__sinit% = 0
Function StoreFrontOrdersHistoryStatistics__clinit%()
    If (StoreFrontOrdersHistoryStatistics__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatistics__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatistics__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatistics__init_1%(this%, p_storeFrontInterface%)
    Local l_storeFrontInterface%, l_orderHistoryEntityInterface%, l_orderHistoryInterfaceVector%
    Local l_numberOfOrders%, l_orderHistoryInterface%, l_size%, l_index%, jfirst_N71042%
    l_storeFrontInterface = p_storeFrontInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatistics__initFields(this)
    StoreFrontOrdersHistoryStatistics__uset_subTotalMoney(this, Money__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatistics__uset_shippingCostMoney(this, Money__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatistics__uset_taxesMoney(this, Money__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatistics__uset_totalMoney(this, Money__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_orderHistoryEntityInterface = OrderHistoryEntityFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_orderHistoryInterfaceVector = jm_getStoreOrders_1__hO(l_orderHistoryEntityInterface, l_storeFrontInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_numberOfOrders = 0
    l_orderHistoryInterface = 0
    l_size = jm_size_0(l_orderHistoryInterfaceVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71042 = 1
    Repeat
        If (Not jfirst_N71042) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71042 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_orderHistoryInterface = jm_get_1__hI(l_orderHistoryInterfaceVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_numberOfOrders = (l_numberOfOrders + 1)
        jm_add_1__hU(StoreFrontOrdersHistoryStatistics__uget_subTotalMoney(this), jm_getSubTotal_0(l_orderHistoryInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(StoreFrontOrdersHistoryStatistics__uget_shippingCostMoney(this), jm_getShippingCost_0(l_orderHistoryInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(StoreFrontOrdersHistoryStatistics__uget_taxesMoney(this), jm_getTaxes_0(l_orderHistoryInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(StoreFrontOrdersHistoryStatistics__uget_totalMoney(this), jm_getTotal_0(l_orderHistoryInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatistics__uset_numberOfOrdersLong(this, Long__new_1(l_numberOfOrders))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatistics__new_1%(p_storeFrontInterface%)
    Local this%
    StoreFrontOrdersHistoryStatistics__clinit()
    this = jnew(jcid_StoreFrontOrdersHistoryStatistics, jsize_StoreFrontOrdersHistoryStatistics)
    StoreFrontOrdersHistoryStatistics__init_1(this, p_storeFrontInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontOrdersHistoryStatistics__m_getNumberOfOrders_0%(this%)
    Return StoreFrontOrdersHistoryStatistics__uget_numberOfOrdersLong(this)
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatistics__m_getSubTotal_0%(this%)
    Return StoreFrontOrdersHistoryStatistics__uget_subTotalMoney(this)
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatistics__m_getShippingCost_0%(this%)
    Return StoreFrontOrdersHistoryStatistics__uget_shippingCostMoney(this)
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatistics__m_getTaxes_0%(this%)
    Return StoreFrontOrdersHistoryStatistics__uget_taxesMoney(this)
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatistics__m_getTotal_0%(this%)
    Return StoreFrontOrdersHistoryStatistics__uget_totalMoney(this)
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatistics__m_toHashMap_0%(this%)
    Local l_hashMap%, l_storeFrontOrdersHistoryStatisticsData%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeFrontOrdersHistoryStatisticsData = StoreFrontOrdersHistoryStatisticsData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_NUMBEROFORDERS(l_storeFrontOrdersHistoryStatisticsData), jm_toString_0(jm_getNumberOfOrders_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_SUBTOTAL(l_storeFrontOrdersHistoryStatisticsData), jm_toString_0(jm_getSubTotal_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_SHIPPINGCOST(l_storeFrontOrdersHistoryStatisticsData), jm_toString_0(jm_getShippingCost_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_TAXES(l_storeFrontOrdersHistoryStatisticsData), jm_toString_0(jm_getTaxes_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_TOTAL(l_storeFrontOrdersHistoryStatisticsData), jm_toString_0(jm_getTotal_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatistics__m_toVector_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatistics__m_getKey_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

