; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass PathFindingNodeCostInfoFactory extends PathFindingNodeCostInfoFactoryBase
; jfield PathFindingNodeCostInfoFactory pathFindingNodeCostInfoAdjacencyList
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
    PathFindingNodeCostInfoFactory__uset_pathFindingNodeCostInfoAdjacencyList(this, jr_newArray2(l_max, l_max))
    If (jexc <> 0) Then
        Return 0
    EndIf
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
    jm_getInstance_4__hOOLL__xGeographicMapCellPosition_GeographicMapCellPosition_long_long(this, l_goingToGeographicMapCellPosition, l_geographicMapCellPosition, l_costFromStart, l_costToEnd)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfoFactory__m_getInstance_4__pOOLL%(this%, p_goingToGeographicMapCellPosition%, p_geographicMapCellPosition%, p_costFromStart%, p_costToEnd%)
    Local l_goingToGeographicMapCellPosition%, l_geographicMapCellPosition%, l_costFromStart%
    Local l_costToEnd%, l_pathFindingNodeCostInfo%
    l_goingToGeographicMapCellPosition = p_goingToGeographicMapCellPosition
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_costFromStart = p_costFromStart
    l_costToEnd = p_costToEnd
    l_pathFindingNodeCostInfo = jm_getInstance_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition(this, l_goingToGeographicMapCellPosition, l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_pathFindingNodeCostInfo = 0) Then
        l_pathFindingNodeCostInfo = PathFindingNodeCostInfo__new_2(l_costFromStart, l_costToEnd)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setCalculatedTotalCost_0(l_pathFindingNodeCostInfo)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(jr_aget(PathFindingNodeCostInfoFactory__uget_pathFindingNodeCostInfoAdjacencyList(this), jm_getId_0(l_geographicMapCellPosition)), jm_getId_0(l_goingToGeographicMapCellPosition), l_pathFindingNodeCostInfo)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setCostFromStart_1__hL(l_pathFindingNodeCostInfo, l_costFromStart)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setCostToEnd_1__hL(l_pathFindingNodeCostInfo, l_costToEnd)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setCalculatedTotalCost_0(l_pathFindingNodeCostInfo)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_pathFindingNodeCostInfo
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfoFactory__m_getInstance_2__pOO%(this%, p_goingToFromGeographicMapCellPosition%, p_geographicMapCellPosition%)
    Local l_goingToFromGeographicMapCellPosition%, l_geographicMapCellPosition%
    l_goingToFromGeographicMapCellPosition = p_goingToFromGeographicMapCellPosition
    l_geographicMapCellPosition = p_geographicMapCellPosition
    Return jr_aget(jr_aget(PathFindingNodeCostInfoFactory__uget_pathFindingNodeCostInfoAdjacencyList(this), jm_getId_0(l_geographicMapCellPosition)), jm_getId_0(l_goingToFromGeographicMapCellPosition))
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfoFactory__m_getTotalCost_3__pOOO%(this%, p_geographicMapInterface%, p_comingFromGeographicMapCellPosition%, p_geographicMapCellPosition%)
    Local l_geographicMapInterface%, l_comingFromGeographicMapCellPosition%, l_geographicMapCellPosition%
    l_geographicMapInterface = p_geographicMapInterface
    l_comingFromGeographicMapCellPosition = p_comingFromGeographicMapCellPosition
    l_geographicMapCellPosition = p_geographicMapCellPosition
    Return jgetf_totalCostP(jm_getInstance_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition(this, l_comingFromGeographicMapCellPosition, l_geographicMapCellPosition))
    Return 0
    Return 0
End Function

