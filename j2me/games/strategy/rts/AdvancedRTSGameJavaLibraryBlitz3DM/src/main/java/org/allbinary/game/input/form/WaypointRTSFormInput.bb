; jpackage org.allbinary.game.input.form
; jclass WaypointRTSFormInput extends RTSFormInput
; jfield WaypointRTSFormInput WAYPOINT_EVENT dragToSpotGameNotificationEvent spotTakenGameNotificationEvent buildingCollisionGameNotificationEvent roadCollisionGameNotificationEvent newWaypointGameNotificationEvent noMoneyGameNotificationEvent isPrimaryWaypointCreator stickyAssociatedRtsLayer
Global WaypointRTSFormInput__sinit% = 0
Function WaypointRTSFormInput__clinit%()
    If (WaypointRTSFormInput__sinit <> 0) Then
        Return 0
    EndIf
    WaypointRTSFormInput__sinit = 1
    RTSFormInput__clinit()
    Return 0
    Return 0
End Function
Function WaypointRTSFormInput__initFields%(this%)
    WaypointRTSFormInput__uset_WAYPOINT_EVENT(this, RTSLayerEvent__new_1(NullRTSLayer__sget_NULL_RTS_LAYER()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointRTSFormInput__uset_stickyAssociatedRtsLayer(this, NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointRTSFormInput__init_2%(this%, p_groupInterface%, p_isPrimaryWaypointCreator%)
    Local l_groupInterface%, l_isPrimaryWaypointCreator%, l_smallIntegerSingletonFactory%, l_basicColorFactory%
    l_groupInterface = p_groupInterface
    l_isPrimaryWaypointCreator = p_isPrimaryWaypointCreator
    RTSFormInput__init_1(this, l_groupInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointRTSFormInput__initFields(this)
    WaypointRTSFormInput__uset_isPrimaryWaypointCreator(this, l_isPrimaryWaypointCreator)
    l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicColorFactory = BasicColorFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointRTSFormInput__uset_dragToSpotGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_DRAG_TO_SPOT(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_WHITE(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointRTSFormInput__uset_spotTakenGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_SPOT_TAKEN(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_WHITE(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointRTSFormInput__uset_buildingCollisionGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_BUILDING_COLLISION(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_WHITE(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointRTSFormInput__uset_roadCollisionGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_ROAD_COLLISION(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_WHITE(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointRTSFormInput__uset_newWaypointGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_NEW_WAYPOINT(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_WHITE(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointRTSFormInput__uset_noMoneyGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_NO_MONEY(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_WHITE(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointRTSFormInput__new_2%(p_groupInterface%, p_isPrimaryWaypointCreator%)
    Local this%
    WaypointRTSFormInput__clinit()
    this = jnew(jcid_WaypointRTSFormInput, jsize_WaypointRTSFormInput)
    WaypointRTSFormInput__init_2(this, p_groupInterface, p_isPrimaryWaypointCreator)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WaypointRTSFormInput__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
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
    jm_setBasicColorP_1__hU(WaypointRTSFormInput__uget_dragToSpotGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(WaypointRTSFormInput__uget_spotTakenGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(WaypointRTSFormInput__uget_buildingCollisionGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(WaypointRTSFormInput__uget_roadCollisionGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(WaypointRTSFormInput__uget_newWaypointGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(WaypointRTSFormInput__uget_noMoneyGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointRTSFormInput__m_processAtPoint_4__pOOOO%(this%, p_associatedRtsLayer%, p_rtsPlayerLayerInterface%, p_layerManager%, p_point%)
    Local l_associatedRtsLayer%, l_rtsPlayerLayerInterface%, l_layerManager%, l_point%, jt_0%
    Local jt_1%, l_geographicMapCompositeInterface%, l_geographicMapInterface%, l_allBinaryTiledLayer%
    Local l_x%, l_y%, l_geographicMapCellPosition%
    l_associatedRtsLayer = p_associatedRtsLayer
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_point = p_point
    RTSFormInput__m_process_1__hO__xAllBinaryLayerManager(this, l_layerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isStickyItemSelected_0(this) <> 0)
    If Not jt_0 Then
        jt_0 = (l_associatedRtsLayer = CollidableDestroyableDamageableLayer__s_getNullInstance_0())
    EndIf
    If jt_0 Then
        jt_1 = (jm_isStickyItemSelected_0(this) <> 0)
        If jt_1 Then
            jt_1 = (l_associatedRtsLayer = CollidableDestroyableDamageableLayer__s_getNullInstance_0())
        EndIf
        If jt_1 Then
            l_geographicMapCompositeInterface = l_layerManager
            l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_allBinaryTiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_x = (jm_getX_0(l_point) + jm_getXP_0(l_allBinaryTiledLayer))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_y = (jm_getY_0(l_point) + jm_getYP_0(l_allBinaryTiledLayer))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_geographicMapCellPosition = jm_getCellPositionAtXY_2__hII(l_geographicMapInterface, l_x, l_y)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_processCellPosition_3__hOOO__xRTSPlayerLayerInterface_AllBinaryLayerManager_GeographicMapCellPosition(this, l_rtsPlayerLayerInterface, l_layerManager, l_geographicMapCellPosition)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
                jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), WaypointRTSFormInput__uget_dragToSpotGameNotificationEvent(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    Else
        If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
            jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), WaypointRTSFormInput__uget_spotTakenGameNotificationEvent(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WaypointRTSFormInput__m_processCellPosition_3__pOOO%(this%, p_rtsPlayerLayerInterface%, p_layerManager%, p_geographicMapCellPosition%)
    Local l_rtsPlayerLayerInterface%, l_layerManager%, l_geographicMapCellPosition%, l_itemIndex%
    Local l_cellPoint%, l_rtsLayer%, l_geographicMapCompositeInterface%, l_geographicMapInterface%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_itemIndex = jm_getSelectedStickyItemIndex_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jr_aget(WaypointRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_itemIndex) = CollidableDestroyableDamageableLayer__s_getNullInstance_0()) Then
        jr_aset(WaypointRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_itemIndex, jm_getInstance_3__hOUO(this, l_layerManager, jm_getSelectedStickyItem_0(this), l_geographicMapCellPosition))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_cellPoint = jm_getPoint_0(l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_rtsLayer = jr_aget(WaypointRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_itemIndex)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setPosition_3__hIII(l_rtsLayer, jm_getX_0(l_cellPoint), jm_getY_0(l_cellPoint), jm_getZP_0(l_rtsLayer))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_geographicMapCompositeInterface = jgetf_allBinaryGameLayerManagerP(l_rtsLayer)
        l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_update_1__hO__xBasicGeographicMap(jgetf_geographicMapCellPositionAreaBase(l_rtsLayer), l_geographicMapInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_attemptBuild_4__hOOOI__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer_int(this, l_rtsPlayerLayerInterface, l_layerManager, jr_aget(WaypointRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_itemIndex), l_itemIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointRTSFormInput__m_processStickyGameSpecific_5__pOOOOI%(this%, p_associatedRtsLayer%, p_rtsPlayerLayerInterface%, p_layerManager%, p_item%, p_index%)
    Local l_associatedRtsLayer%, l_rtsPlayerLayerInterface%, l_layerManager%, l_item%, l_index%
    l_associatedRtsLayer = p_associatedRtsLayer
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_item = p_item
    l_index = p_index
    jm_putF_3__hSOS(WaypointRTSFormInput__uget_logUtil(this), jr_concat(jr_str(jls_1baec7c712c64041), jr_strOf(l_item)), this, jr_str(jls_e028076b1b25d81e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelectedStickyItem_1__hO__xABCustomItem(this, l_item)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelectedStickyItemIndex_1__hI(this, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setStickyItemSelected_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointRTSFormInput__uset_stickyAssociatedRtsLayer(this, l_associatedRtsLayer)
    jm_put_2__hUO(jm_getHashtable_0(this), Layer__sget_ID(), l_associatedRtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointRTSFormInput__m_attemptBuild_4__pOOOI%(this%, p_rtsPlayerLayerInterface%, p_layerManager%, p_layerInterface%, p_itemIndex%)
    Local l_rtsPlayerLayerInterface%, l_layerManager%, l_layerInterface%, l_itemIndex%, l_geographicMapCellPositionArea%
    Local l_list%, jt_0%, l_geographicMapCompositeInterface%, l_geographicMapInterface%, l_raceTrackGeographicMapCellTypeFactory%
    Local l_geographicMapCellType%, l_index%, jfirst_N93658%, l_cost%, l_capital%, l_stringBuffer%
    Local l_geographicMapCellPosition%, l_waypointLayer%, l_rtsPlayerGameInput%, l_advancedRTSPlayerLayerInterface%
    Local l_waypointAvancedRTSGameLayer%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_layerInterface = p_layerInterface
    l_itemIndex = p_itemIndex
    jm_putF_3__hSOS(WaypointRTSFormInput__uget_logUtil(this), jr_concat(jr_str(jls_47124cf1b34554aa), jr_strOf(l_layerInterface)), this, jr_str(jls_b1c97f4c998b2824))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_layerInterface = 0) Then
        jm_put_4__hSOSO(WaypointRTSFormInput__uget_logUtil(this), jr_str(jls_1d2c8e0773e8fcd4), this, jr_str(jls_b1c97f4c998b2824), Exception__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    l_geographicMapCellPositionArea = jgetf_geographicMapCellPositionAreaBase(l_layerInterface)
    l_list = jm_getOccupyingGeographicMapCellPositionList_0(l_geographicMapCellPositionArea)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList(DropCellPositionHistory__s_getInstance_0(), l_list) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList(WaypointCellPositionHistory__s_getInstance_0(), l_list) <> 0)
    EndIf
    If jt_0 Then
        jm_add_1__hU(l_rtsPlayerLayerInterface, ErrorSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
            jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), WaypointRTSFormInput__uget_buildingCollisionGameNotificationEvent(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    l_geographicMapCompositeInterface = l_layerManager
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_raceTrackGeographicMapCellTypeFactory = jm_getGeographicMapCellTypeFactory_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellType = 0
    l_index = jm_size_0(l_list)
    jfirst_N93658 = 1
    Repeat
        jfirst_N93658 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_geographicMapCellType = jm_getCellTypeAt_1__hO__xGeographicMapCellPosition(l_geographicMapInterface, jm_get_1__hI(l_list, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isPath_1__hO__xGeographicMapCellType(l_raceTrackGeographicMapCellTypeFactory, l_geographicMapCellType) <> 0) Then
            jm_add_1__hU(l_rtsPlayerLayerInterface, ErrorSound__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
                jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), WaypointRTSFormInput__uget_roadCollisionGameNotificationEvent(this))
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
    jm_putF_3__hSOS(WaypointRTSFormInput__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_b1c97f4c998b2824))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_cost <= jm_getTotalMoney_0(l_capital)) Then
        jm_construct_1__hO__xRTSPlayerLayerInterface(l_layerInterface, l_rtsPlayerLayerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(WaypointRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_itemIndex, CollidableDestroyableDamageableLayer__s_getNullInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_removeMoney_1__hI(l_capital, l_cost)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addList_2__hOO__xBasicArrayList_RTSLayer(WaypointCellPositionHistory__s_getInstance_0(), l_list, l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_geographicMapCellPosition = jm_getCellPositionAtXY_2__hII(l_geographicMapInterface, jm_getXP_0(l_layerInterface), jm_getYP_0(l_layerInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_waypointLayer = l_layerInterface
        jm_addWayPoint_1__hO__xWaypointLayer(this, l_waypointLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_rtsPlayerGameInput = jm_getPlayerGameInput_0(l_rtsPlayerLayerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelectedRTSLayer_2__hOO__xRTSLayer_GeographicMapCellPosition(l_rtsPlayerGameInput, l_layerInterface, l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_advancedRTSPlayerLayerInterface = l_rtsPlayerLayerInterface
        jm_addWaypoint_1__hO__xRTSLayer(jm_getAdvancedPlayerOwnedRTSLayers_0(l_advancedRTSPlayerLayerInterface), l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1(l_layerManager, jr_strOf(l_layerInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_waypointAvancedRTSGameLayer = l_waypointLayer
        jm_add_1__hU(l_rtsPlayerLayerInterface, jm_getSound_0(jm_getWaypoint_0(jm_getWaypointBehavior_0(l_waypointAvancedRTSGameLayer))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
            jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), WaypointRTSFormInput__uget_newWaypointGameNotificationEvent(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 1
    Else
        jm_add_1__hU(l_rtsPlayerLayerInterface, ErrorSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
            jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), WaypointRTSFormInput__uget_noMoneyGameNotificationEvent(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointRTSFormInput__m_addWayPoint_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%, l_stickyAssociatedAdvandedRtsLayer%, l_list%
    l_layerInterface = p_layerInterface
    l_stickyAssociatedAdvandedRtsLayer = WaypointRTSFormInput__uget_stickyAssociatedRtsLayer(this)
    l_list = jm_getOwnedWaypointList_0(jm_getWaypointBehavior_0(l_stickyAssociatedAdvandedRtsLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_destroyAndClear_1__hO__xBasicArrayList(RTSLayerUtil__s_getInstance_0(), l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xWaypointLayer(l_list, l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (WaypointRTSFormInput__uget_isPrimaryWaypointCreator(this) <> 0) Then
        jm_setWaypointLayer_1__hO__xWaypointLayer(PrimaryWaypointHelper__s_getInstance_0(), l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setRtsLayer_1__hO__xWaypointLayer(WaypointRTSFormInput__uget_WAYPOINT_EVENT(this), l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO(WaypointEventHandlerFactory__s_getInstance_1__hU(jr_aget(jm_getGroupInterface_0(l_layerInterface), 0)), WaypointRTSFormInput__uget_WAYPOINT_EVENT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1baec7c712c64041 "Set Sticking Item: "
; jstr jls_1d2c8e0773e8fcd4 "Layer was null"
; jstr jls_47124cf1b34554aa "Layer: "
; jstr jls_6926b66fe1ffba3c "Trying to Build: "
; jstr jls_8d002072094958c2 " with "
; jstr jls_b1c97f4c998b2824 "attemptBuild"
; jstr jls_cc6ea97f39618cc5 " for: $"
; jstr jls_e028076b1b25d81e "processSticky"

