; jpackage org.allbinary.game.media.graphics.geography.map.racetrack
; jclass PathFinderGraphHackVisitor extends BasePathFinderGraphVisitor
; jfield PathFinderGraphHackVisitor logUtil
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
    PathFinderGraphHackVisitor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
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
    jm_fixStart_2__hOO(this, l_graph, l_startPathFindingNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fixEnd_2__hOO(this, l_graph, l_endPathFindingNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fixOverPassEdges_1__hO(this, l_graph)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitor__m_fixStart_2__pOO%(this%, p_graph%, p_startPathFindingNodeList%)
    Local l_graph%, l_startPathFindingNodeList%, l_geographicMapCellPositionFactory%, l_tiledLayer%
    Local l_index%, jfirst_N71733%, l_startPathFindingNode%, l_geographicMapCellPosition%, l_column%
    Local l_row%, l_nextRow%, l_geographicMapCellPositionNeighbor%
    l_graph = p_graph
    l_startPathFindingNodeList = p_startPathFindingNodeList
    l_geographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(PathFinderGraphHackVisitor__uget_geographicMapInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tiledLayer = jm_getAllBinaryTiledLayer_0(PathFinderGraphHackVisitor__uget_geographicMapInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jm_size_0(l_startPathFindingNodeList) - 1)
    jfirst_N71733 = 1
    Repeat
        If (Not jfirst_N71733) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N71733 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_startPathFindingNode = jm_get_1__hI(l_startPathFindingNodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_geographicMapCellPosition = jgetf_geographicMapCellPosition(l_startPathFindingNode)
        l_column = jm_getColumn_0(l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_row = jm_getRow_0(l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_nextRow = (l_row + 1)
        If (jm_isOnTileLayer_2__hII(l_tiledLayer, l_column, l_nextRow) <> 0) Then
            l_geographicMapCellPositionNeighbor = jm_getAt_2__hII(l_geographicMapCellPositionFactory, l_column, l_nextRow)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_removeEdge_2__hOO(l_graph, l_geographicMapCellPosition, l_geographicMapCellPositionNeighbor)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitor__m_fixEnd_2__pOO%(this%, p_graph%, p_endPathFindingNodeList%)
    Local l_graph%, l_endPathFindingNodeList%, l_geographicMapCellPositionFactory%, l_tiledLayer%
    Local l_index%, jfirst_N72390%, l_endPathFindingNode%, l_geographicMapCellPosition%, l_column%
    Local l_row%, l_nextRow%, l_geographicMapCellPositionNeighbor%
    l_graph = p_graph
    l_endPathFindingNodeList = p_endPathFindingNodeList
    l_geographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(PathFinderGraphHackVisitor__uget_geographicMapInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tiledLayer = jm_getAllBinaryTiledLayer_0(PathFinderGraphHackVisitor__uget_geographicMapInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jm_size_0(l_endPathFindingNodeList) - 1)
    jfirst_N72390 = 1
    Repeat
        If (Not jfirst_N72390) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N72390 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_endPathFindingNode = jm_get_1__hI(l_endPathFindingNodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_geographicMapCellPosition = jgetf_geographicMapCellPosition(l_endPathFindingNode)
        jm_addVertex_1__hO(l_graph, l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_column = jm_getColumn_0(l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_row = jm_getRow_0(l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_nextRow = (l_row + 1)
        If (jm_isOnTileLayer_2__hII(l_tiledLayer, l_column, l_nextRow) <> 0) Then
            l_geographicMapCellPositionNeighbor = jm_getAt_2__hII(l_geographicMapCellPositionFactory, l_column, l_nextRow)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_addEdge_2__hOO(l_graph, l_geographicMapCellPosition, l_geographicMapCellPositionNeighbor)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitor__m_fixOverPassEdges_1__pO%(this%, p_graph%)
    Local l_graph%, l_geographicMapCellPositionFactory%, l_raceTrackGeographicMap%, l_CellPositionArray%
    Local l_index%, jfirst_N73138%, l_overPassGeographicMapCellPosition%, l_underPassGeographicMapCellPosition%
    Local l_rightUnderPassGeographicMapCellPosition%, l_leftUnderPassGeographicMapCellPosition%
    l_graph = p_graph
    l_geographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(PathFinderGraphHackVisitor__uget_geographicMapInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_raceTrackGeographicMap = PathFinderGraphHackVisitor__uget_geographicMapInterface(this)
    l_CellPositionArray = jm_getOverPassGeographicMapCellPositionArray_0(jm_getRaceTrackData_0(l_raceTrackGeographicMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(l_CellPositionArray) - 1)
    jfirst_N73138 = 1
    Repeat
        If (Not jfirst_N73138) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N73138 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_overPassGeographicMapCellPosition = jr_aget(l_CellPositionArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(PathFinderGraphHackVisitor__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_a0dc2aa6563cd9d8), jr_strOfLong(jm_getColumn_0(l_overPassGeographicMapCellPosition))), jr_str(jls_fc763cb31e9938f3)), jr_strOfLong(jm_getRow_0(l_overPassGeographicMapCellPosition))), this, jr_str(jls_7f3d1d7f593234bd))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_underPassGeographicMapCellPosition = jm_getAt_2__hII(l_geographicMapCellPositionFactory, jm_getColumn_0(l_overPassGeographicMapCellPosition), jm_getRow_0(l_overPassGeographicMapCellPosition))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rightUnderPassGeographicMapCellPosition = jm_getAt_2__hII(l_geographicMapCellPositionFactory, (jm_getColumn_0(l_overPassGeographicMapCellPosition) + 1), jm_getRow_0(l_overPassGeographicMapCellPosition))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_leftUnderPassGeographicMapCellPosition = jm_getAt_2__hII(l_geographicMapCellPositionFactory, (jm_getColumn_0(l_overPassGeographicMapCellPosition) - 1), jm_getRow_0(l_overPassGeographicMapCellPosition))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeEdge_2__hOO(l_graph, l_underPassGeographicMapCellPosition, l_rightUnderPassGeographicMapCellPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeEdge_2__hOO(l_graph, l_underPassGeographicMapCellPosition, l_leftUnderPassGeographicMapCellPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addVertex_1__hO(l_graph, l_overPassGeographicMapCellPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addEdge_2__hOO(l_graph, l_overPassGeographicMapCellPosition, l_rightUnderPassGeographicMapCellPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addEdge_2__hOO(l_graph, l_overPassGeographicMapCellPosition, l_leftUnderPassGeographicMapCellPosition)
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
Function PathFinderGraphHackVisitor__m_fixPath_3__pOOO%(this%, p_startPathFindingNodeList%, p_endPathFindingNodeList%, p_pathList%)
    Local l_startPathFindingNodeList%, l_endPathFindingNodeList%, l_pathList%, l_index%, jfirst_N73882%
    Local l_endPathFindingNode%, l_startPathFindingNode%
    l_startPathFindingNodeList = p_startPathFindingNodeList
    l_endPathFindingNodeList = p_endPathFindingNodeList
    l_pathList = p_pathList
    l_index = (jm_size_0(l_startPathFindingNodeList) - 1)
    jfirst_N73882 = 1
    Repeat
        If (Not jfirst_N73882) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N73882 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_endPathFindingNode = jm_get_1__hI(l_endPathFindingNodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_startPathFindingNode = jm_get_1__hI(l_startPathFindingNodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isSameCellPosition_2__hUU(BasicGeographicMapUtil__s_getInstance_0(), jgetf_geographicMapCellPosition(l_startPathFindingNode), jgetf_geographicMapCellPosition(l_endPathFindingNode)) <> 0) Then
            If (jm_remove_1__hU(l_pathList, jgetf_geographicMapCellPosition(l_endPathFindingNode)) <> 0) Then
                jm_remove_1__hU(l_pathList, jgetf_geographicMapCellPosition(l_startPathFindingNode))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_addAt_2__hIU(l_pathList, 0, jgetf_geographicMapCellPosition(l_startPathFindingNode))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeOverPassEdges_1__hO(this, l_pathList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitor__m_removeOverPassEdges_1__pO%(this%, p_pathList%)
    Local l_pathList%, l_geographicMapCellPositionFactory%, l_raceTrackGeographicMap%, l_CellPositionArray%
    Local l_index%, jfirst_N74583%, l_overPassGeographicMapCellPosition%, l_underPassGeographicMapCellPosition%
    Local l_indexOf%
    l_pathList = p_pathList
    l_geographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(PathFinderGraphHackVisitor__uget_geographicMapInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_raceTrackGeographicMap = PathFinderGraphHackVisitor__uget_geographicMapInterface(this)
    l_CellPositionArray = jm_getOverPassGeographicMapCellPositionArray_0(jm_getRaceTrackData_0(l_raceTrackGeographicMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(l_CellPositionArray) - 1)
    jfirst_N74583 = 1
    Repeat
        If (Not jfirst_N74583) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N74583 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_overPassGeographicMapCellPosition = jr_aget(l_CellPositionArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_underPassGeographicMapCellPosition = jm_getAt_2__hII(l_geographicMapCellPositionFactory, jm_getColumn_0(l_overPassGeographicMapCellPosition), jm_getRow_0(l_overPassGeographicMapCellPosition))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_indexOf = jm_indexOf_1__hO(l_pathList, l_overPassGeographicMapCellPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_indexOf <> ($FFFFFFFF)) Then
            jm_set_2__hIO(l_pathList, l_indexOf, l_underPassGeographicMapCellPosition)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFinderGraphHackVisitor__m_isValid_1__pO%(this%, p_graphPath%)
    Local l_graphPath%, jt_0%, jt_1%
    l_graphPath = p_graphPath
    jt_0 = (jm_size_0(jm_getEdgeList_0(l_graphPath)) > PathFinderGraphHackVisitor__uget_edgeMinimum(this))
    If jt_0 Then
        jt_0 = (jm_getWeight_0(l_graphPath) < PathFinderGraphHackVisitor__uget_maxPathWeight(this))
    EndIf
    jt_1 = jt_0
    If jt_1 Then
        jt_1 = (jm_getWeight_0(l_graphPath) > PathFinderGraphHackVisitor__uget_minPathWeight(this))
    EndIf
    If jt_1 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_7f3d1d7f593234bd "fixOverPassEdges"
; jstr jls_a0dc2aa6563cd9d8 "Fixing Over Pass: "
; jstr jls_fc763cb31e9938f3 ", "

