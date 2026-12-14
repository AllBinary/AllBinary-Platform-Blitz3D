; jpackage org.allbinary.game.layer.unit
; jclass UnitWaypointBehavior2 extends UnitWaypointBehavior
; jfield UnitWaypointBehavior2 logUtil unitWaypointStrings basicColorFactory layerDistanceUtil pathFindingThreadPool progressTimeDelayHelper wanderPathsList waypointPathRunnable sensorRange closeRange nextUnvisitedPathGeographicMapCellPosition afterNextUnvisitedPathGeographicMapCellPosition waitingOnTargetPath waitingOnWaypointPath targetWithoutCachedPathLayerInterface buildingSteeringVisitor
Global UnitWaypointBehavior2__sinit% = 0
Global UnitWaypointBehavior2__sv_runningWaypointPathList% = 0
Function UnitWaypointBehavior2__sget_runningWaypointPathList%()
    UnitWaypointBehavior2__clinit()
    Return UnitWaypointBehavior2__sv_runningWaypointPathList
    Return 0
End Function
Function UnitWaypointBehavior2__sset_runningWaypointPathList%(v%)
    UnitWaypointBehavior2__clinit()
    UnitWaypointBehavior2__sv_runningWaypointPathList = v
    Return v
    Return 0
End Function
Global UnitWaypointBehavior2__sv_TARGET_DISTANCE% = 0
Function UnitWaypointBehavior2__sget_TARGET_DISTANCE%()
    UnitWaypointBehavior2__clinit()
    Return UnitWaypointBehavior2__sv_TARGET_DISTANCE
    Return 0
End Function
Function UnitWaypointBehavior2__sset_TARGET_DISTANCE%(v%)
    UnitWaypointBehavior2__clinit()
    UnitWaypointBehavior2__sv_TARGET_DISTANCE = v
    Return v
    Return 0
End Function
Global UnitWaypointBehavior2__sv_TARGET_LAYER% = 0
Function UnitWaypointBehavior2__sget_TARGET_LAYER%()
    UnitWaypointBehavior2__clinit()
    Return UnitWaypointBehavior2__sv_TARGET_LAYER
    Return 0
End Function
Function UnitWaypointBehavior2__sset_TARGET_LAYER%(v%)
    UnitWaypointBehavior2__clinit()
    UnitWaypointBehavior2__sv_TARGET_LAYER = v
    Return v
    Return 0
