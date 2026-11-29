; jpackage org.allbinary.dom
; jclass DomHelper extends Object
; jfield DomHelper logUtil
Global DomHelper__sinit% = 0
Global DomHelper__sv_instance% = 0
Function DomHelper__sget_instance%()
    DomHelper__clinit()
    Return DomHelper__sv_instance
    Return 0
End Function
Function DomHelper__sset_instance%(v%)
    DomHelper__clinit()
    DomHelper__sv_instance = v
    Return v
    Return 0
End Function
Function DomHelper__clinit%()
    If (DomHelper__sinit <> 0) Then
        Return 0
    EndIf
    DomHelper__sinit = 1
    Object__clinit()
    DomHelper__sv_instance = DomHelper__new_0()
    Return 0
    Return 0
End Function
Function DomHelper__initFields%(this%)
    DomHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DomHelper__s_getInstance_0%()
    DomHelper__clinit()
    Return DomHelper__sget_instance()
    Return 0
    Return 0
End Function
Function DomHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DomHelper__initFields(this)
    Return 0
    Return 0
End Function
Function DomHelper__new_0%()
    Local this%
    DomHelper__clinit()
    this = jnew(jcid_DomHelper, jsize_DomHelper)
    DomHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DomHelper__m_createDocument_0%(this%)
    Local l_factory%, l_builder%, l_document%, jt_0%, l_e%
    Repeat
        l_factory = DocumentBuilderFactory__s_newInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_builder = jm_newDocumentBuilder_0(l_factory)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_document = jm_newDocument_0(l_builder)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_document
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DomHelper__m_createDocument_1__pO%(this%, p_xmlFile%)
    Local l_xmlFile%, l_factory%, l_builder%, l_document%, jt_0%, l_e%
    l_xmlFile = p_xmlFile
    Repeat
        l_factory = DocumentBuilderFactory__s_newInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_builder = jm_newDocumentBuilder_0(l_factory)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_document = jm_parse_1__hO(l_builder, l_xmlFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_document
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DomHelper__m_toString_1__pO%(this%, p_document%)
    Local l_document%, l_domSource%, l_byteArrayOutputStream%, l_streamResult%, l_copyTransformerFactory%
    Local l_copyTransformer%, jt_0%, l_e%
    l_document = p_document
    Repeat
        l_domSource = DOMSource__new_1(l_document)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_byteArrayOutputStream = ByteArrayOutputStream__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_streamResult = StreamResult__new_1(l_byteArrayOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_copyTransformerFactory = TransformerFactory__s_newInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_copyTransformer = jm_newTransformer_0(l_copyTransformerFactory)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_transform_2__hOO(l_copyTransformer, l_domSource, l_streamResult)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(l_byteArrayOutputStream)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DomHelper__m_save_2__pOO%(this%, p_file%, p_document%)
    Local l_file%, l_document%, l_copyTransformerFactory%, l_copyTransformer%, l_domSource%
    Local l_streamResult%, jt_0%, l_e%
    l_file = p_file
    l_document = p_document
    Repeat
        l_copyTransformerFactory = TransformerFactory__s_newInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_copyTransformer = jm_newTransformer_0(l_copyTransformerFactory)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_domSource = DOMSource__new_1(l_document)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_createNewFile_0(l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_streamResult = StreamResult__new_1(l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_transform_2__hOO(l_copyTransformer, l_domSource, l_streamResult)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DomHelper__m_getChildNodeList_2__pSO%(this%, p_nodeName%, p_nodeList%)
    Local l_nodeName%, l_nodeList%, l_numberOfNodes%, l_index%, jfirst_N70216%, l_node%
    l_nodeName = p_nodeName
    l_nodeList = p_nodeList
    l_numberOfNodes = jm_getLength_0(l_nodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70216 = 1
    Repeat
        If (Not jfirst_N70216) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70216 = 0
        If (Not (l_index < l_numberOfNodes)) Then
            Exit
        EndIf
        l_node = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getNodeName_0(l_node), l_nodeName) = 0) Then
            Return jm_getChildNodes_0(l_node)
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(Exception__new_1(jr_concat(l_nodeName, jr_str(jls_f1cda7e2d6396012))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DomHelper__m_getChildrenWithoutTextNodes_2__pSO%(this%, p_nodeName%, p_nodeList%)
    Local l_nodeName%, l_nodeList%, l_list%, l_childNodeList%, l_numberOfChildren%, l_index%
    Local jfirst_N70668%, l_node%
    l_nodeName = p_nodeName
    l_nodeList = p_nodeList
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_childNodeList = jm_getChildNodeList_2__hSO(this, l_nodeName, l_nodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_numberOfChildren = jm_getLength_0(l_childNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70668 = 1
    Repeat
        If (Not jfirst_N70668) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70668 = 0
        If (Not (l_index < l_numberOfChildren)) Then
            Exit
        EndIf
        l_node = jm_item_1__hI(l_childNodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getNodeType_0(l_node) <> Node__sget_TEXT_NODE()) Then
            jm_add_1__hO(l_list, l_node)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_list
    Return 0
    Return 0
End Function
Function DomHelper__m_getWithoutTextNodes_1__pO%(this%, p_nodeList%)
    Local l_nodeList%, l_list%, l_numberOfChildren%, l_index%, jfirst_N71043%, l_node%
    l_nodeList = p_nodeList
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_numberOfChildren = jm_getLength_0(l_nodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71043 = 1
    Repeat
        If (Not jfirst_N71043) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71043 = 0
        If (Not (l_index < l_numberOfChildren)) Then
            Exit
        EndIf
        l_node = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getNodeType_0(l_node) <> Node__sget_TEXT_NODE()) Then
            jm_add_1__hO(l_list, l_node)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_list
    Return 0
    Return 0
End Function
Function DomHelper__m_searchNodeList_2__pSO%(this%, p_nodeName%, p_nodeList%)
    Local l_nodeName%, l_nodeList%, l_numberOfNodes%, l_index%, jfirst_N71362%, l_node%
    l_nodeName = p_nodeName
    l_nodeList = p_nodeList
    l_numberOfNodes = jm_getLength_0(l_nodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71362 = 1
    Repeat
        If (Not jfirst_N71362) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71362 = 0
        If (Not (l_index < l_numberOfNodes)) Then
            Exit
        EndIf
        l_node = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(DomHelper__uget_logUtil(this), jr_concat(jr_str(jls_ebb4e5ecdd60cee3), jr_strOf(jm_getNodeName_0(l_node))), this, jr_str(jls_1793892940ae8fcc))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getNodeName_0(l_node), l_nodeName) = 0) Then
            Return l_node
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(Exception__new_1(jr_concat(l_nodeName, jr_str(jls_5a08e00ca9d2521d))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DomHelper__m_searchNodeList_2__pSO%(this%, p_nodeName%, p_nodeList%)
    Local l_nodeName%, l_nodeList%, l_numberOfNodes%, l_index%, jfirst_N71768%, l_node%
    l_nodeName = p_nodeName
    l_nodeList = p_nodeList
    l_numberOfNodes = jm_size_0(l_nodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71768 = 1
    Repeat
        If (Not jfirst_N71768) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71768 = 0
        If (Not (l_index < l_numberOfNodes)) Then
            Exit
        EndIf
        l_node = jm_get_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(DomHelper__uget_logUtil(this), jr_concat(jr_str(jls_ebb4e5ecdd60cee3), jr_strOf(jm_getNodeName_0(l_node))), this, jr_str(jls_1793892940ae8fcc))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getNodeName_0(l_node), l_nodeName) = 0) Then
            Return l_node
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(Exception__new_1(jr_concat(l_nodeName, jr_str(jls_5a08e00ca9d2521d))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1793892940ae8fcc "searchNodeList"
; jstr jls_5a08e00ca9d2521d " Node Not Found in search"
; jstr jls_ebb4e5ecdd60cee3 "NodeName: "
; jstr jls_f1cda7e2d6396012 " Node Not Found"

