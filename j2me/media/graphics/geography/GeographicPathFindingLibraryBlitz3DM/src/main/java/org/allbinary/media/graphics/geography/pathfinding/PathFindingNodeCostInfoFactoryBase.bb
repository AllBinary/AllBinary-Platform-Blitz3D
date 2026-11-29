; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass PathFindingNodeCostInfoFactoryBase extends Object implements PathFindingNodeCostInfoFactoryBaseInterface
Global PathFindingNodeCostInfoFactoryBase__sinit% = 0
Global PathFindingNodeCostInfoFactoryBase__sv_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE% = 0
Function PathFindingNodeCostInfoFactoryBase__sget_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE%()
    PathFindingNodeCostInfoFactoryBase__clinit()
    Return PathFindingNodeCostInfoFactoryBase__sv_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE
    Return 0
End Function
Function PathFindingNodeCostInfoFactoryBase__sset_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE%(v%)
    PathFindingNodeCostInfoFactoryBase__clinit()
    PathFindingNodeCostInfoFactoryBase__sv_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE = v
    Return v
    Return 0
End Function
Function PathFindingNodeCostInfoFactoryBase__clinit%()
    If (PathFindingNodeCostInfoFactoryBase__sinit <> 0) Then
        Return 0
    EndIf
    PathFindingNodeCostInfoFactoryBase__sinit = 1
    Object__clinit()
    PathFindingNodeCostInfoFactoryBase__sv_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE = PathFindingNodeCostInfoFactoryBase__new_0()
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfoFactoryBase__initFields%(this%)
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfoFactoryBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PathFindingNodeCostInfoFactoryBase__initFields(this)
    Return 0
End Function
Function PathFindingNodeCostInfoFactoryBase__new_0%()
    Local this%
    PathFindingNodeCostInfoFactoryBase__clinit()
    this = jnew(jcid_PathFindingNodeCostInfoFactoryBase, jsize_PathFindingNodeCostInfoFactoryBase)
    PathFindingNodeCostInfoFactoryBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathFindingNodeCostInfoFactoryBase__m_create_5__pOOOLL%(this%, p_geographicMapInterface%, p_comingFromGeographicMapCellPosition%, p_geographicMapCellPosition%, p_costFromStart%, p_costToEnd%)
    Local l_geographicMapInterface%, l_comingFromGeographicMapCellPosition%, l_geographicMapCellPosition%
    Local l_costFromStart%, l_costToEnd%
    l_geographicMapInterface = p_geographicMapInterface
    l_comingFromGeographicMapCellPosition = p_comingFromGeographicMapCellPosition
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_costFromStart = p_costFromStart
    l_costToEnd = p_costToEnd
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfoFactoryBase__m_getTotalCost_3__pOOO%(this%, p_geographicMapInterface%, p_comingFromGeographicMapCellPosition%, p_geographicMapCellPosition%)
    Local l_geographicMapInterface%, l_comingFromGeographicMapCellPosition%, l_geographicMapCellPosition%
    l_geographicMapInterface = p_geographicMapInterface
    l_comingFromGeographicMapCellPosition = p_comingFromGeographicMapCellPosition
    l_geographicMapCellPosition = p_geographicMapCellPosition
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

