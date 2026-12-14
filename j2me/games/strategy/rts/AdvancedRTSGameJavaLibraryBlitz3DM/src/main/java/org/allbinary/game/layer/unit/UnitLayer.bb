; jpackage org.allbinary.game.layer.unit
; jclass UnitLayer extends AdvancedRTSGameLayer implements BuildingEventListenerInterface TrackingEventListenerInterface
; jfield UnitLayer basicColorFactory groupCommonFactory layerPartialCellPositionsUtil layerDistanceUtil angleFactory cellPositionFactory maxResourceLoad vehicleProperties accelerationBasicDecimal decelerationBasicDecimal trackingEvent damageFloaters damageFloatersPaintableInterface healthBar moveSoundInterface initResourceAnimation resourceAnimation initPathAnimation pathAnimation captionAnimationHelper decalAnimation waypointLayerInterfaceFactoryInterface resourceLoad weaponRange rtsLogHelper rotationAnimationInterfaceP movementAngle steeringInsideGeographicMapCellPosition sensorGeographicMapCellPositionList CAPITAL_EVENT
Global UnitLayer__sinit% = 0
Global UnitLayer__sv_partialPositionList% = 0
Function UnitLayer__sget_partialPositionList%()
    UnitLayer__clinit()
    Return UnitLayer__sv_partialPositionList
    Return 0
End Function
Function UnitLayer__sset_partialPositionList%(v%)
    UnitLayer__clinit()
    UnitLayer__sv_partialPositionList = v
    Return v
    Return 0
End Function
Global UnitLayer__sv_SENSOR_RANGE_MULTIPLIER% = 0
Function UnitLayer__sget_SENSOR_RANGE_MULTIPLIER%()
    UnitLayer__clinit()
    Return UnitLayer__sv_SENSOR_RANGE_MULTIPLIER
    Return 0
End Function
Function UnitLayer__sset_SENSOR_RANGE_MULTIPLIER%(v%)
    UnitLayer__clinit()
    UnitLayer__sv_SENSOR_RANGE_MULTIPLIER = v
    Return v
    Return 0
End Function
Global UnitLayer__sv_MOVE% = 0
Function UnitLayer__sget_MOVE%()
    UnitLayer__clinit()
    Return UnitLayer__sv_MOVE
    Return 0
End Function
Function UnitLayer__sset_MOVE%(v%)
    UnitLayer__clinit()
    UnitLayer__sv_MOVE = v
    Return v
    Return 0
End Function
Function UnitLayer__clinit%()
    If (UnitLayer__sinit <> 0) Then
        Return 0
    EndIf
    UnitLayer__sinit = 1
    AdvancedRTSGameLayer__clinit()
    UnitLayer__sv_partialPositionList = BasicArrayListS__new_1(4)
    UnitLayer__sv_SENSOR_RANGE_MULTIPLIER = 6
    UnitLayer__sv_MOVE = jr_str(jls_defe967ad0373b22)
    Return 0
    Return 0
