; jpackage org.allbinary.business.context.modules.storefront.statistics.users
; jclass StoreFrontUsersStatisticsData extends Object
; jfield StoreFrontUsersStatisticsData NAME NUMBEROFUSERS
Global StoreFrontUsersStatisticsData__sinit% = 0
Global StoreFrontUsersStatisticsData__sv_instance% = 0
Function StoreFrontUsersStatisticsData__sget_instance%()
    StoreFrontUsersStatisticsData__clinit()
    Return StoreFrontUsersStatisticsData__sv_instance
    Return 0
End Function
Function StoreFrontUsersStatisticsData__sset_instance%(v%)
    StoreFrontUsersStatisticsData__clinit()
    StoreFrontUsersStatisticsData__sv_instance = v
    Return v
    Return 0
End Function
Function StoreFrontUsersStatisticsData__clinit%()
    If (StoreFrontUsersStatisticsData__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontUsersStatisticsData__sinit = 1
    Object__clinit()
    StoreFrontUsersStatisticsData__sv_instance = StoreFrontUsersStatisticsData__new_0()
    Return 0
    Return 0
End Function
Function StoreFrontUsersStatisticsData__initFields%(this%)
    StoreFrontUsersStatisticsData__uset_NAME(this, jr_str(jls_5023726761bcc559))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontUsersStatisticsData__uset_NUMBEROFUSERS(this, jr_str(jls_5b1990679875dbb5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StoreFrontUsersStatisticsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontUsersStatisticsData__initFields(this)
    Return 0
    Return 0
End Function
Function StoreFrontUsersStatisticsData__new_0%()
    Local this%
    StoreFrontUsersStatisticsData__clinit()
    this = jnew(jcid_StoreFrontUsersStatisticsData, jsize_StoreFrontUsersStatisticsData)
    StoreFrontUsersStatisticsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontUsersStatisticsData__s_getInstance_0%()
    StoreFrontUsersStatisticsData__clinit()
    Return StoreFrontUsersStatisticsData__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_5023726761bcc559 "STOREFRONT_USERS_STATISTICS_NAME"
; jstr jls_5b1990679875dbb5 "STOREFRONT_USERS_STATISTICS_NUMBER_OF_USERS"

