; jpackage org.allbinary.game.layer.waypoint
; jclass Waypoint2LogHelper extends Object
Global Waypoint2LogHelper__sinit% = 0
Global Waypoint2LogHelper__sv_instance% = 0
Function Waypoint2LogHelper__sget_instance%()
    Waypoint2LogHelper__clinit()
    Return Waypoint2LogHelper__sv_instance
    Return 0
End Function
Function Waypoint2LogHelper__sset_instance%(v%)
    Waypoint2LogHelper__clinit()
    Waypoint2LogHelper__sv_instance = v
    Return v
    Return 0
End Function
Function Waypoint2LogHelper__clinit%()
    If (Waypoint2LogHelper__sinit <> 0) Then
        Return 0
    EndIf
    Waypoint2LogHelper__sinit = 1
    Object__clinit()
    Waypoint2LogHelper__sv_instance = Waypoint2LogHelper__new_0()
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Waypoint2LogHelper__initFields(this)
    Return 0
End Function
Function Waypoint2LogHelper__new_0%()
    Local this%
    Waypoint2LogHelper__clinit()
    this = jnew(jcid_Waypoint2LogHelper, jsize_Waypoint2LogHelper)
    Waypoint2LogHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Waypoint2LogHelper__s_getInstance_0%()
    Waypoint2LogHelper__clinit()
    Return Waypoint2LogHelper__sget_instance()
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_initRange_3__pOII%(this%, p_associatedAdvancedRTSGameLayer%, p_closeRange%, p_sensorRange%)
    Local l_associatedAdvancedRTSGameLayer%, l_closeRange%, l_sensorRange%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_closeRange = p_closeRange
    l_sensorRange = p_sensorRange
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_processPossibleTarget_6__pOOOIZZ%(this%, p_associatedAdvancedRTSGameLayer%, p_unitWaypointBehavior2%, p_layerInterface%, p_anotherTargetDistance%, p_isShorterThanCurrentTargetDistance%, p_isCurrentTargetDestroyed%)
    Local l_associatedAdvancedRTSGameLayer%, l_unitWaypointBehavior2%, l_layerInterface%, l_anotherTargetDistance%
    Local l_isShorterThanCurrentTargetDistance%, l_isCurrentTargetDestroyed%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_unitWaypointBehavior2 = p_unitWaypointBehavior2
    l_layerInterface = p_layerInterface
    l_anotherTargetDistance = p_anotherTargetDistance
    l_isShorterThanCurrentTargetDistance = p_isShorterThanCurrentTargetDistance
    l_isCurrentTargetDestroyed = p_isCurrentTargetDestroyed
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_processSetTarget_4__pOOOI%(this%, p_associatedAdvancedRTSGameLayer%, p_unitWaypointBehavior2%, p_layerInterface%, p_anotherTargetDistance%)
    Local l_associatedAdvancedRTSGameLayer%, l_unitWaypointBehavior2%, l_layerInterface%, l_anotherTargetDistance%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_unitWaypointBehavior2 = p_unitWaypointBehavior2
    l_layerInterface = p_layerInterface
    l_anotherTargetDistance = p_anotherTargetDistance
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_processPossibleTargetCloser_4__pOOOI%(this%, p_associatedAdvancedRTSGameLayer%, p_unitWaypointBehavior2%, p_layerInterface%, p_anotherTargetDistance%)
    Local l_associatedAdvancedRTSGameLayer%, l_unitWaypointBehavior2%, l_layerInterface%, l_anotherTargetDistance%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_unitWaypointBehavior2 = p_unitWaypointBehavior2
    l_layerInterface = p_layerInterface
    l_anotherTargetDistance = p_anotherTargetDistance
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_setTarget_4__pOOOI%(this%, p_associatedAdvancedRTSGameLayer%, p_unitWaypointBehavior2%, p_layerInterface%, p_anotherTargetDistance%)
    Local l_associatedAdvancedRTSGameLayer%, l_unitWaypointBehavior2%, l_layerInterface%, l_anotherTargetDistance%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_unitWaypointBehavior2 = p_unitWaypointBehavior2
    l_layerInterface = p_layerInterface
    l_anotherTargetDistance = p_anotherTargetDistance
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_setTargetPath_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_setTargetPathIgnoreNewPath_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_unitWaypointBehavior2%)
    Local l_associatedAdvancedRTSGameLayer%, l_unitWaypointBehavior2%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_unitWaypointBehavior2 = p_unitWaypointBehavior2
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_processWaypoint_4__pOOOI%(this%, p_associatedAdvancedRTSGameLayer%, p_unitWaypointBehavior2%, p_targetLayer%, p_size%)
    Local l_associatedAdvancedRTSGameLayer%, l_unitWaypointBehavior2%, l_targetLayer%, l_size%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_unitWaypointBehavior2 = p_unitWaypointBehavior2
    l_targetLayer = p_targetLayer
    l_size = p_size
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_processWaypointTracked_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_unitWaypointBehavior2%)
    Local l_associatedAdvancedRTSGameLayer%, l_unitWaypointBehavior2%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_unitWaypointBehavior2 = p_unitWaypointBehavior2
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_processWaypointTrackedVisit_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_geographicMapCellPosition%)
    Local l_associatedAdvancedRTSGameLayer%, l_geographicMapCellPosition%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_geographicMapCellPosition = p_geographicMapCellPosition
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_processWaypointTrackedWithoutProgress_2__pOS%(this%, p_associatedAdvancedRTSGameLayer%, p_reason%)
    Local l_associatedAdvancedRTSGameLayer%, l_reason%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_reason = p_reason
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_wander_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_targetDestroyed_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_processTargeting_3__pOII%(this%, p_associatedAdvancedRTSGameLayer%, p_dx%, p_dy%)
    Local l_associatedAdvancedRTSGameLayer%, l_dx%, l_dy%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_dx = p_dx
    l_dy = p_dy
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_processTargetingNonWayPoint_3__pOII%(this%, p_associatedAdvancedRTSGameLayer%, p_dx%, p_dy%)
    Local l_associatedAdvancedRTSGameLayer%, l_dx%, l_dy%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_dx = p_dx
    l_dy = p_dy
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_removeWaypoint_4__pOOOS%(this%, p_associatedAdvancedRTSGameLayer%, p_unitWaypointBehavior2%, p_waypointLayer%, p_reason%)
    Local l_associatedAdvancedRTSGameLayer%, l_unitWaypointBehavior2%, l_waypointLayer%, l_reason%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_unitWaypointBehavior2 = p_unitWaypointBehavior2
    l_waypointLayer = p_waypointLayer
    l_reason = p_reason
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_removeWaypointList_3__pOOO%(this%, p_associatedAdvancedRTSGameLayer%, p_unitWaypointBehavior2%, p_list%)
    Local l_associatedAdvancedRTSGameLayer%, l_unitWaypointBehavior2%, l_list%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_unitWaypointBehavior2 = p_unitWaypointBehavior2
    l_list = p_list
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_removeWaypointClear_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_clearTarget_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_addWaypointFromUser_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_advancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%, l_advancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_advancedRTSGameLayer = p_advancedRTSGameLayer
    Return 0
    Return 0
End Function
Function Waypoint2LogHelper__m_targetMovedSoRetarget_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function

