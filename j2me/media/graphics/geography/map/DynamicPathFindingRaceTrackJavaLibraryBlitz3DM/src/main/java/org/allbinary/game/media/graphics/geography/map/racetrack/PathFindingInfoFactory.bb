; jpackage org.allbinary.game.media.graphics.geography.map.racetrack
; jclass PathFindingInfoFactory extends BasePathFindingInfoFactory
; jfield PathFindingInfoFactory MAX_DIRECTIONS pathFindingInfo basicGeographicMapGraph basicGeographicMapPathFinder pathFinderGraphVisitorFactoryInterface
Global PathFindingInfoFactory__sinit% = 0
Global PathFindingInfoFactory__sv_instance% = 0
Function PathFindingInfoFactory__sget_instance%()
    PathFindingInfoFactory__clinit()
    Return PathFindingInfoFactory__sv_instance
    Return 0
End Function
Function PathFindingInfoFactory__sset_instance%(v%)
    PathFindingInfoFactory__clinit()
    PathFindingInfoFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PathFindingInfoFactory__clinit%()
    If (PathFindingInfoFactory__sinit <> 0) Then
        Return 0
    EndIf
    PathFindingInfoFactory__sinit = 1
    BasePathFindingInfoFactory__clinit()
    Return 0
    Return 0
End Function
Function PathFindingInfoFactory__initFields%(this%)
    PathFindingInfoFactory__uset_MAX_DIRECTIONS(this, 4)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingInfoFactory__s_getInstance_0%()
    PathFindingInfoFactory__clinit()
    Return PathFindingInfoFactory__sget_instance()
    Return 0
    Return 0
