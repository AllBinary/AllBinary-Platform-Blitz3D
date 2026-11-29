; jpackage org.allbinary.business.context.modules.storefront.statistics
; jclass RealTimeStoreFrontStatisticsView extends Object implements DomNodeInterface
; jfield RealTimeStoreFrontStatisticsView storeFrontStatisticsInterface userRole
Global RealTimeStoreFrontStatisticsView__sinit% = 0
Function RealTimeStoreFrontStatisticsView__clinit%()
    If (RealTimeStoreFrontStatisticsView__sinit <> 0) Then
        Return 0
    EndIf
    RealTimeStoreFrontStatisticsView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RealTimeStoreFrontStatisticsView__initFields%(this%)
    Return 0
    Return 0
End Function
Function RealTimeStoreFrontStatisticsView__init_2%(this%, p_storeFrontStatisticsInterface%, p_userRole%)
    Local l_storeFrontStatisticsInterface%, l_userRole%
    l_storeFrontStatisticsInterface = p_storeFrontStatisticsInterface
    l_userRole = p_userRole
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RealTimeStoreFrontStatisticsView__initFields(this)
    RealTimeStoreFrontStatisticsView__uset_storeFrontStatisticsInterface(this, l_storeFrontStatisticsInterface)
    RealTimeStoreFrontStatisticsView__uset_userRole(this, l_userRole)
    Return 0
    Return 0
End Function
Function RealTimeStoreFrontStatisticsView__new_2%(p_storeFrontStatisticsInterface%, p_userRole%)
    Local this%
    RealTimeStoreFrontStatisticsView__clinit()
    this = jnew(jcid_RealTimeStoreFrontStatisticsView, jsize_RealTimeStoreFrontStatisticsView)
    RealTimeStoreFrontStatisticsView__init_2(this, p_storeFrontStatisticsInterface, p_userRole)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RealTimeStoreFrontStatisticsView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_storeFrontAdvertisementsStatisticsInterface%, l_storeFrontAdvertisementsStatisticsDomNodeInterface%
    Local l_storeFrontInventoryStatisticsInterface%, l_storeFrontInventoryStatisticsDomNodeInterface%
    Local l_storeFrontOrdersHistoryStatisticsInterface%, l_storeFrontOrdersHistoryStatisticsDomNodeInterface%
    Local l_storeFrontUsersStatisticsInterface%, l_storeFrontUsersStatisticsDomNodeInterface%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, jgetf_NAME(StoreFrontStatisticsData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeFrontAdvertisementsStatisticsInterface = jm_getAdvertisements_0(RealTimeStoreFrontStatisticsView__uget_storeFrontStatisticsInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeFrontAdvertisementsStatisticsDomNodeInterface = StoreFrontAdvertisementsStatisticsView__new_1(l_storeFrontAdvertisementsStatisticsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_storeFrontAdvertisementsStatisticsDomNodeInterface, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeFrontInventoryStatisticsInterface = jm_getInventory_0(RealTimeStoreFrontStatisticsView__uget_storeFrontStatisticsInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeFrontInventoryStatisticsDomNodeInterface = StoreFrontInventoryStatisticsView__new_1(l_storeFrontInventoryStatisticsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_storeFrontInventoryStatisticsDomNodeInterface, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeFrontOrdersHistoryStatisticsInterface = jm_getOrders_0(RealTimeStoreFrontStatisticsView__uget_storeFrontStatisticsInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeFrontOrdersHistoryStatisticsDomNodeInterface = StoreFrontOrdersHistoryStatisticsView__new_1(l_storeFrontOrdersHistoryStatisticsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_storeFrontOrdersHistoryStatisticsDomNodeInterface, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (RealTimeStoreFrontStatisticsView__uget_userRole(this) = jgetf_ADMINISTRATOR(UserRoleFactory__s_getInstance_0())) Then
        l_storeFrontUsersStatisticsInterface = jm_getUsers_0(RealTimeStoreFrontStatisticsView__uget_storeFrontStatisticsInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_storeFrontUsersStatisticsDomNodeInterface = StoreFrontUsersStatisticsView__new_1(l_storeFrontUsersStatisticsInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_storeFrontUsersStatisticsDomNodeInterface, l_document))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

