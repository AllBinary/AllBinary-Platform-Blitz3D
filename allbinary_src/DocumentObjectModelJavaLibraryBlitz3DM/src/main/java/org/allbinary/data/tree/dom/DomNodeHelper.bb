; jpackage org.allbinary.data.tree.dom
; jclass DomNodeHelper extends Object
Global DomNodeHelper__sinit% = 0
Function DomNodeHelper__clinit%()
    If (DomNodeHelper__sinit <> 0) Then
        Return 0
    EndIf
    DomNodeHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DomNodeHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function DomNodeHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DomNodeHelper__initFields(this)
    Return 0
    Return 0
End Function
Function DomNodeHelper__new_0%()
    Local this%
    DomNodeHelper__clinit()
    this = jnew(jcid_DomNodeHelper, jsize_DomNodeHelper)
    DomNodeHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DomNodeHelper__s_getFirstChildElement_1__pO%(p_parentNode%)
    Local l_parentNode%, l_node%, jt_0%, l_nodeList%, l_index%, jfirst_N67243%
    DomNodeHelper__clinit()
    l_parentNode = p_parentNode
    l_node = jm_getFirstChild_0(l_parentNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_node <> 0)
    If jt_0 Then
        jt_0 = (jm_getNodeType_0(l_node) <> Node__sget_ELEMENT_NODE())
    EndIf
    If jt_0 Then
        l_nodeList = jm_getChildNodes_0(l_parentNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N67243 = 1
        Repeat
            If (Not jfirst_N67243) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N67243 = 0
            If (Not (l_index < jm_getLength_0(l_nodeList))) Then
                Exit
            EndIf
            l_node = jm_item_1__hI(l_nodeList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_getNodeType_0(l_node) = 1) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function DomNodeHelper__s_getTextNodeValue_1__pO%(p_node%)
    Local l_node%, l_nodeTextNode%
    DomNodeHelper__clinit()
    l_node = p_node
    l_nodeTextNode = jm_getFirstChild_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_nodeTextNode <> 0) Then
        Return jm_getNodeValue_0(l_nodeTextNode)
    Else
        Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    EndIf
    Return 0
    Return 0
End Function
Function DomNodeHelper__s_getTextNodeValue_2__pSO%(p_nodeName%, p_nodeList%)
    Local l_nodeName%, l_nodeList%, l_node%
    DomNodeHelper__clinit()
    l_nodeName = p_nodeName
    l_nodeList = p_nodeList
    l_node = DomSearchHelper__s_getNode_2__hSO(l_nodeName, l_nodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DomNodeHelper__s_getTextNodeValue_1__hO(l_node)
    Return 0
    Return 0
End Function
Function DomNodeHelper__s_getTextNodesValue_1__pO%(p_node%)
    Local l_node%, l_stringBuffer%, l_nodeList%, l_index%, jfirst_N67917%, l_nodeTextNode%
    DomNodeHelper__clinit()
    l_node = p_node
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67917 = 1
    Repeat
        If (Not jfirst_N67917) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67917 = 0
        If (Not (l_index < jm_getLength_0(l_nodeList))) Then
            Exit
        EndIf
        l_nodeTextNode = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getNodeType_0(l_nodeTextNode) = Node__sget_TEXT_NODE()) Then
            If (l_nodeTextNode <> 0) Then
                jm_append_1__hU(l_stringBuffer, jm_getNodeValue_0(l_nodeTextNode))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function

