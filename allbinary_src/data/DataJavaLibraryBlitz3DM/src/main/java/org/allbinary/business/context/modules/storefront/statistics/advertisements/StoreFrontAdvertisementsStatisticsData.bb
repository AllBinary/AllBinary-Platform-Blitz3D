; jpackage org.allbinary.business.context.modules.storefront.statistics.advertisements
; jclass StoreFrontAdvertisementsStatisticsData extends Object
; jfield StoreFrontAdvertisementsStatisticsData NAME
Global StoreFrontAdvertisementsStatisticsData__sinit% = 0
Global StoreFrontAdvertisementsStatisticsData__sv_instance% = 0
Function StoreFrontAdvertisementsStatisticsData__sget_instance%()
    StoreFrontAdvertisementsStatisticsData__clinit()
    Return StoreFrontAdvertisementsStatisticsData__sv_instance
    Return 0
End Function
Function StoreFrontAdvertisementsStatisticsData__sset_instance%(v%)
    StoreFrontAdvertisementsStatisticsData__clinit()
    StoreFrontAdvertisementsStatisticsData__sv_instance = v
    Return v
    Return 0
End Function
Function StoreFrontAdvertisementsStatisticsData__clinit%()
    If (StoreFrontAdvertisementsStatisticsData__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontAdvertisementsStatisticsData__sinit = 1
    Object__clinit()
    StoreFrontAdvertisementsStatisticsData__sv_instance = StoreFrontAdvertisementsStatisticsData__new_0()
    Return 0
    Return 0
End Function
Function StoreFrontAdvertisementsStatisticsData__initFields%(this%)
    StoreFrontAdvertisementsStatisticsData__uset_NAME(this, jr_str(jls_04cf7207c9a10c35))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontAdvertisementsStatisticsData__s_getInstance_0%()
    StoreFrontAdvertisementsStatisticsData__clinit()
    Return StoreFrontAdvertisementsStatisticsData__sget_instance()
    Return 0
    Return 0
End Function
Function StoreFrontAdvertisementsStatisticsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontAdvertisementsStatisticsData__initFields(this)
    Return 0
    Return 0
End Function
Function StoreFrontAdvertisementsStatisticsData__new_0%()
    Local this%
    StoreFrontAdvertisementsStatisticsData__clinit()
    this = jnew(jcid_StoreFrontAdvertisementsStatisticsData, jsize_StoreFrontAdvertisementsStatisticsData)
    StoreFrontAdvertisementsStatisticsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_04cf7207c9a10c35 "STOREFRONT_ADVERTISEMENTS_STATISTICS_NAME"

