; jpackage org.allbinary.game.input.form
; jclass UnitRTSFormInput extends RTSFormInput
; jfield UnitRTSFormInput noMoneyGameNotificationEvent newUnitGameNotificationEvent
Global UnitRTSFormInput__sinit% = 0
Global UnitRTSFormInput__sv_DECAL_ID% = 0
Function UnitRTSFormInput__sget_DECAL_ID%()
    UnitRTSFormInput__clinit()
    Return UnitRTSFormInput__sv_DECAL_ID
    Return 0
End Function
Function UnitRTSFormInput__sset_DECAL_ID%(v%)
    UnitRTSFormInput__clinit()
    UnitRTSFormInput__sv_DECAL_ID = v
    Return v
    Return 0
End Function
Function UnitRTSFormInput__clinit%()
    If (UnitRTSFormInput__sinit <> 0) Then
        Return 0
    EndIf
    UnitRTSFormInput__sinit = 1
    RTSFormInput__clinit()
    UnitRTSFormInput__sv_DECAL_ID = jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 23)
    Return 0
    Return 0
End Function
Function UnitRTSFormInput__initFields%(this%)
    Return 0
    Return 0
End Function
Function UnitRTSFormInput__init_1%(this%, p_groupInterface%)
    Local l_groupInterface%, l_smallIntegerSingletonFactory%, l_basicColorFactory%
    l_groupInterface = p_groupInterface
    RTSFormInput__init_1(this, l_groupInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitRTSFormInput__initFields(this)
    l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicColorFactory = BasicColorFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitRTSFormInput__uset_noMoneyGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_NO_MONEY(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_WHITE(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitRTSFormInput__uset_newUnitGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_NEW_UNIT(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_WHITE(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hUU(jm_getHashtable_0(this), WorkWaypoint__sget_ID(), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 50))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitRTSFormInput__new_1%(p_groupInterface%)
    Local this%
    UnitRTSFormInput__clinit()
    this = jnew(jcid_UnitRTSFormInput, jsize_UnitRTSFormInput)
    UnitRTSFormInput__init_1(this, p_groupInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UnitRTSFormInput__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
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
    jm_setBasicColorP_1__hU(UnitRTSFormInput__uget_noMoneyGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(UnitRTSFormInput__uget_newUnitGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitRTSFormInput__m_processGameSpecific_5__pOOOOI%(this%, p_associatedRtsLayer%, p_rtsPlayerLayerInterface%, p_layerManager%, p_item%, p_itemIndex%)
    Local l_associatedRtsLayer%, l_rtsPlayerLayerInterface%, l_layerManager%, l_item%, l_itemIndex%
    Local l_associatedRtsLayer2%, l_geographicMapCellPositionArea%, l_geographicMapCellPosition%
    Local l_selectedCellPoint%, l_positionedLayer%, l_geographicMapCompositeInterface%, l_geographicMapInterface%
    Local l_cellPoint%, l_rtsLayer%
    l_associatedRtsLayer = p_associatedRtsLayer
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_item = p_item
    l_itemIndex = p_itemIndex
    RTSFormInput__m_process_1__hO__xAllBinaryLayerManager(this, l_layerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_associatedRtsLayer2 = l_associatedRtsLayer
    l_geographicMapCellPositionArea = jgetf_geographicMapCellPositionAreaBase(l_associatedRtsLayer2)
    l_geographicMapCellPosition = jm_getNextSurroundingGeographicMapCellPosition_0(l_geographicMapCellPositionArea)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hUO(jm_getHashtable_0(this), Layer__sget_ID(), l_associatedRtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hOU(jm_getHashtable_0(this), UnitRTSFormInput__sget_DECAL_ID(), jm_getDecalBasicColor_0((l_rtsPlayerLayerInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jr_aget(UnitRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_itemIndex) = CollidableDestroyableDamageableLayer__s_getNullInstance_0()) Then
        jr_aset(UnitRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_itemIndex, jm_getInstance_3__hOOO__xAllBinaryLayerManager_ABCustomItem_GeographicMapCellPosition(this, l_layerManager, l_item, l_geographicMapCellPosition))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_selectedCellPoint = jm_getPoint_0(l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_positionedLayer = jr_aget(UnitRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_itemIndex)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setPosition_3__hIII(l_positionedLayer, jm_getX_0(l_selectedCellPoint), jm_getY_0(l_selectedCellPoint), jm_getZP_0(l_positionedLayer))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_geographicMapCompositeInterface = jgetf_allBinaryGameLayerManagerP(l_positionedLayer)
        l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_update_1__hO__xBasicGeographicMap(jgetf_geographicMapCellPositionAreaBase(l_positionedLayer), l_geographicMapInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_cellPoint = jm_getMidPoint_0(l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rtsLayer = jr_aget(UnitRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_itemIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPosition_3__hIII(l_rtsLayer, (jm_getX_0(l_cellPoint) - jm_getHalfWidth_0(l_rtsLayer)), (jm_getY_0(l_cellPoint) - jm_getHalfHeight_0(l_rtsLayer)), jm_getZP_0(l_rtsLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_attemptBuild_5__hOOOOI__xRTSLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_RTSLayer_int(this, l_associatedRtsLayer2, l_rtsPlayerLayerInterface, l_layerManager, l_rtsLayer, l_itemIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitRTSFormInput__m_attemptBuild_5__pOOOOI%(this%, p_associatedRtsLayer%, p_rtsPlayerLayerInterface%, p_layerManager%, p_layerInterface%, p_itemIndex%)
    Local l_associatedRtsLayer%, l_rtsPlayerLayerInterface%, l_layerManager%, l_layerInterface%
    Local l_itemIndex%, l_cost%, l_capital%, l_stringBuffer%, l_advancedRTSPlayerLayerInterface%
    Local l_advancedPlayerOwnedRTSLayers%
    l_associatedRtsLayer = p_associatedRtsLayer
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_layerInterface = p_layerInterface
    l_itemIndex = p_itemIndex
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
    jm_putF_3__hSOS(UnitRTSFormInput__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_b1c97f4c998b2824))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_cost <= jm_getTotalMoney_0(l_capital)) Then
        jm_construct_1__hO__xRTSPlayerLayerInterface(l_layerInterface, l_rtsPlayerLayerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(UnitRTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_itemIndex, CollidableDestroyableDamageableLayer__s_getNullInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_rtsPlayerLayerInterface, BuildingSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_removeMoney_1__hI(l_capital, l_cost)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_set_2__hOO__xUnitLayer_AdvancedRTSGameLayer(AssignWaypointsUtil__s_getInstance_0(), l_layerInterface, l_associatedRtsLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendAt_2__hOI__xRTSLayer_int(l_layerManager, l_layerInterface, PlayersSingletonFactory__sget_total())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_advancedRTSPlayerLayerInterface = l_rtsPlayerLayerInterface
        l_advancedPlayerOwnedRTSLayers = jm_getAdvancedPlayerOwnedRTSLayers_0(l_advancedRTSPlayerLayerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addUnit_1__hO__xRTSLayer(l_advancedPlayerOwnedRTSLayers, l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
            jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), UnitRTSFormInput__uget_newUnitGameNotificationEvent(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jm_add_1__hU(l_rtsPlayerLayerInterface, ErrorSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
            jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), UnitRTSFormInput__uget_noMoneyGameNotificationEvent(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_6926b66fe1ffba3c "Trying to Build: "
; jstr jls_8d002072094958c2 " with "
; jstr jls_b1c97f4c998b2824 "attemptBuild"
; jstr jls_cc6ea97f39618cc5 " for: $"

