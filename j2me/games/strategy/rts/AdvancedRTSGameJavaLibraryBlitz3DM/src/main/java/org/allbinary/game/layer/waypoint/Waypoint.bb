; jpackage org.allbinary.game.layer.waypoint
; jclass Waypoint extends WaypointBase implements BuildingEventListenerInterface
; jfield Waypoint logUtil basicArrayListUtil ownerLayer endList paths
Global Waypoint__sinit% = 0
Function Waypoint__clinit%()
    If (Waypoint__sinit <> 0) Then
        Return 0
    EndIf
    Waypoint__sinit = 1
    WaypointBase__clinit()
    Return 0
    Return 0
End Function
Function Waypoint__initFields%(this%)
    Waypoint__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint__uset_basicArrayListUtil(this, BasicArrayListUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint__uset_endList(this, jm_getImmutableInstance_0(Waypoint__uget_basicArrayListUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint__uset_paths(this, jgetf_NULL_ARRAY_OF_ARRAY(Waypoint__uget_basicArrayListUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint__init_2%(this%, p_ownerLayer%, p_sound%)
    Local l_ownerLayer%, l_sound%
    l_ownerLayer = p_ownerLayer
    l_sound = p_sound
    WaypointBase__init_1(this, l_sound)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint__initFields(this)
    Waypoint__uset_ownerLayer(this, l_ownerLayer)
    Return 0
    Return 0
End Function
Function Waypoint__new_2%(p_ownerLayer%, p_sound%)
    Local this%
    Waypoint__clinit()
    this = jnew(jcid_Waypoint, jsize_Waypoint)
    Waypoint__init_2(this, p_ownerLayer, p_sound)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Waypoint__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%, l_geographicMapCompositeInterface%, l_geographicMapInterface%
    Local l_tiledLayer%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    WaypointBase__m_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager(this, l_allBinaryGameLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCompositeInterface = l_allBinaryGameLayerManager
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (Waypoint__uget_paths(this) <> jgetf_NULL_ARRAY_OF_ARRAY(Waypoint__uget_basicArrayListUtil(this))) Then
        jthrow(RuntimeException__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Waypoint__uset_endList(this, jm_getEndGeographicMapCellPositionList_0(Waypoint__uget_ownerLayer(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint__uset_paths(this, jr_newArray2(jm_getColumns_0(l_tiledLayer), jm_getRows_0(l_tiledLayer)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clearPaths_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint__m_releaseCachedPaths_0%(this%)
    Local l_columnIndex%, jfirst_N80677%, l_rowIndex%, jfirst_N80685%, l_pathsList%
    l_columnIndex = jr_alen(Waypoint__uget_paths(this))
    jfirst_N80677 = 1
    Repeat
        jfirst_N80677 = 0
        l_columnIndex = l_columnIndex - 1
        If (Not (l_columnIndex >= 0)) Then
            Exit
        EndIf
        l_rowIndex = jr_alen(Waypoint__uget_paths(this))
        jfirst_N80685 = 1
        Repeat
            jfirst_N80685 = 0
            l_rowIndex = l_rowIndex - 1
            If (Not (l_rowIndex >= 0)) Then
                Exit
            EndIf
            l_pathsList = jr_aget(jr_aget(Waypoint__uget_paths(this), l_columnIndex), l_rowIndex)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_pathsList <> jm_getImmutableInstance_0(Waypoint__uget_basicArrayListUtil(this))) Then
                jm_release_1__hO__xBasicArrayList(BasicGeographicMapExtractedPathsCacheFactory__s_getInstance_0(), l_pathsList)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint__m_getPathsListFromCacheOnly_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    Return jr_aget(jr_aget(Waypoint__uget_paths(this), jm_getColumn_0(l_geographicMapCellPosition)), jm_getRow_0(l_geographicMapCellPosition))
    Return 0
    Return 0
End Function
Function Waypoint__m_getPathsListRunnable_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%, l_pathsList%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_pathsList = jr_aget(jr_aget(Waypoint__uget_paths(this), jm_getColumn_0(l_geographicMapCellPosition)), jm_getRow_0(l_geographicMapCellPosition))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_pathsList = jm_getImmutableInstance_0(Waypoint__uget_basicArrayListUtil(this))) Then
        l_pathsList = jm_createPaths_1__hO__xGeographicMapCellPosition(this, l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(jr_aget(Waypoint__uget_paths(this), jm_getColumn_0(l_geographicMapCellPosition)), jm_getRow_0(l_geographicMapCellPosition), l_pathsList)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_pathsList
    Return 0
    Return 0
End Function
Function Waypoint__m_getEndGeographicMapCellPosition_1__pO%(this%, p_startGeographicMapCellPosition%)
    Local l_startGeographicMapCellPosition%, l_endGeographicMapCellPosition%, l_index%, jfirst_N81555%
    l_startGeographicMapCellPosition = p_startGeographicMapCellPosition
    l_endGeographicMapCellPosition = jm_getRandom_1__hO(Waypoint__uget_basicArrayListUtil(this), Waypoint__uget_endList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_startGeographicMapCellPosition = l_endGeographicMapCellPosition) Then
        l_index = (jm_size_0(Waypoint__uget_endList(this)) - 1)
        jfirst_N81555 = 1
        Repeat
            If (Not jfirst_N81555) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N81555 = 0
            If (Not (l_index >= 0)) Then
                Exit
            EndIf
            l_endGeographicMapCellPosition = jm_get_1__hI(Waypoint__uget_endList(this), l_index)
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
Function Waypoint__m_createPaths_1__pO%(this%, p_startGeographicMapCellPosition%)
    Local l_startGeographicMapCellPosition%, l_endGeographicMapCellPosition%, l_geographicMapCompositeInterface%
    Local l_geographicMapInterface%, l_raceTrackGeographicMap%, l_raceTrackGeographicMapCellTypeFactory%
    Local l_customMapGenerator%, l_customMapArray%, l_pathFindingInfo%, l_list%
    l_startGeographicMapCellPosition = p_startGeographicMapCellPosition
    If (jm_size_0(Waypoint__uget_endList(this)) = 0) Then
        Return jm_getImmutableInstance_0(Waypoint__uget_basicArrayListUtil(this))
    EndIf
    l_endGeographicMapCellPosition = jm_getEndGeographicMapCellPosition_1__hO__xGeographicMapCellPosition(this, l_startGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_endGeographicMapCellPosition = 0) Then
        Return jm_getImmutableInstance_0(Waypoint__uget_basicArrayListUtil(this))
    EndIf
    If (l_startGeographicMapCellPosition = l_endGeographicMapCellPosition) Then
        If (jm_shouldHandleStartSameAsEnd_0(Waypoint__uget_ownerLayer(this)) <> 0) Then
            Return jm_getImmutableInstance_0(Waypoint__uget_basicArrayListUtil(this))
        Else
            jthrow(Exception__new_1(jr_concat(jr_str(jls_d7cff53032de042d), jr_strOfLong(jm_size_0(Waypoint__uget_endList(this))))))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    l_geographicMapCompositeInterface = Waypoint__uget_allBinaryGameLayerManagerP(this)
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
    l_list = jm_getInstanceNoCache_3__hOOI__xBasicGeographicMap_PathFindingInfo_int(PathGenerator__s_getInstance_0(), l_geographicMapInterface, l_pathFindingInfo, 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(l_list) < 1) Then
        jthrow(Exception__new_1(jr_str(jls_530350287d659947)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_list
    Return 0
    Return 0
End Function
Function Waypoint__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint__m_onBuildingEvent_1__pO%(this%, p_event%)
    Local l_event%
    l_event = p_event
    jm_clearPaths_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint__m_clearPaths_0%(this%)
    Local l_columnIndex%, jfirst_N83176%, l_rowIndex%, jfirst_N83184%
    l_columnIndex = jr_alen(Waypoint__uget_paths(this))
    jfirst_N83176 = 1
    Repeat
        jfirst_N83176 = 0
        l_columnIndex = l_columnIndex - 1
        If (Not (l_columnIndex >= 0)) Then
            Exit
        EndIf
        l_rowIndex = jr_alen(Waypoint__uget_paths(this))
        jfirst_N83184 = 1
        Repeat
            jfirst_N83184 = 0
            l_rowIndex = l_rowIndex - 1
            If (Not (l_rowIndex >= 0)) Then
                Exit
            EndIf
            jr_aset(jr_aget(Waypoint__uget_paths(this), l_columnIndex), l_rowIndex, jm_getImmutableInstance_0(Waypoint__uget_basicArrayListUtil(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint__m_reset_0%(this%)
    jm_clear_0(jm_getConnectedWaypointList_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_releaseCachedPaths_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint__m_visit_1__pO%(this%, p_unitLayer%)
    Local l_unitLayer%, l_size%, l_unitWaypointBehavior%, l_rtsLayer%
    l_unitLayer = p_unitLayer
    If (jr_aget(jm_getGroupInterface_0(l_unitLayer), 0) <> jr_aget(jm_getGroupInterface_0(Waypoint__uget_ownerLayer(this)), 0)) Then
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
                jm_handleCost_1__hO(l_unitLayer, Waypoint__uget_ownerLayer(this))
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
; jstr jls_530350287d659947 "Path may have been cleared by clearing caching"
; jstr jls_d7cff53032de042d "Start should not be End: "

