; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass PathFinder extends GeographicPathFinderBase
; jfield PathFinder logUtil basicArrayListUtil mathUtil openPriorityQueue closedSet geographicMapInterface costArray
Global PathFinder__sinit% = 0
Function PathFinder__clinit%()
    If (PathFinder__sinit <> 0) Then
        Return 0
    EndIf
    PathFinder__sinit = 1
    GeographicPathFinderBase__clinit()
    Return 0
    Return 0
End Function
Function PathFinder__initFields%(this%)
    PathFinder__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFinder__uset_basicArrayListUtil(this, BasicArrayListUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFinder__uset_mathUtil(this, MathUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFinder__uset_openPriorityQueue(this, ABPriorityQueue__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFinder__uset_closedSet(this, ABHashSet__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFinder__uset_geographicMapInterface(this, jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFinder__uset_costArray(this, PathFindingNodeCost__sget_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFinder__init_0%(this%)
    GeographicPathFinderBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PathFinder__initFields(this)
    Return 0
End Function
Function PathFinder__new_0%()
    Local this%
    PathFinder__clinit()
    this = jnew(jcid_PathFinder, jsize_PathFinder)
    PathFinder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathFinder__m_init_1__pO%(this%, p_geographicMapInterface%)
    Local l_geographicMapInterface%, l_tiledLayer%, l_basicGeographicMapCellPositionFactory%
    Local l_node%, l_sizeX%, l_sizeY%, l_column%, jfirst_N71817%, l_row%, jfirst_N71825%, l_geographicMapCellType%
    Local l_raceTrackGeographicMapCellType%
    l_geographicMapInterface = p_geographicMapInterface
    PathFinder__uset_geographicMapInterface(this, l_geographicMapInterface)
    l_tiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFinder__uset_costArray(this, jr_newArray2(jm_getColumns_0(l_tiledLayer), jm_getRows_0(l_tiledLayer)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicGeographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = 0
    l_sizeX = jr_alen(PathFinder__uget_costArray(this))
    l_sizeY = jr_alen(jr_aget(PathFinder__uget_costArray(this), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_column = 0
    jfirst_N71817 = 1
    Repeat
        If (Not jfirst_N71817) Then
            l_column = (l_column + 1)
        EndIf
        jfirst_N71817 = 0
        If (Not (l_column < l_sizeX)) Then
            Exit
        EndIf
        l_row = 0
        jfirst_N71825 = 1
        Repeat
            If (Not jfirst_N71825) Then
                l_row = (l_row + 1)
            EndIf
            jfirst_N71825 = 0
            If (Not (l_row < l_sizeY)) Then
                Exit
            EndIf
            l_geographicMapCellType = jm_getCellTypeAt_1__hU(l_geographicMapInterface, jm_getAt_2__hII(l_basicGeographicMapCellPositionFactory, l_column, l_row))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_raceTrackGeographicMapCellType = l_geographicMapCellType
            l_node = PathFindingNodeCost__new_3(jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()), jm_getAt_2__hII(l_basicGeographicMapCellPositionFactory, l_column, l_row), PathFindingNodeCostInfo__new_2(jm_getTravelCost_0(l_raceTrackGeographicMapCellType), ($FFFFFFFF)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(jr_aget(PathFinder__uget_costArray(this), l_column), l_row, l_node)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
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
Function PathFinder__m_searchTotalPath_3__pOOI%(this%, p_startPathFindingNodeList%, p_endPathFindingNodeList%, p_totalPaths%)
    Local l_startPathFindingNodeList%, l_endPathFindingNodeList%, l_totalPaths%, jt_0%, l_e%
    Local l_commonStrings%
    l_startPathFindingNodeList = p_startPathFindingNodeList
    l_endPathFindingNodeList = p_endPathFindingNodeList
    l_totalPaths = p_totalPaths
    Repeat
        Return jm_search_2__hOO__xPathFindingNode_PathFindingNode(this, jm_get_1__hI(l_startPathFindingNodeList, 0), jm_get_1__hI(l_endPathFindingNodeList, 0))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(PathFinder__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_06a943c59f33a34b), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_getImmutableInstance_0(PathFinder__uget_basicArrayListUtil(this))
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFinder__m_searchTotalPathN_4__pOOIO%(this%, p_startPathFindingNodeList%, p_endPathFindingNodeList%, p_totalPaths%, p_multipassState%)
    Local l_startPathFindingNodeList%, l_endPathFindingNodeList%, l_totalPaths%, l_multipassState%
    l_startPathFindingNodeList = p_startPathFindingNodeList
    l_endPathFindingNodeList = p_endPathFindingNodeList
    l_totalPaths = p_totalPaths
    l_multipassState = p_multipassState
    If (jgetf_step(l_multipassState) = 0) Then
        jsetf_step(l_multipassState, (jgetf_step(l_multipassState) + 1))
    ElseIf (jgetf_step(l_multipassState) = 1) Then
        jm_searchStart_3__hOOO__xPathFindingNode_PathFindingNode_MultipassState(this, jm_get_1__hI(l_startPathFindingNodeList, 0), jm_get_1__hI(l_endPathFindingNodeList, 0), l_multipassState)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jgetf_step(l_multipassState) = 2) Then
        Return jm_searchN_3__hOOO__xPathFindingNode_PathFindingNode_MultipassState(this, jm_get_1__hI(l_startPathFindingNodeList, 0), jm_get_1__hI(l_endPathFindingNodeList, 0), l_multipassState)
    EndIf
    Return jm_getImmutableInstance_0(PathFinder__uget_basicArrayListUtil(this))
    Return 0
    Return 0
End Function
Function PathFinder__m_search_2__pOO%(this%, p_startPathFindingNode%, p_endPathFindingNode%)
    Local l_startPathFindingNode%, l_endPathFindingNode%, l_list%, l_pathList%
    l_startPathFindingNode = p_startPathFindingNode
    l_endPathFindingNode = p_endPathFindingNode
    l_list = jm_findPath_2__hUU(this, jgetf_geographicMapCellPosition(l_startPathFindingNode), jgetf_geographicMapCellPosition(l_endPathFindingNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xBasicArrayList(l_pathList, l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_pathList
    Return 0
    Return 0
End Function
Function PathFinder__m_searchStart_3__pOOO%(this%, p_startPathFindingNode%, p_endPathFindingNode%, p_multipassState%)
    Local l_startPathFindingNode%, l_endPathFindingNode%, l_multipassState%
    l_startPathFindingNode = p_startPathFindingNode
    l_endPathFindingNode = p_endPathFindingNode
    l_multipassState = p_multipassState
    jm_findPathStart_3__hUUO(this, jgetf_geographicMapCellPosition(l_startPathFindingNode), jgetf_geographicMapCellPosition(l_endPathFindingNode), l_multipassState)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFinder__m_searchN_3__pOOO%(this%, p_startPathFindingNode%, p_endPathFindingNode%, p_multipassState%)
    Local l_startPathFindingNode%, l_endPathFindingNode%, l_multipassState%, l_list%, l_pathList%
    l_startPathFindingNode = p_startPathFindingNode
    l_endPathFindingNode = p_endPathFindingNode
    l_multipassState = p_multipassState
    l_list = jm_findPathEnd_3__hUUO(this, jgetf_geographicMapCellPosition(l_startPathFindingNode), jgetf_geographicMapCellPosition(l_endPathFindingNode), l_multipassState)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_list = 0) Then
        Return jm_getImmutableInstance_0(PathFinder__uget_basicArrayListUtil(this))
    EndIf
    l_pathList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xBasicArrayList(l_pathList, l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_iteration(l_multipassState, 0)
    jsetf_step(l_multipassState, 0)
    Return l_pathList
    Return 0
    Return 0
End Function
Function PathFinder__m_findPath_2__pOO%(this%, p_start%, p_target%)
    Local l_start%, l_target%, l_discoveryCalculation%, l_node%, l_targetColumn%, l_targetRow%
    Local l_sizeX%, l_sizeY%, l_column%, jfirst_N74381%, l_row%, jfirst_N74389%, l_startNode%
    Local l_geographicMapInterface%, l_basicGeographicMapCellPositionFactory%, l_allBinaryTiledLayer%
    Local l_targetNode%, l_current%, jfirst_N75163%, jt_0%, l_neighbor%, l_neighborInfo%, l_calculatedCost%
    Local jfirst_N75390%, jfirst_N75398%, jt_1%, jt_2%, jt_3%, jt_4%
    l_start = p_start
    l_target = p_target
    jm_clear_0(PathFinder__uget_openPriorityQueue(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(PathFinder__uget_closedSet(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_discoveryCalculation = 0
    l_node = 0
    l_targetColumn = jm_getColumn_0(l_target)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_targetRow = jm_getRow_0(l_target)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sizeX = jr_alen(PathFinder__uget_costArray(this))
    l_sizeY = jr_alen(jr_aget(PathFinder__uget_costArray(this), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_column = 0
    jfirst_N74381 = 1
    Repeat
        If (Not jfirst_N74381) Then
            l_column = (l_column + 1)
        EndIf
        jfirst_N74381 = 0
        If (Not (l_column < l_sizeX)) Then
            Exit
        EndIf
        l_row = 0
        jfirst_N74389 = 1
        Repeat
            If (Not jfirst_N74389) Then
                l_row = (l_row + 1)
            EndIf
            jfirst_N74389 = 0
            If (Not (l_row < l_sizeY)) Then
                Exit
            EndIf
            l_discoveryCalculation = (jm_abs_1__hI(PathFinder__uget_mathUtil(this), (l_column - l_targetColumn)) + jm_abs_1__hI(PathFinder__uget_mathUtil(this), (l_row - l_targetRow)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_node = jr_aget(jr_aget(PathFinder__uget_costArray(this), l_column), l_row)
            If (jexc <> 0) Then
                Exit
            EndIf
            jsetf_totalCostP(jgetf_pathFindingNodeCostInfoP(l_node), 0)
            jsetf_costToEndP(jgetf_pathFindingNodeCostInfoP(l_node), l_discoveryCalculation)
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_startNode = jr_aget(jr_aget(PathFinder__uget_costArray(this), jm_getColumn_0(l_start)), jm_getRow_0(l_start))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xPathFindingNodeCost(PathFinder__uget_openPriorityQueue(this), l_startNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapInterface = PathFinder__uget_geographicMapInterface(this)
    l_basicGeographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allBinaryTiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_targetNode = jr_aget(jr_aget(PathFinder__uget_costArray(this), jm_getColumn_0(l_target)), jm_getRow_0(l_target))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_current = 0
    jfirst_N75163 = 1
    Repeat
        jt_0 = (Not jfirst_N75163)
        If jt_0 Then
            jt_0 = (Not (jm_isEmpty_0(PathFinder__uget_openPriorityQueue(this)) = 0))
        EndIf
        If jt_0 Then
            Exit
        EndIf
        jfirst_N75163 = 0
        l_current = jm_poll_0(PathFinder__uget_openPriorityQueue(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO__xPathFindingNodeCost(PathFinder__uget_closedSet(this), l_current)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_equals_1__hO__xPathFindingNodeCost(l_current, l_targetNode) <> 0) Then
            Return jm_extractPath_2__hOO__xGeographicMapCellPosition_PathFindingNodeCost(this, l_start, l_current)
        EndIf
        l_neighbor = 0
        l_neighborInfo = 0
        l_calculatedCost = 0
        l_column = (jm_getColumn_0(jgetf_geographicMapCellPosition(l_current)) - 1)
        jfirst_N75390 = 1
        Repeat
            If (Not jfirst_N75390) Then
                l_column = (l_column + 1)
            EndIf
            jfirst_N75390 = 0
            If (Not (l_column < (jm_getColumn_0(jgetf_geographicMapCellPosition(l_current)) + 2))) Then
                Exit
            EndIf
            l_row = (jm_getRow_0(jgetf_geographicMapCellPosition(l_current)) - 1)
            jfirst_N75398 = 1
            Repeat
                If (Not jfirst_N75398) Then
                    l_row = (l_row + 1)
                EndIf
                jfirst_N75398 = 0
                If (Not (l_row < (jm_getRow_0(jgetf_geographicMapCellPosition(l_current)) + 2))) Then
                    Exit
                EndIf
                jt_1 = ((l_column > 0) And (l_row > 0))
                If jt_1 Then
                    jt_1 = (l_column < jm_getColumns_0(l_allBinaryTiledLayer))
                EndIf
                jt_2 = jt_1
                If jt_2 Then
                    jt_2 = (l_row < jm_getRows_0(l_allBinaryTiledLayer))
                EndIf
                jt_3 = jt_2
                If jt_3 Then
                    jt_3 = (jm_isOnMap_1__hU(l_geographicMapInterface, jm_getAt_2__hII(l_basicGeographicMapCellPositionFactory, l_column, l_row)) <> 0)
                EndIf
                If jt_3 Then
                    l_neighbor = jr_aget(jr_aget(PathFinder__uget_costArray(this), l_column), l_row)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hO__xPathFindingNodeCost(PathFinder__uget_closedSet(this), l_neighbor) <> 0) Then
                        Goto jlbl_0
                    EndIf
                    l_neighborInfo = jgetf_pathFindingNodeCostInfoP(l_neighbor)
                    l_calculatedCost = ((jgetf_costToEndP(l_neighborInfo) + jgetf_costFromStartP(l_neighborInfo)) + jgetf_totalCostP(jgetf_pathFindingNodeCostInfoP(l_current)))
                    jt_4 = (l_calculatedCost < jgetf_totalCostP(l_neighborInfo))
                    If Not jt_4 Then
                        jt_4 = (jm_contains_1__hO__xPathFindingNodeCost(PathFinder__uget_openPriorityQueue(this), l_neighbor) = 0)
                    EndIf
                    If jt_4 Then
                        jsetf_totalCostP(l_neighborInfo, l_calculatedCost)
                        jsetf_parent(l_neighbor, l_current)
                        If (jm_contains_1__hO__xPathFindingNodeCost(PathFinder__uget_openPriorityQueue(this), l_neighbor) = 0) Then
                            If (jm_isOfFourDirections_2__hUU(l_geographicMapInterface, jgetf_geographicMapCellPosition(l_current), jgetf_geographicMapCellPosition(l_neighbor)) <> 0) Then
                                jm_add_1__hO__xPathFindingNodeCost(PathFinder__uget_openPriorityQueue(this), l_neighbor)
                                If (jexc <> 0) Then
                                    Exit
                                EndIf
                            EndIf
                        EndIf
                    EndIf
                EndIf
                .jlbl_0
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFinder__m_findPathStart_3__pOOO%(this%, p_start%, p_target%, p_multipassState%)
    Local l_start%, l_target%, l_multipassState%, l_discoveryCalculation%, l_node%, l_targetColumn%
    Local l_targetRow%, l_sizeX%, l_sizeY%, l_column%, jfirst_N76756%, l_row%, jfirst_N76764%
    Local l_startNode%
    l_start = p_start
    l_target = p_target
    l_multipassState = p_multipassState
    jm_clear_0(PathFinder__uget_openPriorityQueue(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(PathFinder__uget_closedSet(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_discoveryCalculation = 0
    l_node = 0
    l_targetColumn = jm_getColumn_0(l_target)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_targetRow = jm_getRow_0(l_target)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sizeX = jr_alen(PathFinder__uget_costArray(this))
    l_sizeY = jr_alen(jr_aget(PathFinder__uget_costArray(this), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_column = 0
    jfirst_N76756 = 1
    Repeat
        If (Not jfirst_N76756) Then
            l_column = (l_column + 1)
        EndIf
        jfirst_N76756 = 0
        If (Not (l_column < l_sizeX)) Then
            Exit
        EndIf
        l_row = 0
        jfirst_N76764 = 1
        Repeat
            If (Not jfirst_N76764) Then
                l_row = (l_row + 1)
            EndIf
            jfirst_N76764 = 0
            If (Not (l_row < l_sizeY)) Then
                Exit
            EndIf
            l_discoveryCalculation = (jm_abs_1__hI(PathFinder__uget_mathUtil(this), (l_column - l_targetColumn)) + jm_abs_1__hI(PathFinder__uget_mathUtil(this), (l_row - l_targetRow)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_node = jr_aget(jr_aget(PathFinder__uget_costArray(this), l_column), l_row)
            If (jexc <> 0) Then
                Exit
            EndIf
            jsetf_totalCostP(jgetf_pathFindingNodeCostInfoP(l_node), 0)
            jsetf_costToEndP(jgetf_pathFindingNodeCostInfoP(l_node), l_discoveryCalculation)
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_startNode = jr_aget(jr_aget(PathFinder__uget_costArray(this), jm_getColumn_0(l_start)), jm_getRow_0(l_start))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xPathFindingNodeCost(PathFinder__uget_openPriorityQueue(this), l_startNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_step(l_multipassState, (jgetf_step(l_multipassState) + 1))
    Return 0
    Return 0
End Function
Function PathFinder__m_findPathEnd_3__pOOO%(this%, p_start%, p_target%, p_multipassState%)
    Local l_start%, l_target%, l_multipassState%, l_geographicMapInterface%, l_basicGeographicMapCellPositionFactory%
    Local l_allBinaryTiledLayer%, l_targetNode%, l_current%, l_total%, jfirst_N77709%, jt_0%
    Local l_neighbor%, l_neighborInfo%, l_calculatedCost%, l_column%, jfirst_N77936%, l_row%
    Local jfirst_N77944%, jt_1%, jt_2%, jt_3%, jt_4%
    l_start = p_start
    l_target = p_target
    l_multipassState = p_multipassState
    l_geographicMapInterface = PathFinder__uget_geographicMapInterface(this)
    l_basicGeographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allBinaryTiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_targetNode = jr_aget(jr_aget(PathFinder__uget_costArray(this), jm_getColumn_0(l_target)), jm_getRow_0(l_target))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_current = 0
    l_total = 0
    jfirst_N77709 = 1
    Repeat
        jt_0 = (Not jfirst_N77709)
        If jt_0 Then
            jt_0 = (Not (jm_isEmpty_0(PathFinder__uget_openPriorityQueue(this)) = 0))
        EndIf
        If jt_0 Then
            Exit
        EndIf
        jfirst_N77709 = 0
        l_current = jm_poll_0(PathFinder__uget_openPriorityQueue(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO__xPathFindingNodeCost(PathFinder__uget_closedSet(this), l_current)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_equals_1__hO__xPathFindingNodeCost(l_current, l_targetNode) <> 0) Then
            Return jm_extractPath_2__hOO__xGeographicMapCellPosition_PathFindingNodeCost(this, l_start, l_current)
        EndIf
        l_neighbor = 0
        l_neighborInfo = 0
        l_calculatedCost = 0
        l_column = (jm_getColumn_0(jgetf_geographicMapCellPosition(l_current)) - 1)
        jfirst_N77936 = 1
        Repeat
            If (Not jfirst_N77936) Then
                l_column = (l_column + 1)
            EndIf
            jfirst_N77936 = 0
            If (Not (l_column < (jm_getColumn_0(jgetf_geographicMapCellPosition(l_current)) + 2))) Then
                Exit
            EndIf
            l_row = (jm_getRow_0(jgetf_geographicMapCellPosition(l_current)) - 1)
            jfirst_N77944 = 1
            Repeat
                If (Not jfirst_N77944) Then
                    l_row = (l_row + 1)
                EndIf
                jfirst_N77944 = 0
                If (Not (l_row < (jm_getRow_0(jgetf_geographicMapCellPosition(l_current)) + 2))) Then
                    Exit
                EndIf
                jt_1 = ((l_column > 0) And (l_row > 0))
                If jt_1 Then
                    jt_1 = (l_column < jm_getColumns_0(l_allBinaryTiledLayer))
                EndIf
                jt_2 = jt_1
                If jt_2 Then
                    jt_2 = (l_row < jm_getRows_0(l_allBinaryTiledLayer))
                EndIf
                jt_3 = jt_2
                If jt_3 Then
                    jt_3 = (jm_isOnMap_1__hU(l_geographicMapInterface, jm_getAt_2__hII(l_basicGeographicMapCellPositionFactory, l_column, l_row)) <> 0)
                EndIf
                If jt_3 Then
                    l_neighbor = jr_aget(jr_aget(PathFinder__uget_costArray(this), l_column), l_row)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hO__xPathFindingNodeCost(PathFinder__uget_closedSet(this), l_neighbor) <> 0) Then
                        Goto jlbl_0
                    EndIf
                    l_neighborInfo = jgetf_pathFindingNodeCostInfoP(l_neighbor)
                    l_calculatedCost = ((jgetf_costToEndP(l_neighborInfo) + jgetf_costFromStartP(l_neighborInfo)) + jgetf_totalCostP(jgetf_pathFindingNodeCostInfoP(l_current)))
                    jt_4 = (l_calculatedCost < jgetf_totalCostP(l_neighborInfo))
                    If Not jt_4 Then
                        jt_4 = (jm_contains_1__hO__xPathFindingNodeCost(PathFinder__uget_openPriorityQueue(this), l_neighbor) = 0)
                    EndIf
                    If jt_4 Then
                        jsetf_totalCostP(l_neighborInfo, l_calculatedCost)
                        jsetf_parent(l_neighbor, l_current)
                        If (jm_contains_1__hO__xPathFindingNodeCost(PathFinder__uget_openPriorityQueue(this), l_neighbor) = 0) Then
                            If (jm_isOfFourDirections_2__hUU(l_geographicMapInterface, jgetf_geographicMapCellPosition(l_current), jgetf_geographicMapCellPosition(l_neighbor)) <> 0) Then
                                jm_add_1__hO__xPathFindingNodeCost(PathFinder__uget_openPriorityQueue(this), l_neighbor)
                                If (jexc <> 0) Then
                                    Exit
                                EndIf
                            EndIf
                        EndIf
                    EndIf
                EndIf
                .jlbl_0
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_total = (l_total + 1)
        If (l_total > 10) Then
            Return jm_getImmutableInstance_0(PathFinder__uget_basicArrayListUtil(this))
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFinder__m_extractPath_2__pOO%(this%, p_start%, p_current%)
    Local l_start%, l_current%, l_path%
    l_start = p_start
    l_current = p_current
    l_path = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (jgetf_parent(l_current) <> jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
        jm_add_1__hU(l_path, jgetf_geographicMapCellPosition(l_current))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_current = jgetf_parent(l_current)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xGeographicMapCellPosition(l_path, l_start)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_reverse_1__hO__xBasicArrayList(PathFinder__uget_basicArrayListUtil(this), l_path)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_path
    Return 0
    Return 0
End Function
; jstr jls_06a943c59f33a34b "search"

