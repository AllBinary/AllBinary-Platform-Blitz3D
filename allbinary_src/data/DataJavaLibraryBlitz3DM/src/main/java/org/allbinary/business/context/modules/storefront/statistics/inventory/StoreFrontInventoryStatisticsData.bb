; jpackage org.allbinary.business.context.modules.storefront.statistics.inventory
; jclass StoreFrontInventoryStatisticsData extends Object
; jfield StoreFrontInventoryStatisticsData NAME NUMBEROFITEMS TOTALVALUE
Global StoreFrontInventoryStatisticsData__sinit% = 0
Global StoreFrontInventoryStatisticsData__sv_instance% = 0
Function StoreFrontInventoryStatisticsData__sget_instance%()
    StoreFrontInventoryStatisticsData__clinit()
    Return StoreFrontInventoryStatisticsData__sv_instance
    Return 0
End Function
Function StoreFrontInventoryStatisticsData__sset_instance%(v%)
    StoreFrontInventoryStatisticsData__clinit()
    StoreFrontInventoryStatisticsData__sv_instance = v
    Return v
    Return 0
End Function
Function StoreFrontInventoryStatisticsData__clinit%()
    If (StoreFrontInventoryStatisticsData__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontInventoryStatisticsData__sinit = 1
    Object__clinit()
    StoreFrontInventoryStatisticsData__sv_instance = StoreFrontInventoryStatisticsData__new_0()
    Return 0
    Return 0
End Function
Function StoreFrontInventoryStatisticsData__initFields%(this%)
    StoreFrontInventoryStatisticsData__uset_NAME(this, jr_str(jls_f6ce2be5890fce29))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontInventoryStatisticsData__uset_NUMBEROFITEMS(this, jr_str(jls_a75313c6054e0b55))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontInventoryStatisticsData__uset_TOTALVALUE(this, jr_str(jls_196d6627aeeb17bb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontInventoryStatisticsData__s_getInstance_0%()
    StoreFrontInventoryStatisticsData__clinit()
    Return StoreFrontInventoryStatisticsData__sget_instance()
    Return 0
    Return 0
End Function
Function StoreFrontInventoryStatisticsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontInventoryStatisticsData__initFields(this)
    Return 0
    Return 0
End Function
Function StoreFrontInventoryStatisticsData__new_0%()
    Local this%
    StoreFrontInventoryStatisticsData__clinit()
    this = jnew(jcid_StoreFrontInventoryStatisticsData, jsize_StoreFrontInventoryStatisticsData)
    StoreFrontInventoryStatisticsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_196d6627aeeb17bb "STOREFRONT_INVENTORY_STATISTICS_TOTAL_VALUE"
; jstr jls_a75313c6054e0b55 "STOREFRONT_INVENTORY_STATISTICS_NUMBER_OF_ITEMS"
; jstr jls_f6ce2be5890fce29 "STOREFRONT_INVENTORY_STATISTICS_NAME"

