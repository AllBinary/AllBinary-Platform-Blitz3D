; jpackage org.allbinary.game.input.form
; jclass BuildingAdvancedRTSFormInput extends BuildingRTSFormInput
; jfield BuildingAdvancedRTSFormInput atLeastOneHouseGameNotificationEvent BUILD_BUILDING_RTS_LAYER_EVENT
Global BuildingAdvancedRTSFormInput__sinit% = 0
Function BuildingAdvancedRTSFormInput__clinit%()
    If (BuildingAdvancedRTSFormInput__sinit <> 0) Then
        Return 0
    EndIf
    BuildingAdvancedRTSFormInput__sinit = 1
    BuildingRTSFormInput__clinit()
    Return 0
    Return 0
End Function
Function BuildingAdvancedRTSFormInput__initFields%(this%)
    BuildingAdvancedRTSFormInput__uset_BUILD_BUILDING_RTS_LAYER_EVENT(this, RTSLayerEvent__new_1(NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingAdvancedRTSFormInput__init_2%(this%, p_groupInterface%, p_isUnitProducer%)
    Local l_groupInterface%, l_isUnitProducer%, l_basicColorFactory%
    l_groupInterface = p_groupInterface
    l_isUnitProducer = p_isUnitProducer
    BuildingRTSFormInput__init_2(this, l_groupInterface, l_isUnitProducer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingAdvancedRTSFormInput__initFields(this)
    l_basicColorFactory = BasicColorFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingAdvancedRTSFormInput__uset_atLeastOneHouseGameNotificationEvent(this, GameNotificationEvent__new_5(this, jr_str(jls_c599e55046958ddc), jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 2), jgetf_WHITE(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingAdvancedRTSFormInput__new_2%(p_groupInterface%, p_isUnitProducer%)
    Local this%
    BuildingAdvancedRTSFormInput__clinit()
    this = jnew(jcid_BuildingAdvancedRTSFormInput, jsize_BuildingAdvancedRTSFormInput)
    BuildingAdvancedRTSFormInput__init_2(this, p_groupInterface, p_isUnitProducer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BuildingAdvancedRTSFormInput__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%, l_geographicMapCompositeInterface%, l_geographicMapInterface%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    BuildingRTSFormInput__m_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager(this, l_allBinaryGameLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCompositeInterface = l_allBinaryGameLayerManager
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(BuildingAdvancedRTSFormInput__uget_atLeastOneHouseGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingAdvancedRTSFormInput__m_isPositionBlocked_0%(this%)
    Local jt_0%
    jt_0 = (jm_isCellPositionWithDrop_1__hU(DropCellPositionHistory__s_getInstance_0(), jm_getSelectedGeographicCellPosition_0(this)) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_isCellPositionWithDrop_1__hU(WaypointCellPositionHistory__s_getInstance_0(), jm_getSelectedGeographicCellPosition_0(this)) <> 0)
    EndIf
    If jt_0 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingAdvancedRTSFormInput__m_isBuildAttemptValid_2__pOO%(this%, p_rtsPlayerLayerInterface%, p_layerInterface%)
    Local l_rtsPlayerLayerInterface%, l_layerInterface%, l_advancedRTSPlayerLayerInterface%
    Local l_advancedPlayerOwnedRTSLayers%, l_totalHouses%, jt_0%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerInterface = p_layerInterface
    l_advancedRTSPlayerLayerInterface = l_rtsPlayerLayerInterface
    l_advancedPlayerOwnedRTSLayers = jm_getAdvancedPlayerOwnedRTSLayers_0(l_advancedRTSPlayerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalHouses = jm_size_0(jm_getHouseList_0(l_advancedPlayerOwnedRTSLayers))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_totalHouses < 1)
    If jt_0 Then
        jt_0 = (jm_indexOf_1__hS(jm_getName_0(l_layerInterface), jr_str(jls_e755ad7518a58719)) < 0)
    EndIf
    If jt_0 Then
        jm_add_1__hU(l_rtsPlayerLayerInterface, ErrorSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
            jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), BuildingAdvancedRTSFormInput__uget_atLeastOneHouseGameNotificationEvent(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    Return BuildingRTSFormInput__m_isBuildAttemptValid_2__hOO__xRTSPlayerLayerInterface_RTSLayer(this, l_rtsPlayerLayerInterface, l_layerInterface)
    Return 0
    Return 0
End Function
Function BuildingAdvancedRTSFormInput__m_add_3__pOOO%(this%, p_rtsPlayerLayerInterface%, p_layerManager%, p_layerInterface%)
    Local l_rtsPlayerLayerInterface%, l_layerManager%, l_layerInterface%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_layerInterface = p_layerInterface
    jm_setRtsLayer_1__hO__xRTSLayer(BuildingAdvancedRTSFormInput__uget_BUILD_BUILDING_RTS_LAYER_EVENT(this), l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO(BuildingEventHandler__s_getInstance_0(), BuildingAdvancedRTSFormInput__uget_BUILD_BUILDING_RTS_LAYER_EVENT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isLocalPlayer_0((l_rtsPlayerLayerInterface)) <> 0) Then
        jm_fireEvent_1__hO(LocalPlayerBuildingEventHandler__s_getInstance_0(), BuildingAdvancedRTSFormInput__uget_BUILD_BUILDING_RTS_LAYER_EVENT(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    BuildingRTSFormInput__m_add_3__hOOO__xRTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer(this, l_rtsPlayerLayerInterface, l_layerManager, l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_c599e55046958ddc "Build At Least One House First"
; jstr jls_e755ad7518a58719 " House"

