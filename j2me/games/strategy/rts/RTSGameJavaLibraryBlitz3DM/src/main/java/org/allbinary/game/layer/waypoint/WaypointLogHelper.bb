; jpackage org.allbinary.game.layer.waypoint
; jclass WaypointLogHelper extends Object
Global WaypointLogHelper__sinit% = 0
Global WaypointLogHelper__sv_instance% = 0
Function WaypointLogHelper__sget_instance%()
    WaypointLogHelper__clinit()
    Return WaypointLogHelper__sv_instance
    Return 0
End Function
Function WaypointLogHelper__sset_instance%(v%)
    WaypointLogHelper__clinit()
    WaypointLogHelper__sv_instance = v
    Return v
    Return 0
End Function
Function WaypointLogHelper__clinit%()
    If (WaypointLogHelper__sinit <> 0) Then
        Return 0
    EndIf
    WaypointLogHelper__sinit = 1
    Object__clinit()
    WaypointLogHelper__sv_instance = WaypointLogHelper__new_0()
    Return 0
    Return 0
End Function
Function WaypointLogHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function WaypointLogHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return WaypointLogHelper__initFields(this)
    Return 0
End Function
Function WaypointLogHelper__new_0%()
    Local this%
    WaypointLogHelper__clinit()
    this = jnew(jcid_WaypointLogHelper, jsize_WaypointLogHelper)
    WaypointLogHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WaypointLogHelper__s_getInstance_0%()
    WaypointLogHelper__clinit()
    Return WaypointLogHelper__sget_instance()
    Return 0
    Return 0
End Function
Function WaypointLogHelper__m_onWaypointEvent_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_advancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%, l_advancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_advancedRTSGameLayer = p_advancedRTSGameLayer
    Return 0
    Return 0
End Function
Function WaypointLogHelper__m_addWaypointFromBuilding_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_advancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%, l_advancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_advancedRTSGameLayer = p_advancedRTSGameLayer
    Return 0
    Return 0
End Function
Function WaypointLogHelper__m_addWaypointFromBuildingList_3__pOOO%(this%, p_associatedAdvancedRTSGameLayer%, p_advancedRTSGameLayer%, p_list%)
    Local l_associatedAdvancedRTSGameLayer%, l_advancedRTSGameLayer%, l_list%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_advancedRTSGameLayer = p_advancedRTSGameLayer
    l_list = p_list
    Return 0
    Return 0
End Function
Function WaypointLogHelper__m_insertWaypoint_4__pOIOS%(this%, p_associatedAdvancedRTSGameLayer%, p_index%, p_rtsLayer%, p_waypointName%)
    Local l_associatedAdvancedRTSGameLayer%, l_index%, l_rtsLayer%, l_waypointName%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_index = p_index
    l_rtsLayer = p_rtsLayer
    l_waypointName = p_waypointName
    Return 0
    Return 0
End Function
Function WaypointLogHelper__m_insertWaypointList_5__pOIOSO%(this%, p_associatedAdvancedRTSGameLayer%, p_index%, p_rtsLayer%, p_waypointName%, p_list%)
    Local l_associatedAdvancedRTSGameLayer%, l_index%, l_rtsLayer%, l_waypointName%, l_list%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_index = p_index
    l_rtsLayer = p_rtsLayer
    l_waypointName = p_waypointName
    l_list = p_list
    Return 0
    Return 0
End Function
Function WaypointLogHelper__m_setRandomGeographicMapCellHistoryList_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_pathsList%)
    Local l_associatedAdvancedRTSGameLayer%, l_pathsList%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_pathsList = p_pathsList
    Return 0
    Return 0
End Function
Function WaypointLogHelper__m_moveAwayFromBuilding_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function WaypointLogHelper__m_needToMove_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_unitWaypointBehavior%)
    Local l_associatedAdvancedRTSGameLayer%, l_unitWaypointBehavior%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_unitWaypointBehavior = p_unitWaypointBehavior
    Return 0
    Return 0
End Function
Function WaypointLogHelper__m_setRandomGeographicMapCellHistory_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function WaypointLogHelper__m_setCurrentPathGeographicMapCellPosition_3__pOOO%(this%, p_associatedAdvancedRTSGameLayer%, p_existingCurrentPathGeographicMapCellPosition%, p_currentPathGeographicMapCellPosition%)
    Local l_associatedAdvancedRTSGameLayer%, l_existingCurrentPathGeographicMapCellPosition%
    Local l_currentPathGeographicMapCellPosition%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_existingCurrentPathGeographicMapCellPosition = p_existingCurrentPathGeographicMapCellPosition
    l_currentPathGeographicMapCellPosition = p_currentPathGeographicMapCellPosition
    Return 0
    Return 0
End Function
Function WaypointLogHelper__m_setNextUnvisitedPathGeographicMapCellPosition_3__pOOO%(this%, p_associatedAdvancedRTSGameLayer%, p_existingNextUnvisitedPathGeographicMapCellPosition%, p_nextUnvisitedPathGeographicMapCellPosition%)
    Local l_associatedAdvancedRTSGameLayer%, l_existingNextUnvisitedPathGeographicMapCellPosition%
    Local l_nextUnvisitedPathGeographicMapCellPosition%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_existingNextUnvisitedPathGeographicMapCellPosition = p_existingNextUnvisitedPathGeographicMapCellPosition
    l_nextUnvisitedPathGeographicMapCellPosition = p_nextUnvisitedPathGeographicMapCellPosition
    Return 0
    Return 0
End Function

