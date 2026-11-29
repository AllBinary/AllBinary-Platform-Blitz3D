; jpackage org.allbinary.business.context.modules.storefront.statistics.orders.history
; jclass StoreFrontOrdersHistoryStatisticsView extends Object implements DomNodeInterface
; jfield StoreFrontOrdersHistoryStatisticsView storeFrontOrdersHistoryStatisticsInterface
Global StoreFrontOrdersHistoryStatisticsView__sinit% = 0
Function StoreFrontOrdersHistoryStatisticsView__clinit%()
    If (StoreFrontOrdersHistoryStatisticsView__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatisticsView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatisticsView__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatisticsView__init_1%(this%, p_storeFrontOrdersHistoryStatisticsInterface%)
    Local l_storeFrontOrdersHistoryStatisticsInterface%
    l_storeFrontOrdersHistoryStatisticsInterface = p_storeFrontOrdersHistoryStatisticsInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatisticsView__initFields(this)
    StoreFrontOrdersHistoryStatisticsView__uset_storeFrontOrdersHistoryStatisticsInterface(this, l_storeFrontOrdersHistoryStatisticsInterface)
    Return 0
    Return 0
End Function
Function StoreFrontOrdersHistoryStatisticsView__new_1%(p_storeFrontOrdersHistoryStatisticsInterface%)
    Local this%
    StoreFrontOrdersHistoryStatisticsView__clinit()
    this = jnew(jcid_StoreFrontOrdersHistoryStatisticsView, jsize_StoreFrontOrdersHistoryStatisticsView)
    StoreFrontOrdersHistoryStatisticsView__init_1(this, p_storeFrontOrdersHistoryStatisticsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontOrdersHistoryStatisticsView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_node%
    l_document = p_document
    l_hashMap = jm_toHashMap_0(StoreFrontOrdersHistoryStatisticsView__uget_storeFrontOrdersHistoryStatisticsInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, jgetf_NAME(StoreFrontOrdersHistoryStatisticsData__s_getInstance_0()), l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

