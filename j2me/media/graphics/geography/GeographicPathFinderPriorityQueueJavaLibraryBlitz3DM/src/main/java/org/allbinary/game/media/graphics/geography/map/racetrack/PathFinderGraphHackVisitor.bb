; jpackage org.allbinary.game.media.graphics.geography.map.racetrack
; jclass PathFinderGraphHackVisitor extends BasePathFinderGraphVisitor
Global PathFinderGraphHackVisitor__sinit% = 0
Function PathFinderGraphHackVisitor__clinit%()
    If (PathFinderGraphHackVisitor__sinit <> 0) Then
        Return 0
    EndIf
    PathFinderGraphHackVisitor__sinit = 1
    BasePathFinderGraphVisitor__clinit()
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitor__init_4%(this%, p_geographicMapInterface%, p_edgeMinimum%, p_minPathWeight%, p_maxPathWeight%)
    Local l_geographicMapInterface%, l_edgeMinimum%, l_minPathWeight%, l_maxPathWeight%
    l_geographicMapInterface = p_geographicMapInterface
    l_edgeMinimum = p_edgeMinimum
    l_minPathWeight = p_minPathWeight
    l_maxPathWeight = p_maxPathWeight
    BasePathFinderGraphVisitor__init_4(this, l_geographicMapInterface, l_edgeMinimum, l_minPathWeight, l_maxPathWeight)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFinderGraphHackVisitor__initFields(this)
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitor__new_4%(p_geographicMapInterface%, p_edgeMinimum%, p_minPathWeight%, p_maxPathWeight%)
    Local this%
    PathFinderGraphHackVisitor__clinit()
    this = jnew(jcid_PathFinderGraphHackVisitor, jsize_PathFinderGraphHackVisitor)
    PathFinderGraphHackVisitor__init_4(this, p_geographicMapInterface, p_edgeMinimum, p_minPathWeight, p_maxPathWeight)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathFinderGraphHackVisitor__m_visit_3__pOOO%(this%, p_graph%, p_startPathFindingNodeList%, p_endPathFindingNodeList%)
    Local l_graph%, l_startPathFindingNodeList%, l_endPathFindingNodeList%
    l_graph = p_graph
    l_startPathFindingNodeList = p_startPathFindingNodeList
    l_endPathFindingNodeList = p_endPathFindingNodeList
    jm_fixStart_2__hOO__xAny_BasicArrayList(this, l_graph, l_startPathFindingNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fixEnd_2__hOO__xAny_BasicArrayList(this, l_graph, l_endPathFindingNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fixOverPassEdges_1__hO__xAny(this, l_graph)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitor__m_fixStart_2__pOO%(this%, p_graph%, p_startPathFindingNodeList%)
    Local l_graph%, l_startPathFindingNodeList%
    l_graph = p_graph
    l_startPathFindingNodeList = p_startPathFindingNodeList
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitor__m_fixEnd_2__pOO%(this%, p_graph%, p_endPathFindingNodeList%)
    Local l_graph%, l_endPathFindingNodeList%
    l_graph = p_graph
    l_endPathFindingNodeList = p_endPathFindingNodeList
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitor__m_fixOverPassEdges_1__pO%(this%, p_graph%)
    Local l_graph%
    l_graph = p_graph
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitor__m_fixPath_3__pOOO%(this%, p_startPathFindingNodeList%, p_endPathFindingNodeList%, p_pathList%)
    Local l_startPathFindingNodeList%, l_endPathFindingNodeList%, l_pathList%
    l_startPathFindingNodeList = p_startPathFindingNodeList
    l_endPathFindingNodeList = p_endPathFindingNodeList
    l_pathList = p_pathList
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitor__m_removeOverPassEdges_1__pO%(this%, p_pathList%)
    Local l_pathList%
    l_pathList = p_pathList
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitor__m_isValid_1__pO%(this%, p_graphPath%)
    Local l_graphPath%
    l_graphPath = p_graphPath
    Return 0
    Return 0
    Return 0
End Function

