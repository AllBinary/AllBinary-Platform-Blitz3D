; jpackage org.allbinary.business.context.modules.storefront.statistics.users
; jclass StoreFrontUsersStatisticsView extends Object implements DomNodeInterface
; jfield StoreFrontUsersStatisticsView storeFrontUsersStatisticsInterface
Global StoreFrontUsersStatisticsView__sinit% = 0
Function StoreFrontUsersStatisticsView__clinit%()
    If (StoreFrontUsersStatisticsView__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontUsersStatisticsView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontUsersStatisticsView__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreFrontUsersStatisticsView__init_1%(this%, p_storeFrontUsersStatisticsInterface%)
    Local l_storeFrontUsersStatisticsInterface%
    l_storeFrontUsersStatisticsInterface = p_storeFrontUsersStatisticsInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontUsersStatisticsView__initFields(this)
    StoreFrontUsersStatisticsView__uset_storeFrontUsersStatisticsInterface(this, l_storeFrontUsersStatisticsInterface)
    Return 0
    Return 0
End Function
Function StoreFrontUsersStatisticsView__new_1%(p_storeFrontUsersStatisticsInterface%)
    Local this%
    StoreFrontUsersStatisticsView__clinit()
    this = jnew(jcid_StoreFrontUsersStatisticsView, jsize_StoreFrontUsersStatisticsView)
    StoreFrontUsersStatisticsView__init_1(this, p_storeFrontUsersStatisticsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontUsersStatisticsView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_node%
    l_document = p_document
    l_hashMap = jm_toHashMap_0(StoreFrontUsersStatisticsView__uget_storeFrontUsersStatisticsInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, jgetf_NAME(StoreFrontUsersStatisticsData__s_getInstance_0()), l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

