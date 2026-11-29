; jpackage org.allbinary.business.context.modules.storefront.statistics
; jclass StoreFrontStatisticsData extends Object
; jfield StoreFrontStatisticsData NAME
Global StoreFrontStatisticsData__sinit% = 0
Global StoreFrontStatisticsData__sv_instance% = 0
Function StoreFrontStatisticsData__sget_instance%()
    StoreFrontStatisticsData__clinit()
    Return StoreFrontStatisticsData__sv_instance
    Return 0
End Function
Function StoreFrontStatisticsData__sset_instance%(v%)
    StoreFrontStatisticsData__clinit()
    StoreFrontStatisticsData__sv_instance = v
    Return v
    Return 0
End Function
Function StoreFrontStatisticsData__clinit%()
    If (StoreFrontStatisticsData__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontStatisticsData__sinit = 1
    Object__clinit()
    StoreFrontStatisticsData__sv_instance = StoreFrontStatisticsData__new_0()
    Return 0
    Return 0
End Function
Function StoreFrontStatisticsData__initFields%(this%)
    StoreFrontStatisticsData__uset_NAME(this, jr_str(jls_6e65b10affdb1fea))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontStatisticsData__s_getInstance_0%()
    StoreFrontStatisticsData__clinit()
    Return StoreFrontStatisticsData__sget_instance()
    Return 0
    Return 0
End Function
Function StoreFrontStatisticsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontStatisticsData__initFields(this)
    Return 0
    Return 0
End Function
Function StoreFrontStatisticsData__new_0%()
    Local this%
    StoreFrontStatisticsData__clinit()
    this = jnew(jcid_StoreFrontStatisticsData, jsize_StoreFrontStatisticsData)
    StoreFrontStatisticsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_6e65b10affdb1fea "STOREFRONT_STATISTICS_NAME"

