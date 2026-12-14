; jpackage org.allbinary.game.media.graphics.geography.map.racetrack
; jclass PathFindingInfoFactory extends BasePathFindingInfoFactory
; jfield PathFindingInfoFactory pathFindingInfo pathFinder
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
Global PathFindingInfoFactory__sv_MAX% = 0
Function PathFindingInfoFactory__sget_MAX%()
    PathFindingInfoFactory__clinit()
    Return PathFindingInfoFactory__sv_MAX
    Return 0
End Function
Function PathFindingInfoFactory__sset_MAX%(v%)
    PathFindingInfoFactory__clinit()
    PathFindingInfoFactory__sv_MAX = v
    Return v
    Return 0
End Function
Function PathFindingInfoFactory__clinit%()
    If (PathFindingInfoFactory__sinit <> 0) Then
        Return 0
    EndIf
    PathFindingInfoFactory__sinit = 1
    BasePathFindingInfoFactory__clinit()
    PathFindingInfoFactory__sv_instance = PathFindingInfoFactory__new_0()
    PathFindingInfoFactory__sv_MAX = 32768
    Return 0
    Return 0
End Function
Function PathFindingInfoFactory__initFields%(this%)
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
    PathFindingInfoFactory__sset_MAX(l_max)
    Return 0
    Return 0
End Function
Function PathFindingInfoFactory__init_0%(this%)
    BasePathFindingInfoFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingInfoFactory__initFields(this)
    PathFindingInfoFactory__uset_pathFindingInfo(this, PathFindingInfo__new_3(PathFindingNodeCostInfoFactory__new_1(PathFindingInfoFactory__sget_MAX()), BasicArrayListS__new_1(1), BasicArrayListS__new_1(1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingInfoFactory__uset_pathFinder(this, PathFinder__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingInfoFactory__new_0%()
    Local this%
    PathFindingInfoFactory__clinit()
    this = jnew(jcid_PathFindingInfoFactory, jsize_PathFindingInfoFactory)
    PathFindingInfoFactory__init_0(this)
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
    jm_init_1__hO__xBasicGeographicMap(PathFindingInfoFactory__uget_pathFinder(this), l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPathFinder_1__hO(l_pathFindingInfo, PathFindingInfoFactory__uget_pathFinder(this))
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
    Local l_geographicMapInterface%, l_pathFindingInfo%, l_mapArray%, l_cellPosition%
    l_geographicMapInterface = p_geographicMapInterface
    l_pathFindingInfo = p_pathFindingInfo
    l_mapArray = p_mapArray
    l_cellPosition = p_cellPosition
    Return 0
    Return 0
End Function
Function PathFindingInfoFactory__m_buildPathFindingNodes_3__pOOA%(this%, p_geographicMapInterface%, p_pathFindingInfo%, p_mapArray%)
    Local l_geographicMapInterface%, l_pathFindingInfo%, l_mapArray%, l_geographicMapCellPositionFactory%
    Local l_allBinaryTiledLayer%, l_totalColumns%, l_totalRows%, l_column%, jfirst_N71926%, l_row%
    Local jfirst_N71934%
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
    jfirst_N71926 = 1
    Repeat
        If (Not jfirst_N71926) Then
            l_column = (l_column + 1)
        EndIf
        jfirst_N71926 = 0
        If (Not (l_column < l_totalColumns)) Then
            Exit
        EndIf
        l_row = 0
        jfirst_N71934 = 1
        Repeat
            If (Not jfirst_N71934) Then
                l_row = (l_row + 1)
            EndIf
            jfirst_N71934 = 0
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

