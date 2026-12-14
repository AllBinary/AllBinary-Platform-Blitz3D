; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass PathFindingNodeCostInfoFactory extends PathFindingNodeCostInfoFactoryBase
Global PathFindingNodeCostInfoFactory__sinit% = 0
Function PathFindingNodeCostInfoFactory__clinit%()
    If (PathFindingNodeCostInfoFactory__sinit <> 0) Then
        Return 0
    EndIf
    PathFindingNodeCostInfoFactory__sinit = 1
    PathFindingNodeCostInfoFactoryBase__clinit()
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfoFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfoFactory__init_1%(this%, p_max%)
    Local l_max%
    l_max = p_max
    PathFindingNodeCostInfoFactoryBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingNodeCostInfoFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfoFactory__new_1%(p_max%)
    Local this%
    PathFindingNodeCostInfoFactory__clinit()
    this = jnew(jcid_PathFindingNodeCostInfoFactory, jsize_PathFindingNodeCostInfoFactory)
    PathFindingNodeCostInfoFactory__init_1(this, p_max)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathFindingNodeCostInfoFactory__m_create_5__pOOOLL%(this%, p_geographicMapInterface%, p_goingToGeographicMapCellPosition%, p_geographicMapCellPosition%, p_costFromStart%, p_costToEnd%)
    Local l_geographicMapInterface%, l_goingToGeographicMapCellPosition%, l_geographicMapCellPosition%
    Local l_costFromStart%, l_costToEnd%
    l_geographicMapInterface = p_geographicMapInterface
    l_goingToGeographicMapCellPosition = p_goingToGeographicMapCellPosition
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_costFromStart = p_costFromStart
    l_costToEnd = p_costToEnd
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfoFactory__m_getTotalCost_3__pOOO%(this%, p_geographicMapInterface%, p_comingFromGeographicMapCellPosition%, p_geographicMapCellPosition%)
    Local l_geographicMapInterface%, l_comingFromGeographicMapCellPosition%, l_geographicMapCellPosition%
    Local l_geographicMapCellType%, l_geographicMapCellType2%, l_raceTrackGeographicMapCellType%
    Local l_raceTrackGeographicMapCellType2%
    l_geographicMapInterface = p_geographicMapInterface
    l_comingFromGeographicMapCellPosition = p_comingFromGeographicMapCellPosition
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_geographicMapCellType = jm_getCellTypeAt_1__hO__xGeographicMapCellPosition(l_geographicMapInterface, l_comingFromGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellType2 = jm_getCellTypeAt_1__hO__xGeographicMapCellPosition(l_geographicMapInterface, l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_raceTrackGeographicMapCellType = l_geographicMapCellType
    l_raceTrackGeographicMapCellType2 = l_geographicMapCellType2
    Return (jm_getTravelCost_0(l_raceTrackGeographicMapCellType) + jm_getTravelCost_0(l_raceTrackGeographicMapCellType2))
    Return 0
    Return 0
End Function

