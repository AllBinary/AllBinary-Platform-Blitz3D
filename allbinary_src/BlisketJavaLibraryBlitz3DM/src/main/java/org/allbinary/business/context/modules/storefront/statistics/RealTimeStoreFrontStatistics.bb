; jpackage org.allbinary.business.context.modules.storefront.statistics
; jclass RealTimeStoreFrontStatistics extends Object implements StoreFrontStatisticsInterface
; jfield RealTimeStoreFrontStatistics storeFrontAdvertisementsStatisticsInterface storeFrontUsersStatisticsInterface storeFrontInventoryStatisticsInterface storeFrontOrderHistoryStatisticsInterface
Global RealTimeStoreFrontStatistics__sinit% = 0
Function RealTimeStoreFrontStatistics__clinit%()
    If (RealTimeStoreFrontStatistics__sinit <> 0) Then
        Return 0
    EndIf
    RealTimeStoreFrontStatistics__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RealTimeStoreFrontStatistics__initFields%(this%)
    Return 0
    Return 0
End Function
Function RealTimeStoreFrontStatistics__init_1%(this%, p_storeFrontInterface%)
    Local l_storeFrontInterface%
    l_storeFrontInterface = p_storeFrontInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RealTimeStoreFrontStatistics__initFields(this)
    RealTimeStoreFrontStatistics__uset_storeFrontAdvertisementsStatisticsInterface(this, StoreFrontAdvertisementsStatistics__new_1(l_storeFrontInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RealTimeStoreFrontStatistics__uset_storeFrontUsersStatisticsInterface(this, StoreFrontUsersStatistics__new_1(l_storeFrontInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RealTimeStoreFrontStatistics__uset_storeFrontInventoryStatisticsInterface(this, StoreFrontInventoryStatistics__new_1(l_storeFrontInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RealTimeStoreFrontStatistics__uset_storeFrontOrderHistoryStatisticsInterface(this, StoreFrontOrdersHistoryStatistics__new_1(l_storeFrontInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RealTimeStoreFrontStatistics__new_1%(p_storeFrontInterface%)
    Local this%
    RealTimeStoreFrontStatistics__clinit()
    this = jnew(jcid_RealTimeStoreFrontStatistics, jsize_RealTimeStoreFrontStatistics)
    RealTimeStoreFrontStatistics__init_1(this, p_storeFrontInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RealTimeStoreFrontStatistics__m_getAdvertisements_0%(this%)
    Return RealTimeStoreFrontStatistics__uget_storeFrontAdvertisementsStatisticsInterface(this)
    Return 0
    Return 0
End Function
Function RealTimeStoreFrontStatistics__m_getUsers_0%(this%)
    Return RealTimeStoreFrontStatistics__uget_storeFrontUsersStatisticsInterface(this)
    Return 0
    Return 0
End Function
Function RealTimeStoreFrontStatistics__m_getInventory_0%(this%)
    Return RealTimeStoreFrontStatistics__uget_storeFrontInventoryStatisticsInterface(this)
    Return 0
    Return 0
End Function
Function RealTimeStoreFrontStatistics__m_getOrders_0%(this%)
    Return RealTimeStoreFrontStatistics__uget_storeFrontOrderHistoryStatisticsInterface(this)
    Return 0
    Return 0
End Function

