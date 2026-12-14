; jpackage org.allbinary.game.input
; jclass RTSPlayerGameInput extends PlayerGameInput
; jfield RTSPlayerGameInput inputProcessorArray removeInputProcessorArray inputList isSingleKeyProcessing gameCanvas motionGestureInputList scrollPlayerGameInput selectedRTSLayerPlayerGameInput towerInfoPaintable rtsPlayerLayerInterface layerPositionFinderInterface selectedRtsFormInput
Global RTSPlayerGameInput__sinit% = 0
Function RTSPlayerGameInput__clinit%()
    If (RTSPlayerGameInput__sinit <> 0) Then
        Return 0
    EndIf
    RTSPlayerGameInput__sinit = 1
    PlayerGameInput__clinit()
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__initFields%(this%)
    Local jt_0%, jt_1%
    RTSPlayerGameInput__uset_inputProcessorArray(this, jr_newArray(jgetf_MAX(InputFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSPlayerGameInput__uset_removeInputProcessorArray(this, jr_newArray(jgetf_MAX(InputFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_SINGLE_KEY_REPEAT_PRESS(InputFeatureFactory__s_getInstance_0())) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_SINGLE_KEY_PRESS(InputFeatureFactory__s_getInstance_0())) <> 0)
    EndIf
    RTSPlayerGameInput__uset_isSingleKeyProcessing(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSPlayerGameInput__uset_motionGestureInputList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSPlayerGameInput__uset_selectedRtsFormInput(this, NullRTSFormInputFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__init_7%(this%, p_gameCanvas%, p_inputList%, p_playerInputId%, p_towerInfoPaintable%, p_rtsPlayerLayerInterface%, p_layerPositionFinderInterface%, p_selectRTSLayerVisitorFactoryInterface%)
    Local l_gameCanvas%, l_inputList%, l_playerInputId%, l_towerInfoPaintable%, l_rtsPlayerLayerInterface%
    Local l_layerPositionFinderInterface%, l_selectRTSLayerVisitorFactoryInterface%, l_geographicMapCompositeInterface%
    Local l_geographicMapInterface%
    l_gameCanvas = p_gameCanvas
    l_inputList = p_inputList
    l_playerInputId = p_playerInputId
    l_towerInfoPaintable = p_towerInfoPaintable
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerPositionFinderInterface = p_layerPositionFinderInterface
    l_selectRTSLayerVisitorFactoryInterface = p_selectRTSLayerVisitorFactoryInterface
    PlayerGameInput__init_3(this, l_inputList, BasicArrayListD__new_0(), l_playerInputId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSPlayerGameInput__initFields(this)
    jm_initInputProcessors_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSPlayerGameInput__uset_gameCanvas(this, l_gameCanvas)
    RTSPlayerGameInput__uset_inputList(this, l_inputList)
    RTSPlayerGameInput__uset_towerInfoPaintable(this, l_towerInfoPaintable)
    RTSPlayerGameInput__uset_rtsPlayerLayerInterface(this, l_rtsPlayerLayerInterface)
    RTSPlayerGameInput__uset_selectedRTSLayerPlayerGameInput(this, SelectedRTSLayersPlayerGameInput__new_5(jm_getRTSLayerInfoPaintable_0(this), jm_getRtsPlayerLayerInterface_0(this), RTSPlayerGameInput__uget_inputList(this), l_playerInputId, l_selectRTSLayerVisitorFactoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (RTSPlayerGameInput__uget_rtsPlayerLayerInterface(this) <> NullRTSLayer__sget_NULL_RTS_LAYER()) Then
        jm_setSelectedRtsFormInput_1__hU(this, jm_getRTSFormInput_0(RTSPlayerGameInput__uget_rtsPlayerLayerInterface(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_geographicMapCompositeInterface = jm_getLayerManager_0(RTSPlayerGameInput__uget_gameCanvas(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSPlayerGameInput__uset_scrollPlayerGameInput(this, ScrollMapPlayerGameInput__new_3(l_geographicMapInterface, RTSPlayerGameInput__uget_inputList(this), l_playerInputId))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSPlayerGameInput__uset_layerPositionFinderInterface(this, l_layerPositionFinderInterface)
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__new_7%(p_gameCanvas%, p_inputList%, p_playerInputId%, p_towerInfoPaintable%, p_rtsPlayerLayerInterface%, p_layerPositionFinderInterface%, p_selectRTSLayerVisitorFactoryInterface%)
    Local this%
    RTSPlayerGameInput__clinit()
    this = jnew(jcid_RTSPlayerGameInput, jsize_RTSPlayerGameInput)
    RTSPlayerGameInput__init_7(this, p_gameCanvas, p_inputList, p_playerInputId, p_towerInfoPaintable, p_rtsPlayerLayerInterface, p_layerPositionFinderInterface, p_selectRTSLayerVisitorFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSPlayerGameInput__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    jm_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager(RTSPlayerGameInput__uget_selectedRTSLayerPlayerGameInput(this), l_allBinaryGameLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (RTSPlayerGameInput__uget_selectedRtsFormInput(this) <> NullRTSFormInputFactory__s_getInstance_0()) Then
        jm_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager(RTSPlayerGameInput__uget_selectedRtsFormInput(this), l_allBinaryGameLayerManager)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_onDisplayChangeEvent_1__pO%(this%, p_displayChangeEvent%)
    Local l_displayChangeEvent%, jt_0%, l_e%
    l_displayChangeEvent = p_displayChangeEvent
    Repeat
        jm_putF_3__hSOS(RTSPlayerGameInput__uget_logUtil(this), jgetf_START(RTSPlayerGameInput__uget_commonStrings(this)), this, jr_str(jls_4252a580c3e308b5))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_update_0(jm_getRTSLayerInfoPaintable_0(this))
        If (jexc <> 0) Then
            Exit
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
        jm_put_4__hSOSU(RTSPlayerGameInput__uget_logUtil(this), jgetf_EXCEPTION(RTSPlayerGameInput__uget_commonStrings(this)), this, jr_str(jls_4252a580c3e308b5), l_e)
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
Function RTSPlayerGameInput__m_left_0%(this%)
    jm_processInputKey_1__hU(jm_getCurrentScrollSelectionForm_0(RTSPlayerGameInput__uget_rtsPlayerLayerInterface(this)), Canvas__sget_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_right_0%(this%)
    jm_processInputKey_1__hU(jm_getCurrentScrollSelectionForm_0(RTSPlayerGameInput__uget_rtsPlayerLayerInterface(this)), Canvas__sget_RIGHT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_initInputProcessors_0%(this%)
    jr_aset(RTSPlayerGameInput__uget_inputProcessorArray(this), Canvas__sget_LEFT(), RTSPlayerLeftGameInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(RTSPlayerGameInput__uget_inputProcessorArray(this), Canvas__sget_KEY_NUM0(), jr_aget(RTSPlayerGameInput__uget_inputProcessorArray(this), Canvas__sget_LEFT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(RTSPlayerGameInput__uget_inputProcessorArray(this), Canvas__sget_RIGHT(), RTSPlayerRightGameInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(RTSPlayerGameInput__uget_inputProcessorArray(this), Canvas__sget_KEY_POUND(), jr_aget(RTSPlayerGameInput__uget_inputProcessorArray(this), Canvas__sget_RIGHT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(RTSPlayerGameInput__uget_removeInputProcessorArray(this), Canvas__sget_KEY_NUM1(), RTSPlayerFireGameInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(RTSPlayerGameInput__uget_removeInputProcessorArray(this), Canvas__sget_KEY_NUM3(), jr_aget(RTSPlayerGameInput__uget_removeInputProcessorArray(this), Canvas__sget_KEY_NUM1()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(RTSPlayerGameInput__uget_removeInputProcessorArray(this), Canvas__sget_KEY_NUM3(), jr_aget(RTSPlayerGameInput__uget_removeInputProcessorArray(this), Canvas__sget_KEY_NUM1()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(RTSPlayerGameInput__uget_removeInputProcessorArray(this), Canvas__sget_LEFT(), jr_aget(RTSPlayerGameInput__uget_removeInputProcessorArray(this), Canvas__sget_KEY_NUM1()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(RTSPlayerGameInput__uget_removeInputProcessorArray(this), Canvas__sget_RIGHT(), jr_aget(RTSPlayerGameInput__uget_removeInputProcessorArray(this), Canvas__sget_KEY_NUM1()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(RTSPlayerGameInput__uget_removeInputProcessorArray(this), Canvas__sget_KEY_NUM0(), jr_aget(RTSPlayerGameInput__uget_removeInputProcessorArray(this), Canvas__sget_KEY_NUM1()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(RTSPlayerGameInput__uget_removeInputProcessorArray(this), Canvas__sget_KEY_POUND(), jr_aget(RTSPlayerGameInput__uget_removeInputProcessorArray(this), Canvas__sget_KEY_NUM1()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputProcessorUtil__s_init_1__hA(RTSPlayerGameInput__uget_inputProcessorArray(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputProcessorUtil__s_init_1__hA(RTSPlayerGameInput__uget_removeInputProcessorArray(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_processInput_1__pO%(this%, p_layerManager%)
    Local l_layerManager%, l_size%, l_key%, l_index%, jfirst_N97809%, l_gameKeyEvent%, jt_0%
    Local l_e%
    l_layerManager = p_layerManager
    Repeat
        jm_processMotionInput_1__hO__xAllBinaryLayerManager(this, l_layerManager)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(RTSPlayerGameInput__uget_inputList(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_key = 0
        l_index = 0
        jfirst_N97809 = 1
        Repeat
            If (Not jfirst_N97809) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N97809 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_gameKeyEvent = jm_get_1__hI(RTSPlayerGameInput__uget_inputList(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_key = jm_getKey_0(l_gameKeyEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_processInputKey_1__hI(jm_getScrollPlayerGameInput_0(this), l_key)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_processInputKey_1__hI(jm_getSelectedBuildingPlayerGameInput_0(this), l_key)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_processEvent_2__hOO__xAllBinaryLayerManager_GameKeyEvent(jr_aget(RTSPlayerGameInput__uget_inputProcessorArray(this), l_key), l_layerManager, l_gameKeyEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_processEvent_2__hOO__xAllBinaryLayerManager_GameKeyEvent(jr_aget(RTSPlayerGameInput__uget_removeInputProcessorArray(this), l_key), l_layerManager, l_gameKeyEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isIsSingleKeyProcessing_0(this) <> 0) Then
            jm_clear_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_update_0(this)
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
        jm_put_4__hSOSU(RTSPlayerGameInput__uget_logUtil(this), jgetf_EXCEPTION(RTSPlayerGameInput__uget_commonStrings(this)), this, jgetf_PROCESS_INPUT(RTSPlayerGameInput__uget_gameInputStrings(this)), l_e)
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
Function RTSPlayerGameInput__m_processMotionInput_1__pO%(this%, p_layerManager%)
    Local l_layerManager%
    l_layerManager = p_layerManager
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_select_1__pO%(this%, p_motionGestureEvent%)
    Local l_motionGestureEvent%, l_point%, l_geographicMapCompositeInterface%, l_geographicMapInterface%
    Local l_allBinaryTiledLayer%, l_x%, l_y%, l_geographicMapCellPosition%, l_layer%, l_foundRTSLayer%
    Local l_commonLabels%
    l_motionGestureEvent = p_motionGestureEvent
    l_point = jm_getCurrentPoint_0(l_motionGestureEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCompositeInterface = jm_getLayerManager_0(RTSPlayerGameInput__uget_gameCanvas(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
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
    l_geographicMapCellPosition = jm_getCellPositionAtXYNoThrow_2__hII(l_geographicMapInterface, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_geographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        jm_add_1__hU(SecondaryPlayerQueueFactory__s_getInstance_0(), SelectSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_layer = jm_getLayerInterface_1__hO__xGeographicMapCellPosition(RTSPlayerGameInput__uget_layerPositionFinderInterface(this), l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_layer = AllBinaryLayer__sget_NULL_ALLBINARY_LAYER()) Then
            l_layer = CollidableDestroyableDamageableLayer__s_getNullInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_geographicMapCellPosition = jm_getCellPositionAtXY_2__hII(l_geographicMapInterface, jm_getXP_0(l_layer), jm_getYP_0(l_layer))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_foundRTSLayer = l_layer
        jm_setSelectedRTSLayer_2__hOO__xCollidableDestroyableDamageableLayer_GeographicMapCellPosition(this, l_foundRTSLayer, l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_commonLabels = CommonLabels__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(RTSPlayerGameInput__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_292220e570c36cc3)), jgetf_WIDTH_LABEL(l_commonLabels)), jm_getWidth_0(l_allBinaryTiledLayer)), jgetf_HEIGHT_LABEL(l_commonLabels)), jm_getHeight_0(l_allBinaryTiledLayer))), this, jr_str(jls_99938282f0407185))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_setSelectedRTSLayer_2__pOO%(this%, p_rtsLayer%, p_geographicMapCellPosition%)
    Local l_rtsLayer%, l_geographicMapCellPosition%
    l_rtsLayer = p_rtsLayer
    l_geographicMapCellPosition = p_geographicMapCellPosition
    jm_setSelectedRTSLayer_1__hO__xCollidableDestroyableDamageableLayer(jm_getSelectedBuildingPlayerGameInput_0(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_geographicMapCellPosition%, l_geographicMapCompositeInterface%, l_geographicMapInterface%
    Local l_allBinaryTiledLayer%, l_list%, l_width%, l_height%, l_index%, jfirst_N100338%, l_rtsLayer%
    Local l_point%
    l_graphics = p_graphics
    l_geographicMapCellPosition = jm_getSelectedGeographicCellPosition_0(jm_getSelectedRtsFormInput_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCompositeInterface = jm_getLayerManager_0(RTSPlayerGameInput__uget_gameCanvas(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allBinaryTiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hI(l_graphics, jm_intValue_0(jgetf_GREEN(BasicColorFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = jm_getPaintSelectedRTSLayersList_0(jm_getSelectedBuildingPlayerGameInput_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = 0
    l_height = 0
    If (jm_size_0(l_list) > 0) Then
        l_index = (jm_size_0(l_list) - 1)
        jfirst_N100338 = 1
        Repeat
            If (Not jfirst_N100338) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N100338 = 0
            If (Not (l_index >= 0)) Then
                Exit
            EndIf
            l_rtsLayer = jm_get_1__hI(l_list, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_width = jm_getWidth_0(l_rtsLayer)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_height = jm_getHeight_0(l_rtsLayer)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_drawRect_4__hIIII(l_graphics, (jm_getXP_0(l_rtsLayer) - jm_getXP_0(l_allBinaryTiledLayer)), (jm_getYP_0(l_rtsLayer) - jm_getYP_0(l_allBinaryTiledLayer)), l_width, l_height)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_geographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        l_point = jm_getPoint_0(l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_width = jm_getCellWidth_0(l_allBinaryTiledLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_height = jm_getCellHeight_0(l_allBinaryTiledLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_drawRect_4__hIIII(l_graphics, (jm_getX_0(l_point) - jm_getXP_0(l_allBinaryTiledLayer)), (jm_getY_0(l_point) - jm_getYP_0(l_allBinaryTiledLayer)), l_width, l_height)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_updatePaintable_0%(this%)
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_getSelectedBuildingPlayerGameInput_0%(this%)
    Return RTSPlayerGameInput__uget_selectedRTSLayerPlayerGameInput(this)
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_getSelectedRtsFormInput_0%(this%)
    Return RTSPlayerGameInput__uget_selectedRtsFormInput(this)
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_setSelectedRtsFormInput_1__pO%(this%, p_selectedRtsFormInput%)
    Local l_selectedRtsFormInput%
    l_selectedRtsFormInput = p_selectedRtsFormInput
    jm_putF_3__hSOS(RTSPlayerGameInput__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_e710b21303f40ba2)), jm_toString_1__hO__xRTSFormInput(StringUtil__s_getInstance_0(), l_selectedRtsFormInput))), this, jr_str(jls_ae4ab42f0c3f40be))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSPlayerGameInput__uset_selectedRtsFormInput(this, l_selectedRtsFormInput)
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_getRtsPlayerLayerInterface_0%(this%)
    Return RTSPlayerGameInput__uget_rtsPlayerLayerInterface(this)
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_getRTSLayerInfoPaintable_0%(this%)
    Return RTSPlayerGameInput__uget_towerInfoPaintable(this)
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_getMotionGestureInputList_0%(this%)
    Return RTSPlayerGameInput__uget_motionGestureInputList(this)
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_getGameCanvas_0%(this%)
    Return RTSPlayerGameInput__uget_gameCanvas(this)
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_isIsSingleKeyProcessing_0%(this%)
    Return RTSPlayerGameInput__uget_isSingleKeyProcessing(this)
    Return 0
    Return 0
End Function
Function RTSPlayerGameInput__m_getScrollPlayerGameInput_0%(this%)
    Return RTSPlayerGameInput__uget_scrollPlayerGameInput(this)
    Return 0
    Return 0
End Function
; jstr jls_292220e570c36cc3 "Off Of Map -"
; jstr jls_4252a580c3e308b5 "onDisplayChangeEvent"
; jstr jls_99938282f0407185 "select"
; jstr jls_ae4ab42f0c3f40be "setSelectedRtsFormInput"
; jstr jls_e710b21303f40ba2 "RTSFormInput: "

