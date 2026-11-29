; jpackage org.allbinary.game.layer.waypoint
; jclass WaypointBase extends Object implements EventListenerInterface
; jfield WaypointBase connectedWaypointList sound allBinaryGameLayerManagerP
Global WaypointBase__sinit% = 0
Global WaypointBase__sv_NULL_WAYPOINT_BASE% = 0
Function WaypointBase__sget_NULL_WAYPOINT_BASE%()
    WaypointBase__clinit()
    Return WaypointBase__sv_NULL_WAYPOINT_BASE
    Return 0
End Function
Function WaypointBase__sset_NULL_WAYPOINT_BASE%(v%)
    WaypointBase__clinit()
    WaypointBase__sv_NULL_WAYPOINT_BASE = v
    Return v
    Return 0
End Function
Function WaypointBase__clinit%()
    If (WaypointBase__sinit <> 0) Then
        Return 0
    EndIf
    WaypointBase__sinit = 1
    Object__clinit()
    WaypointBase__sv_NULL_WAYPOINT_BASE = WaypointBase__new_1(NoSound__s_getInstance_0())
    Return 0
    Return 0
End Function
Function WaypointBase__initFields%(this%)
    WaypointBase__uset_connectedWaypointList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointBase__uset_allBinaryGameLayerManagerP(this, AllBinaryGameLayerManager__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBase__init_1%(this%, p_sound%)
    Local l_sound%
    l_sound = p_sound
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointBase__initFields(this)
    WaypointBase__uset_sound(this, l_sound)
    Return 0
    Return 0
End Function
Function WaypointBase__new_1%(p_sound%)
    Local this%
    WaypointBase__clinit()
    this = jnew(jcid_WaypointBase, jsize_WaypointBase)
    WaypointBase__init_1(this, p_sound)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WaypointBase__m_getSound_0%(this%)
    Return WaypointBase__uget_sound(this)
    Return 0
    Return 0
End Function
Function WaypointBase__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    WaypointBase__uset_allBinaryGameLayerManagerP(this, l_allBinaryGameLayerManager)
    Return 0
    Return 0
End Function
Function WaypointBase__m_getConnectedWaypointList_0%(this%)
    Return WaypointBase__uget_connectedWaypointList(this)
    Return 0
    Return 0
End Function
Function WaypointBase__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBase__m_getPathFindingInfo_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBase__m_getPathsList_3__pOOO%(this%, p_geographicMapCellPosition%, p_pathFindingInfo%, p_multipassState%)
    Local l_geographicMapCellPosition%, l_pathFindingInfo%, l_multipassState%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_pathFindingInfo = p_pathFindingInfo
    l_multipassState = p_multipassState
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBase__m_getPathsListRunnable_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBase__m_getPathsListFromCacheOnly_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBase__m_visit_1__pO%(this%, p_unitLayer%)
    Local l_unitLayer%
    l_unitLayer = p_unitLayer
    Return 0
    Return 0
End Function
Function WaypointBase__m_reset_0%(this%)
    Return 0
    Return 0
End Function
Function WaypointBase__m_getType_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

