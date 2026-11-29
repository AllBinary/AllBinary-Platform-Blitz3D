; jpackage org.allbinary.business.context.modules.storefront.statistics.inventory
; jclass StoreFrontInventoryStatisticsView extends Object implements DomNodeInterface
; jfield StoreFrontInventoryStatisticsView storeFrontInventoryStatisticsInterface
Global StoreFrontInventoryStatisticsView__sinit% = 0
Function StoreFrontInventoryStatisticsView__clinit%()
    If (StoreFrontInventoryStatisticsView__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontInventoryStatisticsView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontInventoryStatisticsView__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreFrontInventoryStatisticsView__init_1%(this%, p_storeFrontInventoryStatisticsInterface%)
    Local l_storeFrontInventoryStatisticsInterface%
    l_storeFrontInventoryStatisticsInterface = p_storeFrontInventoryStatisticsInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontInventoryStatisticsView__initFields(this)
    StoreFrontInventoryStatisticsView__uset_storeFrontInventoryStatisticsInterface(this, l_storeFrontInventoryStatisticsInterface)
    Return 0
    Return 0
End Function
Function StoreFrontInventoryStatisticsView__new_1%(p_storeFrontInventoryStatisticsInterface%)
    Local this%
    StoreFrontInventoryStatisticsView__clinit()
    this = jnew(jcid_StoreFrontInventoryStatisticsView, jsize_StoreFrontInventoryStatisticsView)
    StoreFrontInventoryStatisticsView__init_1(this, p_storeFrontInventoryStatisticsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontInventoryStatisticsView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_node%
    l_document = p_document
    l_hashMap = jm_toHashMap_0(StoreFrontInventoryStatisticsView__uget_storeFrontInventoryStatisticsInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, jgetf_NAME(StoreFrontInventoryStatisticsData__s_getInstance_0()), l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