End Function
Function UnitLayer__initFields%(this%)
    UnitLayer__uset_basicColorFactory(this, BasicColorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_groupCommonFactory(this, GroupCommonFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_layerPartialCellPositionsUtil(this, LayerPartialCellPositionsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_layerDistanceUtil(this, LayerDistanceUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_angleFactory(this, AngleFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_cellPositionFactory(this, CellPositionFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_accelerationBasicDecimal(this, BasicDecimal__new_1(1600))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_decelerationBasicDecimal(this, BasicDecimal__new_1(($FFFFFC18)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_resourceAnimation(this, jm_getInstance_1__hI(NullIndexedAnimationFactory__s_getFactoryInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_pathAnimation(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_captionAnimationHelper(this, CaptionAnimationHelper__new_5(jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_RESOURCE(LayerCaptionResources__s_getInstance_0())), 0), ($FFFFFFE9), ($FFFFFFE7), 6, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_resourceLoad(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_rtsLogHelper(this, RTSLayerLogHelper__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_movementAngle(this, jgetf_NOT_ANGLE(UnitLayer__uget_angleFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_steeringInsideGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_sensorGeographicMapCellPositionList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_CAPITAL_EVENT(this, CapitalEvent__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__init_25%(this%, p_remoteInfo%, p_parentLayer%, p_advancedRTSProperties%, p_groupInterface%, p_rootName%, p_name%, p_vehicleProperties%, p_healthInterface%, p_maxResourceLoad%, p_moveSoundInterface%, p_waypointLayerInterfaceFactoryInterface%, p_animationInterfaceFactoryInterface%, p_emptyAnimationInterfaceFactoryInterface%, p_baseAnimationInterfaceFactoryInterface%, p_buildAnimationInterfaceFactoryInterface%, p_verticleBuildAnimationInterfaceFactoryInterface%, p_decalAnimationInterfaceFactoryInterface%, p_resourceAnimationInterfaceFactoryInterface%, p_proceduralAnimationInterfaceFactoryInterface%, p_rectangle%, p_direction%, p_x%, p_y%, p_z%, p_viewPosition%)
    Local l_remoteInfo%, l_parentLayer%, l_advancedRTSProperties%, l_groupInterface%, l_rootName%
    Local l_name%, l_vehicleProperties%, l_healthInterface%, l_maxResourceLoad%, l_moveSoundInterface%
    Local l_waypointLayerInterfaceFactoryInterface%, l_animationInterfaceFactoryInterface%, l_emptyAnimationInterfaceFactoryInterface%
    Local l_baseAnimationInterfaceFactoryInterface%, l_buildAnimationInterfaceFactoryInterface%
    Local l_verticleBuildAnimationInterfaceFactoryInterface%, l_decalAnimationInterfaceFactoryInterface%
    Local l_resourceAnimationInterfaceFactoryInterface%, l_proceduralAnimationInterfaceFactoryInterface%
    Local l_rectangle%, l_direction%, l_x%, l_y%, l_z%, l_viewPosition%
    l_remoteInfo = p_remoteInfo
    l_parentLayer = p_parentLayer
    l_advancedRTSProperties = p_advancedRTSProperties
    l_groupInterface = p_groupInterface
    l_rootName = p_rootName
    l_name = p_name
    l_vehicleProperties = p_vehicleProperties
    l_healthInterface = p_healthInterface
    l_maxResourceLoad = p_maxResourceLoad
    l_moveSoundInterface = p_moveSoundInterface
    l_waypointLayerInterfaceFactoryInterface = p_waypointLayerInterfaceFactoryInterface
    l_animationInterfaceFactoryInterface = p_animationInterfaceFactoryInterface
    l_emptyAnimationInterfaceFactoryInterface = p_emptyAnimationInterfaceFactoryInterface
    l_baseAnimationInterfaceFactoryInterface = p_baseAnimationInterfaceFactoryInterface
    l_buildAnimationInterfaceFactoryInterface = p_buildAnimationInterfaceFactoryInterface
    l_verticleBuildAnimationInterfaceFactoryInterface = p_verticleBuildAnimationInterfaceFactoryInterface
    l_decalAnimationInterfaceFactoryInterface = p_decalAnimationInterfaceFactoryInterface
    l_resourceAnimationInterfaceFactoryInterface = p_resourceAnimationInterfaceFactoryInterface
    l_proceduralAnimationInterfaceFactoryInterface = p_proceduralAnimationInterfaceFactoryInterface
    l_rectangle = p_rectangle
    l_direction = p_direction
    l_x = p_x
    l_y = p_y
    l_z = p_z
    l_viewPosition = p_viewPosition
    AdvancedRTSGameLayer__init_18(this, l_remoteInfo, l_parentLayer, l_advancedRTSProperties, l_groupInterface, l_rootName, l_name, l_healthInterface, WaypointRTSFormInput__new_2(l_groupInterface, 1), l_animationInterfaceFactoryInterface, l_emptyAnimationInterfaceFactoryInterface, l_baseAnimationInterfaceFactoryInterface, l_buildAnimationInterfaceFactoryInterface, l_verticleBuildAnimationInterfaceFactoryInterface, l_proceduralAnimationInterfaceFactoryInterface, l_rectangle, l_x, l_y, l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__initFields(this)
    jm_setCollidableInferface_1__hO__xCollidableUnitBehavior(this, CollidableUnitBehavior__new_1(1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_waypointLayerInterfaceFactoryInterface(this, l_waypointLayerInterfaceFactoryInterface)
    UnitLayer__uset_maxResourceLoad(this, jm_shortValue_0(l_maxResourceLoad))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_moveSoundInterface(this, l_moveSoundInterface)
    If (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_DAMAGE_FLOATERS(GameFeatureFactory__s_getInstance_0())) <> 0) Then
        UnitLayer__uset_damageFloaters(this, PtsDamageFloaters__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        UnitLayer__uset_damageFloatersPaintableInterface(this, UnitLayer__uget_damageFloaters(this))
    Else
        UnitLayer__uset_damageFloatersPaintableInterface(this, NullPaintable__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        UnitLayer__uset_damageFloaters(this, DamageFloaters__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_HEALTH_BARS(GameFeatureFactory__s_getInstance_0())) <> 0) Then
        UnitLayer__uset_healthBar(this, HealthBar__new_4(this, jm_getHealthInterface_0(this), HealthBarTwodAnimation__new_2(this, jgetf_BOTTOMLEFT(BasicHudFactory__s_getInstance_0())), ($FFFFFFFF)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        UnitLayer__uset_healthBar(this, NullPaintable__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    UnitLayer__uset_decalAnimation(this, jm_getInstance_1__hI(l_decalAnimationInterfaceFactoryInterface, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_initResourceAnimation(this, jm_getInstance_1__hI(l_resourceAnimationInterfaceFactoryInterface, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrameByDirection_1__hO__xDirection(UnitLayer__uget_initResourceAnimation(this), l_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrameByDirection_1__hO__xDirection(UnitLayer__uget_decalAnimation(this), l_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_rotationAnimationInterfaceP(this, UnitLayer__uget_indexedButShouldBeRotationAnimationInterface(this))
    jm_setFrameByDirection_1__hO__xDirection(UnitLayer__uget_rotationAnimationInterfaceP(this), l_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxLevel_1__hI(this, 12)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_vehicleProperties(this, l_vehicleProperties)
    UnitLayer__uset_trackingEvent(this, TrackingEvent__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_initPathAnimation(this, PathAnimation__new_2(this, LinePathRelativeAnimation__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__new_25%(p_remoteInfo%, p_parentLayer%, p_advancedRTSProperties%, p_groupInterface%, p_rootName%, p_name%, p_vehicleProperties%, p_healthInterface%, p_maxResourceLoad%, p_moveSoundInterface%, p_waypointLayerInterfaceFactoryInterface%, p_animationInterfaceFactoryInterface%, p_emptyAnimationInterfaceFactoryInterface%, p_baseAnimationInterfaceFactoryInterface%, p_buildAnimationInterfaceFactoryInterface%, p_verticleBuildAnimationInterfaceFactoryInterface%, p_decalAnimationInterfaceFactoryInterface%, p_resourceAnimationInterfaceFactoryInterface%, p_proceduralAnimationInterfaceFactoryInterface%, p_rectangle%, p_direction%, p_x%, p_y%, p_z%, p_viewPosition%)
    Local this%
    UnitLayer__clinit()
    this = jnew(jcid_UnitLayer, jsize_UnitLayer)
    UnitLayer__init_25(this, p_remoteInfo, p_parentLayer, p_advancedRTSProperties, p_groupInterface, p_rootName, p_name, p_vehicleProperties, p_healthInterface, p_maxResourceLoad, p_moveSoundInterface, p_waypointLayerInterfaceFactoryInterface, p_animationInterfaceFactoryInterface, p_emptyAnimationInterfaceFactoryInterface, p_baseAnimationInterfaceFactoryInterface, p_buildAnimationInterfaceFactoryInterface, p_verticleBuildAnimationInterfaceFactoryInterface, p_decalAnimationInterfaceFactoryInterface, p_resourceAnimationInterfaceFactoryInterface, p_proceduralAnimationInterfaceFactoryInterface, p_rectangle, p_direction, p_x, p_y, p_z, p_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UnitLayer__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    AdvancedRTSGameLayer__m_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager(this, l_allBinaryGameLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager(UnitLayer__uget_initPathAnimation(this), l_allBinaryGameLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_updateWaypointBehavior_1__pO%(this%, p_geographicMapInterface%)
    Local l_geographicMapInterface%, l_hashtable%, l_features%, jt_0%, l_waypoint%
    l_geographicMapInterface = p_geographicMapInterface
    l_hashtable = jm_createHashtable_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hUU(l_hashtable, jgetf_ID(UnitLayer__uget_groupCommonFactory(this)), jm_getGroupInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hUO(l_hashtable, Layer__sget_ID(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hUU(l_hashtable, AllBinaryGameLayerManager__sget_ID(), UnitLayer__uget_allBinaryGameLayerManagerP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setWaypointBehavior_1__hO__xUnitWaypointBehavior2(this, UnitWaypointBehavior2__new_2(this, jm_getNextInstance_4__hOUUU(UnitLayer__uget_waypointLayerInterfaceFactoryInterface(this), l_hashtable, UnitLayer__uget_x(this), UnitLayer__uget_y(this), UnitLayer__uget_z(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (J2MEUtil__s_isHTML_0() <> 0) Then
        jt_0 = MultipassNoCacheWaypoint__new_2(this, AttackSound__s_getInstance_0())
    Else
        jt_0 = NoCacheWaypoint__new_2(this, AttackSound__s_getInstance_0())
    EndIf
    l_waypoint = jt_0
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setWaypoint_1__hO__xWaypointBase(jm_getWaypointBehavior_0(this), l_waypoint)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedRTSGameLayer__m_updateWaypointBehavior_1__hO__xBasicGeographicMap(this, l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initRangeHack_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_construct_1__pO%(this%, p_rtsPlayerLayerInterface%)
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
    jm_addListenerInterface_1__hO(WaypointEventHandlerFactory__s_getInstance_1__hU(jr_aget(jm_getGroupInterface_0(this), 0)), jm_getUnitWaypointBehavior_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(BuildingEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCurrentPathGeographicMapCellPosition_1__hO(jm_getUnitWaypointBehavior_0(this), jm_getCurrentGeographicMapCellPosition_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateSensorGeographicMapCellPositionList_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLastPathGeographicMapCellPosition_1__hU(jm_getUnitWaypointBehavior_0(this), jm_getCurrentPathGeographicMapCellPosition_0(jm_getUnitWaypointBehavior_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_updateSensorGeographicMapCellPositionList_0%(this%)
    Local l_currentGeographicMapCellPosition%, l_sensorRange%, l_geographicMapCompositeInterface%
    Local l_geographicMapInterface%, l_tiledLayer%, l_totalCells%, l_geographicMapCellPositionFactory%
    Local l_column%, l_row%, l_lastColumn%, l_lastRow%, l_firstColumn%, l_firstRow%, l_index%
    Local jfirst_N106235%, l_index2%, jfirst_N106243%, l_geographicMapCellPosition%
    If (jm_shouldProcess_0(VisibleCellPositionsSingleton__s_getInstance_0()) <> 0) Then
        l_currentGeographicMapCellPosition = jm_getCurrentGeographicMapCellPosition_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_clear_0(UnitLayer__uget_sensorGeographicMapCellPositionList(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO__xGeographicMapCellPosition(UnitLayer__uget_sensorGeographicMapCellPositionList(this), l_currentGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_sensorRange = (UnitLayer__uget_weaponRange(this) * UnitLayer__sget_SENSOR_RANGE_MULTIPLIER())
        l_geographicMapCompositeInterface = UnitLayer__uget_allBinaryGameLayerManagerP(this)
        l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_tiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_totalCells = jidiv((jidiv(l_sensorRange, jm_getCellHeight_0(l_tiledLayer))), 2)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_geographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(l_geographicMapInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_column = jm_getColumn_0(l_currentGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_row = jm_getRow_0(l_currentGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_lastColumn = (l_column + l_totalCells)
        l_lastRow = (l_row + l_totalCells)
        If (l_lastColumn > jm_getColumns_0(l_tiledLayer)) Then
            l_lastColumn = jm_getColumns_0(l_tiledLayer)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (l_lastRow > jm_getRows_0(l_tiledLayer)) Then
            l_lastRow = jm_getRows_0(l_tiledLayer)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_firstColumn = (l_column - l_totalCells)
        l_firstRow = (l_row - l_totalCells)
        If (l_firstColumn < 0) Then
            l_firstColumn = 0
        EndIf
        If (l_firstRow < 0) Then
            l_firstRow = 0
        EndIf
        l_index = (l_lastColumn - 1)
        jfirst_N106235 = 1
        Repeat
            If (Not jfirst_N106235) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N106235 = 0
            If (Not (l_index >= l_firstColumn)) Then
                Exit
            EndIf
            l_index2 = (l_lastRow - 1)
            jfirst_N106243 = 1
            Repeat
                If (Not jfirst_N106243) Then
                    l_index2 = (l_index2 - 1)
                EndIf
                jfirst_N106243 = 0
                If (Not (l_index2 >= l_firstRow)) Then
                    Exit
                EndIf
                l_geographicMapCellPosition = jm_getAt_2__hII(l_geographicMapCellPositionFactory, l_index, l_index2)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hO__xGeographicMapCellPosition(UnitLayer__uget_sensorGeographicMapCellPositionList(this), l_geographicMapCellPosition) = 0) Then
                    jm_add_1__hO__xGeographicMapCellPosition(UnitLayer__uget_sensorGeographicMapCellPositionList(this), l_geographicMapCellPosition)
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
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_getSensorGeographicMapCellPositionList_0%(this%)
    Return UnitLayer__uget_sensorGeographicMapCellPositionList(this)
    Return 0
    Return 0
End Function
Function UnitLayer__m_select_0%(this%)
    UnitLayer__uset_pathAnimation(this, UnitLayer__uget_initPathAnimation(this))
    AdvancedRTSGameLayer__m_select_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_deselect_0%(this%)
    UnitLayer__uset_pathAnimation(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedRTSGameLayer__m_deselect_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_setSelected_1__pZ%(this%, p_selected%)
    Local l_selected%
    l_selected = p_selected
    AdvancedRTSGameLayer__m_setSelected_1__hZ(this, l_selected)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_selected <> 0) Then
        If (UnitLayer__uget_debug(this) <> 0) Then
            UnitLayer__uset_rtsLogHelper(this, RTSLayerSelectedLogHelper__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        UnitLayer__uset_rtsLayer2LogHelper(this, RTSLayer2SelectedLogHelper__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        If (UnitLayer__uget_debug(this) <> 0) Then
            UnitLayer__uset_rtsLogHelper(this, RTSLayerLogHelper__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        UnitLayer__uset_rtsLayer2LogHelper(this, RTSLayer2LogHelper__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_setClosestGeographicMapCellHistory_1__pO%(this%, p_pathsList%)
    Local l_pathsList%, l_closestIndex%, l_shortestDistance%, l_currentDistance%, l_index%, jfirst_N107269%
    Local l_geographicMapCellPositionBasicArrayList%, l_geographicMapCellPosition%
    l_pathsList = p_pathsList
    jm_setClosestGeographicMapCellHistory_2__hOO(UnitLayer__uget_rtsLogHelper(this), this, l_pathsList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_closestIndex = ($FFFFFFFF)
    l_shortestDistance = Integer__sget_MAX_VALUE()
    l_currentDistance = Integer__sget_MAX_VALUE()
    l_index = (jm_size_0(l_pathsList) - 1)
    jfirst_N107269 = 1
    Repeat
        If (Not jfirst_N107269) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N107269 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_geographicMapCellPositionBasicArrayList = jm_get_1__hI(l_pathsList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_geographicMapCellPosition = jm_get_1__hI(l_geographicMapCellPositionBasicArrayList, (jm_size_0(l_geographicMapCellPositionBasicArrayList) - 1))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_currentDistance = jm_getDistanceAt_2__hOU(UnitLayer__uget_layerDistanceUtil(this), this, jm_getMidPoint_0(l_geographicMapCellPosition))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_currentDistance < l_shortestDistance) Then
            l_shortestDistance = l_currentDistance
            l_closestIndex = l_index
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_closestIndex >= 0) Then
        l_geographicMapCellPositionBasicArrayList = jm_get_1__hI(l_pathsList, l_closestIndex)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_geographicMapCellPosition = jm_get_1__hI(l_geographicMapCellPositionBasicArrayList, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_teleportTo_1__hO__xGeographicMapCellPosition(this, l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_init_2__pOO%(this%, p_geographicMapCellHistory%, p_geographicMapCellPositionBasicArrayList%)
    Local l_geographicMapCellHistory%, l_geographicMapCellPositionBasicArrayList%
    l_geographicMapCellHistory = p_geographicMapCellHistory
    l_geographicMapCellPositionBasicArrayList = p_geographicMapCellPositionBasicArrayList
    jm_trackAll_1__hO__xBasicArrayList(l_geographicMapCellHistory, l_geographicMapCellPositionBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_onMovement_1__pO%(this%, p_trackingEvent%)
    Local l_trackingEvent%, l_layerInterface%, jt_0%, l_e%
    l_trackingEvent = p_trackingEvent
    Repeat
        l_layerInterface = jm_getLayerInterface_0(l_trackingEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jr_aget(jm_getGroupInterface_0(l_layerInterface), 0) <> jr_aget(jm_getGroupInterface_0(this), 0)) Then
            jm_add_1__hO__xAdvancedRTSGameLayer(jm_getPossibleTargetList_0(jm_getUnitWaypointBehavior_0(this)), l_layerInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onMovementFound_1__hO(l_layerInterface, jm_getTrackingEvent_0(this))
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
        jm_put_4__hSOSU(UnitLayer__uget_logUtil(this), jgetf_EXCEPTION(UnitLayer__uget_commonStrings(this)), this, jr_str(jls_78db9a4fbd56807e), l_e)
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
Function UnitLayer__m_onMovementFound_1__pO%(this%, p_trackingEvent%)
    Local l_trackingEvent%, l_layerInterface%
    l_trackingEvent = p_trackingEvent
    l_layerInterface = jm_getLayerInterface_0(l_trackingEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jr_aget(jm_getGroupInterface_0(l_layerInterface), 0) <> jr_aget(jm_getGroupInterface_0(this), 0)) Then
        jm_add_1__hO__xAdvancedRTSGameLayer(jm_getPossibleTargetList_0(jm_getUnitWaypointBehavior_0(this)), l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_initRangeHack_0%(this%)
    Local l_basicWeaponPart%, l_weaponProperties%, l_sensorRange%
    l_basicWeaponPart = jr_aget(jm_getPartInterfaceArray_0(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_weaponProperties = jm_getWeaponProperties_0(l_basicWeaponPart)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_weaponRange(this, jm_getRange_0(l_weaponProperties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitLayer__uset_initRangeAnimation(this, AdjustedCircleAnimation__s_createW_4__hIIIU(UnitLayer__uget_weaponRange(this), UnitLayer__uget_weaponRange(this), jm_getWidth_0(this), jgetf_GREEN(UnitLayer__uget_basicColorFactory(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sensorRange = (UnitLayer__uget_weaponRange(this) * UnitLayer__sget_SENSOR_RANGE_MULTIPLIER())
    UnitLayer__uset_initSensorRangeAnimation(this, AdjustedCircleAnimation__s_createW_4__hIIIU(l_sensorRange, l_sensorRange, jm_getWidth_0(this), jgetf_RED(UnitLayer__uget_basicColorFactory(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initRange_1__hI(jm_getUnitWaypointBehavior_0(this), UnitLayer__uget_weaponRange(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_delay(UnitLayer__uget_fireTimeHelper(this), (jm_getReloadTime_0(l_weaponProperties)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_processBuiltTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_currentFrame%, l_size%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    If (jm_isAlive_0(jm_getHealthInterface_0(this)) = 0) Then
        If (jm_isReadyForExplosion_0(this) <> 0) Then
            l_currentFrame = jm_getFrame_0(UnitLayer__uget_destroyAnimationInterface(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_size = (jm_getSize_0(UnitLayer__uget_destroyAnimationInterface(this)) - 1)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_currentFrame = l_size) Then
                If (jm_isAlive_0(jm_getHealthInterface_0(this)) = 0) Then
                    jm_setDestroyed_1__hZ(this, 1)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
            Else
                jm_nextFrame_0(UnitLayer__uget_destroyAnimationInterface(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            jm_setAnimationInterface_1__hU(this, UnitLayer__uget_destroyAnimationInterface(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hU(SecondaryPlayerQueueFactory__s_getInstance_0(), ExplosionBasicSound__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_onSmallShakeEvent_0(UnitLayer__uget_shakeListener(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_vibrate_3__hUII(UnitLayer__uget_vibration(this), UnitLayer__uget_duration(this), 0, 0)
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
    jm_tick_0(UnitLayer__uget_captionAnimationHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_processTick_1__hO__xAllBinaryLayerManager(jm_getUnitWaypointBehavior_0(this), l_allBinaryLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_teleportTo_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%, l_point%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_point = jm_getMidPoint_0(l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPosition_3__hIIU(this, (jm_getX_0(l_point) - jm_getHalfWidth_0(this)), (jm_getY_0(l_point) - jm_getHalfHeight_0(this)), UnitLayer__uget_z(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_getCurrentGeographicMapCellPosition_0%(this%)
    Local l_geographicMapCompositeInterface%, l_geographicMapInterface%, l_geographicMapCellPosition%
    Local l_raceTrackGeographicMap%
    l_geographicMapCompositeInterface = UnitLayer__uget_allBinaryGameLayerManagerP(this)
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPosition = jm_getCellPositionAtXY_2__hUU(l_geographicMapInterface, (UnitLayer__uget_x(this) + jm_getHalfWidth_0(this)), (UnitLayer__uget_y(this) + jm_getHalfHeight_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_raceTrackGeographicMap = l_geographicMapInterface
    If (jm_isValid_1__hO__xGeographicMapCellPosition(l_raceTrackGeographicMap, l_geographicMapCellPosition) = 0) Then
        jthrow(Exception__new_1(jr_concat(jr_str(jls_8b5e691c3115ec0e), jr_strOf(l_geographicMapCellPosition))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_geographicMapCellPosition
    Return 0
    Return 0
End Function
Function UnitLayer__m_fire_2__pOO%(this%, p_layerManager%, p_gameKeyEvent%)
    Local l_layerManager%, l_gameKeyEvent%
    l_layerManager = p_layerManager
    l_gameKeyEvent = p_gameKeyEvent
    If (jm_isTimeTNT_0(UnitLayer__uget_fireTimeHelper(this)) <> 0) Then
        jm_fireAll_1__hO__xAllBinaryLayerManager(this, l_layerManager)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_reload_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_left_0%(this%)
    jm_previousRotation_0(UnitLayer__uget_initResourceAnimation(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_previousRotation_0(UnitLayer__uget_decalAnimation(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_previousRotation_0(UnitLayer__uget_rotationAnimationInterfaceP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_right_0%(this%)
    jm_nextRotation_0(UnitLayer__uget_initResourceAnimation(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_nextRotation_0(UnitLayer__uget_decalAnimation(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_nextRotation_0(UnitLayer__uget_rotationAnimationInterfaceP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_down_0%(this%)
    Local l_velocityProperties%
    l_velocityProperties = jm_getVelocityProperties_0(jm_getVehicleProperties_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isOverXYMaxForwardVelocity_0(l_velocityProperties) = 0) Then
        jm_accelerate_1__hO(this, UnitLayer__uget_decelerationBasicDecimal(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_up_0%(this%)
    Local l_velocityProperties%
    l_velocityProperties = jm_getVelocityProperties_0(jm_getVehicleProperties_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isOverXYMaxForwardVelocity_0(l_velocityProperties) = 0) Then
        jm_accelerate_1__hO(this, UnitLayer__uget_accelerationBasicDecimal(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_initInputProcessors_0%(this%)
    jr_aset(UnitLayer__uget_inputProcessorArray(this), Canvas__sget_RIGHT(), SpecialRightGameInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(UnitLayer__uget_inputProcessorArray(this), Canvas__sget_LEFT(), SpecialLeftGameInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(UnitLayer__uget_inputProcessorArray(this), Canvas__sget_KEY_NUM0(), SpecialFireGameInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(UnitLayer__uget_inputProcessorArray(this), Canvas__sget_KEY_POUND(), jr_aget(UnitLayer__uget_inputProcessorArray(this), Canvas__sget_KEY_NUM0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(UnitLayer__uget_inputProcessorArray(this), Canvas__sget_DOWN(), SpecialDownGameInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(UnitLayer__uget_inputProcessorArray(this), Canvas__sget_UP(), SpecialUpGameInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedRTSGameLayer__m_initInputProcessors_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_processInput_1__pO%(this%, p_layerManager%)
    Local l_layerManager%, l_list%, l_size%, l_index%, jfirst_N111734%, l_anyType%, l_key%
    l_layerManager = p_layerManager
    l_list = jm_getGameKeyEventList_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N111734 = 1
    Repeat
        If (Not jfirst_N111734) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N111734 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_anyType = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_key = GameKeyEventUtil__s_getKey_1__hO__xAny(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_processEvent_2__hOU(jr_aget(UnitLayer__uget_inputProcessorArray(this), l_key), l_layerManager, GameKeyEvent__sget_NONE())
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_groundFriction_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_move_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_accelerate_1__pO%(this%, p_accelerate%)
    Local l_accelerate%
    l_accelerate = p_accelerate
    jm_addVelocityi_3__hLII(jm_getVelocityProperties_0(jm_getVehicleProperties_0(this)), jm_getUnscaled_0(l_accelerate), jm_getAngle_0(jm_getAngleInfoP_0(UnitLayer__uget_rotationAnimationInterfaceP(this))), 90)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_fireAll_1__pO%(this%, p_layerManager%)
    Local l_layerManager%, l_angleInfo%, l_angle%, l_salvoInterface%
    l_layerManager = p_layerManager
    l_angleInfo = jm_getAngleInfoP_0(UnitLayer__uget_rotationAnimationInterfaceP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_angle = ((jm_getAngle_0(l_angleInfo) + UnitLayer__uget_slightAngle(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hUU(UnitLayer__uget_hashtable(this), jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 1), jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), jm_getValue_0(jm_getAt_1__hI(AngleFactory__s_getInstance_0(), l_angle))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_salvoInterface = jr_aget(jm_getPartInterfaceArray_0(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_process_3__hOII__xAllBinaryLayerManager_short_short(l_salvoInterface, l_layerManager, jr_i16(l_angle), jr_i16(90))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_downgrade_0%(this%)
    If (jm_getLevel_0(this) > 1) Then
        AdvancedRTSGameLayer__m_downgrade_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_upgrade_0%(this%)
    AdvancedRTSGameLayer__m_upgrade_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initRangeHack_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_groundFriction_0%(this%)
    Local l_vehicleFrictionProperties%
    l_vehicleFrictionProperties = jm_getVehicleFrictionProperties_0(jm_getVehicleProperties_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_friction_2__hUI(jm_getVehicleFrictionProperties_0(jm_getVehicleProperties_0(this)), jm_getVelocityProperties_0(jm_getVehicleProperties_0(this)), jm_getTireFrictionNominator_0(l_vehicleFrictionProperties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_trackTo_1__pS%(this%, p_reason%)
    Local l_reason%, l_waypointBehaviorBase%, l_nextUnvisitedPathGeographicMapCellPosition%
    Local l_point%, l_dx%, l_dy%
    l_reason = p_reason
    l_waypointBehaviorBase = UnitLayer__uget_waypointBehaviorBase(this)
    l_nextUnvisitedPathGeographicMapCellPosition = jm_getNextUnvisitedPathGeographicMapCellPosition_0(l_waypointBehaviorBase)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_point = jm_getMidPoint_0(l_nextUnvisitedPathGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dx = (((jm_getXP_0(this) + jm_getHalfWidth_0(this))) - jm_getX_0(l_point))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_dy = (((jm_getYP_0(this) + jm_getHalfHeight_0(this))) - jm_getY_0(l_point))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_trackTo_5__hOOIIS(UnitLayer__uget_rtsLogHelper(this), this, l_nextUnvisitedPathGeographicMapCellPosition, l_dx, l_dy, l_reason)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_trackToDXY_2__hII(this, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_trackToDXY_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%, l_angleOfTarget%
    l_dx = p_dx
    l_dy = p_dy
    l_angleOfTarget = 0
    jm_trackToDXYTargetAngle_3__hIII(this, l_dx, l_dy, l_angleOfTarget)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_turnTo_3__pIII%(this%, p_dx%, p_dy%, p_targetAngle%)
    Local l_dx%, l_dy%, l_targetAngle%, l_waypointBehaviorBase%, l_nextUnvisitedPathGeographicMapCellPosition%
    Local l_evading%, l_angleInfo%, l_angle%, l_gameKeyEventFactory%, jt_0%, jt_1%, jt_2%, jt_3%
    Local jt_4%, jt_5%, l_deltaAngle2%
    l_dx = p_dx
    l_dy = p_dy
    l_targetAngle = p_targetAngle
    l_waypointBehaviorBase = UnitLayer__uget_waypointBehaviorBase(this)
    l_nextUnvisitedPathGeographicMapCellPosition = jm_getNextUnvisitedPathGeographicMapCellPosition_0(l_waypointBehaviorBase)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_evading = 0
    If (jm_getSensorAction_0(jm_getUnitWaypointBehavior_0(this)) = jgetf_EVADE(SensorActionFactory__s_getInstance_0())) Then
        jm_evade_1__hO(UnitLayer__uget_rtsLogHelper(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_evading = 1
        l_targetAngle = (l_targetAngle + 180)
    EndIf
    l_angleInfo = jm_getAngleInfoP_0(UnitLayer__uget_rotationAnimationInterfaceP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_angle = jm_adjustAngleToFrameAngle_1__hI(FrameUtil__s_getInstance_0(), (jm_getAngle_0(l_angleInfo) - 270))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_turnTo_8__hOIIOIOZI(UnitLayer__uget_rtsLogHelper(this), this, l_dx, l_dy, l_angleInfo, l_angle, UnitLayer__uget_movementAngle(this), l_evading, l_targetAngle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameKeyEventFactory = GameKeyEventFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((l_dx = 0) And (l_dy = 0)) Then
        jm_doneMoving_1__hO(UnitLayer__uget_rtsLogHelper(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 1
    ElseIf ((jm_getValue_0(UnitLayer__uget_movementAngle(this))) = l_angle) Then
        jt_0 = (l_dx > 0)
        If jt_0 Then
            jt_0 = (UnitLayer__uget_movementAngle(this) = jgetf_LEFT(UnitLayer__uget_angleFactory(this)))
        EndIf
        If jt_0 Then
            jm_movingLeft_1__hO(UnitLayer__uget_rtsLogHelper(this), this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return 0
        EndIf
        jt_1 = (l_dx < 0)
        If jt_1 Then
            jt_1 = (UnitLayer__uget_movementAngle(this) = jgetf_RIGHT(UnitLayer__uget_angleFactory(this)))
        EndIf
        If jt_1 Then
            jm_movingRight_1__hO(UnitLayer__uget_rtsLogHelper(this), this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return 0
        EndIf
        jt_2 = (l_dy > 0)
        If jt_2 Then
            jt_2 = (UnitLayer__uget_movementAngle(this) = jgetf_UP(UnitLayer__uget_angleFactory(this)))
        EndIf
        If jt_2 Then
            jm_movingUp_1__hO(UnitLayer__uget_rtsLogHelper(this), this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return 0
        EndIf
        jt_3 = (l_dy < 0)
        If jt_3 Then
            jt_3 = (UnitLayer__uget_movementAngle(this) = jgetf_DOWN(UnitLayer__uget_angleFactory(this)))
        EndIf
        If jt_3 Then
            jm_movingDown_1__hO(UnitLayer__uget_rtsLogHelper(this), this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return 0
        EndIf
        jm_currentMoveEnded_1__hO(UnitLayer__uget_rtsLogHelper(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jt_4 = (UnitLayer__uget_movementAngle(this) = jgetf_LEFT(UnitLayer__uget_angleFactory(this)))
        If Not jt_4 Then
            jt_4 = (UnitLayer__uget_movementAngle(this) = jgetf_RIGHT(UnitLayer__uget_angleFactory(this)))
        EndIf
        If jt_4 Then
            jm_handleDeltalY_2__hII(this, l_dx, l_dy)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jt_5 = (UnitLayer__uget_movementAngle(this) = jgetf_UP(UnitLayer__uget_angleFactory(this)))
            If Not jt_5 Then
                jt_5 = (UnitLayer__uget_movementAngle(this) = jgetf_DOWN(UnitLayer__uget_angleFactory(this)))
            EndIf
            If jt_5 Then
                jm_handleDeltalX_2__hII(this, l_dx, l_dy)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
        Return 1
    Else
        If (l_nextUnvisitedPathGeographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
            If (UnitLayer__uget_steeringInsideGeographicMapCellPosition(this) <> l_nextUnvisitedPathGeographicMapCellPosition) Then
                If ((jr_iabs(l_dx) > jr_iabs(l_dy)) And (l_dy <> 0)) Then
                    jm_handleDeltalY_2__hII(this, l_dx, l_dy)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                ElseIf (l_dx <> 0) Then
                    jm_handleDeltalX_2__hII(this, l_dx, l_dy)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                Else
                    jm_handleDeltalY_2__hII(this, l_dx, l_dy)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
            EndIf
            l_deltaAngle2 = (jm_getValue_0(UnitLayer__uget_movementAngle(this)) - l_angle)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_deltaAngle2 > 0) Then
                jm_rotateRight_1__hO(UnitLayer__uget_rtsLogHelper(this), this)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_add_1__hU(jm_getGameKeyEventList_0(this), jm_getInstanceForKey_2__hOU(l_gameKeyEventFactory, this, Canvas__sget_RIGHT()))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                jm_rotateLeft_1__hO(UnitLayer__uget_rtsLogHelper(this), this)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_add_1__hU(jm_getGameKeyEventList_0(this), jm_getInstanceForKey_2__hOU(l_gameKeyEventFactory, this, Canvas__sget_LEFT()))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return 1
        Else
            jm_noRotation_1__hO(UnitLayer__uget_rtsLogHelper(this), this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_handleDeltalX_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%, l_waypointBehaviorBase%, l_nextUnvisitedPathGeographicMapCellPosition%
    l_dx = p_dx
    l_dy = p_dy
    l_waypointBehaviorBase = UnitLayer__uget_waypointBehaviorBase(this)
    l_nextUnvisitedPathGeographicMapCellPosition = jm_getNextUnvisitedPathGeographicMapCellPosition_0(l_waypointBehaviorBase)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_dx > 0) Then
        UnitLayer__uset_movementAngle(this, jgetf_LEFT(UnitLayer__uget_angleFactory(this)))
        UnitLayer__uset_steeringInsideGeographicMapCellPosition(this, l_nextUnvisitedPathGeographicMapCellPosition)
    Else
        UnitLayer__uset_movementAngle(this, jgetf_RIGHT(UnitLayer__uget_angleFactory(this)))
        UnitLayer__uset_steeringInsideGeographicMapCellPosition(this, l_nextUnvisitedPathGeographicMapCellPosition)
    EndIf
    jm_handle_2__hOO(UnitLayer__uget_rtsLogHelper(this), this, UnitLayer__uget_movementAngle(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_handleDeltalY_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%, l_waypointBehaviorBase%, l_nextUnvisitedPathGeographicMapCellPosition%
    l_dx = p_dx
    l_dy = p_dy
    l_waypointBehaviorBase = UnitLayer__uget_waypointBehaviorBase(this)
    l_nextUnvisitedPathGeographicMapCellPosition = jm_getNextUnvisitedPathGeographicMapCellPosition_0(l_waypointBehaviorBase)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_dy > 0) Then
        UnitLayer__uset_movementAngle(this, jgetf_UP(UnitLayer__uget_angleFactory(this)))
        UnitLayer__uset_steeringInsideGeographicMapCellPosition(this, l_nextUnvisitedPathGeographicMapCellPosition)
    Else
        UnitLayer__uset_movementAngle(this, jgetf_DOWN(UnitLayer__uget_angleFactory(this)))
        UnitLayer__uset_steeringInsideGeographicMapCellPosition(this, l_nextUnvisitedPathGeographicMapCellPosition)
    EndIf
    jm_handle_2__hOO(UnitLayer__uget_rtsLogHelper(this), this, UnitLayer__uget_movementAngle(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_trackToDXYTargetAngle_3__pIII%(this%, p_dx%, p_dy%, p_targetAngle%)
    Local l_dx%, l_dy%, l_targetAngle%, l_list%, l_index%, jfirst_N116699%, l_steeringVisitor%
    Local l_anyType%
    l_dx = p_dx
    l_dy = p_dy
    l_targetAngle = p_targetAngle
    l_list = jm_getSteeringVisitorList_0(jm_getUnitWaypointBehavior_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(l_list) > 0) Then
        l_index = (jm_size_0(l_list) - 1)
        jfirst_N116699 = 1
        Repeat
            If (Not jfirst_N116699) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N116699 = 0
            If (Not (l_index >= 0)) Then
                Exit
            EndIf
            l_steeringVisitor = jm_get_1__hI(l_list, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_anyType = jm_visit_1__hO(l_steeringVisitor, this)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_anyType = 0) Then
                jm_removeAt_1__hI(l_list, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_fireOrMove_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_turnTo_3__hIII(this, l_dx, l_dy, l_targetAngle) = 0) Then
        jm_fireOrMove_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_fireOrMove_0%(this%)
    Local l_gameKeyEventFactory%, jt_0%
    l_gameKeyEventFactory = GameKeyEventFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_needToMove_0(jm_getUnitWaypointBehavior_0(this)) <> 0) Then
        jm_steeringUp_1__hO(UnitLayer__uget_rtsLayer2LogHelper(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jt_0 = (UnitLayer__uget_showMoreCaptionStates(this) <> 0)
        If jt_0 Then
            jt_0 = (jm_isShowing_0(UnitLayer__uget_captionAnimationHelper(this)) = 0)
        EndIf
        If jt_0 Then
            jm_update_2__hSU(UnitLayer__uget_captionAnimationHelper(this), UnitLayer__sget_MOVE(), jgetf_GREEN(UnitLayer__uget_basicColorFactory(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_add_1__hU(jm_getGameKeyEventList_0(this), jm_getInstanceForKey_2__hOU(l_gameKeyEventFactory, this, Canvas__sget_UP()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_update_2__hSU(UnitLayer__uget_captionAnimationHelper(this), jgetf_FIRE(CommonPhoneStrings__s_getInstance_0()), jgetf_RED(UnitLayer__uget_basicColorFactory(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_steeringFireOrStop_1__hO(UnitLayer__uget_rtsLayer2LogHelper(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_allStop_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(jm_getGameKeyEventList_0(this), jm_getInstanceForKey_2__hOI(l_gameKeyEventFactory, this, Canvas__sget_KEY_NUM0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_fireEvent_1__hO(TrackingEventHandler__s_getInstance_0(), jm_getTrackingEvent_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_move_0%(this%)
    Local l_velocityProperties%, l_velocityXScaled%, l_velocityYScaled%, l_geographicMapCompositeInterface%
    Local l_geographicMapInterface%, l_cellPosition%, l_tiledLayer%, l_tiledLayerUtil%, l_x%
    Local l_y%, l_allbinaryLayer%, jt_0%, jt_1%, l_e%
    Repeat
        l_velocityProperties = jm_getVelocityProperties_0(jm_getVehicleProperties_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_velocityXScaled = jm_getScaled_0(jm_getVelocityXBasicDecimalP_0(l_velocityProperties))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_velocityYScaled = jm_getScaled_0(jm_getVelocityYBasicDecimalP_0(l_velocityProperties))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_move_0(jm_getUnitWaypointBehavior_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If ((l_velocityXScaled <> 0) Or (l_velocityYScaled <> 0)) Then
            jm_setMoving_1__hZ(jm_getUnitWaypointBehavior_0(this), 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_geographicMapCompositeInterface = UnitLayer__uget_allBinaryGameLayerManagerP(this)
            l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_getAllDXY_5__hOOIIU(UnitLayer__uget_layerPartialCellPositionsUtil(this), l_geographicMapInterface, this, l_velocityXScaled, l_velocityYScaled, UnitLayer__s_getPartialpositionlist_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            l_cellPosition = jm_getCellPositionWithDrop_1__hU(DropCellPositionHistory__s_getInstance_0(), UnitLayer__s_getPartialpositionlist_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_cellPosition = jgetf_NONE(UnitLayer__uget_cellPositionFactory(this))) Then
                l_tiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_tiledLayerUtil = TiledLayerUtil__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_x = (UnitLayer__uget_x(this) + l_velocityXScaled)
                l_y = (UnitLayer__uget_y(this) + l_velocityYScaled)
                l_x = jm_keepOnMapX_3__hOII__xAllBinaryTiledLayer_int_int(l_tiledLayerUtil, l_tiledLayer, l_x, jm_getWidth_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_y = jm_keepOnMapY_3__hOII__xAllBinaryTiledLayer_int_int(l_tiledLayerUtil, l_tiledLayer, l_y, jm_getHeight_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setPosition_3__hIIU(this, l_x, l_y, UnitLayer__uget_z(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                l_allbinaryLayer = jm_getLayerInterface_1__hO__xGeographicMapCellPosition(DropCellPositionHistory__s_getInstance_0(), l_cellPosition)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setMovingFromStopped_1__hZ(jm_getUnitWaypointBehavior_0(this), 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_addBuildingChase_2__hOO__xAllBinaryLayer_GeographicMapCellPosition(jm_getUnitWaypointBehavior_0(this), l_allbinaryLayer, l_cellPosition)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        If (jm_isMoving_0(jm_getUnitWaypointBehavior_0(this)) <> 0) Then
            jm_fireEvent_1__hO(TrackingEventHandler__s_getInstance_0(), jm_getTrackingEvent_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_setMovingFromStopped_1__hZ(jm_getUnitWaypointBehavior_0(this), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_0 = (jm_isMovingFromStopped_0(jm_getUnitWaypointBehavior_0(this)) <> 0)
        If jt_0 Then
            jt_0 = (jm_isVisible_0(this) <> 0)
        EndIf
        If jt_0 Then
            jm_add_1__hO(SecondaryPlayerQueueFactory__s_getInstance_0(), UnitLayer__uget_moveSoundInterface(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(UnitLayer__uget_logUtil(this), jgetf_EXCEPTION(UnitLayer__uget_commonStrings(this)), this, jr_str(jls_3734a903022249b3), l_e)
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
Function UnitLayer__m_allStop_0%(this%)
    Local l_velocityProperties%
    l_velocityProperties = jm_getVelocityProperties_0(jm_getVehicleProperties_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setint_1__hI(jm_getVelocityXBasicDecimalP_0(l_velocityProperties), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setint_1__hI(jm_getVelocityYBasicDecimalP_0(l_velocityProperties), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_viewPosition%, l_viewX%, l_viewY%
    l_graphics = p_graphics
    If (jm_isVisible_0(this) <> 0) Then
        AdvancedRTSGameLayer__m_paint_1__hO__xGraphics(this, l_graphics)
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
        jm_paintXY_3__hOII__xGraphics_int_int(UnitLayer__uget_decalAnimation(this), l_graphics, l_viewX, l_viewY)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_paintXY_3__hOII__xGraphics_int_int(UnitLayer__uget_rangeAnimation(this), l_graphics, l_viewX, l_viewY)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_paintXY_3__hOII__xGraphics_int_int(UnitLayer__uget_sensorRangeAnimation(this), l_graphics, l_viewX, l_viewY)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_paint_1__hO__xGraphics(UnitLayer__uget_damageFloatersPaintableInterface(this), l_graphics)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_paint_1__hO__xGraphics(UnitLayer__uget_healthBar(this), l_graphics)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_paintXY_3__hOII__xGraphics_int_int(UnitLayer__uget_captionAnimationHelper(this), l_graphics, l_viewX, l_viewY)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_paintXY_3__hOII__xGraphics_int_int(UnitLayer__uget_pathAnimation(this), l_graphics, l_viewX, l_viewY)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_paintXY_3__hOII__xGraphics_int_int(UnitLayer__uget_resourceAnimation(this), l_graphics, l_viewX, l_viewY)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_onBuildingEvent_1__pO%(this%, p_event%)
    Local l_event%, l_buildingLayer%
    l_event = p_event
    l_buildingLayer = jm_getRtsLayer_0(l_event)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_moveAwayFromBuilding_1__hO__xBuildingLayer(jm_getUnitWaypointBehavior_0(this), l_buildingLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_getVehicleProperties_0%(this%)
    Return UnitLayer__uget_vehicleProperties(this)
    Return 0
    Return 0
End Function
Function UnitLayer__m_damage_2__pII%(this%, p_damage%, p_damageType%)
    Local l_damage%, l_damageType%
    l_damage = p_damage
    l_damageType = p_damageType
    AdvancedRTSGameLayer__m_damage_2__hII(this, l_damage, l_damageType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hI(UnitLayer__uget_damageFloaters(this), l_damage)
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
Function UnitLayer__m_getDamage_1__pI%(this%, p_damageType%)
    Local l_damageType%
    l_damageType = p_damageType
    Return 0
    Return 0
    Return 0
End Function
Function UnitLayer__m_setDestroyed_1__pZ%(this%, p_destroyed%)
    Local l_destroyed%, l_damage%
    l_destroyed = p_destroyed
    jm_putF_3__hSOS(UnitLayer__uget_logUtil(this), jgetf_START(UnitLayer__uget_commonStrings(this)), this, jr_str(jls_f0ef50bbde020d73))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedRTSGameLayer__m_setDestroyed_1__hZ(this, l_destroyed)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDestroyed_0(this) <> 0) Then
        jm_removeListener_1__hO(WaypointEventHandlerFactory__s_getInstance_1__hU(jr_aget(jm_getGroupInterface_0(this), 0)), jm_getUnitWaypointBehavior_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_removeListener_1__hO(TrackingEventHandler__s_getInstance_0(), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_removeListener_1__hO(BuildingEventHandler__s_getInstance_0(), this)
        If (jexc <> 0) Then
            Return 0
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
                    jm_onSmallShakeEvent_0(UnitLayer__uget_shakeListener(this))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_vibrate_3__hUII(UnitLayer__uget_vibration(this), UnitLayer__uget_duration(this), 0, 0)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                ElseIf (l_damage < 1000) Then
                    jm_onMediumShakeEvent_0(UnitLayer__uget_shakeListener(this))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_vibrate_3__hUII(UnitLayer__uget_vibration(this), (UnitLayer__uget_duration(this) * 2), 0, 0)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                ElseIf (l_damage < 3000) Then
                    jm_onLargeShakeEvent_0(UnitLayer__uget_shakeListener(this))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_vibrate_3__hUII(UnitLayer__uget_vibration(this), (UnitLayer__uget_duration(this) * 4), 0, 0)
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
Function UnitLayer__m_getLoad_0%(this%)
    Return UnitLayer__uget_resourceLoad(this)
    Return 0
    Return 0
End Function
Function UnitLayer__m_clearResourceAnimation_0%(this%)
    UnitLayer__uset_resourceAnimation(this, jm_getInstance_1__hI(NullIndexedAnimationFactory__s_getFactoryInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_setLoad_1__pI%(this%, p_resource%)
    Local l_resource%
    l_resource = p_resource
    If (l_resource > 0) Then
        UnitLayer__uset_resourceAnimation(this, UnitLayer__uget_initResourceAnimation(this))
    Else
        jm_clearResourceAnimation_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    UnitLayer__uset_resourceLoad(this, l_resource)
    Return 0
    Return 0
End Function
Function UnitLayer__m_addLoad_1__pI%(this%, p_resource%)
    Local l_resource%
    l_resource = p_resource
    UnitLayer__uset_resourceLoad(this, (UnitLayer__uget_resourceLoad(this) + l_resource))
    Return 0
    Return 0
End Function
Function UnitLayer__m_handleCost_1__pO%(this%, p_ownerLayer%)
    Local l_ownerLayer%
    l_ownerLayer = p_ownerLayer
    If (jm_getLoad_0(this) > 0) Then
        jm_setValue_1__hI(UnitLayer__uget_CAPITAL_EVENT(this), jm_getLoad_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_fireEvent_1__hO(CapitalEventHandlerFactory__s_getInstance_1__hU(jr_aget(jm_getGroupInterface_0(l_ownerLayer), 0)), UnitLayer__uget_CAPITAL_EVENT(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setLoad_1__hI(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UnitLayer__m_createHudPaintable_0%(this%)
    Local l_rtsLayerHudPaintable%
    l_rtsLayerHudPaintable = RTSLayerHudPaintable__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(l_rtsLayerHudPaintable, jm_getForegroundBasicColor_0(UnitLayer__uget_allBinaryGameLayerManagerP(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRtsLayer_1__hO(l_rtsLayerHudPaintable, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_rtsLayerHudPaintable
    Return 0
    Return 0
End Function
Function UnitLayer__m_getHudPaintable_0%(this%)
    Local l_rtsLayerHudPaintable%
    l_rtsLayerHudPaintable = RTSLayerHudPaintable__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_rtsLayerHudPaintable
    Return 0
    Return 0
End Function
Function UnitLayer__m_getType_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function UnitLayer__s_getStaticType_0%()
    UnitLayer__clinit()
    Return 1
    Return 0
    Return 0
End Function
Function UnitLayer__m_getUnitWaypointBehavior_0%(this%)
    Return jm_getWaypointBehavior_0(this)
    Return 0
    Return 0
End Function
Function UnitLayer__m_getTrackingEvent_0%(this%)
    Return UnitLayer__uget_trackingEvent(this)
    Return 0
    Return 0
End Function
Function UnitLayer__m_getCaptionAnimationHelper_0%(this%)
    Return UnitLayer__uget_captionAnimationHelper(this)
    Return 0
    Return 0
End Function
Function UnitLayer__m_isSelfUpgradeable_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function UnitLayer__m_getMaxResourceLoad_0%(this%)
    Return UnitLayer__uget_maxResourceLoad(this)
    Return 0
    Return 0
End Function
Function UnitLayer__s_getPartialpositionlist_0%()
    UnitLayer__clinit()
    Return UnitLayer__sget_partialPositionList()
    Return 0
    Return 0
End Function
; jstr jls_3734a903022249b3 "move"
; jstr jls_78db9a4fbd56807e "onMovement"
; jstr jls_8b5e691c3115ec0e "Position is not really on the map: "
; jstr jls_defe967ad0373b22 "Moving"
; jstr jls_f0ef50bbde020d73 "setDestroyed"

