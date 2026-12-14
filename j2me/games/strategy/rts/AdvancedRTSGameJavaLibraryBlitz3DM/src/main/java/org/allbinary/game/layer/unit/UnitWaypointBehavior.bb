; jpackage org.allbinary.game.layer.unit
; jclass UnitWaypointBehavior extends WaypointBehaviorBase implements WaypointEventListenerInterface
; jfield UnitWaypointBehavior commonSeps unitWaypointStrings longWeaponRange sensorAction completeTimeDelayHelper currentGeographicMapCellHistoryP lastPathGeographicMapCellPosition currentPathGeographicMapCellPosition FAKE_WAYPOINT_LAYER targetList possibleTargetList associatedAdvancedRTSGameLayer moving movingFromStopped waypointPathsListP currentTargetDistance currentTargetLayerInterfaceP trackingWaypoint repeatedToLong
Global UnitWaypointBehavior__sinit% = 0
Function UnitWaypointBehavior__clinit%()
    If (UnitWaypointBehavior__sinit <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__sinit = 1
    WaypointBehaviorBase__clinit()
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__initFields%(this%)
    UnitWaypointBehavior__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__uset_unitWaypointStrings(this, UnitWaypointStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__uset_longWeaponRange(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__uset_sensorAction(this, jgetf_ATTACK(SensorActionFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__uset_lastPathGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__uset_currentPathGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__uset_moving(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__uset_movingFromStopped(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__uset_waypointPathsListP(this, jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__uset_currentTargetDistance(this, Integer__sget_MAX_VALUE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__uset_currentTargetLayerInterfaceP(this, CollidableDestroyableDamageableLayer__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__uset_repeatedToLong(this, TimeDelayHelper__new_1(22000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__init_2%(this%, p_associatedAdvancedRTSGameLayer%, p_fakeWaypoint%)
    Local l_associatedAdvancedRTSGameLayer%, l_fakeWaypoint%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_fakeWaypoint = p_fakeWaypoint
    WaypointBehaviorBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__initFields(this)
    UnitWaypointBehavior__uset_associatedAdvancedRTSGameLayer(this, l_associatedAdvancedRTSGameLayer)
    UnitWaypointBehavior__uset_completeTimeDelayHelper(this, TimeDelayHelper__new_1(30000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__uset_targetList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__uset_possibleTargetList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setWaypointPathsList_1__hU(this, jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__uset_currentGeographicMapCellHistoryP(this, GeographicMapCellHistory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior__uset_FAKE_WAYPOINT_LAYER(this, l_fakeWaypoint)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__new_2%(p_associatedAdvancedRTSGameLayer%, p_fakeWaypoint%)
    Local this%
    UnitWaypointBehavior__clinit()
    this = jnew(jcid_UnitWaypointBehavior, jsize_UnitWaypointBehavior)
    UnitWaypointBehavior__init_2(this, p_associatedAdvancedRTSGameLayer, p_fakeWaypoint)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UnitWaypointBehavior__m_initRange_1__pI%(this%, p_weaponRange%)
    Local l_weaponRange%
    l_weaponRange = p_weaponRange
    UnitWaypointBehavior__uset_longWeaponRange(this, jidiv(l_weaponRange, 2))
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_onWaypointEvent_1__pO%(this%, p_event%)
    Local l_event%, l_advancedRTSGameLayer%
    l_event = p_event
    l_advancedRTSGameLayer = jm_getRtsLayer_0(l_event)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_onWaypointEvent_2__hOO(jgetf_waypointLogHelperP(UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this), l_advancedRTSGameLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isSelected_0(UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this)) <> 0) Then
        jm_addWaypointFromUser_1__hO__xAdvancedRTSGameLayer(this, l_advancedRTSGameLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_shouldAddWaypointFromBuilding_0(l_advancedRTSGameLayer) <> 0) Then
        jm_addWaypointFromBuilding_1__hO__xAdvancedRTSGameLayer(this, l_advancedRTSGameLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_addWaypointFromUser_1__pO%(this%, p_advancedRTSGameLayer%)
    Local l_advancedRTSGameLayer%
    l_advancedRTSGameLayer = p_advancedRTSGameLayer
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_addWaypointFromBuilding_1__pO%(this%, p_advancedRTSGameLayer%)
    Local l_advancedRTSGameLayer%, jt_0%
    l_advancedRTSGameLayer = p_advancedRTSGameLayer
    jt_0 = (l_advancedRTSGameLayer = jm_getWaypointLayer_0(PrimaryWaypointHelper__s_getInstance_0()))
    If Not jt_0 Then
        jt_0 = (jm_getParentLayer_0(l_advancedRTSGameLayer) = jm_getParentLayer_0(UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this)))
    EndIf
    If jt_0 Then
        If (jm_contains_1__hO__xAdvancedRTSGameLayer(UnitWaypointBehavior__uget_targetList(this), l_advancedRTSGameLayer) = 0) Then
            jm_addWaypointFromBuilding_2__hOO(jgetf_waypointLogHelperP(UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this), l_advancedRTSGameLayer)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_isDestroyed_0(l_advancedRTSGameLayer) <> 0) Then
                jthrow(Exception__new_1(jr_concat(jr_str(jls_b33a252d9cbb67c0), jr_strOf(l_advancedRTSGameLayer))))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            jm_add_1__hO__xAdvancedRTSGameLayer(UnitWaypointBehavior__uget_targetList(this), l_advancedRTSGameLayer)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_addWaypointFromBuildingList_3__hOOO(jgetf_waypointLogHelperP(UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this), l_advancedRTSGameLayer, UnitWaypointBehavior__uget_targetList(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_isWaypointListEmptyOrOnlyTargets_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_insertWaypoint_2__pIO%(this%, p_index%, p_rtsLayer%)
    Local l_index%, l_rtsLayer%
    l_index = p_index
    l_rtsLayer = p_rtsLayer
    If (jm_canInsertWaypoint_2__hIO__xint_CollidableDestroyableDamageableLayer(this, l_index, l_rtsLayer) <> 0) Then
        jm_insertWaypoint_4__hOIOS(jgetf_waypointLogHelperP(UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this), l_index, l_rtsLayer, jm_getName_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isDestroyed_0(l_rtsLayer) <> 0) Then
            jthrow(Exception__new_1(jr_concat(jr_str(jls_b33a252d9cbb67c0), jr_strOf(l_rtsLayer))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_addAt_2__hIO__xint_CollidableDestroyableDamageableLayer(UnitWaypointBehavior__uget_targetList(this), l_index, l_rtsLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_insertWaypointList_5__hOIOSO(jgetf_waypointLogHelperP(UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this), l_index, l_rtsLayer, jm_getName_0(this), UnitWaypointBehavior__uget_targetList(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_move_0%(this%)
    If (jm_isMoving_0(this) <> 0) Then
        jm_setMovingFromStopped_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setMovingFromStopped_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setMoving_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_setRandomGeographicMapCellHistory_1__pO%(this%, p_pathsList%)
    Local l_pathsList%, l_size%, l_geographicMapCellPositionBasicArrayList%
    l_pathsList = p_pathsList
    l_size = jm_size_0(l_pathsList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRandomGeographicMapCellHistoryList_2__hOO(jgetf_waypointLogHelperP(UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this), l_pathsList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size > 0) Then
        l_geographicMapCellPositionBasicArrayList = jm_getRandom_1__hO__xBasicArrayList(BasicArrayListUtil__s_getInstance_0(), l_pathsList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setGeographicMapCellHistoryPath_1__hO__xBasicArrayList(this, l_geographicMapCellPositionBasicArrayList)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_setGeographicMapCellHistoryPath_1__pO%(this%, p_geographicMapCellPositionBasicArrayList%)
    Local l_geographicMapCellPositionBasicArrayList%
    l_geographicMapCellPositionBasicArrayList = p_geographicMapCellPositionBasicArrayList
    UnitWaypointBehavior__uset_lastPathGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jgetf_showMoreCaptionStates(UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this)) <> 0) Then
        jm_update_2__hSU(jm_getCaptionAnimationHelper_0(UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this)), jgetf_PATHING(UnitWaypointBehavior__uget_unitWaypointStrings(this)), jgetf_GREEN(BasicColorFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_init_0(UnitWaypointBehavior__uget_currentGeographicMapCellHistoryP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hOO(UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this), UnitWaypointBehavior__uget_currentGeographicMapCellHistoryP(this), l_geographicMapCellPositionBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTrackingWaypoint_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setStartTimeTNT_0(jm_getCompleteTimeDelayHelper_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_canInsertWaypoint_2__pIO%(this%, p_index%, p_rtsLayer%)
    Local l_index%, l_rtsLayer%
    l_index = p_index
    l_rtsLayer = p_rtsLayer
    If (jm_size_0(UnitWaypointBehavior__uget_targetList(this)) > 4) Then
    ElseIf (jm_contains_1__hO__xCollidableDestroyableDamageableLayer(UnitWaypointBehavior__uget_targetList(this), l_rtsLayer) <> 0) Then
    Else
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_addBuildingChase_2__pOO%(this%, p_allbinaryLayer%, p_cellPosition%)
    Local l_allbinaryLayer%, l_cellPosition%
    l_allbinaryLayer = p_allbinaryLayer
    l_cellPosition = p_cellPosition
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_moveAwayFromBuilding_1__pO%(this%, p_buildingLayer%)
    Local l_buildingLayer%, l_geographicMapCellPosition%, l_list%, l_pathsList%
    l_buildingLayer = p_buildingLayer
    l_geographicMapCellPosition = jm_getCurrentGeographicMapCellPosition_0(UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = jm_getOccupyingGeographicMapCellPositionList_0(jgetf_geographicMapCellPositionAreaBase(l_buildingLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hO__xGeographicMapCellPosition(l_list, l_geographicMapCellPosition) <> 0) Then
        If (jm_insertWaypoint_2__hIO(this, 0, UnitWaypointBehavior__uget_FAKE_WAYPOINT_LAYER(this)) <> 0) Then
            jm_moveAwayFromBuilding_1__hO(jgetf_waypointLogHelperP(UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setCurrentTargetLayerInterface_1__hO__xCollidableDestroyableDamageableLayer(this, UnitWaypointBehavior__uget_FAKE_WAYPOINT_LAYER(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_pathsList = jm_getMoveOutOfBuildAreaPath_1__hO__xGeographicMapCellPosition(l_buildingLayer, l_geographicMapCellPosition)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setClosestGeographicMapCellHistory_1__hO__xBasicArrayList(UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this), l_pathsList)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_needToMove_0%(this%)
    Local jt_0%, jt_1%, jt_2%, l_message%
    jm_needToMove_2__hOO(jgetf_waypointLogHelperP(UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isTrackingWaypoint_0(this) <> 0)
    If Not jt_0 Then
        jt_0 = (UnitWaypointBehavior__uget_sensorAction(this) = jgetf_EVADE(SensorActionFactory__s_getInstance_0()))
    EndIf
    jt_2 = jt_0
    If Not jt_2 Then
        jt_1 = (UnitWaypointBehavior__uget_currentTargetLayerInterfaceP(this) <> CollidableDestroyableDamageableLayer__s_getNullInstance_0())
        If jt_1 Then
            jt_1 = (jm_getCurrentTargetDistance_0(this) >= (UnitWaypointBehavior__uget_longWeaponRange(this) + jm_getHalfHeight_0(UnitWaypointBehavior__uget_currentTargetLayerInterfaceP(this))))
        EndIf
        jt_2 = (jt_1)
    EndIf
    If jt_2 Then
        jm_setStartTimeTNT_0(UnitWaypointBehavior__uget_repeatedToLong(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 1
    EndIf
    If (jm_isTimeTNT_0(UnitWaypointBehavior__uget_repeatedToLong(this)) <> 0) Then
        l_message = jr_concat(jr_str(jls_91da4befb72a3804), jr_strOf(jm_getMovementLogicAsString_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        ForcedLogUtil__s_log_2__hSO(l_message, UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_getMovementLogicAsString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_23287431f8c9f7e0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isTrackingWaypoint_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_e24229268b9a2d05))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_name(UnitWaypointBehavior__uget_sensorAction(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_bf9acb35c3601d67))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(StringUtil__s_getInstance_0(), UnitWaypointBehavior__uget_currentTargetLayerInterfaceP(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (UnitWaypointBehavior__uget_currentTargetLayerInterfaceP(this) <> CollidableDestroyableDamageableLayer__s_getNullInstance_0()) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_f1c3c3a6865f2ea2))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jm_getCurrentTargetDistance_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_96bf69cfd60a8121))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, (UnitWaypointBehavior__uget_longWeaponRange(this) + jm_getHalfHeight_0(UnitWaypointBehavior__uget_currentTargetLayerInterfaceP(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_isMovingFromStopped_0%(this%)
    Return UnitWaypointBehavior__uget_movingFromStopped(this)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_setMovingFromStopped_1__pZ%(this%, p_movingFromStopped%)
    Local l_movingFromStopped%
    l_movingFromStopped = p_movingFromStopped
    UnitWaypointBehavior__uset_movingFromStopped(this, l_movingFromStopped)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_setWaypointPathsList_1__pO%(this%, p_waypointPathsList%)
    Local l_waypointPathsList%
    l_waypointPathsList = p_waypointPathsList
    UnitWaypointBehavior__uset_waypointPathsListP(this, l_waypointPathsList)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_getWaypointPathsList_0%(this%)
    Return UnitWaypointBehavior__uget_waypointPathsListP(this)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_isMoving_0%(this%)
    Return UnitWaypointBehavior__uget_moving(this)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_setMoving_1__pZ%(this%, p_moving%)
    Local l_moving%
    l_moving = p_moving
    UnitWaypointBehavior__uset_moving(this, l_moving)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_isTrackingWaypoint_0%(this%)
    Return UnitWaypointBehavior__uget_trackingWaypoint(this)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_getPossibleTargetList_0%(this%)
    Return UnitWaypointBehavior__uget_possibleTargetList(this)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_setLastPathGeographicMapCellPosition_1__pO%(this%, p_lastPathGeographicMapCellPosition%)
    Local l_lastPathGeographicMapCellPosition%
    l_lastPathGeographicMapCellPosition = p_lastPathGeographicMapCellPosition
    UnitWaypointBehavior__uset_lastPathGeographicMapCellPosition(this, l_lastPathGeographicMapCellPosition)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_getLastPathGeographicMapCellPosition_0%(this%)
    Return UnitWaypointBehavior__uget_lastPathGeographicMapCellPosition(this)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_setCurrentPathGeographicMapCellPosition_1__pO%(this%, p_currentPathGeographicMapCellPosition%)
    Local l_currentPathGeographicMapCellPosition%
    l_currentPathGeographicMapCellPosition = p_currentPathGeographicMapCellPosition
    UnitWaypointBehavior__uset_currentPathGeographicMapCellPosition(this, l_currentPathGeographicMapCellPosition)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_getCurrentPathGeographicMapCellPosition_0%(this%)
    Return UnitWaypointBehavior__uget_currentPathGeographicMapCellPosition(this)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_setSensorAction_1__pO%(this%, p_sensorAction%)
    Local l_sensorAction%
    l_sensorAction = p_sensorAction
    UnitWaypointBehavior__uset_sensorAction(this, l_sensorAction)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_getSensorAction_0%(this%)
    Return UnitWaypointBehavior__uget_sensorAction(this)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_setCurrentTargetLayerInterface_1__pO%(this%, p_currentTargetLayerInterface%)
    Local l_currentTargetLayerInterface%
    l_currentTargetLayerInterface = p_currentTargetLayerInterface
    UnitWaypointBehavior__uset_currentTargetLayerInterfaceP(this, l_currentTargetLayerInterface)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_getCurrentTargetLayerInterface_0%(this%)
    Return UnitWaypointBehavior__uget_currentTargetLayerInterfaceP(this)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_setCurrentTargetDistance_1__pI%(this%, p_currentTargetDistance%)
    Local l_currentTargetDistance%
    l_currentTargetDistance = p_currentTargetDistance
    UnitWaypointBehavior__uset_currentTargetDistance(this, l_currentTargetDistance)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_getCurrentTargetDistance_0%(this%)
    Return UnitWaypointBehavior__uget_currentTargetDistance(this)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_getCompleteTimeDelayHelper_0%(this%)
    Return UnitWaypointBehavior__uget_completeTimeDelayHelper(this)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_getCurrentGeographicMapCellHistory_0%(this%)
    Return UnitWaypointBehavior__uget_currentGeographicMapCellHistoryP(this)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior__m_setTrackingWaypoint_1__pZ%(this%, p_trackingWaypoint%)
    Local l_trackingWaypoint%
    l_trackingWaypoint = p_trackingWaypoint
    UnitWaypointBehavior__uset_trackingWaypoint(this, l_trackingWaypoint)
    Return 0
    Return 0
End Function
; jstr jls_23287431f8c9f7e0 "isTrackingWaypoint: "
; jstr jls_91da4befb72a3804 "Repeating too long: "
; jstr jls_96bf69cfd60a8121 " >= "
; jstr jls_b33a252d9cbb67c0 "Trying to add a dead: "
; jstr jls_bf9acb35c3601d67 " getCurrentTargetLayerInterface: "
; jstr jls_e24229268b9a2d05 " sensorAction: "
; jstr jls_f1c3c3a6865f2ea2 " Target Range: "

