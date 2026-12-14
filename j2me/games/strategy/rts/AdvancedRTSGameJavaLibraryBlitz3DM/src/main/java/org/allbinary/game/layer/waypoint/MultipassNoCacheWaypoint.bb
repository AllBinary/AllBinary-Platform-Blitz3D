; jpackage org.allbinary.game.layer.waypoint
; jclass MultipassNoCacheWaypoint extends WaypointBase implements BuildingEventListenerInterface
; jfield MultipassNoCacheWaypoint logUtil ownerLayer
Global MultipassNoCacheWaypoint__sinit% = 0
Function MultipassNoCacheWaypoint__clinit%()
    If (MultipassNoCacheWaypoint__sinit <> 0) Then
        Return 0
    EndIf
    MultipassNoCacheWaypoint__sinit = 1
    WaypointBase__clinit()
    Return 0
    Return 0
End Function
Function MultipassNoCacheWaypoint__initFields%(this%)
    MultipassNoCacheWaypoint__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipassNoCacheWaypoint__init_2%(this%, p_ownerLayer%, p_sound%)
    Local l_ownerLayer%, l_sound%
    l_ownerLayer = p_ownerLayer
    l_sound = p_sound
    WaypointBase__init_1(this, l_sound)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassNoCacheWaypoint__initFields(this)
    MultipassNoCacheWaypoint__uset_ownerLayer(this, l_ownerLayer)
    Return 0
    Return 0
