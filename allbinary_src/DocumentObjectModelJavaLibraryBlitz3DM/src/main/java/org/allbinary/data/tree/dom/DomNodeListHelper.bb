; jpackage org.allbinary.data.tree.dom
; jclass DomNodeListHelper extends Object
Global DomNodeListHelper__sinit% = 0
Function DomNodeListHelper__clinit%()
    If (DomNodeListHelper__sinit <> 0) Then
        Return 0
    EndIf
    DomNodeListHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DomNodeListHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function DomNodeListHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DomNodeListHelper__initFields(this)
    Return 0
End Function
Function DomNodeListHelper__new_0%()
    Local this%
    DomNodeListHelper__clinit()
    this = jnew(jcid_DomNodeListHelper, jsize_DomNodeListHelper)
    DomNodeListHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DomNodeListHelper__s_getVector_1__pO%(p_nodeList%)
    Local l_nodeList%, l_vector%, l_size%, l_index%, jfirst_N67539%
    DomNodeListHelper__clinit()
    l_nodeList = p_nodeList
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_getLength_0(l_nodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67539 = 1
    Repeat
        If (Not jfirst_N67539) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67539 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, DomNodeHelper__s_getTextNodeValue_1__hU(jm_item_1__hI(l_nodeList, l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function

