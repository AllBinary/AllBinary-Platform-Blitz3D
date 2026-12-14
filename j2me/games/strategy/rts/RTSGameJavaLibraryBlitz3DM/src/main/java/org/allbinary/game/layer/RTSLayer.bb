; jpackage org.allbinary.game.layer
; jclass RTSLayer extends MultiPlayerGameLayer implements TickableInterface GameInputInterface GameKeyEventSourceInterface RTSInterface PathFindingLayerInterface
; jfield RTSLayer debug showMoreCaptionStates inputProcessorArray rtsLayer2LogHelper waypointLogHelperP waypoint2LogHelperP waypointRunnableLogHelperP rtsFormInput verticleBuildAnimationInterface rangeAnimation initRangeAnimation sensorRangeAnimation initSensorRangeAnimation baseAnimationInterface buildFrameTimeHelper buildAnimationInterface animationInterface initAnimationInterface indexedButShouldBeRotationAnimationInterface emptyAnimationInterface destroyAnimationInterface fireTimeHelper rootName hashtable BUILD_VALUE geographicMapCellPositionAreaBase healthInterface level maxLevel hackVerticleBuild slightAngle percentCompleteP destroyed selected rtsLayerUtil layerDistanceUtil
Global RTSLayer__sinit% = 0
Global RTSLayer__sv_id% = 0
Function RTSLayer__sget_id%()
    RTSLayer__clinit()
    Return RTSLayer__sv_id
    Return 0
End Function
Function RTSLayer__sset_id%(v%)
    RTSLayer__clinit()
    RTSLayer__sv_id = v
    Return v
    Return 0
End Function
Global RTSLayer__sv_MAIN_INDEX% = 0
Function RTSLayer__sget_MAIN_INDEX%()
    RTSLayer__clinit()
    Return RTSLayer__sv_MAIN_INDEX
    Return 0
End Function
Function RTSLayer__sset_MAIN_INDEX%(v%)
    RTSLayer__clinit()
    RTSLayer__sv_MAIN_INDEX = v
    Return v
    Return 0
End Function
Global RTSLayer__sv_SECONDARY_INDEX% = 0
Function RTSLayer__sget_SECONDARY_INDEX%()
    RTSLayer__clinit()
    Return RTSLayer__sv_SECONDARY_INDEX
    Return 0
End Function
Function RTSLayer__sset_SECONDARY_INDEX%(v%)
    RTSLayer__clinit()
    RTSLayer__sv_SECONDARY_INDEX = v
    Return v
    Return 0
End Function
Function RTSLayer__clinit%()
    If (RTSLayer__sinit <> 0) Then
        Return 0
    EndIf
    RTSLayer__sinit = 1
    MultiPlayerGameLayer__clinit()
    RTSLayer__sv_id = 0
    RTSLayer__sv_MAIN_INDEX = 0
    RTSLayer__sv_SECONDARY_INDEX = 1
    Return 0
    Return 0
