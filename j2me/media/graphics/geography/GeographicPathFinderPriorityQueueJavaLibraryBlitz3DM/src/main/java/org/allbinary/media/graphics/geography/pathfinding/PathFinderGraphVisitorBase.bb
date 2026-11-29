; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass PathFinderGraphVisitorBase extends Object
Global PathFinderGraphVisitorBase__sinit% = 0
Function PathFinderGraphVisitorBase__clinit%()
    If (PathFinderGraphVisitorBase__sinit <> 0) Then
        Return 0
    EndIf
    PathFinderGraphVisitorBase__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PathFinderGraphVisitorBase__initFields%(this%)
    Return 0
    Return 0
End Function
Function PathFinderGraphVisitorBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PathFinderGraphVisitorBase__initFields(this)
    Return 0
End Function
Function PathFinderGraphVisitorBase__new_0%()
    Local this%
    PathFinderGraphVisitorBase__clinit()
    this = jnew(jcid_PathFinderGraphVisitorBase, jsize_PathFinderGraphVisitorBase)
    PathFinderGraphVisitorBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathFinderGraphVisitorBase__m_visit_3__pOOO%(this%, p_graph%, p_startPathFindingNodeList%, p_endPathFindingNodeList%)
    Local l_graph%, l_startPathFindingNodeList%, l_endPathFindingNodeList%
    l_graph = p_graph
    l_startPathFindingNodeList = p_startPathFindingNodeList
    l_endPathFindingNodeList = p_endPathFindingNodeList
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFinderGraphVisitorBase__m_fixPath_3__pOOO%(this%, p_startPathFindingNodeList%, p_endPathFindingNodeList%, p_pathList%)
    Local l_startPathFindingNodeList%, l_endPathFindingNodeList%, l_pathList%
    l_startPathFindingNodeList = p_startPathFindingNodeList
    l_endPathFindingNodeList = p_endPathFindingNodeList
    l_pathList = p_pathList
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFinderGraphVisitorBase__m_isValid_1__pO%(this%, p_graphPath%)
    Local l_graphPath%
    l_graphPath = p_graphPath
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFinderGraphVisitorBase__m_getInvalidReason_1__pO%(this%, p_graphPath%)
    Local l_graphPath%
    l_graphPath = p_graphPath
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

