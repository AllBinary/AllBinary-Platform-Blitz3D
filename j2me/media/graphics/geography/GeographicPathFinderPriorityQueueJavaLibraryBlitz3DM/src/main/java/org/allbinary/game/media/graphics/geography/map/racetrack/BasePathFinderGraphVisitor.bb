; jpackage org.allbinary.game.media.graphics.geography.map.racetrack
; jclass BasePathFinderGraphVisitor extends PathFinderGraphVisitorBase
; jfield BasePathFinderGraphVisitor geographicMapInterface edgeMinimum minPathWeight maxPathWeight
Global BasePathFinderGraphVisitor__sinit% = 0
Function BasePathFinderGraphVisitor__clinit%()
    If (BasePathFinderGraphVisitor__sinit <> 0) Then
        Return 0
    EndIf
    BasePathFinderGraphVisitor__sinit = 1
    PathFinderGraphVisitorBase__clinit()
    Return 0
    Return 0
End Function
Function BasePathFinderGraphVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasePathFinderGraphVisitor__init_4%(this%, p_geographicMapInterface%, p_edgeMinimum%, p_minPathWeight%, p_maxPathWeight%)
    Local l_geographicMapInterface%, l_edgeMinimum%, l_minPathWeight%, l_maxPathWeight%
    l_geographicMapInterface = p_geographicMapInterface
    l_edgeMinimum = p_edgeMinimum
    l_minPathWeight = p_minPathWeight
    l_maxPathWeight = p_maxPathWeight
    PathFinderGraphVisitorBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasePathFinderGraphVisitor__initFields(this)
    BasePathFinderGraphVisitor__uset_geographicMapInterface(this, l_geographicMapInterface)
    BasePathFinderGraphVisitor__uset_edgeMinimum(this, l_edgeMinimum)
    BasePathFinderGraphVisitor__uset_minPathWeight(this, l_minPathWeight)
    BasePathFinderGraphVisitor__uset_maxPathWeight(this, l_maxPathWeight)
    Return 0
    Return 0
End Function
Function BasePathFinderGraphVisitor__new_4%(p_geographicMapInterface%, p_edgeMinimum%, p_minPathWeight%, p_maxPathWeight%)
    Local this%
    BasePathFinderGraphVisitor__clinit()
    this = jnew(jcid_BasePathFinderGraphVisitor, jsize_BasePathFinderGraphVisitor)
    BasePathFinderGraphVisitor__init_4(this, p_geographicMapInterface, p_edgeMinimum, p_minPathWeight, p_maxPathWeight)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasePathFinderGraphVisitor__m_visit_3__pOOO%(this%, p_graph%, p_startPathFindingNodeList%, p_endPathFindingNodeList%)
    Local l_graph%, l_startPathFindingNodeList%, l_endPathFindingNodeList%
    l_graph = p_graph
    l_startPathFindingNodeList = p_startPathFindingNodeList
    l_endPathFindingNodeList = p_endPathFindingNodeList
    Return 0
    Return 0
End Function
Function BasePathFinderGraphVisitor__m_fixPath_3__pOOO%(this%, p_startPathFindingNodeList%, p_endPathFindingNodeList%, p_pathList%)
    Local l_startPathFindingNodeList%, l_endPathFindingNodeList%, l_pathList%, l_startPathFindingNode%
    Local l_index%, jfirst_N68980%
    l_startPathFindingNodeList = p_startPathFindingNodeList
    l_endPathFindingNodeList = p_endPathFindingNodeList
    l_pathList = p_pathList
    l_startPathFindingNode = 0
    l_index = (jm_size_0(l_startPathFindingNodeList) - 1)
    jfirst_N68980 = 1
    Repeat
        If (Not jfirst_N68980) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N68980 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_startPathFindingNode = jm_get_1__hI(l_startPathFindingNodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_remove_1__hU(l_pathList, jgetf_geographicMapCellPosition(l_startPathFindingNode))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addAt_2__hIU(l_pathList, 0, jgetf_geographicMapCellPosition(l_startPathFindingNode))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasePathFinderGraphVisitor__m_isValid_1__pO%(this%, p_graphPath%)
    Local l_graphPath%
    l_graphPath = p_graphPath
    Return 0
    Return 0
    Return 0
End Function
Function BasePathFinderGraphVisitor__m_getInvalidReason_1__pO%(this%, p_graphPath%)
    Local l_graphPath%
    l_graphPath = p_graphPath
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

