; jpackage org.allbinary.business.context.modules.storefront.statistics.advertisements
; jclass StoreFrontAdvertisementsStatisticsView extends Object implements DomNodeInterface
; jfield StoreFrontAdvertisementsStatisticsView storeFrontAdvertisementsStatisticsInterface
Global StoreFrontAdvertisementsStatisticsView__sinit% = 0
Function StoreFrontAdvertisementsStatisticsView__clinit%()
    If (StoreFrontAdvertisementsStatisticsView__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontAdvertisementsStatisticsView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontAdvertisementsStatisticsView__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreFrontAdvertisementsStatisticsView__init_1%(this%, p_storeFrontAdvertisementsStatisticsInterface%)
    Local l_storeFrontAdvertisementsStatisticsInterface%
    l_storeFrontAdvertisementsStatisticsInterface = p_storeFrontAdvertisementsStatisticsInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontAdvertisementsStatisticsView__initFields(this)
    StoreFrontAdvertisementsStatisticsView__uset_storeFrontAdvertisementsStatisticsInterface(this, l_storeFrontAdvertisementsStatisticsInterface)
    Return 0
    Return 0
End Function
Function StoreFrontAdvertisementsStatisticsView__new_1%(p_storeFrontAdvertisementsStatisticsInterface%)
    Local this%
    StoreFrontAdvertisementsStatisticsView__clinit()
    this = jnew(jcid_StoreFrontAdvertisementsStatisticsView, jsize_StoreFrontAdvertisementsStatisticsView)
    StoreFrontAdvertisementsStatisticsView__init_1(this, p_storeFrontAdvertisementsStatisticsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontAdvertisementsStatisticsView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_node%
    l_document = p_document
    l_hashMap = jm_toHashMap_0(StoreFrontAdvertisementsStatisticsView__uget_storeFrontAdvertisementsStatisticsInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, jgetf_NAME(StoreFrontAdvertisementsStatisticsData__s_getInstance_0()), l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

