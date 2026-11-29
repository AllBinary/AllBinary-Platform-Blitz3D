; jpackage org.allbinary.data.tree.dom
; jclass DomSearchHelper extends Object
Global DomSearchHelper__sinit% = 0
Function DomSearchHelper__clinit%()
    If (DomSearchHelper__sinit <> 0) Then
        Return 0
    EndIf
    DomSearchHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DomSearchHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function DomSearchHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DomSearchHelper__initFields(this)
    Return 0
    Return 0
End Function
Function DomSearchHelper__new_0%()
    Local this%
    DomSearchHelper__clinit()
    this = jnew(jcid_DomSearchHelper, jsize_DomSearchHelper)
    DomSearchHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DomSearchHelper__s_getNodeNoThrow_2__pSO%(p_nodeName%, p_nodeList%)
    Local l_nodeName%, l_nodeList%, l_numberOfNodes%, l_index%, jfirst_N67134%, l_node%
    DomSearchHelper__clinit()
    l_nodeName = p_nodeName
    l_nodeList = p_nodeList
    l_numberOfNodes = jm_getLength_0(l_nodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67134 = 1
    Repeat
        If (Not jfirst_N67134) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67134 = 0
        If (Not (l_index < l_numberOfNodes)) Then
            Exit
        EndIf
        l_node = jm_item_1__hI(l_nodeList, l_index)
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
    Return 0
    Return 0
    Return 0
End Function
Function DomSearchHelper__s_getNode_2__pSO%(p_nodeName%, p_nodeList%)
    Local l_nodeName%, l_nodeList%, l_node%
    DomSearchHelper__clinit()
    l_nodeName = p_nodeName
    l_nodeList = p_nodeList
    l_node = DomSearchHelper__s_getNodeNoThrow_2__hSO(l_nodeName, l_nodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_node <> 0) Then
        Return l_node
    Else
        jthrow(Exception__new_1(jr_concat(l_nodeName, jr_str(jls_5a08e00ca9d2521d))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DomSearchHelper__s_getChildNodeList_2__pSO%(p_nodeName%, p_nodeList%)
    Local l_nodeName%, l_nodeList%, l_node%
    DomSearchHelper__clinit()
    l_nodeName = p_nodeName
    l_nodeList = p_nodeList
    l_node = DomSearchHelper__s_getNode_2__hSO(l_nodeName, l_nodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getChildNodes_0(l_node)
    Return 0
    Return 0
End Function
Function DomSearchHelper__s_getAllNodes_2__pSO%(p_nodeName%, p_nodeList%)
    Local l_nodeName%, l_nodeList%, l_vector%
    DomSearchHelper__clinit()
    l_nodeName = p_nodeName
    l_nodeList = p_nodeList
    l_vector = DomSearchHelper__s_getAllNodesNoThrow_2__hSO(l_nodeName, l_nodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_vector = 0) Then
        jthrow(Exception__new_1(jr_concat(l_nodeName, jr_str(jls_5a08e00ca9d2521d))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        Return l_vector
    EndIf
    Return 0
    Return 0
End Function
Function DomSearchHelper__s_getAllNodesNoThrow_2__pSO%(p_nodeName%, p_nodeList%)
    Local l_nodeName%, l_nodeList%, l_nodeVector%, l_numberOfNodes%, l_index%, jfirst_N68120%
    Local l_node%
    DomSearchHelper__clinit()
    l_nodeName = p_nodeName
    l_nodeList = p_nodeList
    l_nodeVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_numberOfNodes = jm_getLength_0(l_nodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68120 = 1
    Repeat
        If (Not jfirst_N68120) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68120 = 0
        If (Not (l_index < l_numberOfNodes)) Then
            Exit
        EndIf
        l_node = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getNodeName_0(l_node), l_nodeName) = 0) Then
            jm_add_1__hO(l_nodeVector, l_node)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_nodeVector
    Return 0
    Return 0
End Function
; jstr jls_5a08e00ca9d2521d " Node Not Found in search"

