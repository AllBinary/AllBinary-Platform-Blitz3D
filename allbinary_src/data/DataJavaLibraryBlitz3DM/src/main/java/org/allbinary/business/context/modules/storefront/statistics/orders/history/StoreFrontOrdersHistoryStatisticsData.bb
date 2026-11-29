; jpackage org.allbinary.business.context.modules.storefront.statistics.orders.history
; jclass StoreFrontOrdersHistoryStatisticsData extends Object
; jfield StoreFrontOrdersHistoryStatisticsData NAME NUMBEROFORDERS SUBTOTAL SHIPPINGCOST TAXES TOTAL
Global StoreFrontOrdersHistoryStatisticsData__sinit% = 0
Global StoreFrontOrdersHistoryStatisticsData__sv_instance% = 0
Function StoreFrontOrdersHistoryStatisticsData__sget_instance%()
    StoreFrontOrdersHistoryStatisticsData__clinit()
    Return StoreFrontOrdersHistoryStatisticsData__sv_instance
    Return 0
End Function
Function StoreFrontOrdersHistoryStatisticsData__sset_instance%(v%)
    StoreFrontOrdersHistoryStatisticsData__clinit()
    StoreFrontOrdersHistoryStatisticsData__sv_instance = v
    Return v
    Return 0
End Function
Function StoreFrontOrdersHistoryStatisticsData__clinit%()
    If (StoreFrontOrdersHistoryStatisticsData__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatisticsData__sinit = 1
    Object__clinit()
    StoreFrontOrdersHistoryStatisticsData__sv_instance = StoreFrontOrdersHistoryStatisticsData__new_0()
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatisticsData__initFields%(this%)
    StoreFrontOrdersHistoryStatisticsData__uset_NAME(this, jr_str(jls_43d966b3f2b05b13))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatisticsData__uset_NUMBEROFORDERS(this, jr_str(jls_73848b7d089f2a0f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatisticsData__uset_SUBTOTAL(this, jr_str(jls_07059cf8817bd8fa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatisticsData__uset_SHIPPINGCOST(this, jr_str(jls_b863e3f2a6fb40b2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatisticsData__uset_TAXES(this, jr_str(jls_102175f472191a38))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatisticsData__uset_TOTAL(this, jr_str(jls_f27128c0c0f7f3bd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatisticsData__s_getInstance_0%()
    StoreFrontOrdersHistoryStatisticsData__clinit()
    Return StoreFrontOrdersHistoryStatisticsData__sget_instance()
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatisticsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatisticsData__initFields(this)
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatisticsData__new_0%()
    Local this%
    StoreFrontOrdersHistoryStatisticsData__clinit()
    this = jnew(jcid_StoreFrontOrdersHistoryStatisticsData, jsize_StoreFrontOrdersHistoryStatisticsData)
    StoreFrontOrdersHistoryStatisticsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_07059cf8817bd8fa "STOREFRONT_ORDERS_HISTORY_STATISTICS_SUBTOTAL"
; jstr jls_102175f472191a38 "STOREFRONT_ORDERS_HISTORY_STATISTICS_TAXES"
; jstr jls_43d966b3f2b05b13 "STOREFRONT_ORDERS_HISTORY_STATISTICS_NAME"
; jstr jls_73848b7d089f2a0f "STOREFRONT_ORDERS_HISTORY_STATISTICS_NUMBER_OF_ORDERS"
; jstr jls_b863e3f2a6fb40b2 "STOREFRONT_ORDERS_HISTORY_STATISTICS_SHIPPINGCOST"
; jstr jls_f27128c0c0f7f3bd "STOREFRONT_ORDERS_HISTORY_STATISTICS_TOTAL"