End Function
Function MultipassNoCacheWaypoint__new_2%(p_ownerLayer%, p_sound%)
    Local this%
    MultipassNoCacheWaypoint__clinit()
    this = jnew(jcid_MultipassNoCacheWaypoint, jsize_MultipassNoCacheWaypoint)
    MultipassNoCacheWaypoint__init_2(this, p_ownerLayer, p_sound)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultipassNoCacheWaypoint__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    WaypointBase__m_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager(this, l_allBinaryGameLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipassNoCacheWaypoint__m_releaseCachedPaths_0%(this%)
    Return 0
    Return 0
End Function
Function MultipassNoCacheWaypoint__m_getPathFindingInfo_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%, l_startGeographicMapCellPosition%, l_endGeographicMapCellPosition%
    Local l_geographicMapCompositeInterface%, l_geographicMapInterface%, l_raceTrackGeographicMap%
    Local l_raceTrackGeographicMapCellTypeFactory%, l_customMapGenerator%, l_customMapArray%
    Local l_pathFindingInfo%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_startGeographicMapCellPosition = l_geographicMapCellPosition
    l_endGeographicMapCellPosition = jm_getEndGeographicMapCellPosition_1__hO__xGeographicMapCellPosition(this, l_startGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_endGeographicMapCellPosition = 0) Then
        Return PathFindingInfo__sget_NULL_PATH_FINDING_INFO()
    EndIf
    If (l_startGeographicMapCellPosition = l_endGeographicMapCellPosition) Then
        If (jm_shouldHandleStartSameAsEnd_0(MultipassNoCacheWaypoint__uget_ownerLayer(this)) <> 0) Then
            Return PathFindingInfo__sget_NULL_PATH_FINDING_INFO()
        Else
            jthrow(Exception__new_1(jr_concat(jr_str(jls_d7cff53032de042d), jr_strOf(l_endGeographicMapCellPosition))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    l_geographicMapCompositeInterface = MultipassNoCacheWaypoint__uget_allBinaryGameLayerManagerP(this)
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_raceTrackGeographicMap = l_geographicMapInterface
    l_raceTrackGeographicMapCellTypeFactory = jm_getGeographicMapCellTypeFactory_0(l_raceTrackGeographicMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_customMapGenerator = jm_getCustomMapGenerator_0(l_raceTrackGeographicMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_copyMapIntoCustomMap_0(l_customMapGenerator)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_customMapArray = jm_getCustomMapArray_0(l_customMapGenerator)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_customMapArray, jm_getRow_0(l_startGeographicMapCellPosition)), jm_getColumn_0(l_startGeographicMapCellPosition), jm_getStartType_0(l_raceTrackGeographicMapCellTypeFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(jr_aget(l_customMapArray, jm_getRow_0(l_endGeographicMapCellPosition)), jm_getColumn_0(l_endGeographicMapCellPosition), jm_getEndType_0(l_raceTrackGeographicMapCellTypeFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathFindingInfo = jm_getInstancePathFindingInfo_2__hOA(PathFindingInfoFactory__s_getInstance_0(), l_raceTrackGeographicMap, l_customMapArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_pathFindingInfo
    Return 0
    Return 0
End Function
Function MultipassNoCacheWaypoint__m_getPathsList_3__pOOO%(this%, p_geographicMapCellPosition%, p_pathFindingInfo%, p_multipassState%)
    Local l_geographicMapCellPosition%, l_pathFindingInfo%, l_multipassState%, l_geographicMapCompositeInterface%
    Local l_geographicMapInterface%, l_list%, jt_0%, jt_1%, l_e%, l_commonStrings%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_pathFindingInfo = p_pathFindingInfo
    l_multipassState = p_multipassState
    Repeat
        If (l_pathFindingInfo = 0) Then
            jm_putF_3__hSOS(MultipassNoCacheWaypoint__uget_logUtil(this), jr_concat(jr_str(jls_4b47252846e8d8f6), jr_strOf(l_pathFindingInfo)), this, jr_str(jls_dd92c206525e9202))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0())
        EndIf
        l_geographicMapCompositeInterface = MultipassNoCacheWaypoint__uget_allBinaryGameLayerManagerP(this)
        l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = jm_createN_4__hOOIO__xBasicGeographicMap_PathFindingInfo_int_MultipassState(PathGenerator__s_getInstance_0(), l_geographicMapInterface, l_pathFindingInfo, 2, l_multipassState)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_list <> 0)
        If jt_0 Then
            jt_0 = (l_list <> jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
        EndIf
        If jt_0 Then
            If (jm_size_0(l_list) < 1) Then
                jthrow(Exception__new_1(jr_str(jls_530350287d659947)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return l_list
        EndIf
        Return jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0())
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(MultipassNoCacheWaypoint__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_dd92c206525e9202), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipassNoCacheWaypoint__m_getEndGeographicMapCellPosition_1__pO%(this%, p_startGeographicMapCellPosition%)
    Local l_startGeographicMapCellPosition%, l_endList%, l_endGeographicMapCellPosition%, l_index%
    Local jfirst_N82027%
    l_startGeographicMapCellPosition = p_startGeographicMapCellPosition
    l_endList = jm_getEndGeographicMapCellPositionList_0(MultipassNoCacheWaypoint__uget_ownerLayer(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_endGeographicMapCellPosition = jm_getRandom_1__hO__xBasicArrayList(BasicArrayListUtil__s_getInstance_0(), l_endList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_startGeographicMapCellPosition = l_endGeographicMapCellPosition) Then
        l_index = (jm_size_0(l_endList) - 1)
        jfirst_N82027 = 1
        Repeat
            If (Not jfirst_N82027) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N82027 = 0
            If (Not (l_index >= 0)) Then
                Exit
            EndIf
            l_endGeographicMapCellPosition = jm_get_1__hI(l_endList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_startGeographicMapCellPosition <> l_endGeographicMapCellPosition) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_endGeographicMapCellPosition
    Return 0
    Return 0
End Function
Function MultipassNoCacheWaypoint__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipassNoCacheWaypoint__m_onBuildingEvent_1__pO%(this%, p_event%)
    Local l_event%
    l_event = p_event
    Return 0
    Return 0
End Function
Function MultipassNoCacheWaypoint__m_reset_0%(this%)
    jm_clear_0(jm_getConnectedWaypointList_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipassNoCacheWaypoint__m_visit_1__pO%(this%, p_unitLayer%)
    Local l_unitLayer%, l_size%, l_unitWaypointBehavior%, l_rtsLayer%
    l_unitLayer = p_unitLayer
    If (jr_aget(jm_getGroupInterface_0(l_unitLayer), 0) <> jr_aget(jm_getGroupInterface_0(MultipassNoCacheWaypoint__uget_ownerLayer(this)), 0)) Then
        Return 0
    EndIf
    l_size = jm_size_0(jm_getConnectedWaypointList_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size > 0) Then
        l_unitWaypointBehavior = jm_getWaypointBehavior_0(l_unitLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
        While (jm_size_0(jm_getConnectedWaypointList_0(this)) > 0)
            l_rtsLayer = jm_get_1__hI(jm_getConnectedWaypointList_0(this), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isDestroyed_0(l_rtsLayer) <> 0) Then
                jm_remove_1__hO__xCollidableDestroyableDamageableLayer(jm_getConnectedWaypointList_0(this), l_rtsLayer)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_handleCost_1__hO(l_unitLayer, MultipassNoCacheWaypoint__uget_ownerLayer(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_insertWaypoint_2__hIO__xint_CollidableDestroyableDamageableLayer(l_unitWaypointBehavior, 0, l_rtsLayer)
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_4b47252846e8d8f6 "pathFindingInfo: "
; jstr jls_530350287d659947 "Path may have been cleared by clearing caching"
; jstr jls_d7cff53032de042d "Start should not be End: "
; jstr jls_dd92c206525e9202 "getPathsList"