End Function
Function PathFindingInfoFactory__s_initMax_1__pI%(p_max%)
    Local l_max%
    PathFindingInfoFactory__clinit()
    l_max = p_max
    PathFindingInfoFactory__sset_instance(PathFindingInfoFactory__new_2(SimplePathFinderGraphVisitorFactory__new_3(1, 1, Integer__sget_MAX_VALUE()), l_max))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingInfoFactory__init_2%(this%, p_pathFinderGraphVisitorFactoryInterface%, p_max%)
    Local l_pathFinderGraphVisitorFactoryInterface%, l_max%, l_commonStrings%
    l_pathFinderGraphVisitorFactoryInterface = p_pathFinderGraphVisitorFactoryInterface
    l_max = p_max
    BasePathFindingInfoFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingInfoFactory__initFields(this)
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreLogUtil__s_put_3__hSOS(jr_str(jls_b9c01796000e4df7), this, jgetf_GET_INSTANCE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingInfoFactory__uset_basicGeographicMapPathFinder(this, BasicGeographicMapPathFinder__new_1(l_max))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingInfoFactory__uset_pathFindingInfo(this, PathFindingInfo__new_3(PathFindingNodeCostInfoFactory__new_1(l_max), BasicArrayListS__new_1(1), BasicArrayListS__new_1(1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingInfoFactory__uset_basicGeographicMapGraph(this, BasicGeographicMapGraph__new_1(jm_getPathFindingNodeCostInfoFactoryInterface_0(PathFindingInfoFactory__uget_pathFindingInfo(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingInfoFactory__uset_pathFinderGraphVisitorFactoryInterface(this, l_pathFinderGraphVisitorFactoryInterface)
    Return 0
    Return 0
End Function
Function PathFindingInfoFactory__new_2%(p_pathFinderGraphVisitorFactoryInterface%, p_max%)
    Local this%
    PathFindingInfoFactory__clinit()
    this = jnew(jcid_PathFindingInfoFactory, jsize_PathFindingInfoFactory)
    PathFindingInfoFactory__init_2(this, p_pathFinderGraphVisitorFactoryInterface, p_max)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathFindingInfoFactory__m_getInstancePathFindingInfo_2__pOA%(this%, p_geographicMapInterface%, p_mapArray%)
    Local l_geographicMapInterface%, l_mapArray%, l_pathFindingInfo%
    l_geographicMapInterface = p_geographicMapInterface
    l_mapArray = p_mapArray
    l_pathFindingInfo = PathFindingInfo__new_3(jm_getPathFindingNodeCostInfoFactoryInterface_0(PathFindingInfoFactory__uget_pathFindingInfo(this)), BasicArrayListS__new_1(1), BasicArrayListS__new_1(1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(RaceTrackRoadsGeographicMapCellHistoryFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_3__hOOA(this, l_geographicMapInterface, l_pathFindingInfo, l_mapArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_3__hOOU(PathFindingInfoFactory__uget_basicGeographicMapPathFinder(this), l_geographicMapInterface, PathFindingInfoFactory__uget_basicGeographicMapGraph(this), jm_getInstance_1__hO(PathFindingInfoFactory__uget_pathFinderGraphVisitorFactoryInterface(this), l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPathFinder_1__hO(l_pathFindingInfo, PathFindingInfoFactory__uget_basicGeographicMapPathFinder(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_pathFindingInfo
    Return 0
    Return 0
End Function
Function PathFindingInfoFactory__m_init_3__pOOA%(this%, p_geographicMapInterface%, p_pathFindingInfo%, p_mapArray%)
    Local l_geographicMapInterface%, l_pathFindingInfo%, l_mapArray%
    l_geographicMapInterface = p_geographicMapInterface
    l_pathFindingInfo = p_pathFindingInfo
    l_mapArray = p_mapArray
    BasePathFindingInfoFactory__m_init_3__hOOA(this, l_geographicMapInterface, l_pathFindingInfo, l_mapArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_buildPathFindingNodes_3__hOOA(this, l_geographicMapInterface, l_pathFindingInfo, l_mapArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingInfoFactory__m_buildPathFindingNodesForCellPosition_4__pOOAO%(this%, p_geographicMapInterface%, p_pathFindingInfo%, p_mapArray%, p_cellPosition%)
    Local l_geographicMapInterface%, l_pathFindingInfo%, l_mapArray%, l_cellPosition%, l_geographicMapCellPositionFactory%
    Local l_cellTypeId%, l_geographicMapCellType%, l_raceTrackGeographicMapCellType%, l_allBinaryTiledLayer%
    Local l_pathFindingNodeCostInfoFactoryInterface%, l_basicGeographicMapUtil%, l_row%, l_column%
    Local l_goingToGeographicMapCellPosition%, l_costFromStart%, l_costToEnd%, l_index%, jfirst_N72838%
    Local jt_0%
    l_geographicMapInterface = p_geographicMapInterface
    l_pathFindingInfo = p_pathFindingInfo
    l_mapArray = p_mapArray
    l_cellPosition = p_cellPosition
    l_geographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cellTypeId = jr_aget(jr_aget(l_mapArray, jm_getRow_0(l_cellPosition)), jm_getColumn_0(l_cellPosition))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellType = jm_get_1__hI(GeographicMapCellTypeFactory__s_getInstance_0(), jm_getCellTypeFromMapCellTypeInt_1__hI(l_geographicMapInterface, l_cellTypeId))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_raceTrackGeographicMapCellType = l_geographicMapCellType
    l_allBinaryTiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathFindingNodeCostInfoFactoryInterface = jm_getPathFindingNodeCostInfoFactoryInterface_0(l_pathFindingInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicGeographicMapUtil = BasicGeographicMapUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_row = 0
    l_column = 0
    l_goingToGeographicMapCellPosition = 0
    l_costFromStart = 0
    l_costToEnd = 0
    l_index = 0
    jfirst_N72838 = 1
    Repeat
        If (Not jfirst_N72838) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72838 = 0
        If (Not (l_index < PathFindingInfoFactory__uget_MAX_DIRECTIONS(this))) Then
            Exit
        EndIf
        l_row = jm_getBorderingRow_2__hIO(l_basicGeographicMapUtil, l_index, l_cellPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_column = jm_getBorderingColumn_2__hIO(l_basicGeographicMapUtil, l_index, l_cellPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_row < jm_getRows_0(l_allBinaryTiledLayer))
        If jt_0 Then
            jt_0 = (l_column < jm_getColumns_0(l_allBinaryTiledLayer))
        EndIf
        If ((jt_0 And (l_row >= 0)) And (l_column >= 0)) Then
            l_goingToGeographicMapCellPosition = jm_getAt_2__hII(l_geographicMapCellPositionFactory, l_column, l_row)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_costFromStart = jm_getTravelCost_0(l_raceTrackGeographicMapCellType)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_costToEnd = l_costFromStart
            jm_create_5__hOOOII(l_pathFindingNodeCostInfoFactoryInterface, l_geographicMapInterface, l_goingToGeographicMapCellPosition, l_cellPosition, l_costFromStart, l_costToEnd)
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
Function PathFindingInfoFactory__m_buildPathFindingNodes_3__pOOA%(this%, p_geographicMapInterface%, p_pathFindingInfo%, p_mapArray%)
    Local l_geographicMapInterface%, l_pathFindingInfo%, l_mapArray%, l_geographicMapCellPositionFactory%
    Local l_allBinaryTiledLayer%, l_totalColumns%, l_totalRows%, l_column%, jfirst_N73667%, l_row%
    Local jfirst_N73675%
    l_geographicMapInterface = p_geographicMapInterface
    l_pathFindingInfo = p_pathFindingInfo
    l_mapArray = p_mapArray
    l_geographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allBinaryTiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalColumns = jm_getColumns_0(l_allBinaryTiledLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalRows = jm_getRows_0(l_allBinaryTiledLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_column = 0
    jfirst_N73667 = 1
    Repeat
        If (Not jfirst_N73667) Then
            l_column = (l_column + 1)
        EndIf
        jfirst_N73667 = 0
        If (Not (l_column < l_totalColumns)) Then
            Exit
        EndIf
        l_row = 0
        jfirst_N73675 = 1
        Repeat
            If (Not jfirst_N73675) Then
                l_row = (l_row + 1)
            EndIf
            jfirst_N73675 = 0
            If (Not (l_row < l_totalRows)) Then
                Exit
            EndIf
            jm_buildPathFindingNodesForCellPosition_4__hOOAU(this, l_geographicMapInterface, l_pathFindingInfo, l_mapArray, jm_getAt_2__hII(l_geographicMapCellPositionFactory, l_column, l_row))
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
; jstr jls_b9c01796000e4df7 "Using Dynamic Path Finding"

