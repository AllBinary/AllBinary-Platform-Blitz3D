; jpackage org.allbinary.logic.communication.java.vm.stats
; jclass JvmStatisticsView extends JvmStatisticsMapping implements DomNodeInterface
Global JvmStatisticsView__sinit% = 0
Function JvmStatisticsView__clinit%()
    If (JvmStatisticsView__sinit <> 0) Then
        Return 0
    EndIf
    JvmStatisticsView__sinit = 1
    JvmStatisticsMapping__clinit()
    Return 0
    Return 0
End Function
Function JvmStatisticsView__initFields%(this%)
    Return 0
    Return 0
End Function
Function JvmStatisticsView__init_0%(this%)
    JvmStatisticsMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    JvmStatisticsView__initFields(this)
    Return 0
    Return 0
End Function
Function JvmStatisticsView__new_0%()
    Local this%
    JvmStatisticsView__clinit()
    this = jnew(jcid_JvmStatisticsView, jsize_JvmStatisticsView)
    JvmStatisticsView__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function JvmStatisticsView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_node%
    l_document = p_document
    l_hashMap = jm_toHashMap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, JvmStatisticsData__sget_NAME(), l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

