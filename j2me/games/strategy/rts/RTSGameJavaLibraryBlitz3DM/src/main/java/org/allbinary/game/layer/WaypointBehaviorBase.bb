; jpackage org.allbinary.game.layer
; jclass WaypointBehaviorBase extends Object implements TickableInterface
; jfield WaypointBehaviorBase ownedWaypointList waypointOverridesAttacking waypoint steeringVisitorList
Global WaypointBehaviorBase__sinit% = 0
Function WaypointBehaviorBase__clinit%()
    If (WaypointBehaviorBase__sinit <> 0) Then
        Return 0
    EndIf
    WaypointBehaviorBase__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__initFields%(this%)
    WaypointBehaviorBase__uset_waypointOverridesAttacking(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointBehaviorBase__uset_waypoint(this, WaypointBase__sget_NULL_WAYPOINT_BASE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointBehaviorBase__uset_steeringVisitorList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointBehaviorBase__initFields(this)
    WaypointBehaviorBase__uset_ownedWaypointList(this, BasicArrayListS__new_1(1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__new_0%()
    Local this%
    WaypointBehaviorBase__clinit()
    this = jnew(jcid_WaypointBehaviorBase, jsize_WaypointBehaviorBase)
    WaypointBehaviorBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WaypointBehaviorBase__m_getName_0%(this%)
    Return jr_classNameOf(this)
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_isRunning_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_processTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_getOwnedWaypointList_0%(this%)
    Return WaypointBehaviorBase__uget_ownedWaypointList(this)
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_getWaypoint_0%(this%)
    Return WaypointBehaviorBase__uget_waypoint(this)
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_setWaypoint_1__pO%(this%, p_waypoint%)
    Local l_waypoint%
    l_waypoint = p_waypoint
    WaypointBehaviorBase__uset_waypoint(this, l_waypoint)
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_getSteeringVisitorList_0%(this%)
    Return WaypointBehaviorBase__uget_steeringVisitorList(this)
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_getMovementLogicAsString_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_isWaypointListEmptyOrOnlyTargets_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_isInSensorRange_2__pOI%(this%, p_layerInterface%, p_targetDistance%)
    Local l_layerInterface%, l_targetDistance%
    l_layerInterface = p_layerInterface
    l_targetDistance = p_targetDistance
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_getCurrentTargetLayerInterface_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_getCurrentTargetingStateString_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_isTrackingWaypoint_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_getCurrentPathGeographicMapCellPosition_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_getCurrentGeographicMapCellHistory_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_isWaypointOverridesAttacking_0%(this%)
    Return WaypointBehaviorBase__uget_waypointOverridesAttacking(this)
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_getNextUnvisitedPathGeographicMapCellPosition_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_needToMove_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_setWaypointPathsList_1__pO%(this%, p_waypointPathsList%)
    Local l_waypointPathsList%
    l_waypointPathsList = p_waypointPathsList
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_getWaypointPathsList_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_setTarget_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_setTargetWithDistance_2__pOI%(this%, p_layerInterface%, p_anotherTargetDistance%)
    Local l_layerInterface%, l_anotherTargetDistance%
    l_layerInterface = p_layerInterface
    l_anotherTargetDistance = p_anotherTargetDistance
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_clearTarget_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointBehaviorBase__m_updatePathOnTargetMove_1__pS%(this%, p_reason%)
    Local l_reason%
    l_reason = p_reason
    Return 0
    Return 0
End Function

