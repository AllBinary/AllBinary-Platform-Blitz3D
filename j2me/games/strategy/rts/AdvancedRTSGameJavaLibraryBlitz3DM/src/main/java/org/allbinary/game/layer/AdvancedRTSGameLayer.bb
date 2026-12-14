; jpackage org.allbinary.game.layer
; jclass AdvancedRTSGameLayer extends RTSLayer implements DestroyedEventListenerInterface
; jfield AdvancedRTSGameLayer shakeListener vibration duration parentLayer waypointBehaviorBase
Global AdvancedRTSGameLayer__sinit% = 0
Function AdvancedRTSGameLayer__clinit%()
    If (AdvancedRTSGameLayer__sinit <> 0) Then
        Return 0
    EndIf
    AdvancedRTSGameLayer__sinit = 1
    RTSLayer__clinit()
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__initFields%(this%)
    AdvancedRTSGameLayer__uset_parentLayer(this, NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedRTSGameLayer__uset_waypointBehaviorBase(this, NullTickable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__s_createSimulated_0%()
    Local l_nullAnimationInterfaceFactoryInterface%, l_nullIndexedAnimationInterfaceFactoryInterface%
    AdvancedRTSGameLayer__clinit()
    l_nullAnimationInterfaceFactoryInterface = NullAnimationFactory__s_getFactoryInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nullIndexedAnimationInterfaceFactoryInterface = NullIndexedAnimationFactory__s_getFactoryInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AdvancedRTSGameLayer__new_18(RemoteInfo__sget_REMOTE_INFO(), NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER(), AdvancedRTSProperties__s_createPropertiesSimulated_0(), jgetf_NULL_GROUP_ARRAY(GroupFactory__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Health__sget_NULL_HEALTH(), NullRTSFormInputFactory__s_getInstance_0(), l_nullAnimationInterfaceFactoryInterface, l_nullIndexedAnimationInterfaceFactoryInterface, l_nullAnimationInterfaceFactoryInterface, l_nullAnimationInterfaceFactoryInterface, l_nullIndexedAnimationInterfaceFactoryInterface, NullIndexedAnimationFactory__s_getFactoryInstance_0(), RectangleFactory__sget_SINGLETON(), 0, 0, TileLayerPositionIntoViewPosition__new_0())
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__init_18%(this%, p_remoteInfo%, p_parentLayer%, p_advancedRTSProperties%, p_groupInterface%, p_rootName%, p_name%, p_healthInterface%, p_rtsFormInput%, p_animationInterfaceFactoryInterface%, p_emptyAnimationInterfaceFactoryInterface%, p_baseAnimationInterfaceFactoryInterface%, p_buildAnimationInterfaceFactoryInterface%, p_verticleBuildAnimationInterfaceFactoryInterface%, p_proceduralAnimationInterfaceFactoryInterface%, p_rectangle%, p_x%, p_y%, p_viewPosition%)
    Local l_remoteInfo%, l_parentLayer%, l_advancedRTSProperties%, l_groupInterface%, l_rootName%
    Local l_name%, l_healthInterface%, l_rtsFormInput%, l_animationInterfaceFactoryInterface%
    Local l_emptyAnimationInterfaceFactoryInterface%, l_baseAnimationInterfaceFactoryInterface%
    Local l_buildAnimationInterfaceFactoryInterface%, l_verticleBuildAnimationInterfaceFactoryInterface%
    Local l_proceduralAnimationInterfaceFactoryInterface%, l_rectangle%, l_x%, l_y%, l_viewPosition%
    l_remoteInfo = p_remoteInfo
    l_parentLayer = p_parentLayer
    l_advancedRTSProperties = p_advancedRTSProperties
    l_groupInterface = p_groupInterface
    l_rootName = p_rootName
    l_name = p_name
    l_healthInterface = p_healthInterface
    l_rtsFormInput = p_rtsFormInput
    l_animationInterfaceFactoryInterface = p_animationInterfaceFactoryInterface
    l_emptyAnimationInterfaceFactoryInterface = p_emptyAnimationInterfaceFactoryInterface
    l_baseAnimationInterfaceFactoryInterface = p_baseAnimationInterfaceFactoryInterface
    l_buildAnimationInterfaceFactoryInterface = p_buildAnimationInterfaceFactoryInterface
    l_verticleBuildAnimationInterfaceFactoryInterface = p_verticleBuildAnimationInterfaceFactoryInterface
    l_proceduralAnimationInterfaceFactoryInterface = p_proceduralAnimationInterfaceFactoryInterface
    l_rectangle = p_rectangle
    l_x = p_x
    l_y = p_y
    l_viewPosition = p_viewPosition
    RTSLayer__init_16(this, l_remoteInfo, l_groupInterface, l_rootName, l_name, l_healthInterface, l_rtsFormInput, l_animationInterfaceFactoryInterface, l_emptyAnimationInterfaceFactoryInterface, l_baseAnimationInterfaceFactoryInterface, l_buildAnimationInterfaceFactoryInterface, l_verticleBuildAnimationInterfaceFactoryInterface, l_proceduralAnimationInterfaceFactoryInterface, l_rectangle, l_x, l_y, l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedRTSGameLayer__initFields(this)
    jm_setVisible_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setWaypointBehavior_1__hO__xWaypointBehaviorBase(this, WaypointBehaviorBase__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedRTSGameLayer__uset_shakeListener(this, jgetf_shakeListener(l_advancedRTSProperties))
    AdvancedRTSGameLayer__uset_vibration(this, jgetf_vibration(l_advancedRTSProperties))
    AdvancedRTSGameLayer__uset_duration(this, jgetf_duration(l_advancedRTSProperties))
    jm_setParentLayer_1__hO__xPathFindingLayerInterface(this, l_parentLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__new_18%(p_remoteInfo%, p_parentLayer%, p_advancedRTSProperties%, p_groupInterface%, p_rootName%, p_name%, p_healthInterface%, p_rtsFormInput%, p_animationInterfaceFactoryInterface%, p_emptyAnimationInterfaceFactoryInterface%, p_baseAnimationInterfaceFactoryInterface%, p_buildAnimationInterfaceFactoryInterface%, p_verticleBuildAnimationInterfaceFactoryInterface%, p_proceduralAnimationInterfaceFactoryInterface%, p_rectangle%, p_x%, p_y%, p_viewPosition%)
    Local this%
    AdvancedRTSGameLayer__clinit()
    this = jnew(jcid_AdvancedRTSGameLayer, jsize_AdvancedRTSGameLayer)
    AdvancedRTSGameLayer__init_18(this, p_remoteInfo, p_parentLayer, p_advancedRTSProperties, p_groupInterface, p_rootName, p_name, p_healthInterface, p_rtsFormInput, p_animationInterfaceFactoryInterface, p_emptyAnimationInterfaceFactoryInterface, p_baseAnimationInterfaceFactoryInterface, p_buildAnimationInterfaceFactoryInterface, p_verticleBuildAnimationInterfaceFactoryInterface, p_proceduralAnimationInterfaceFactoryInterface, p_rectangle, p_x, p_y, p_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvancedRTSGameLayer__m_updateWaypointBehavior_1__pO%(this%, p_geographicMapInterface%)
    Local l_geographicMapInterface%
    l_geographicMapInterface = p_geographicMapInterface
    RTSLayer__m_updateWaypointBehavior_1__hO__xBasicGeographicMap(this, l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAllBinaryGameLayerManager_1__hU(jm_getWaypoint_0(jm_getWaypointBehavior_0(this)), AdvancedRTSGameLayer__uget_allBinaryGameLayerManagerP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_initVisibility_1__pO%(this%, p_rtsPlayerLayerInterface%)
    Local l_rtsPlayerLayerInterface%, l_advancedRTSPlayerLayerInterface%, jt_0%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_advancedRTSPlayerLayerInterface = l_rtsPlayerLayerInterface
    jt_0 = (jm_isLocalPlayer_0(l_advancedRTSPlayerLayerInterface) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_getGameType_0(l_advancedRTSPlayerLayerInterface) = jgetf_BOT(GameTypeFactory__s_getInstance_0()))
    EndIf
    If jt_0 Then
        jm_setVisible_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setVisible_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_construct_1__pO%(this%, p_rtsPlayerLayerInterface%)
    Local l_rtsPlayerLayerInterface%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    RTSLayer__m_construct_1__hO__xRTSPlayerLayerInterface(this, l_rtsPlayerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initVisibility_1__hO__xRTSPlayerLayerInterface(this, l_rtsPlayerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hU(BuildingEventHandler__s_getInstance_0(), jm_getWaypoint_0(jm_getWaypointBehavior_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_setDestroyed_1__pZ%(this%, p_destroyed%)
    Local l_destroyed%
    l_destroyed = p_destroyed
    RTSLayer__m_setDestroyed_1__hZ(this, l_destroyed)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDestroyed_0(this) <> 0) Then
        jm_removeListener_1__hU(BuildingEventHandler__s_getInstance_0(), jm_getWaypoint_0(jm_getWaypointBehavior_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_removeListener_1__hO(BuildingEventHandler__s_getInstance_0(), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addListener_1__hO(DestroyedEventHandler__s_getInstance_0(), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_destroyAndClear_1__hU(RTSLayerUtil__s_getInstance_0(), jm_getOwnedWaypointList_0(jm_getWaypointBehavior_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_getParentLayer_0%(this%)
    Return AdvancedRTSGameLayer__uget_parentLayer(this)
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_setParentLayer_1__pO%(this%, p_parentLayer%)
    Local l_parentLayer%
    l_parentLayer = p_parentLayer
    AdvancedRTSGameLayer__uset_parentLayer(this, l_parentLayer)
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_getWaypointBehavior_0%(this%)
    Return AdvancedRTSGameLayer__uget_waypointBehaviorBase(this)
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_setWaypointBehavior_1__pO%(this%, p_unitWaypointHelper%)
    Local l_unitWaypointHelper%
    l_unitWaypointHelper = p_unitWaypointHelper
    AdvancedRTSGameLayer__uset_waypointBehaviorBase(this, l_unitWaypointHelper)
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_getWaypointLogHelper_0%(this%)
    Return AdvancedRTSGameLayer__uget_waypointLogHelperP(this)
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_getWaypoint2LogHelper_0%(this%)
    Return AdvancedRTSGameLayer__uget_waypoint2LogHelperP(this)
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_getWaypointRunnableLogHelper_0%(this%)
    Return AdvancedRTSGameLayer__uget_waypointRunnableLogHelperP(this)
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_shouldAddWaypointFromBuilding_0%(this%)
    Local l_parentAdvancedRTSGameLayer%
    If (AdvancedRTSGameLayer__uget_parentLayer(this) <> NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER()) Then
        l_parentAdvancedRTSGameLayer = AdvancedRTSGameLayer__uget_parentLayer(this)
        If (jm_getType_0(l_parentAdvancedRTSGameLayer) <> 1) Then
            Return 1
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_isWaypointListEmptyOrOnlyTargets_0%(this%)
    If (jm_getType_0(this) <> 1) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_buildingChase_2__pOO%(this%, p_allbinaryLayer%, p_cellPosition%)
    Local l_allbinaryLayer%, l_cellPosition%, l_geographicMapCellPosition%, l_buildingDirection%
    Local l_angleInfo%, l_angle%, l_gameKeyEventFactory%
    l_allbinaryLayer = p_allbinaryLayer
    l_cellPosition = p_cellPosition
    l_geographicMapCellPosition = jm_getCurrentGeographicMapCellPosition_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_buildingDirection = jm_getDirectionFromCellPositionToAdjacentCellPosition_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition(GeographicMapDirectionUtil__s_getInstance_0(), l_geographicMapCellPosition, l_cellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_angleInfo = jm_getAngleInfoP_0(jm_getRotationAnimationInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_angle = jm_adjustAngleToFrameAngle_1__hI(FrameUtil__s_getInstance_0(), (jm_getAngle_0(l_angleInfo) + 90))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameKeyEventFactory = GameKeyEventFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_buildingDirection = jgetf_UP(DirectionFactory__s_getInstance_0())) Then
        jm_buildingAbove_1__hO(AdvancedRTSGameLayer__uget_rtsLayer2LogHelper(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If ((l_angle > 180) And (l_angle < 360)) Then
            jm_buildingChaseLeft_2__hOI(AdvancedRTSGameLayer__uget_rtsLayer2LogHelper(this), this, l_angle)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hU(jm_getGameKeyEventList_0(this), jm_getInstanceForKey_2__hOU(l_gameKeyEventFactory, this, Canvas__sget_LEFT()))
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_angle <= 190) Then
                Return 1
            EndIf
        Else
            jm_buildingChaseRight_2__hOI(AdvancedRTSGameLayer__uget_rtsLayer2LogHelper(this), this, l_angle)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hU(jm_getGameKeyEventList_0(this), jm_getInstanceForKey_2__hOU(l_gameKeyEventFactory, this, Canvas__sget_RIGHT()))
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_angle >= 170) Then
                Return 1
            EndIf
        EndIf
    ElseIf (l_buildingDirection = jgetf_DOWN(DirectionFactory__s_getInstance_0())) Then
        jm_buildingDown_1__hO(AdvancedRTSGameLayer__uget_rtsLayer2LogHelper(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If ((l_angle > 180) And (l_angle < 360)) Then
            jm_buildingChaseLeft_2__hOI(AdvancedRTSGameLayer__uget_rtsLayer2LogHelper(this), this, l_angle)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hU(jm_getGameKeyEventList_0(this), jm_getInstanceForKey_2__hOU(l_gameKeyEventFactory, this, Canvas__sget_RIGHT()))
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_angle > 315) Then
                Return 1
            EndIf
        Else
            jm_buildingChaseRight_2__hOI(AdvancedRTSGameLayer__uget_rtsLayer2LogHelper(this), this, l_angle)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hU(jm_getGameKeyEventList_0(this), jm_getInstanceForKey_2__hOU(l_gameKeyEventFactory, this, Canvas__sget_LEFT()))
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_angle < 45) Then
                Return 1
            EndIf
        EndIf
    ElseIf (l_buildingDirection = jgetf_LEFT(DirectionFactory__s_getInstance_0())) Then
        jm_buildingLeft_0(AdvancedRTSGameLayer__uget_rtsLayer2LogHelper(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If ((l_angle > 90) And (l_angle < 270)) Then
            jm_buildingChaseDown_2__hOI(AdvancedRTSGameLayer__uget_rtsLayer2LogHelper(this), this, l_angle)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hU(jm_getGameKeyEventList_0(this), jm_getInstanceForKey_2__hOU(l_gameKeyEventFactory, this, Canvas__sget_LEFT()))
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_angle < 135) Then
                Return 1
            EndIf
        Else
            jm_buildingChaseUp_2__hOI(AdvancedRTSGameLayer__uget_rtsLayer2LogHelper(this), this, l_angle)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hU(jm_getGameKeyEventList_0(this), jm_getInstanceForKey_2__hOU(l_gameKeyEventFactory, this, Canvas__sget_RIGHT()))
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_angle > 45) Then
                Return 1
            EndIf
        EndIf
    ElseIf (l_buildingDirection = jgetf_RIGHT(DirectionFactory__s_getInstance_0())) Then
        jm_buildingRight_0(AdvancedRTSGameLayer__uget_rtsLayer2LogHelper(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If ((l_angle > 90) And (l_angle < 270)) Then
            jm_buildingChaseDown_2__hOI(AdvancedRTSGameLayer__uget_rtsLayer2LogHelper(this), this, l_angle)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hU(jm_getGameKeyEventList_0(this), jm_getInstanceForKey_2__hOU(l_gameKeyEventFactory, this, Canvas__sget_RIGHT()))
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_angle > 225) Then
                Return 1
            EndIf
        Else
            jm_buildingChaseUp_2__hOI(AdvancedRTSGameLayer__uget_rtsLayer2LogHelper(this), this, l_angle)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hU(jm_getGameKeyEventList_0(this), jm_getInstanceForKey_2__hOU(l_gameKeyEventFactory, this, Canvas__sget_LEFT()))
            If (jexc <> 0) Then
                Return 0
            EndIf
            If ((l_angle < 315) And (l_angle > 180)) Then
                Return 1
            EndIf
        EndIf
    Else
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_getSurroundingGeographicMapCellPositionList_0%(this%)
    Local l_geographicMapCompositeInterface%, l_geographicMapInterface%
    l_geographicMapCompositeInterface = AdvancedRTSGameLayer__uget_allBinaryGameLayerManagerP(this)
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_1__hO__xBasicGeographicMap(AdvancedRTSGameLayer__uget_geographicMapCellPositionAreaBase(this), l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getSurroundingGeographicMapCellPositionList_0(AdvancedRTSGameLayer__uget_geographicMapCellPositionAreaBase(this))
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_setSelected_1__pZ%(this%, p_selected%)
    Local l_selected%
    l_selected = p_selected
    RTSLayer__m_setSelected_1__hZ(this, l_selected)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (AdvancedRTSGameLayer__uget_debug(this) <> 0) Then
        If (l_selected <> 0) Then
            AdvancedRTSGameLayer__uset_waypointLogHelperP(this, WaypointSelectedLogHelper__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
            AdvancedRTSGameLayer__uset_waypoint2LogHelperP(this, Waypoint2SelectedLogHelper__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
            AdvancedRTSGameLayer__uset_waypointRunnableLogHelperP(this, WaypointRunnableSelectedLogHelper__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            AdvancedRTSGameLayer__uset_waypointLogHelperP(this, WaypointLogHelper__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
            AdvancedRTSGameLayer__uset_waypoint2LogHelperP(this, Waypoint2LogHelper__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
            AdvancedRTSGameLayer__uset_waypointRunnableLogHelperP(this, WaypointRunnableLogHelper__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayer__m_onDestroyed_1__pO%(this%, p_destroyedEvent%)
    Local l_destroyedEvent%, l_layerInterface%, l_waypoint%, jt_0%, l_e%
    l_destroyedEvent = p_destroyedEvent
    Repeat
        l_layerInterface = jm_getLayerInterface_0(l_destroyedEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_layerInterface = this) Then
            jm_removeListener_1__hO(DestroyedEventHandler__s_getInstance_0(), this)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_waypoint = jm_getWaypoint_0(jm_getWaypointBehavior_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_reset_0(l_waypoint)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(AdvancedRTSGameLayer__uget_logUtil(this), jgetf_EXCEPTION(AdvancedRTSGameLayer__uget_commonStrings(this)), this, jr_str(jls_6e725a63eef803d4), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_6e725a63eef803d4 "onDestroyed"