End Function
Function RTSLayer__initFields%(this%)
    RTSLayer__uset_debug(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_showMoreCaptionStates(this, RTSLayer__uget_debug(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_inputProcessorArray(this, jr_newArray(jgetf_MAX(InputFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_rtsLayer2LogHelper(this, RTSLayer2LogHelper__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_waypointLogHelperP(this, WaypointLogHelper__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_waypoint2LogHelperP(this, Waypoint2LogHelper__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_waypointRunnableLogHelperP(this, WaypointRunnableLogHelper__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_buildFrameTimeHelper(this, TimeDelayHelper__new_1(50))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_fireTimeHelper(this, TimeDelayHelper__new_1(700))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_BUILD_VALUE(this, 63)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_healthInterface(this, Health__sget_NULL_HEALTH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_level(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_maxLevel(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_hackVerticleBuild(this, RTSLayer__uget_BUILD_VALUE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_slightAngle(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_destroyed(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_selected(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_rtsLayerUtil(this, RTSLayerUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_layerDistanceUtil(this, LayerDistanceUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__s_createSimulatedInstance_1__pO%(p_remoteInfo%)
    Local l_remoteInfo%, l_nullAnimationInterfaceFactoryInterface%, l_nullIndexedAnimationInterfaceFactoryInterface%
    RTSLayer__clinit()
    l_remoteInfo = p_remoteInfo
    l_nullAnimationInterfaceFactoryInterface = NullAnimationFactory__s_getFactoryInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nullIndexedAnimationInterfaceFactoryInterface = NullIndexedAnimationFactory__s_getFactoryInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RTSLayer__new_16(RemoteInfo__sget_REMOTE_INFO(), jgetf_NULL_GROUP_ARRAY(GroupFactory__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Health__sget_NULL_HEALTH(), NullRTSFormInputFactory__s_getInstance_0(), l_nullAnimationInterfaceFactoryInterface, l_nullIndexedAnimationInterfaceFactoryInterface, l_nullAnimationInterfaceFactoryInterface, l_nullAnimationInterfaceFactoryInterface, l_nullIndexedAnimationInterfaceFactoryInterface, NullIndexedAnimationFactory__s_getFactoryInstance_0(), RectangleFactory__sget_SINGLETON(), 0, 0, TileLayerPositionIntoViewPosition__new_0())
    Return 0
    Return 0
End Function
Function RTSLayer__init_16%(this%, p_remoteInfo%, p_groupInterface%, p_rootName%, p_name%, p_healthInterface%, p_rtsFormInput%, p_animationInterfaceFactoryInterface%, p_emptyAnimationInterfaceFactoryInterface%, p_baseAnimationInterfaceFactoryInterface%, p_buildAnimationInterfaceFactoryInterface%, p_verticleBuildAnimationInterfaceFactoryInterface%, p_proceduralAnimationInterfaceFactoryInterface%, p_rectangle%, p_x%, p_y%, p_viewPosition%)
    Local l_remoteInfo%, l_groupInterface%, l_rootName%, l_name%, l_healthInterface%, l_rtsFormInput%
    Local l_animationInterfaceFactoryInterface%, l_emptyAnimationInterfaceFactoryInterface%
    Local l_baseAnimationInterfaceFactoryInterface%, l_buildAnimationInterfaceFactoryInterface%
    Local l_verticleBuildAnimationInterfaceFactoryInterface%, l_proceduralAnimationInterfaceFactoryInterface%
    Local l_rectangle%, l_x%, l_y%, l_viewPosition%, l_animation%
    l_remoteInfo = p_remoteInfo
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
    MultiPlayerGameLayer__init_5(this, l_remoteInfo, l_groupInterface, l_name, l_rectangle, l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__initFields(this)
    jm_initInputProcessors_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_rootName(this, l_rootName)
    RTSLayer__uset_healthInterface(this, l_healthInterface)
    RTSLayer__uset_rtsFormInput(this, l_rtsFormInput)
    jm_setPosition_3__hIIU(this, l_x, l_y, RTSLayer__uget_z(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_verticleBuildAnimationInterface(this, jm_getInstance_1__hI(l_verticleBuildAnimationInterfaceFactoryInterface, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_buildAnimationInterface(this, jm_getInstance_1__hI(l_buildAnimationInterfaceFactoryInterface, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_baseAnimationInterface(this, jm_getInstance_1__hI(l_baseAnimationInterfaceFactoryInterface, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_emptyAnimationInterface(this, jm_getInstance_1__hI(l_emptyAnimationInterfaceFactoryInterface, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_indexedButShouldBeRotationAnimationInterface(this, jm_getInstance_1__hI(l_animationInterfaceFactoryInterface, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_initAnimationInterface(this, RTSLayer__uget_indexedButShouldBeRotationAnimationInterface(this))
    RTSLayer__uset_destroyAnimationInterface(this, jm_getInstanceAnimation_1__hO(l_proceduralAnimationInterfaceFactoryInterface, RTSLayer__uget_indexedButShouldBeRotationAnimationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_animation = jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_rangeAnimation(this, l_animation)
    RTSLayer__uset_initRangeAnimation(this, l_animation)
    RTSLayer__uset_sensorRangeAnimation(this, l_animation)
    RTSLayer__uset_initSensorRangeAnimation(this, l_animation)
    RTSLayer__uset_animationInterface(this, RTSLayer__uget_initAnimationInterface(this))
    RTSLayer__uset_geographicMapCellPositionAreaBase(this, GeographicMapCellPositionArea__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__new_16%(p_remoteInfo%, p_groupInterface%, p_rootName%, p_name%, p_healthInterface%, p_rtsFormInput%, p_animationInterfaceFactoryInterface%, p_emptyAnimationInterfaceFactoryInterface%, p_baseAnimationInterfaceFactoryInterface%, p_buildAnimationInterfaceFactoryInterface%, p_verticleBuildAnimationInterfaceFactoryInterface%, p_proceduralAnimationInterfaceFactoryInterface%, p_rectangle%, p_x%, p_y%, p_viewPosition%)
    Local this%
    RTSLayer__clinit()
    this = jnew(jcid_RTSLayer, jsize_RTSLayer)
    RTSLayer__init_16(this, p_remoteInfo, p_groupInterface, p_rootName, p_name, p_healthInterface, p_rtsFormInput, p_animationInterfaceFactoryInterface, p_emptyAnimationInterfaceFactoryInterface, p_baseAnimationInterfaceFactoryInterface, p_buildAnimationInterfaceFactoryInterface, p_verticleBuildAnimationInterfaceFactoryInterface, p_proceduralAnimationInterfaceFactoryInterface, p_rectangle, p_x, p_y, p_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSLayer__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%, l_geographicMapCompositeInterface%, l_geographicMapInterface%
    Local l_tiledLayer%, l_viewPosition2%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    MultiPlayerGameLayer__m_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager(this, l_allBinaryGameLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCompositeInterface = RTSLayer__uget_allBinaryGameLayerManagerP(this)
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewPosition2 = jm_getViewPosition_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTiledLayer_1__hO__xAllBinaryTiledLayer(l_viewPosition2, l_tiledLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateWaypointBehavior_1__hO__xBasicGeographicMap(this, l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_updateWaypointBehavior_1__pO%(this%, p_geographicMapInterface%)
    Local l_geographicMapInterface%
    l_geographicMapInterface = p_geographicMapInterface
    jm_update_1__hO__xBasicGeographicMap(RTSLayer__uget_geographicMapCellPositionAreaBase(this), l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_construct_1__pO%(this%, p_rtsPlayerLayerInterface%)
    Local l_rtsPlayerLayerInterface%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    jm_addListener_1__hO__xAllBinaryLayer(ViewPositionEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_animationInterface(this, RTSLayer__uget_buildAnimationInterface(this))
    RTSLayer__uset_hackVerticleBuild(this, 0)
    Return 0
    Return 0
End Function
Function RTSLayer__m_select_0%(this%)
    RTSLayer__uset_rangeAnimation(this, RTSLayer__uget_initRangeAnimation(this))
    RTSLayer__uset_sensorRangeAnimation(this, RTSLayer__uget_initSensorRangeAnimation(this))
    jm_setSelected_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_deselect_0%(this%)
    Local l_animation%
    l_animation = jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayer__uset_rangeAnimation(this, l_animation)
    RTSLayer__uset_sensorRangeAnimation(this, l_animation)
    jm_setSelected_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_setSelected_1__pZ%(this%, p_selected%)
    Local l_selected%
    l_selected = p_selected
    RTSLayer__uset_selected(this, l_selected)
    Return 0
    Return 0
End Function
Function RTSLayer__m_isSelected_0%(this%)
    Return RTSLayer__uget_selected(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_getPercentComplete_0%(this%)
    Return RTSLayer__uget_percentCompleteP(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_getScrollSelectionForm_0%(this%)
    Return ScrollSelectionForm__s_getNullScrollSelectionForm_0()
    Return 0
    Return 0
End Function
Function RTSLayer__m_initInputProcessors_0%(this%)
    GameInputProcessorUtil__s_init_1__hA(RTSLayer__uget_inputProcessorArray(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_processBuiltTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    RTSLayer__uset_animationInterface(this, RTSLayer__uget_indexedButShouldBeRotationAnimationInterface(this))
    Return 0
    Return 0
End Function
Function RTSLayer__m_processTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, jt_0%, l_e%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    Repeat
        If (jm_isCompleted_0(this) <> 0) Then
            jm_processBuiltTick_1__hO__xAllBinaryLayerManager(this, l_allBinaryLayerManager)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_build_0(this)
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
        jm_put_4__hSOSU(RTSLayer__uget_logUtil(this), jgetf_EXCEPTION(RTSLayer__uget_commonStrings(this)), this, jr_str(jls_8bc7c5d6680eb3a0), l_e)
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
Function RTSLayer__m_processInput_1__pO%(this%, p_layerManager%)
    Local l_layerManager%
    l_layerManager = p_layerManager
    Return 0
    Return 0
End Function
Function RTSLayer__m_reload_0%(this%)
    Return 0
    Return 0
End Function
Function RTSLayer__m_onMovement_1__pO%(this%, p_trackingEvent%)
    Local l_trackingEvent%
    l_trackingEvent = p_trackingEvent
    Return 0
    Return 0
End Function
Function RTSLayer__m_onMovementFound_1__pO%(this%, p_trackingEvent%)
    Local l_trackingEvent%
    l_trackingEvent = p_trackingEvent
    Return 0
    Return 0
End Function
Function RTSLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_viewPosition%, l_viewX%, l_viewY%
    l_graphics = p_graphics
    MultiPlayerGameLayer__m_paintFirst_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewPosition = jm_getViewPosition_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewX = jm_getX_0(l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_viewY = jm_getY_0(l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOII__xGraphics_int_int(jm_getAnimationInterface_0(this), l_graphics, l_viewX, l_viewY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_damage_2__pII%(this%, p_damage%, p_damageType%)
    Local l_damage%, l_damageType%
    l_damage = p_damage
    l_damageType = p_damageType
    Return 0
    Return 0
End Function
Function RTSLayer__m_getSourceId_0%(this%)
    Return RTSLayer__sget_id()
    Return 0
    Return 0
End Function
Function RTSLayer__m_downgrade_0%(this%)
    jm_downgrade_1__hO(RTSLayer__uget_rtsLayerUtil(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_upgrade_0%(this%)
    jm_upgrade_1__hO(RTSLayer__uget_rtsLayerUtil(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_isCompleted_0%(this%)
    If (RTSLayer__uget_hackVerticleBuild(this) < RTSLayer__uget_BUILD_VALUE(this)) Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_build_0%(this%)
    If (jm_isTimeTNT_0(RTSLayer__uget_buildFrameTimeHelper(this)) <> 0) Then
        RTSLayer__uset_animationInterface(this, RTSLayer__uget_buildAnimationInterface(this))
        jm_nextFrame_0(RTSLayer__uget_verticleBuildAnimationInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        RTSLayer__uset_hackVerticleBuild(this, (RTSLayer__uget_hackVerticleBuild(this) + 1))
    EndIf
    RTSLayer__uset_percentCompleteP(this, jidiv((100 * RTSLayer__uget_hackVerticleBuild(this)), RTSLayer__uget_BUILD_VALUE(this)))
    jm_updateInfo_0(jm_getHudPaintable_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_isSelfUpgradeable_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function RTSLayer__m_getCost_0%(this%)
    Return jm_getCost_1__hO(RTSLayer__uget_rtsLayerUtil(this), this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_getDowngradeCost_0%(this%)
    Return jm_getDowngradeCost_1__hO(RTSLayer__uget_rtsLayerUtil(this), this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_getUpgradeCost_0%(this%)
    Return jm_getUpgradeCost_1__hO(RTSLayer__uget_rtsLayerUtil(this), this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_isUpgradeable_0%(this%)
    If (jm_getLevel_0(this) < jm_getMaxLevel_0(this)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_isDowngradeable_0%(this%)
    If (jm_getLevel_0(this) > 1) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_getLevel_0%(this%)
    Return RTSLayer__uget_level(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_setLevel_1__pI%(this%, p_level%)
    Local l_level%
    l_level = p_level
    RTSLayer__uset_level(this, l_level)
    Return 0
    Return 0
End Function
Function RTSLayer__m_getVerticleBuildAnimationInterface_0%(this%)
    Return RTSLayer__uget_verticleBuildAnimationInterface(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_getAnimationInterface_0%(this%)
    Return RTSLayer__uget_animationInterface(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_setAnimationInterface_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    RTSLayer__uset_animationInterface(this, l_animationInterface)
    Return 0
    Return 0
End Function
Function RTSLayer__m_setTarget_1__pO%(this%, p_targetGameLayer%)
    Local l_targetGameLayer%, l_anotherTargetDistance%, l_waypointBehaviorBase%
    l_targetGameLayer = p_targetGameLayer
    l_anotherTargetDistance = jm_getDistance_2__hOO__xAllBinaryLayer_AllBinaryLayer(RTSLayer__uget_layerDistanceUtil(this), this, l_targetGameLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_waypointBehaviorBase = jm_getWaypointBehavior_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTargetWithDistance_2__hOI__xPathFindingLayerInterface_int(l_waypointBehaviorBase, l_targetGameLayer, l_anotherTargetDistance)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_createHudPaintable_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_getHudPaintable_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_getMaxLevel_0%(this%)
    Return RTSLayer__uget_maxLevel(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_setMaxLevel_1__pI%(this%, p_maxLevel%)
    Local l_maxLevel%
    l_maxLevel = p_maxLevel
    RTSLayer__uset_maxLevel(this, l_maxLevel)
    Return 0
    Return 0
End Function
Function RTSLayer__m_getHealthInterface_0%(this%)
    Return RTSLayer__uget_healthInterface(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_setHealthInterface_1__pO%(this%, p_healthInterface%)
    Local l_healthInterface%
    l_healthInterface = p_healthInterface
    RTSLayer__uset_healthInterface(this, l_healthInterface)
    Return 0
    Return 0
End Function
Function RTSLayer__m_getRTSFormInput_0%(this%)
    Return RTSLayer__uget_rtsFormInput(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_isDestroyed_0%(this%)
    Return RTSLayer__uget_destroyed(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_setDestroyed_1__pZ%(this%, p_destroyed%)
    Local l_destroyed%
    l_destroyed = p_destroyed
    RTSLayer__uset_destroyed(this, l_destroyed)
    If (jm_isDestroyed_0(this) <> 0) Then
        jm_add_1__hO(DestroyedLayerProcessor__s_getInstance_0(), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_removeListener_1__hO(ViewPositionEventHandler__s_getInstance_0(), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_getEndGeographicMapCellPositionList_0%(this%)
    Return jm_getOccupyingGeographicMapCellPositionList_0(RTSLayer__uget_geographicMapCellPositionAreaBase(this))
    Return 0
    Return 0
End Function
Function RTSLayer__m_getGeographicMapCellPositionArea_0%(this%)
    Return RTSLayer__uget_geographicMapCellPositionAreaBase(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_shouldHandleStartSameAsEnd_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function RTSLayer__m_handleCost_1__pO%(this%, p_ownerLayer%)
    Local l_ownerLayer%
    l_ownerLayer = p_ownerLayer
    Return 0
    Return 0
End Function
Function RTSLayer__m_getWaypointBehavior_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_getParentLayer_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_getRTSLayer2LogHelper_0%(this%)
    Return RTSLayer__uget_rtsLayer2LogHelper(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_getWaypointLogHelper_0%(this%)
    Return RTSLayer__uget_waypointLogHelperP(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_getWaypoint2LogHelper_0%(this%)
    Return RTSLayer__uget_waypoint2LogHelperP(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_getWaypointRunnableLogHelper_0%(this%)
    Return RTSLayer__uget_waypointRunnableLogHelperP(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_shouldAddWaypointFromBuilding_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function RTSLayer__m_getCaptionAnimationHelper_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_isShowMoreCaptionStates_0%(this%)
    Return RTSLayer__uget_showMoreCaptionStates(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_init_2__pOO%(this%, p_geographicMapCellHistory%, p_geographicMapCellPositionBasicArrayList%)
    Local l_geographicMapCellHistory%, l_geographicMapCellPositionBasicArrayList%
    l_geographicMapCellHistory = p_geographicMapCellHistory
    l_geographicMapCellPositionBasicArrayList = p_geographicMapCellPositionBasicArrayList
    Return 0
    Return 0
End Function
Function RTSLayer__m_getCurrentGeographicMapCellPosition_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_getTopLeftGeographicMapCellPosition_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_getMoveOutOfBuildAreaPath_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_setClosestGeographicMapCellHistory_1__pO%(this%, p_pathsList%)
    Local l_pathsList%
    l_pathsList = p_pathsList
    Return 0
    Return 0
End Function
Function RTSLayer__m_teleportTo_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    Return 0
    Return 0
End Function
Function RTSLayer__m_setLoad_1__pI%(this%, p_resource%)
    Local l_resource%
    l_resource = p_resource
    Return 0
    Return 0
End Function
Function RTSLayer__m_getSurroundingGeographicMapCellPositionList_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_trackTo_1__pS%(this%, p_reason%)
    Local l_reason%
    l_reason = p_reason
    Return 0
    Return 0
End Function
Function RTSLayer__m_trackToDXY_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    Return 0
    Return 0
End Function
Function RTSLayer__m_isWaypointListEmptyOrOnlyTargets_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function RTSLayer__m_getTrackingEvent_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_buildingChase_2__pOO%(this%, p_allbinaryLayer%, p_cellPosition%)
    Local l_allbinaryLayer%, l_cellPosition%
    l_allbinaryLayer = p_allbinaryLayer
    l_cellPosition = p_cellPosition
    Return 0
    Return 0
    Return 0
End Function
Function RTSLayer__m_allStop_0%(this%)
    Return 0
    Return 0
End Function
Function RTSLayer__s_getMinStaticType_0%()
    RTSLayer__clinit()
    Return 1
    Return 0
    Return 0
End Function
Function RTSLayer__s_getMaxStaticType_0%()
    RTSLayer__clinit()
    Return 4
    Return 0
    Return 0
End Function
Function RTSLayer__s_isRTSLayer_1__pO%(p_layerInterface%)
    Local l_layerInterface%, jt_0%
    RTSLayer__clinit()
    l_layerInterface = p_layerInterface
    jt_0 = (jm_getType_0(l_layerInterface) >= RTSLayer__s_getMinStaticType_0())
    If jt_0 Then
        jt_0 = (jm_getType_0(l_layerInterface) <= RTSLayer__s_getMaxStaticType_0())
    EndIf
    If jt_0 Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function RTSLayer__m_implmentsTickableInterface_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function RTSLayer__m_implmentsGameInputInterface_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function RTSLayer__m_getRootName_0%(this%)
    Return RTSLayer__uget_rootName(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_getRotationAnimationInterface_0%(this%)
    Return RTSLayer__uget_indexedButShouldBeRotationAnimationInterface(this)
    Return 0
    Return 0
End Function
Function RTSLayer__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jm_setFrame_1__hI(jm_getRotationAnimationInterface_0(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayer__m_setRotationAnimationInterface_1__pO%(this%, p_rotationAnimationInterface%)
    Local l_rotationAnimationInterface%
    l_rotationAnimationInterface = p_rotationAnimationInterface
    RTSLayer__uset_indexedButShouldBeRotationAnimationInterface(this, l_rotationAnimationInterface)
    Return 0
    Return 0
End Function
; jstr jls_8bc7c5d6680eb3a0 "processTick"

