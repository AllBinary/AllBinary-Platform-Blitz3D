; jpackage org.allbinary.business.context.modules.storefront.statistics.orders
; jclass StoreFrontOrdersStatisticsData extends Object
; jfield StoreFrontOrdersStatisticsData NAME
Global StoreFrontOrdersStatisticsData__sinit% = 0
Global StoreFrontOrdersStatisticsData__sv_instance% = 0
Function StoreFrontOrdersStatisticsData__sget_instance%()
    StoreFrontOrdersStatisticsData__clinit()
    Return StoreFrontOrdersStatisticsData__sv_instance
    Return 0
End Function
Function StoreFrontOrdersStatisticsData__sset_instance%(v%)
    StoreFrontOrdersStatisticsData__clinit()
    StoreFrontOrdersStatisticsData__sv_instance = v
    Return v
    Return 0
End Function
Function StoreFrontOrdersStatisticsData__clinit%()
    If (StoreFrontOrdersStatisticsData__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersStatisticsData__sinit = 1
    Object__clinit()
    StoreFrontOrdersStatisticsData__sv_instance = StoreFrontOrdersStatisticsData__new_0()
    Return 0
    Return 0
End Function
Function StoreFrontOrdersStatisticsData__initFields%(this%)
    StoreFrontOrdersStatisticsData__uset_NAME(this, jr_str(jls_2b782ddad544498c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontOrdersStatisticsData__s_getInstance_0%()
    StoreFrontOrdersStatisticsData__clinit()
    Return StoreFrontOrdersStatisticsData__sget_instance()
    Return 0
    Return 0
End Function
Function StoreFrontOrdersStatisticsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersStatisticsData__initFields(this)
    Return 0
    Return 0
End Function
Function StoreFrontOrdersStatisticsData__new_0%()
    Local this%
    StoreFrontOrdersStatisticsData__clinit()
    this = jnew(jcid_StoreFrontOrdersStatisticsData, jsize_StoreFrontOrdersStatisticsData)
    StoreFrontOrdersStatisticsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_2b782ddad544498c "STOREFRONT_ORDERS_STATISTICS_NAME"

