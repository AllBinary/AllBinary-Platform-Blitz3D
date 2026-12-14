; jpackage org.allbinary.game.input.form
; jclass BuildingRTSFormInput extends RTSFormInput
; jfield BuildingRTSFormInput isUnitProducer buildOnPathGameNotificationEvent spotTakenGameNotificationEvent selectBuildSpotGameNotificationEvent roadCollisionGameNotificationEvent noMoneyGameNotificationEvent buildingCollisionGameNotificationEvent structureToCloseCollisionGameNotificationEvent buildingGameNotificationEvent mapEdgeGameNotificationEvent dropCellPositionHistory
Global BuildingRTSFormInput__sinit% = 0
Function BuildingRTSFormInput__clinit%()
    If (BuildingRTSFormInput__sinit <> 0) Then
        Return 0
    EndIf
    BuildingRTSFormInput__sinit = 1
    RTSFormInput__clinit()
    Return 0
    Return 0
End Function
Function BuildingRTSFormInput__initFields%(this%)
    BuildingRTSFormInput__uset_dropCellPositionHistory(this, DropCellPositionHistory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingRTSFormInput__init_2%(this%, p_groupInterface%, p_isUnitProducer%)
    Local l_groupInterface%, l_isUnitProducer%, l_smallIntegerSingletonFactory%, l_basicColorFactory%
    l_groupInterface = p_groupInterface
    l_isUnitProducer = p_isUnitProducer
    RTSFormInput__init_1(this, l_groupInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingRTSFormInput__initFields(this)
    BuildingRTSFormInput__uset_isUnitProducer(this, l_isUnitProducer)
    l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicColorFactory = BasicColorFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingRTSFormInput__uset_buildOnPathGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_BUILD_ON_PATH(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_PINK(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingRTSFormInput__uset_spotTakenGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_SPOT_TAKEN(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_PINK(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingRTSFormInput__uset_selectBuildSpotGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_SELECT_BUILD_SPOT(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_PINK(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingRTSFormInput__uset_roadCollisionGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_ROAD_COLLISION(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_PINK(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingRTSFormInput__uset_noMoneyGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_NO_MONEY(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_PINK(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingRTSFormInput__uset_buildingCollisionGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_BUILDING_COLLISION(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_PINK(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingRTSFormInput__uset_structureToCloseCollisionGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_STRUCTURE_TO_CLOSE(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_PINK(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingRTSFormInput__uset_buildingGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_BUILDING(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_PINK(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingRTSFormInput__uset_mapEdgeGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_MAP_EDGE(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_PINK(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingRTSFormInput__new_2%(p_groupInterface%, p_isUnitProducer%)
    Local this%
    BuildingRTSFormInput__clinit()
    this = jnew(jcid_BuildingRTSFormInput, jsize_BuildingRTSFormInput)
    BuildingRTSFormInput__init_2(this, p_groupInterface, p_isUnitProducer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BuildingRTSFormInput__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%, l_geographicMapCompositeInterface%, l_geographicMapInterface%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    RTSFormInput__m_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager(this, l_allBinaryGameLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCompositeInterface = l_allBinaryGameLayerManager
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(BuildingRTSFormInput__uget_buildOnPathGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(BuildingRTSFormInput__uget_spotTakenGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(BuildingRTSFormInput__uget_selectBuildSpotGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(BuildingRTSFormInput__uget_roadCollisionGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(BuildingRTSFormInput__uget_noMoneyGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(BuildingRTSFormInput__uget_buildingCollisionGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(BuildingRTSFormInput__uget_structureToCloseCollisionGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(BuildingRTSFormInput__uget_buildingGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(BuildingRTSFormInput__uget_mapEdgeGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingRTSFormInput__m_processGameSpecific_5__pOOOOI%(this%, p_associatedRtsLayer%, p_rtsPlayerLayerInterface%, p_layerManager%, p_item%, p_itemIndex%)
    Local l_associatedRtsLayer%, l_rtsPlayerLayerInterface%, l_layerManager%, l_item%, l_itemIndex%
    l_associatedRtsLayer = p_associatedRtsLayer
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_item = p_item
    l_itemIndex = p_itemIndex
    RTSFormInput__m_process_1__hO__xAllBinaryLayerManager(this, l_layerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_buildFromMotionInput_4__hOOOI__xRTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int(this, l_rtsPlayerLayerInterface, l_layerManager, l_item, l_itemIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingRTSFormInput__m_isPositionBlocked_0%(this%)
    Return jm_isCellPositionWithDrop_1__hU(BuildingRTSFormInput__uget_dropCellPositionHistory(this), jm_getSelectedGeographicCellPosition_0(this))
    Return 0
    Return 0
End Function
Function BuildingRTSFormInput__m_isDemoLocked_1__pO%(this%, p_item%)
    Local l_item%, l_factoryItem%, l_layerInterfaceFactoryInterface%, jt_0%
    l_item = p_item
    l_factoryItem = l_item
    l_layerInterfaceFactoryInterface = jm_getLayerInterfaceFactoryInterface_0(l_factoryItem)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isLocked_0(LockedUtil__s_getInstance_0()) <> 0)
    If jt_0 Then
        jt_0 = (jm_isDemoLocked_0(l_layerInterfaceFactoryInterface) <> 0)
    EndIf
    If jt_0 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingRTSFormInput__m_buildFromMotionInput_4__pOOOI%(this%, p_rtsPlayerLayerInterface%, p_layerManager%, p_item%, p_itemIndex%)
    Local l_rtsPlayerLayerInterface%, l_layerManager%, l_item%, l_itemIndex%, l_commonStrings%
    Local l_geographicMapCompositeInterface%, l_geographicMapInterface%, l_geographicMapCellPosition%
    Local l_geographicMapCellType%, l_raceTrackGeographicMapCellTypeFactory%, l_positionedLayer%
    Local l_cellPoint%, l_rtsLayer%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_item = p_item
    l_itemIndex = p_itemIndex
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(BuildingRTSFormInput__uget_logUtil(this), jgetf_START(l_commonStrings), this, jr_str(jls_44fe0655edef7c25))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_layerManager = 0) Then
        jthrow(RuntimeException__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_geographicMapCompositeInterface = l_layerManager
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDemoLocked_1__hO__xABCustomItem(this, l_item) <> 0) Then
        jm_add_1__hU(l_rtsPlayerLayerInterface, ErrorSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_fireWithColor_1__hU(LockedFeatureNotificationUtil__s_getInstance_0(), jm_getForegroundBasicColor_0(l_geographicMapInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    l_geographicMapCellPosition = jm_getSelectedGeographicCellPosition_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_geographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        If (jm_isPositionBlocked_0(this) = 0) Then
            l_geographicMapCellType = jm_getCellTypeAt_1__hO__xGeographicMapCellPosition(l_geographicMapInterface, l_geographicMapCellPosition)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_raceTrackGeographicMapCellTypeFactory = jm_getGeographicMapCellTypeFactory_0(l_geographicMapInterface)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_isPath_1__hO__xGeographicMapCellType(l_raceTrackGeographicMapCellTypeFactory, l_geographicMapCellType) = 0) Then
                If (jr_aget(BuildingRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_itemIndex) = CollidableDestroyableDamageableLayer__s_getNullInstance_0()) Then
                    jr_aset(BuildingRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_itemIndex, jm_getInstance_3__hOOO__xAllBinaryLayerManager_ABCustomItem_GeographicMapCellPosition(this, l_layerManager, l_item, l_geographicMapCellPosition))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                Else
                    l_positionedLayer = jr_aget(BuildingRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_itemIndex)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    l_cellPoint = jm_getPoint_0(l_geographicMapCellPosition)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_setPosition_3__hIII(l_positionedLayer, jm_getX_0(l_cellPoint), jm_getY_0(l_cellPoint), jm_getZ_0(l_cellPoint))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_update_1__hO__xBasicGeographicMap(jgetf_geographicMapCellPositionAreaBase(l_positionedLayer), l_geographicMapInterface)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
                l_rtsLayer = jr_aget(BuildingRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_itemIndex)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_attemptBuild_4__hOOOI__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer_int(this, l_rtsPlayerLayerInterface, l_layerManager, l_rtsLayer, l_itemIndex)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                jm_add_1__hU(l_rtsPlayerLayerInterface, ErrorSound__s_getInstance_0())
                If (jexc <> 0) Then
                    Return 0
                EndIf
                If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
                    jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), BuildingRTSFormInput__uget_buildOnPathGameNotificationEvent(this))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
            EndIf
        Else
            jm_add_1__hU(l_rtsPlayerLayerInterface, ErrorSound__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
                jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), BuildingRTSFormInput__uget_spotTakenGameNotificationEvent(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    Else
        jm_add_1__hU(l_rtsPlayerLayerInterface, ErrorSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
            jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), BuildingRTSFormInput__uget_selectBuildSpotGameNotificationEvent(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BuildingRTSFormInput__m_attemptBuild_4__pOOOI%(this%, p_rtsPlayerLayerInterface%, p_layerManager%, p_layerInterface%, p_itemIndex%)
    Local l_rtsPlayerLayerInterface%, l_layerManager%, l_layerInterface%, l_itemIndex%, l_geographicMapCellPositionArea%
    Local l_occupyList%, l_geographicMapCellType%, l_index%, jfirst_N93322%, l_geographicMapCompositeInterface%
    Local l_geographicMapInterface%, l_raceTrackGeographicMapCellTypeFactory%, l_cost%, l_capital%
    Local l_stringBuffer%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_layerInterface = p_layerInterface
    l_itemIndex = p_itemIndex
    jm_putF_3__hSOS(BuildingRTSFormInput__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_47124cf1b34554aa)), jm_toString_1__hO__xRTSLayer(StringUtil__s_getInstance_0(), l_layerInterface))), this, jr_str(jls_b1c97f4c998b2824))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPositionArea = jgetf_geographicMapCellPositionAreaBase(l_layerInterface)
    l_occupyList = jm_getOccupyingGeographicMapCellPositionList_0(l_geographicMapCellPositionArea)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isBuildAttemptValid_2__hOO__xRTSPlayerLayerInterface_RTSLayer(this, l_rtsPlayerLayerInterface, l_layerInterface) = 0) Then
        Return 0
    EndIf
    l_geographicMapCellType = 0
    l_index = (jm_size_0(l_occupyList) - 1)
    jfirst_N93322 = 1
    Repeat
        If (Not jfirst_N93322) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N93322 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_geographicMapCompositeInterface = l_layerManager
        l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_geographicMapCellType = jm_getCellTypeAt_1__hO__xGeographicMapCellPosition(l_geographicMapInterface, jm_get_1__hI(l_occupyList, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_raceTrackGeographicMapCellTypeFactory = jm_getGeographicMapCellTypeFactory_0(l_geographicMapInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isPath_1__hO__xGeographicMapCellType(l_raceTrackGeographicMapCellTypeFactory, l_geographicMapCellType) <> 0) Then
            jm_add_1__hU(l_rtsPlayerLayerInterface, ErrorSound__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
                jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), BuildingRTSFormInput__uget_roadCollisionGameNotificationEvent(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cost = jm_getCost_0(l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_capital = jm_getCapital_0(l_rtsPlayerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6926b66fe1ffba3c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_layerInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_cc6ea97f39618cc5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_cost)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_8d002072094958c2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getTotalMoney_0(l_capital))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(BuildingRTSFormInput__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_b1c97f4c998b2824))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_cost <= jm_getTotalMoney_0(l_capital)) Then
        jm_construct_1__hO__xRTSPlayerLayerInterface(l_layerInterface, l_rtsPlayerLayerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(BuildingRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_itemIndex, CollidableDestroyableDamageableLayer__s_getNullInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_removeMoney_1__hI(l_capital, l_cost)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_3__hOOO__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer(this, l_rtsPlayerLayerInterface, l_layerManager, l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 1
    Else
        jm_add_1__hU(l_rtsPlayerLayerInterface, ErrorSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
            jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), BuildingRTSFormInput__uget_noMoneyGameNotificationEvent(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingRTSFormInput__m_isBuildAttemptValid_2__pOO%(this%, p_rtsPlayerLayerInterface%, p_layerInterface%)
    Local l_rtsPlayerLayerInterface%, l_layerInterface%, l_geographicMapCellPositionArea%, l_occupyList%
    Local jt_0%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerInterface = p_layerInterface
    l_geographicMapCellPositionArea = jgetf_geographicMapCellPositionAreaBase(l_layerInterface)
    l_occupyList = jm_getOccupyingGeographicMapCellPositionList_0(l_geographicMapCellPositionArea)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList(BuildingRTSFormInput__uget_dropCellPositionHistory(this), l_occupyList) <> 0) Then
        jm_add_1__hU(l_rtsPlayerLayerInterface, ErrorSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
            jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), BuildingRTSFormInput__uget_buildingCollisionGameNotificationEvent(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    jt_0 = (BuildingRTSFormInput__uget_isUnitProducer(this) <> 0)
    If jt_0 Then
        jt_0 = (jm_anyCellPositionWithDrop_1__hU(BuildingRTSFormInput__uget_dropCellPositionHistory(this), jm_getSurroundingGeographicMapCellPositionList_0(l_geographicMapCellPositionArea)) <> 0)
    EndIf
    If jt_0 Then
        jm_add_1__hU(l_rtsPlayerLayerInterface, ErrorSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
            jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), BuildingRTSFormInput__uget_structureToCloseCollisionGameNotificationEvent(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    Else
        If (jm_isSurroundingCellsOffMap_1__hO__xRTSLayer(this, l_layerInterface) <> 0) Then
            jm_add_1__hU(l_rtsPlayerLayerInterface, ErrorSound__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
                jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), BuildingRTSFormInput__uget_mapEdgeGameNotificationEvent(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return 0
        EndIf
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function BuildingRTSFormInput__m_add_3__pOOO%(this%, p_rtsPlayerLayerInterface%, p_layerManager%, p_layerInterface%)
    Local l_rtsPlayerLayerInterface%, l_layerManager%, l_layerInterface%, l_geographicMapCellPositionArea%
    Local l_occupyList%, l_rtsPlayerGameInput%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_layerInterface = p_layerInterface
    l_geographicMapCellPositionArea = jgetf_geographicMapCellPositionAreaBase(l_layerInterface)
    l_occupyList = jm_getOccupyingGeographicMapCellPositionList_0(l_geographicMapCellPositionArea)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addAll_2__hOO__xBasicArrayList_RTSLayer(BuildingRTSFormInput__uget_dropCellPositionHistory(this), l_occupyList, l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rtsPlayerGameInput = jm_getPlayerGameInput_0(l_rtsPlayerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelectedRTSLayer_2__hOU(l_rtsPlayerGameInput, l_layerInterface, jm_getSelectedGeographicCellPosition_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_layerManager, jr_strOf(l_layerInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(l_rtsPlayerLayerInterface, BuildingSound__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
        jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), BuildingRTSFormInput__uget_buildingGameNotificationEvent(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BuildingRTSFormInput__m_isSurroundingCellsOffMap_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%, l_geographicMapCellPositionArea%, l_occupyList%, l_surroundList%
    Local l_occupySize%, l_surroundSize%, l_stringBuffer%, l_isSurroundOffMap%
    l_layerInterface = p_layerInterface
    l_geographicMapCellPositionArea = jgetf_geographicMapCellPositionAreaBase(l_layerInterface)
    l_occupyList = jm_getOccupyingGeographicMapCellPositionList_0(l_geographicMapCellPositionArea)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_surroundList = jm_getSurroundingGeographicMapCellPositionList_0(l_geographicMapCellPositionArea)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_occupySize = jm_size_0(l_occupyList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_surroundSize = jm_size_0(l_surroundList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_81209c2253442ab3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_occupySize)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_8c5247ea2ec5ef6c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_surroundSize)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_a08570872ac42c0a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xBasicArrayList(StringUtil__s_getInstance_0(), l_surroundList))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(BuildingRTSFormInput__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_9c237d4c82d6e0c0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_isSurroundOffMap = 0
    If ((l_occupySize = 1) And (l_surroundSize <> 8)) Then
        l_isSurroundOffMap = 1
    ElseIf ((l_occupySize = 4) And (l_surroundSize <> 12)) Then
        l_isSurroundOffMap = 1
    EndIf
    If ((l_occupySize = 0) Or (l_isSurroundOffMap <> 0)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_44fe0655edef7c25 "buildFromMotionInput"
; jstr jls_47124cf1b34554aa "Layer: "
; jstr jls_6926b66fe1ffba3c "Trying to Build: "
; jstr jls_81209c2253442ab3 "occupySize: "
; jstr jls_8c5247ea2ec5ef6c " surroundSize: "
; jstr jls_8d002072094958c2 " with "
; jstr jls_9c237d4c82d6e0c0 "isSurroundingCellsOffMap"
; jstr jls_a08570872ac42c0a " surroundList: "
; jstr jls_b1c97f4c998b2824 "attemptBuild"
; jstr jls_cc6ea97f39618cc5 " for: $"