End Function
Function UnitWaypointBehavior2__clinit%()
    If (UnitWaypointBehavior2__sinit <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__sinit = 1
    UnitWaypointBehavior__clinit()
    UnitWaypointBehavior2__sv_runningWaypointPathList = BasicArrayListD__new_0()
    UnitWaypointBehavior2__sv_TARGET_DISTANCE = jr_str(jls_c0fd68abc4729a80)
    UnitWaypointBehavior2__sv_TARGET_LAYER = jr_str(jls_747ddd4bd612b147)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__initFields%(this%)
    UnitWaypointBehavior2__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__uset_unitWaypointStrings(this, UnitWaypointStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__uset_basicColorFactory(this, BasicColorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__uset_layerDistanceUtil(this, LayerDistanceUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__uset_pathFindingThreadPool(this, PathFindingThreadPool__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__uset_sensorRange(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__uset_closeRange(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__uset_nextUnvisitedPathGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__uset_afterNextUnvisitedPathGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__uset_targetWithoutCachedPathLayerInterface(this, CollidableDestroyableDamageableLayer__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__uset_buildingSteeringVisitor(this, BuildingSteeringVisitor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__init_2%(this%, p_ownerAdvancedRTSGameLayer%, p_fakeWaypoint%)
    Local l_ownerAdvancedRTSGameLayer%, l_fakeWaypoint%, l_features%, jt_0%, jt_1%
    l_ownerAdvancedRTSGameLayer = p_ownerAdvancedRTSGameLayer
    l_fakeWaypoint = p_fakeWaypoint
    UnitWaypointBehavior__init_2(this, l_ownerAdvancedRTSGameLayer, l_fakeWaypoint)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__initFields(this)
    UnitWaypointBehavior2__uset_progressTimeDelayHelper(this, TimeDelayHelper__new_1(5000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__uset_wanderPathsList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    If (J2MEUtil__s_isHTML_0() <> 0) Then
        jt_0 = MultipassWaypointPathRunnable__new_0()
    Else
        jt_0 = WaypointPathRunnable__new_0()
    EndIf
    UnitWaypointBehavior2__uset_waypointPathRunnable(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__new_2%(p_ownerAdvancedRTSGameLayer%, p_fakeWaypoint%)
    Local this%
    UnitWaypointBehavior2__clinit()
    this = jnew(jcid_UnitWaypointBehavior2, jsize_UnitWaypointBehavior2)
    UnitWaypointBehavior2__init_2(this, p_ownerAdvancedRTSGameLayer, p_fakeWaypoint)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UnitWaypointBehavior2__m_initRange_1__pI%(this%, p_weaponRange%)
    Local l_weaponRange%
    l_weaponRange = p_weaponRange
    UnitWaypointBehavior__m_initRange_1__hI(this, l_weaponRange)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__uset_closeRange(this, l_weaponRange)
    UnitWaypointBehavior2__uset_sensorRange(this, (l_weaponRange * 4))
    jm_initRange_3__hUII(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), UnitWaypointBehavior2__uget_closeRange(this), UnitWaypointBehavior2__uget_sensorRange(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_getNextUnvisitedPathGeographicMapCellPosition_0%(this%)
    Return UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition(this)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_isRunning_0%(this%)
    If (jm_isRunning_0(UnitWaypointBehavior2__uget_waypointPathRunnable(this)) <> 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_processTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    If (jm_isRunning_0(UnitWaypointBehavior2__uget_waypointPathRunnable(this)) <> 0) Then
        If (UnitWaypointBehavior2__uget_waypointPathsListP(this) <> UnitWaypointBehavior2__sget_runningWaypointPathList()) Then
            jm_setRunning_1__hZ(UnitWaypointBehavior2__uget_waypointPathRunnable(this), 0)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (UnitWaypointBehavior2__uget_waitingOnTargetPath(this) <> 0) Then
                jm_setTargetPath_0(this)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            ElseIf (UnitWaypointBehavior2__uget_waitingOnWaypointPath(this) <> 0) Then
                jm_setWaypointPath_1__hO__xAdvancedRTSGameLayer(this, jm_getTargetLayer_0(UnitWaypointBehavior2__uget_waypointPathRunnable(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                jthrow(Exception__new_1(jr_str(jls_bbae00c43ef3f8f9)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            Return 0
        EndIf
    EndIf
    jm_processTargetList_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isRunning_0(UnitWaypointBehavior2__uget_waypointPathRunnable(this)) = 0) Then
        jm_processWaypoint_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        Return 0
    EndIf
    If (jm_isRunning_0(UnitWaypointBehavior2__uget_waypointPathRunnable(this)) = 0) Then
        jm_processTargeting_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        Return 0
    EndIf
    If (jm_isRunning_0(UnitWaypointBehavior2__uget_waypointPathRunnable(this)) = 0) Then
        jm_teleportIfNoProgress_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_onEnemyMovement_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%, l_anotherTargetDistance%
    l_layerInterface = p_layerInterface
    l_anotherTargetDistance = jm_getDistance_2__hUO(UnitWaypointBehavior2__uget_layerDistanceUtil(this), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_layerInterface = UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this)) Then
        jm_setCurrentTargetDistance_1__hI(this, l_anotherTargetDistance)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_processPossibleTarget_2__hOI__xAdvancedRTSGameLayer_int(this, l_layerInterface, l_anotherTargetDistance)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_processPossibleTarget_2__pOI%(this%, p_layerInterface%, p_anotherTargetDistance%)
    Local l_layerInterface%, l_anotherTargetDistance%, l_isShorterThanCurrentTargetDistance%
    Local jt_0%, l_isCurrentTargetDestroyed%, jt_1%
    l_layerInterface = p_layerInterface
    l_anotherTargetDistance = p_anotherTargetDistance
    l_isShorterThanCurrentTargetDistance = (jm_getCurrentTargetDistance_0(this) > l_anotherTargetDistance)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this) <> CollidableDestroyableDamageableLayer__s_getNullInstance_0())
    If jt_0 Then
        jt_0 = (jm_isDestroyed_0(UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this)) <> 0)
    EndIf
    l_isCurrentTargetDestroyed = jt_0
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_processPossibleTarget_6__hUOOIZZ(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), this, l_layerInterface, l_anotherTargetDistance, l_isShorterThanCurrentTargetDistance, l_isCurrentTargetDestroyed)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = (jm_isWaypointListEmptyOrOnlyTargets_0(this) <> 0)
    If jt_1 Then
        jt_1 = (jm_isInSensorRange_2__hOI__xAdvancedRTSGameLayer_int(this, l_layerInterface, l_anotherTargetDistance) <> 0)
    EndIf
    If (jt_1 And (((l_isShorterThanCurrentTargetDistance <> 0) Or (l_isCurrentTargetDestroyed <> 0)))) Then
        jm_processSetTarget_4__hUOOI(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), this, l_layerInterface, l_anotherTargetDistance)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setTarget_2__hOI__xAdvancedRTSGameLayer_int(this, l_layerInterface, l_anotherTargetDistance)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf ((jm_isCloseRange_2__hOI__xAdvancedRTSGameLayer_int(this, l_layerInterface, l_anotherTargetDistance) <> 0) And (((l_isShorterThanCurrentTargetDistance <> 0) Or (l_isCurrentTargetDestroyed <> 0)))) Then
        jm_processPossibleTargetCloser_4__hUOOI(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), this, l_layerInterface, l_anotherTargetDistance)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setTarget_2__hOI__xAdvancedRTSGameLayer_int(this, l_layerInterface, l_anotherTargetDistance)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_teleportIfNoProgress_0%(this%)
    Local jt_0%, jt_1%, l_geographicMapCellPosition%
    jt_0 = (jm_isTrackingWaypoint_0(this) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_isDestroyed_0(jm_getParentLayer_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this))) <> 0)
    EndIf
    If jt_0 Then
        jt_1 = (jm_isTimeTNT_0(UnitWaypointBehavior2__uget_progressTimeDelayHelper(this)) <> 0)
        If jt_1 Then
            jt_1 = (UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition(this) <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
        EndIf
        If jt_1 Then
            jm_teleportTo_1__hO(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jm_isTimeTNT_0(jm_getCompleteTimeDelayHelper_0(this)) <> 0) Then
            l_geographicMapCellPosition = jm_get_1__hI(jm_getTracked_0(UnitWaypointBehavior2__uget_currentGeographicMapCellHistoryP(this)), (jm_getSize_0(UnitWaypointBehavior2__uget_currentGeographicMapCellHistoryP(this)) - 1))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_teleportTo_1__hO__xGeographicMapCellPosition(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), l_geographicMapCellPosition)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_setTarget_2__pOI%(this%, p_layerInterface%, p_anotherTargetDistance%)
    Local l_layerInterface%, l_anotherTargetDistance%, jt_0%, l_geographicMapCellPosition%, l_pathFindingLayerInterface%
    Local l_waypoint%, l_list%
    l_layerInterface = p_layerInterface
    l_anotherTargetDistance = p_anotherTargetDistance
    jm_setTarget_4__hUOOI(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), this, l_layerInterface, l_anotherTargetDistance)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_2__hSU(jm_getCaptionAnimationHelper_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), jgetf_TARGET(UnitWaypointBehavior2__uget_unitWaypointStrings(this)), jgetf_GREEN(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLoad_1__hI(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCurrentTargetDistance_1__hI(this, l_anotherTargetDistance)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCurrentTargetLayerInterface_1__hO__xAdvancedRTSGameLayer(this, l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTrackingWaypoint_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(UnitWaypointBehavior2__uget_targetList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isCloseRange_2__hOI__xAdvancedRTSGameLayer_int(this, l_layerInterface, l_anotherTargetDistance) = 0)
    If jt_0 Then
        jt_0 = (jm_canInsertWaypoint_2__hIU(this, 0, UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this)) <> 0)
    EndIf
    If jt_0 Then
        l_geographicMapCellPosition = jm_getCurrentGeographicMapCellPosition_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_pathFindingLayerInterface = (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this))
        l_waypoint = jm_getWaypoint_0(jm_getWaypointBehavior_0(l_pathFindingLayerInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_list = jm_getPathsListFromCacheOnly_1__hO__xGeographicMapCellPosition(l_waypoint, l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setWaypointPathsList_1__hO__xBasicArrayList(this, l_list)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (UnitWaypointBehavior2__uget_waypointPathsListP(this) = 0) Then
            UnitWaypointBehavior2__uset_targetWithoutCachedPathLayerInterface(this, UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this))
        ElseIf (jm_size_0(UnitWaypointBehavior2__uget_waypointPathsListP(this)) <> 0) Then
            jm_setTargetPath_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_setTargetPath_0%(this%)
    If (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this) <> CollidableDestroyableDamageableLayer__s_getNullInstance_0()) Then
        If (jm_isDestroyed_0(UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this)) <> 0) Then
            jm_setTargetPath_1__hU(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_update_2__hSU(jm_getCaptionAnimationHelper_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), jgetf_KILL(UnitWaypointBehavior2__uget_unitWaypointStrings(this)), jgetf_ORANGE(UnitWaypointBehavior2__uget_basicColorFactory(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_clearTarget_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return 0
        EndIf
        If (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this) = jm_getTargetLayer_0(UnitWaypointBehavior2__uget_waypointPathRunnable(this))) Then
            jm_setTargetPathIgnoreNewPath_2__hUO(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_insertWaypoint_2__hIU(this, 0, UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setRandomGeographicMapCellHistory_1__hU(this, UnitWaypointBehavior2__uget_waypointPathsListP(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_setGeographicMapCellHistoryPath_1__pO%(this%, p_geographicMapCellPositionBasicArrayList%)
    Local l_geographicMapCellPositionBasicArrayList%
    l_geographicMapCellPositionBasicArrayList = p_geographicMapCellPositionBasicArrayList
    jm_setCurrentPathGeographicMapCellPosition_1__hU(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__uset_nextUnvisitedPathGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    UnitWaypointBehavior__m_setGeographicMapCellHistoryPath_1__hO__xBasicArrayList(this, l_geographicMapCellPositionBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_processWaypoint_0%(this%)
    Local l_size%, l_targetLayer%, l_geographicMapCellPosition%, jt_0%, l_oldWaypointLayer%
    Local jt_1%, l_list%
    l_size = jm_size_0(UnitWaypointBehavior2__uget_targetList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size > 0) Then
        l_targetLayer = jm_get_1__hI(UnitWaypointBehavior2__uget_targetList(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_processWaypoint_4__hUOOI(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), this, l_targetLayer, l_size)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isDestroyed_0(l_targetLayer) <> 0) Then
            jm_update_2__hSU(jm_getCaptionAnimationHelper_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), jgetf_WAYPOINT_DESTROYED_SHORT(UnitWaypointBehavior2__uget_unitWaypointStrings(this)), jgetf_YELLOW(UnitWaypointBehavior2__uget_basicColorFactory(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_removeWaypoint_2__hOS__xAdvancedRTSGameLayer_String(this, l_targetLayer, jgetf_WAYPOINT_DESTROYED(UnitWaypointBehavior2__uget_unitWaypointStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_geographicMapCellPosition = jm_getCurrentGeographicMapCellPosition_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_isTrackingWaypoint_0(this) <> 0) Then
                jm_processWaypointTracked_2__hUO(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), this)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                If (jm_visitIfAtMidPoint_1__hO__xGeographicMapCellPosition(this, l_geographicMapCellPosition) <> 0) Then
                    jm_processWaypointTrackedVisit_2__hUO(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), l_geographicMapCellPosition)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
                jt_0 = (jm_isAllVisited2_0(UnitWaypointBehavior2__uget_currentGeographicMapCellHistoryP(this)) <> 0)
                If jt_0 Then
                    jt_0 = (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this) <> CollidableDestroyableDamageableLayer__s_getNullInstance_0())
                EndIf
                If jt_0 Then
                    l_oldWaypointLayer = UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this)
                    jm_visit_1__hU(jm_getWaypoint_0(jm_getWaypointBehavior_0(l_oldWaypointLayer)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_update_2__hSU(jm_getCaptionAnimationHelper_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), jgetf_ALL_VISITED_SHORT(UnitWaypointBehavior2__uget_unitWaypointStrings(this)), jgetf_GREEN(UnitWaypointBehavior2__uget_basicColorFactory(this)))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_removeWaypoint_2__hOS__xAdvancedRTSGameLayer_String(this, UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this), jgetf_ALL_VISITED(UnitWaypointBehavior2__uget_unitWaypointStrings(this)))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
            Else
                jt_1 = (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this) = 0)
                If Not jt_1 Then
                    jt_1 = (UnitWaypointBehavior2__uget_waypointOverridesAttacking(this) <> 0)
                EndIf
                If jt_1 Then
                    l_list = jm_getPathsListFromCacheOnly_1__hO__xGeographicMapCellPosition(jm_getWaypoint_0(jm_getWaypointBehavior_0(l_targetLayer)), l_geographicMapCellPosition)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_setWaypointPathsList_1__hO__xBasicArrayList(this, l_list)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    If (UnitWaypointBehavior2__uget_waypointPathsListP(this) = 0) Then
                        UnitWaypointBehavior2__uset_waitingOnWaypointPath(this, 1)
                        jm_update_2__hSU(jm_getCaptionAnimationHelper_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), jgetf_THINKING(UnitWaypointBehavior2__uget_unitWaypointStrings(this)), jgetf_GREEN(UnitWaypointBehavior2__uget_basicColorFactory(this)))
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                        jm_runWaypointPathTask_1__hO__xAdvancedRTSGameLayer(this, l_targetLayer)
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                        Return 0
                    EndIf
                    jm_setWaypointPath_1__hO__xAdvancedRTSGameLayer(this, l_targetLayer)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_wander_0%(this%)
    If (jm_isAllVisited2_0(UnitWaypointBehavior2__uget_currentGeographicMapCellHistoryP(this)) <> 0) Then
        jm_wander_1__hU(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_update_2__hSU(jm_getCaptionAnimationHelper_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), jgetf_WANDERING(UnitWaypointBehavior2__uget_unitWaypointStrings(this)), jgetf_RED(UnitWaypointBehavior2__uget_basicColorFactory(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_clear_0(UnitWaypointBehavior2__uget_wanderPathsList(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(UnitWaypointBehavior2__uget_wanderPathsList(this), jm_getSurroundingGeographicMapCellPositionList_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setRandomGeographicMapCellHistory_1__hO(this, UnitWaypointBehavior2__uget_wanderPathsList(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_visitIfAtMidPoint_1__hU(this, jm_getCurrentPathGeographicMapCellPosition_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateCurrentPathGeographicMapCellPosition_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_trackTo_1__hS(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), jgetf_NEXT_PATH_NODE(UnitWaypointBehavior2__uget_unitWaypointStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_visitIfAtMidPoint_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%, l_unitLayer%, jt_0%, l_point%, l_afterNextPoint%, l_beyondMidPoint%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_unitLayer = UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)
    jt_0 = (l_geographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If jt_0 Then
        jt_0 = (UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition(this) = l_geographicMapCellPosition)
    EndIf
    If jt_0 Then
        l_point = jm_getMidPoint_0(l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_afterNextPoint = jm_getMidPoint_0(UnitWaypointBehavior2__uget_afterNextUnvisitedPathGeographicMapCellPosition(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_beyondMidPoint = 1
        If (jm_getColumn_0(l_geographicMapCellPosition) = jm_getColumn_0(UnitWaypointBehavior2__uget_afterNextUnvisitedPathGeographicMapCellPosition(this))) Then
        ElseIf (jm_getX_0(l_point) < jm_getX_0(l_afterNextPoint)) Then
            If ((jm_getXP_0(l_unitLayer) + jm_getHalfWidth_0(l_unitLayer)) < jm_getX_0(l_point)) Then
                l_beyondMidPoint = 0
            EndIf
        Else
            If ((jm_getXP_0(l_unitLayer) + jm_getHalfWidth_0(l_unitLayer)) > jm_getX_0(l_point)) Then
                l_beyondMidPoint = 0
            EndIf
        EndIf
        If (jm_getRow_0(l_geographicMapCellPosition) = jm_getRow_0(UnitWaypointBehavior2__uget_afterNextUnvisitedPathGeographicMapCellPosition(this))) Then
        ElseIf (jm_getY_0(l_point) < jm_getY_0(l_afterNextPoint)) Then
            If ((jm_getYP_0(l_unitLayer) + jm_getHalfHeight_0(l_unitLayer)) < jm_getY_0(l_point)) Then
                l_beyondMidPoint = 0
            EndIf
        Else
            If ((jm_getYP_0(l_unitLayer) + jm_getHalfHeight_0(l_unitLayer)) > jm_getY_0(l_point)) Then
                l_beyondMidPoint = 0
            EndIf
        EndIf
        If (l_beyondMidPoint <> 0) Then
            Return jm_visit_1__hO__xGeographicMapCellPosition(UnitWaypointBehavior2__uget_currentGeographicMapCellHistoryP(this), l_geographicMapCellPosition)
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_processTargetList_0%(this%)
    Local l_index%, jfirst_N88529%, l_layerInterface%
    UnitWaypointBehavior2__uset_targetWithoutCachedPathLayerInterface(this, CollidableDestroyableDamageableLayer__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jm_size_0(jm_getPossibleTargetList_0(this)) - 1)
    jfirst_N88529 = 1
    Repeat
        If (Not jfirst_N88529) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N88529 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_layerInterface = jm_get_1__hI(jm_getPossibleTargetList_0(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isDestroyed_0(l_layerInterface) <> 0) Then
            jm_remove_1__hO__xAdvancedRTSGameLayer(jm_getPossibleTargetList_0(this), l_layerInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_onEnemyMovement_1__hO__xAdvancedRTSGameLayer(this, l_layerInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (UnitWaypointBehavior2__uget_targetWithoutCachedPathLayerInterface(this) <> CollidableDestroyableDamageableLayer__s_getNullInstance_0()) Then
        UnitWaypointBehavior2__uset_waitingOnTargetPath(this, 1)
        jm_update_2__hSU(jm_getCaptionAnimationHelper_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), jgetf_THINKING_ABOUT_TARGET(UnitWaypointBehavior2__uget_unitWaypointStrings(this)), jgetf_GREEN(UnitWaypointBehavior2__uget_basicColorFactory(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_runWaypointPathTask_1__hO__xAdvancedRTSGameLayer(this, UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_clear_0(jm_getPossibleTargetList_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_processTargeting_0%(this%)
    Local jt_0%, jt_1%, l_dx%, l_dy%, l_point%
    jt_1 = (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this) <> CollidableDestroyableDamageableLayer__s_getNullInstance_0())
    If jt_1 Then
        jt_0 = (jm_isInSensorRange_2__hUI(this, UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this), jm_getCurrentTargetDistance_0(this)) <> 0)
        If Not jt_0 Then
            jt_0 = (jm_isTrackingWaypoint_0(this) <> 0)
        EndIf
        jt_1 = (jt_0)
    EndIf
    If jt_1 Then
        If (jm_isDestroyed_0(UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this)) <> 0) Then
            jm_targetDestroyed_1__hU(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_update_2__hSU(jm_getCaptionAnimationHelper_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), jgetf_KILL(UnitWaypointBehavior2__uget_unitWaypointStrings(this)), jgetf_ORANGE(UnitWaypointBehavior2__uget_basicColorFactory(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_clearTarget_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return 0
        EndIf
        l_dx = 0
        l_dy = 0
        If (jm_isTrackingWaypoint_0(this) <> 0) Then
            jm_updateCurrentPathGeographicMapCellPosition_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_point = jm_getMidPoint_0(UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_dx = ((jm_getXP_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)) + jm_getHalfWidth_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this))) - jm_getX_0(l_point))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_dy = ((jm_getYP_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)) + jm_getHalfHeight_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this))) - jm_getY_0(l_point))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_processTargeting_3__hUII(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), l_dx, l_dy)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_processTargetingNonWayPoint_3__hUII(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), l_dx, l_dy)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_dx = (((jm_getXP_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)) + jm_getHalfWidth_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)))) - ((jm_getXP_0(UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this)) + jm_getHalfWidth_0(UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this)))))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_dy = (((jm_getYP_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)) + jm_getHalfHeight_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)))) - ((jm_getYP_0(UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this)) + jm_getHalfHeight_0(UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this)))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_trackToDXY_2__hII(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), l_dx, l_dy)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        If (jm_isDestroyed_0(jm_getParentLayer_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this))) <> 0) Then
            jm_wander_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            If (jgetf_showMoreCaptionStates(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)) <> 0) Then
                jm_update_2__hSU(jm_getCaptionAnimationHelper_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), jgetf_STOP(UnitWaypointBehavior2__uget_unitWaypointStrings(this)), jgetf_YELLOW(UnitWaypointBehavior2__uget_basicColorFactory(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            jm_allStop_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_updateCurrentPathGeographicMapCellPosition_0%(this%)
    jm_setLastPathGeographicMapCellPosition_1__hU(this, jm_getCurrentPathGeographicMapCellPosition_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCurrentPathGeographicMapCellPosition_1__hO(this, UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__uset_nextUnvisitedPathGeographicMapCellPosition(this, jm_getFirstUnvisited_0(UnitWaypointBehavior2__uget_currentGeographicMapCellHistoryP(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointBehavior2__uset_afterNextUnvisitedPathGeographicMapCellPosition(this, jm_getAfterIfNotLast_1__hO(UnitWaypointBehavior2__uget_currentGeographicMapCellHistoryP(this), UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getCurrentPathGeographicMapCellPosition_0(this) <> UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition(this)) Then
        jm_setStartTimeTNT_0(UnitWaypointBehavior2__uget_progressTimeDelayHelper(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_setWaypointPath_1__pO%(this%, p_waypointLayer%)
    Local l_waypointLayer%, l_MAX%
    l_waypointLayer = p_waypointLayer
    If (jm_size_0(UnitWaypointBehavior2__uget_waypointPathsListP(this)) <> 0) Then
        jm_setCurrentTargetLayerInterface_1__hO__xAdvancedRTSGameLayer(this, l_waypointLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_MAX = Integer__sget_MAX_VALUE()
        jm_setCurrentTargetDistance_1__hI(this, l_MAX)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setRandomGeographicMapCellHistory_1__hU(this, UnitWaypointBehavior2__uget_waypointPathsListP(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_visit_1__hU(jm_getWaypoint_0(jm_getWaypointBehavior_0(l_waypointLayer)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_update_2__hSU(jm_getCaptionAnimationHelper_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), jgetf_ALREADY_THERE_SHORT(UnitWaypointBehavior2__uget_unitWaypointStrings(this)), jgetf_YELLOW(UnitWaypointBehavior2__uget_basicColorFactory(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_removeWaypoint_2__hOS__xAdvancedRTSGameLayer_String(this, l_waypointLayer, jgetf_ALREADY_THERE(UnitWaypointBehavior2__uget_unitWaypointStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_runWaypointPathTask_1__pO%(this%, p_waypointLayer%)
    Local l_waypointLayer%
    l_waypointLayer = p_waypointLayer
    jm_setWaypointPathsList_1__hO(this, UnitWaypointBehavior2__sget_runningWaypointPathList())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isRunning_0(UnitWaypointBehavior2__uget_waypointPathRunnable(this)) <> 0) Then
        jthrow(Exception__new_1(jr_str(jls_e2e492a3ba733437)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setRunning_1__hZ(UnitWaypointBehavior2__uget_waypointPathRunnable(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUnitLayer_1__hU(UnitWaypointBehavior2__uget_waypointPathRunnable(this), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTargetLayer_1__hO__xAdvancedRTSGameLayer(UnitWaypointBehavior2__uget_waypointPathRunnable(this), l_waypointLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_runTask_1__hO(UnitWaypointBehavior2__uget_pathFindingThreadPool(this), UnitWaypointBehavior2__uget_waypointPathRunnable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_removeWaypoint_2__pOS%(this%, p_waypointLayer%, p_reason%)
    Local l_waypointLayer%, l_reason%
    l_waypointLayer = p_waypointLayer
    l_reason = p_reason
    jm_removeWaypoint_4__hUOOS(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), this, l_waypointLayer, l_reason)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_remove_1__hO__xRTSLayer(UnitWaypointBehavior2__uget_targetList(this), l_waypointLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeWaypointList_3__hUOU(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), this, UnitWaypointBehavior2__uget_targetList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this) = l_waypointLayer) Then
        jm_removeWaypointClear_1__hU(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_clearTarget_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_clearTarget_0%(this%)
    Local l_MAX%
    jm_clearTarget_1__hU(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCurrentTargetLayerInterface_1__hU(this, CollidableDestroyableDamageableLayer__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTrackingWaypoint_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_MAX = Integer__sget_MAX_VALUE()
    jm_setCurrentTargetDistance_1__hI(this, l_MAX)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hU(TrackingEventHandler__s_getInstance_0(), jm_getTrackingEvent_0(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_isWaypointListEmptyOrOnlyTargets_0%(this%)
    Local l_list%, l_index%, jfirst_N91949%, l_layerInterface%
    l_list = UnitWaypointBehavior2__uget_targetList(this)
    If (jm_size_0(l_list) = 0) Then
        Return 1
    EndIf
    l_index = (jm_size_0(l_list) - 1)
    jfirst_N91949 = 1
    Repeat
        If (Not jfirst_N91949) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N91949 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_layerInterface = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isWaypointListEmptyOrOnlyTargets_0(l_layerInterface) <> 0) Then
            Return 0
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_isCloseRange_2__pOI%(this%, p_layerInterface%, p_targetDistance%)
    Local l_layerInterface%, l_targetDistance%
    l_layerInterface = p_layerInterface
    l_targetDistance = p_targetDistance
    Return (l_targetDistance < (UnitWaypointBehavior2__uget_closeRange(this) + jm_getHalfHeight_0(l_layerInterface)))
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_isInSensorRange_2__pOI%(this%, p_layerInterface%, p_targetDistance%)
    Local l_layerInterface%, l_targetDistance%
    l_layerInterface = p_layerInterface
    l_targetDistance = p_targetDistance
    Return (l_targetDistance < (UnitWaypointBehavior2__uget_sensorRange(this) + jm_getHalfHeight_0(l_layerInterface)))
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_getCurrentTargetingStateString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this) <> CollidableDestroyableDamageableLayer__s_getNullInstance_0()) Then
        jm_append_1__hS(l_stringBuffer, UnitWaypointBehavior2__sget_TARGET_LAYER())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_SPACE(UnitWaypointBehavior2__uget_commonSeps(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_8d002072094958c2))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, UnitWaypointBehavior2__sget_TARGET_DISTANCE())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_SPACE(UnitWaypointBehavior2__uget_commonSeps(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jm_getCurrentTargetDistance_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_addWaypointFromUser_1__pO%(this%, p_advancedRTSGameLayer%)
    Local l_advancedRTSGameLayer%
    l_advancedRTSGameLayer = p_advancedRTSGameLayer
    If (jm_isDestroyed_0(l_advancedRTSGameLayer) <> 0) Then
        jthrow(Exception__new_1(jr_concat(jr_str(jls_b33a252d9cbb67c0), jr_strOf(l_advancedRTSGameLayer))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_addWaypointFromUser_2__hUO(jgetf_waypoint2LogHelperP(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this)), UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), l_advancedRTSGameLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(UnitWaypointBehavior2__uget_targetList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xAdvancedRTSGameLayer(UnitWaypointBehavior2__uget_targetList(this), l_advancedRTSGameLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clearTarget_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_addBuildingChase_2__pOO%(this%, p_allbinaryLayer%, p_cellPosition%)
    Local l_allbinaryLayer%, l_cellPosition%
    l_allbinaryLayer = p_allbinaryLayer
    l_cellPosition = p_cellPosition
    If (jm_contains_1__hO__xAllBinaryLayer(jm_getList_0(UnitWaypointBehavior2__uget_buildingSteeringVisitor(this)), l_allbinaryLayer) = 0) Then
        jm_add_1__hO__xAllBinaryLayer(jm_getList_0(UnitWaypointBehavior2__uget_buildingSteeringVisitor(this)), l_allbinaryLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO__xGeographicMapCellPosition(jm_getPositionList_0(UnitWaypointBehavior2__uget_buildingSteeringVisitor(this)), l_cellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_contains_1__hO(jm_getSteeringVisitorList_0(this), UnitWaypointBehavior2__uget_buildingSteeringVisitor(this)) = 0) Then
        jm_add_1__hO(jm_getSteeringVisitorList_0(this), UnitWaypointBehavior2__uget_buildingSteeringVisitor(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointBehavior2__m_buildingChase_2__pOO%(this%, p_allbinaryLayer%, p_cellPosition%)
    Local l_allbinaryLayer%, l_cellPosition%
    l_allbinaryLayer = p_allbinaryLayer
    l_cellPosition = p_cellPosition
    Return jm_buildingChase_2__hOO__xAllBinaryLayer_GeographicMapCellPosition(UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer(this), l_allbinaryLayer, l_cellPosition)
    Return 0
    Return 0
End Function
; jclass BuildingSteeringVisitor extends SteeringVisitor
; jfield BuildingSteeringVisitor jouter positionList
; jouter BuildingSteeringVisitor UnitWaypointBehavior2
Global BuildingSteeringVisitor__sinit% = 0
Function BuildingSteeringVisitor__clinit%()
    If (BuildingSteeringVisitor__sinit <> 0) Then
        Return 0
    EndIf
    BuildingSteeringVisitor__sinit = 1
    SteeringVisitor__clinit()
    Return 0
    Return 0
End Function
Function BuildingSteeringVisitor__initFields%(this%)
    BuildingSteeringVisitor__uset_positionList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingSteeringVisitor__init_1%(this%, p_jouter%)
    BuildingSteeringVisitor__uset_jouter(this, p_jouter)
    SteeringVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BuildingSteeringVisitor__initFields(this)
    Return 0
End Function
Function BuildingSteeringVisitor__new_1%(p_jouter%)
    Local this%
    BuildingSteeringVisitor__clinit()
    this = jnew(jcid_BuildingSteeringVisitor, jsize_BuildingSteeringVisitor)
    BuildingSteeringVisitor__init_1(this, p_jouter)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BuildingSteeringVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%, l_logUtil%, l_allbinaryLayer%, l_cellPosition%, l_clear%, jt_0%, l_e%
    Local l_commonStrings%
    l_anyType = p_anyType
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        If (jm_size_0(jm_getList_0(this)) > 0) Then
            l_allbinaryLayer = jm_get_1__hI(jm_getList_0(this), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_cellPosition = jm_get_1__hI(jm_getPositionList_0(this), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_clear = jm_buildingChase_2__hOO__xAllBinaryLayer_GeographicMapCellPosition(BuildingSteeringVisitor__uget_jouter(this), l_allbinaryLayer, l_cellPosition)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_clear <> 0) Then
                jm_clear_0(jm_getList_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_clear_0(BuildingSteeringVisitor__uget_positionList(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
            EndIf
            Return jgetf_FALSE(BooleanFactory__s_getInstance_0())
        EndIf
        Return jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_9de70f6546b2452f), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingSteeringVisitor__m_getPositionList_0%(this%)
    Return BuildingSteeringVisitor__uget_positionList(this)
    Return 0
    Return 0
End Function
; jstr jls_747ddd4bd612b147 "Target Layer"
; jstr jls_8d002072094958c2 " with "
; jstr jls_9de70f6546b2452f "visit"
; jstr jls_b33a252d9cbb67c0 "Trying to add a dead: "
; jstr jls_bbae00c43ef3f8f9 "Should not happen"
; jstr jls_c0fd68abc4729a80 "Target Distance"
; jstr jls_e2e492a3ba733437 "Should never be running here"

