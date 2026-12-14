; jpackage org.allbinary.game.layer.building
; jclass BuildingLayer extends AdvancedRTSGameLayer implements RotationAnimationInterfaceCompositeInterface TrackingEventListenerInterface
; jfield BuildingLayer buildingLevelCost productivity efficiency efficiencyPerLevel trackingEvent damageFloaters damageFloatersPaintableInterface healthBar pathsHashtable local timeDelayHelper
Global BuildingLayer__sinit% = 0
Function BuildingLayer__clinit%()
    If (BuildingLayer__sinit <> 0) Then
        Return 0
    EndIf
    BuildingLayer__sinit = 1
    AdvancedRTSGameLayer__clinit()
    Return 0
    Return 0
End Function
Function BuildingLayer__initFields%(this%)
    BuildingLayer__uset_timeDelayHelper(this, TimeDelayHelper__new_1(3000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingLayer__s_createSimulated_0%()
    Local l_nullAnimationInterfaceFactoryInterface%, l_nullIndexedAnimationInterfaceFactoryInterface%
    BuildingLayer__clinit()
    l_nullAnimationInterfaceFactoryInterface = NullAnimationFactory__s_getFactoryInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nullIndexedAnimationInterfaceFactoryInterface = NullIndexedAnimationFactory__s_getFactoryInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BuildingLayer__new_17(RemoteInfo__sget_REMOTE_INFO(), SimulatedBuildingPropertiesFactory__s_getInstance_0(), AdvancedRTSProperties__s_createPropertiesSimulated_0(), jgetf_NULL_GROUP_ARRAY(GroupFactory__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Health__sget_NULL_HEALTH(), NullRTSFormInputFactory__s_getInstance_0(), l_nullAnimationInterfaceFactoryInterface, l_nullIndexedAnimationInterfaceFactoryInterface, l_nullAnimationInterfaceFactoryInterface, l_nullAnimationInterfaceFactoryInterface, l_nullIndexedAnimationInterfaceFactoryInterface, NullIndexedAnimationFactory__s_getFactoryInstance_0(), RectangleFactory__sget_SINGLETON(), 0, 0)
    Return 0
    Return 0
End Function
Function BuildingLayer__init_17%(this%, p_remoteInfo%, p_buildingPropertiesFactory%, p_advancedRTSProperties%, p_groupInterface%, p_rootName%, p_name%, p_healthInterface%, p_rtsFormInput%, p_animationInterfaceFactoryInterface%, p_emptyAnimationInterfaceFactoryInterface%, p_baseAnimationInterfaceFactoryInterface%, p_buildAnimationInterfaceFactoryInterface%, p_verticleBuildAnimationInterfaceFactoryInterface%, p_proceduralAnimationInterfaceFactoryInterface%, p_rectangle%, p_x%, p_y%)
    Local l_remoteInfo%, l_buildingPropertiesFactory%, l_advancedRTSProperties%, l_groupInterface%
    Local l_rootName%, l_name%, l_healthInterface%, l_rtsFormInput%, l_animationInterfaceFactoryInterface%
    Local l_emptyAnimationInterfaceFactoryInterface%, l_baseAnimationInterfaceFactoryInterface%
    Local l_buildAnimationInterfaceFactoryInterface%, l_verticleBuildAnimationInterfaceFactoryInterface%
    Local l_proceduralAnimationInterfaceFactoryInterface%, l_rectangle%, l_x%, l_y%
    l_remoteInfo = p_remoteInfo
    l_buildingPropertiesFactory = p_buildingPropertiesFactory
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
    AdvancedRTSGameLayer__init_18(this, l_remoteInfo, NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER(), l_advancedRTSProperties, l_groupInterface, l_rootName, l_name, l_healthInterface, l_rtsFormInput, l_animationInterfaceFactoryInterface, l_emptyAnimationInterfaceFactoryInterface, l_baseAnimationInterfaceFactoryInterface, l_buildAnimationInterfaceFactoryInterface, l_verticleBuildAnimationInterfaceFactoryInterface, l_proceduralAnimationInterfaceFactoryInterface, l_rectangle, l_x, l_y, TileLayerPositionIntoViewPosition__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingLayer__initFields(this)
    jm_setCollidableInferface_1__hO__xCollidableRTSBehavior(this, CollidableRTSBehavior__new_1(1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setWaypoint_1__hO__xWaypoint(jm_getWaypointBehavior_0(this), Waypoint__new_2(this, SelectSound__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingLayer__uset_damageFloaters(this, jm_getDamageFloaters_1__hO(l_buildingPropertiesFactory, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingLayer__uset_damageFloatersPaintableInterface(this, jgetf_damageFloatersPaintableInterface(l_buildingPropertiesFactory))
    BuildingLayer__uset_healthBar(this, jm_getHealthBar_1__hO(l_buildingPropertiesFactory, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingLayer__uset_pathsHashtable(this, jm_getHashtable_0(l_buildingPropertiesFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxLevel_1__hI(this, 30)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setProductivity_1__hI(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEfficiency_1__hI(this, jm_calculateEfficiency_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingLayer__uset_efficiencyPerLevel(this, jm_getEfficiencyPerLevel_1__hO(l_buildingPropertiesFactory, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingLayer__uset_efficiency(this, BuildingLayer__uget_efficiencyPerLevel(this))
    jm_generateMoveOutOfBuildAreaPaths_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingLayer__uset_trackingEvent(this, jm_getTrackingEvent_1__hO(l_buildingPropertiesFactory, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingLayer__new_17%(p_remoteInfo%, p_buildingPropertiesFactory%, p_advancedRTSProperties%, p_groupInterface%, p_rootName%, p_name%, p_healthInterface%, p_rtsFormInput%, p_animationInterfaceFactoryInterface%, p_emptyAnimationInterfaceFactoryInterface%, p_baseAnimationInterfaceFactoryInterface%, p_buildAnimationInterfaceFactoryInterface%, p_verticleBuildAnimationInterfaceFactoryInterface%, p_proceduralAnimationInterfaceFactoryInterface%, p_rectangle%, p_x%, p_y%)
    Local this%
    BuildingLayer__clinit()
    this = jnew(jcid_BuildingLayer, jsize_BuildingLayer)
    BuildingLayer__init_17(this, p_remoteInfo, p_buildingPropertiesFactory, p_advancedRTSProperties, p_groupInterface, p_rootName, p_name, p_healthInterface, p_rtsFormInput, p_animationInterfaceFactoryInterface, p_emptyAnimationInterfaceFactoryInterface, p_baseAnimationInterfaceFactoryInterface, p_buildAnimationInterfaceFactoryInterface, p_verticleBuildAnimationInterfaceFactoryInterface, p_proceduralAnimationInterfaceFactoryInterface, p_rectangle, p_x, p_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BuildingLayer__m_initVisibility_1__pO%(this%, p_rtsPlayerLayerInterface%)
    Local l_rtsPlayerLayerInterface%, l_advancedRTSPlayerLayerInterface%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_advancedRTSPlayerLayerInterface = l_rtsPlayerLayerInterface
    If (jm_isLocalPlayer_0(l_advancedRTSPlayerLayerInterface) <> 0) Then
        BuildingLayer__uset_local(this, 1)
        jm_addVisibility_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        BuildingLayer__uset_local(this, 0)
    EndIf
    AdvancedRTSGameLayer__m_initVisibility_1__hO__xRTSPlayerLayerInterface(this, l_rtsPlayerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingLayer__m_construct_1__pO%(this%, p_rtsPlayerLayerInterface%)
    Local l_rtsPlayerLayerInterface%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    AdvancedRTSGameLayer__m_construct_1__hO__xRTSPlayerLayerInterface(this, l_rtsPlayerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(TrackingEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingLayer__m_onMovement_1__pO%(this%, p_trackingEvent%)
    Local l_trackingEvent%, l_layerInterface%, jt_0%, l_e%
    l_trackingEvent = p_trackingEvent
    Repeat
        l_layerInterface = jm_getLayerInterface_0(l_trackingEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jr_aget(jm_getGroupInterface_0(l_layerInterface), 0) <> jr_aget(jm_getGroupInterface_0(this), 0)) Then
            jm_onMovementFound_1__hO(l_layerInterface, BuildingLayer__uget_trackingEvent(this))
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
        jm_put_4__hSOSU(BuildingLayer__uget_logUtil(this), jgetf_EXCEPTION(BuildingLayer__uget_commonStrings(this)), this, jr_str(jls_78db9a4fbd56807e), l_e)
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
Function BuildingLayer__m_processBuiltTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_currentFrame%, l_size%, jt_0%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    If (jm_isDamaged_0(jm_getHealthInterface_0(this)) <> 0) Then
        jm_setAnimationInterface_1__hU(this, BuildingLayer__uget_destroyAnimationInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isAlive_0(jm_getHealthInterface_0(this)) = 0) Then
        If (jm_isReadyForExplosion_0(this) <> 0) Then
            l_currentFrame = jm_getFrame_0(BuildingLayer__uget_destroyAnimationInterface(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_size = (jm_getSize_0(BuildingLayer__uget_destroyAnimationInterface(this)) - 1)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jt_0 = (l_currentFrame = l_size)
            If jt_0 Then
                jt_0 = (jm_isTimeTNT_0(BuildingLayer__uget_timeDelayHelper(this)) = 0)
            EndIf
            If jt_0 Then
                If (jm_isAlive_0(jm_getHealthInterface_0(this)) = 0) Then
                    jm_setDestroyed_1__hZ(this, 1)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
            Else
                jm_nextFrame_0(BuildingLayer__uget_destroyAnimationInterface(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            jm_setAnimationInterface_1__hU(this, BuildingLayer__uget_destroyAnimationInterface(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hU(SecondaryPlayerQueueFactory__s_getInstance_0(), ExplosionBasicSound__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_onSmallShakeEvent_0(BuildingLayer__uget_shakeListener(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_vibrate_3__hUII(BuildingLayer__uget_vibration(this), BuildingLayer__uget_duration(this), 0, 0)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setStartTimeTNT_0(BuildingLayer__uget_timeDelayHelper(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setReadyForExplosion_1__hZ(this, 1)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        AdvancedRTSGameLayer__m_processBuiltTick_1__hO__xAllBinaryLayerManager(this, l_allBinaryLayerManager)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_nextFrame_0(BuildingLayer__uget_indexedButShouldBeRotationAnimationInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingLayer__m_calculateEfficiency_0%(this%)
    Return BuildingLayer__uget_efficiencyPerLevel(this)
    Return 0
    Return 0
End Function
Function BuildingLayer__m_getCost_0%(this%)
    Local l_total%
    l_total = jm_getCostExponential_1__hL(RTSLayerUtil__s_getInstance_0(), ((jm_getLevel_0(this) * jm_getBuildingLevelCost_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_total
    Return 0
    Return 0
End Function
Function BuildingLayer__m_getDowngradeCost_0%(this%)
    Local l_downgradeCost%
    l_downgradeCost = jm_getCostExponential_1__hL(RTSLayerUtil__s_getInstance_0(), ((((jm_getLevel_0(this) - 1)) * jm_getBuildingLevelCost_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(BuildingLayer__uget_logUtil(this), jr_concat(jr_str(jls_6e4bdf3369e39b52), jr_strOfLong(l_downgradeCost)), this, jr_str(jls_62bc00694b2b30cb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jidiv((l_downgradeCost * 9), 10)
    Return 0
    Return 0
End Function
Function BuildingLayer__m_getUpgradeCost_0%(this%)
    Local l_upgradeCost%
    l_upgradeCost = jm_getCostExponential_1__hL(RTSLayerUtil__s_getInstance_0(), ((((jm_getLevel_0(this) + 1)) * jm_getBuildingLevelCost_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_upgradeCost
    Return 0
    Return 0
End Function
Function BuildingLayer__m_downgrade_0%(this%)
    AdvancedRTSGameLayer__m_downgrade_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setProductivity_1__hI(this, (jm_getProductivity_0(this) - 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEfficiency_1__hI(this, (jm_getEfficiency_0(this) - jm_calculateEfficiency_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxHealth_1__hI(jm_getHealthInterface_0(this), (jm_getMaxHealth_0(jm_getHealthInterface_0(this)) - ((((jm_getLevel_0(this) + 1)) * 100))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingLayer__m_upgrade_0%(this%)
    AdvancedRTSGameLayer__m_upgrade_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setProductivity_1__hI(this, (jm_getProductivity_0(this) + 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEfficiency_1__hI(this, (jm_getEfficiency_0(this) + jm_calculateEfficiency_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxHealth_1__hI(jm_getHealthInterface_0(this), (jm_getMaxHealth_0(jm_getHealthInterface_0(this)) + ((jm_getLevel_0(this) * 100))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingLayer__m_getBuildingLevelCost_0%(this%)
    Return BuildingLayer__uget_buildingLevelCost(this)
    Return 0
    Return 0
End Function
Function BuildingLayer__m_setBuildingLevelCost_1__pI%(this%, p_buildingLevelCost%)
    Local l_buildingLevelCost%
    l_buildingLevelCost = p_buildingLevelCost
    BuildingLayer__uset_buildingLevelCost(this, l_buildingLevelCost)
    Return 0
    Return 0
End Function
Function BuildingLayer__m_getProductivity_0%(this%)
    Return BuildingLayer__uget_productivity(this)
    Return 0
    Return 0
End Function
Function BuildingLayer__m_setProductivity_1__pI%(this%, p_productivity%)
    Local l_productivity%
    l_productivity = p_productivity
    BuildingLayer__uset_productivity(this, l_productivity)
    Return 0
    Return 0
End Function
Function BuildingLayer__m_getEfficiency_0%(this%)
    Return BuildingLayer__uget_efficiency(this)
    Return 0
    Return 0
End Function
Function BuildingLayer__m_setEfficiency_1__pI%(this%, p_efficiency%)
    Local l_efficiency%
    l_efficiency = p_efficiency
    BuildingLayer__uset_efficiency(this, l_efficiency)
    Return 0
    Return 0
End Function
Function BuildingLayer__m_generateMoveOutOfBuildAreaPaths_0%(this%)
    Local l_occupyList%, l_surroundList%, l_NO_DIRECTION%, l_geographicMapDirectionUtil%, l_pathsList%
    Local l_occupyGeographicMapCellPosition%, l_surroundGeographicMapCellPosition%, l_list%
    Local l_index2%, jfirst_N91561%, l_index%, jfirst_N91654%
    l_occupyList = jm_getOccupyingGeographicMapCellPositionList_0(BuildingLayer__uget_geographicMapCellPositionAreaBase(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_surroundList = jm_getSurroundingGeographicMapCellPositionList_0(BuildingLayer__uget_geographicMapCellPositionAreaBase(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_NO_DIRECTION = jgetf_NO_DIRECTION(DirectionFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapDirectionUtil = GeographicMapDirectionUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathsList = 0
    l_occupyGeographicMapCellPosition = 0
    l_surroundGeographicMapCellPosition = 0
    l_list = 0
    l_index2 = (jm_size_0(l_occupyList) - 1)
    jfirst_N91561 = 1
    Repeat
        If (Not jfirst_N91561) Then
            l_index2 = (l_index2 - 1)
        EndIf
        jfirst_N91561 = 0
        If (Not (l_index2 >= 0)) Then
            Exit
        EndIf
        l_pathsList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_occupyGeographicMapCellPosition = jm_get_1__hI(l_occupyList, l_index2)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (jm_size_0(l_surroundList) - 1)
        jfirst_N91654 = 1
        Repeat
            If (Not jfirst_N91654) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N91654 = 0
            If (Not (l_index >= 0)) Then
                Exit
            EndIf
            l_surroundGeographicMapCellPosition = jm_get_1__hI(l_surroundList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_getEightDirectionFromCellPositionToAdjacentCellPosition_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition(l_geographicMapDirectionUtil, l_surroundGeographicMapCellPosition, l_occupyGeographicMapCellPosition) <> l_NO_DIRECTION) Then
                l_list = BasicArrayListS__new_1(1)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hO__xGeographicMapCellPosition(l_list, l_surroundGeographicMapCellPosition)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hO__xBasicArrayList(l_pathsList, l_list)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hOO__xGeographicMapCellPosition_BasicArrayList(BuildingLayer__uget_pathsHashtable(this), l_occupyGeographicMapCellPosition, l_pathsList)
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
Function BuildingLayer__m_getMoveOutOfBuildAreaPath_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%, l_pathsList%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_pathsList = jm_get_1__hO__xGeographicMapCellPosition(BuildingLayer__uget_pathsHashtable(this), l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_pathsList
    Return 0
    Return 0
End Function
Function BuildingLayer__m_getEndGeographicMapCellPositionList_0%(this%)
    Return jm_getSurroundingGeographicMapCellPositionList_0(BuildingLayer__uget_geographicMapCellPositionAreaBase(this))
    Return 0
    Return 0
End Function
Function BuildingLayer__m_shouldHandleStartSameAsEnd_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function BuildingLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    If (jm_isVisible_0(this) <> 0) Then
        AdvancedRTSGameLayer__m_paint_1__hO__xGraphics(this, l_graphics)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_paint_1__hO__xGraphics(BuildingLayer__uget_damageFloatersPaintableInterface(this), l_graphics)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_paint_1__hO__xGraphics(BuildingLayer__uget_healthBar(this), l_graphics)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BuildingLayer__m_damage_2__pII%(this%, p_damage%, p_damageType%)
    Local l_damage%, l_damageType%
    l_damage = p_damage
    l_damageType = p_damageType
    AdvancedRTSGameLayer__m_damage_2__hII(this, l_damage, l_damageType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hI(BuildingLayer__uget_damageFloaters(this), l_damage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_damage > 0) Then
        jm_damage_1__hI(jm_getHealthInterface_0(this), l_damage)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BuildingLayer__m_getDamage_1__pI%(this%, p_damageType%)
    Local l_damageType%
    l_damageType = p_damageType
    Return 0
    Return 0
    Return 0
End Function
Function BuildingLayer__m_addVisibility_0%(this%)
    Local l_geographicMapCellPositionArea%, l_occupyList%, l_surroundList%
    l_geographicMapCellPositionArea = BuildingLayer__uget_geographicMapCellPositionAreaBase(this)
    l_occupyList = jm_getOccupyingGeographicMapCellPositionList_0(l_geographicMapCellPositionArea)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addStationaryCellPositions_1__hO__xBasicArrayList(VisibleCellPositionsSingleton__s_getInstance_0(), l_occupyList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_surroundList = jm_getSurroundingGeographicMapCellPositionList_0(l_geographicMapCellPositionArea)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addStationaryCellPositions_1__hO__xBasicArrayList(VisibleCellPositionsSingleton__s_getInstance_0(), l_surroundList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingLayer__m_removeVisibility_0%(this%)
    Local l_occupyList%, l_surroundList%
    l_occupyList = jm_getOccupyingGeographicMapCellPositionList_0(BuildingLayer__uget_geographicMapCellPositionAreaBase(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeStationaryCellPositions_1__hO__xBasicArrayList(VisibleCellPositionsSingleton__s_getInstance_0(), l_occupyList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_surroundList = jm_getSurroundingGeographicMapCellPositionList_0(BuildingLayer__uget_geographicMapCellPositionAreaBase(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeStationaryCellPositions_1__hO__xBasicArrayList(VisibleCellPositionsSingleton__s_getInstance_0(), l_surroundList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingLayer__m_setDestroyed_1__pZ%(this%, p_destroyed%)
    Local l_destroyed%, l_damage%
    l_destroyed = p_destroyed
    AdvancedRTSGameLayer__m_setDestroyed_1__hZ(this, l_destroyed)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDestroyed_0(this) <> 0) Then
        jm_removeAll_1__hO(DropCellPositionHistory__s_getInstance_0(), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_removeListener_1__hO(TrackingEventHandler__s_getInstance_0(), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (BuildingLayer__uget_local(this) <> 0) Then
            jm_removeVisibility_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jm_isAlive_0(jm_getHealthInterface_0(this)) = 0) Then
            l_damage = jm_getMaxHealth_0(jm_getHealthInterface_0(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_damage > 10) Then
                jm_add_1__hU(SecondaryPlayerQueueFactory__s_getInstance_0(), ExplosionBasicSound__s_getInstance_0())
                If (jexc <> 0) Then
                    Return 0
                EndIf
                If (l_damage < 100) Then
                    jm_onSmallShakeEvent_0(BuildingLayer__uget_shakeListener(this))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_vibrate_3__hUII(BuildingLayer__uget_vibration(this), BuildingLayer__uget_duration(this), 0, 0)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                ElseIf (l_damage < 1000) Then
                    jm_onMediumShakeEvent_0(BuildingLayer__uget_shakeListener(this))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_vibrate_3__hUII(BuildingLayer__uget_vibration(this), (BuildingLayer__uget_duration(this) * 2), 0, 0)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                ElseIf (l_damage < 3000) Then
                    jm_onLargeShakeEvent_0(BuildingLayer__uget_shakeListener(this))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_vibrate_3__hUII(BuildingLayer__uget_vibration(this), (BuildingLayer__uget_duration(this) * 4), 0, 0)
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
Function BuildingLayer__m_createHudPaintable_0%(this%)
    Local l_buildingInfoHudPaintable%
    l_buildingInfoHudPaintable = BuildingInfoHudPaintable__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(l_buildingInfoHudPaintable, jm_getForegroundBasicColor_0(BuildingLayer__uget_allBinaryGameLayerManagerP(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRtsLayer_1__hO(l_buildingInfoHudPaintable, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_buildingInfoHudPaintable
    Return 0
    Return 0
End Function
Function BuildingLayer__m_getHudPaintable_0%(this%)
    Local l_buildingInfoHudPaintable%
    l_buildingInfoHudPaintable = BuildingInfoHudPaintable__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_buildingInfoHudPaintable
    Return 0
    Return 0
End Function
Function BuildingLayer__m_getType_0%(this%)
    Return BuildingLayer__s_getStaticType_0()
    Return 0
    Return 0
End Function
Function BuildingLayer__s_getStaticType_0%()
    BuildingLayer__clinit()
    Return 2
    Return 0
    Return 0
End Function
Function BuildingLayer__m_getRotationAnimationInterface_0%(this%)
    Return AdvancedRTSGameLayer__m_getRotationAnimationInterface_0(this)
    Return 0
    Return 0
End Function
Function BuildingLayer__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    AdvancedRTSGameLayer__m_setFrame_1__hI(this, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_62bc00694b2b30cb "getDowngradeCost"
; jstr jls_6e4bdf3369e39b52 "Cost: "
; jstr jls_78db9a4fbd56807e "onMovement"

