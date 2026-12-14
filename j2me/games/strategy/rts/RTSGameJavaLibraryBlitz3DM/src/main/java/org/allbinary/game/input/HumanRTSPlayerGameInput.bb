; jpackage org.allbinary.game.input
; jclass HumanRTSPlayerGameInput extends RTSPlayerGameInput implements BaseMotionGestureEventListener
; jfield HumanRTSPlayerGameInput isDragging gameStateFactory rectangleCollisionUtil touchMotionGestureFactory PRESSED RELEASED touchButtonsBuilderFactory notYoursGameNotificationEvent selectedRtsLayer startPoint endPoint POSSIBLE AT METHOD ADDING SPACE multiSelectPaintable
Global HumanRTSPlayerGameInput__sinit% = 0
Function HumanRTSPlayerGameInput__clinit%()
    If (HumanRTSPlayerGameInput__sinit <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__sinit = 1
    RTSPlayerGameInput__clinit()
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__initFields%(this%)
    HumanRTSPlayerGameInput__uset_isDragging(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__uset_gameStateFactory(this, GameStateFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__uset_rectangleCollisionUtil(this, RectangleCollisionUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__uset_touchMotionGestureFactory(this, TouchMotionGestureFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__uset_PRESSED(this, jgetf_PRESSED(HumanRTSPlayerGameInput__uget_touchMotionGestureFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__uset_RELEASED(this, jgetf_RELEASED(HumanRTSPlayerGameInput__uget_touchMotionGestureFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__uset_selectedRtsLayer(this, CollidableDestroyableDamageableLayer__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__uset_startPoint(this, jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__uset_endPoint(this, jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__uset_POSSIBLE(this, jr_str(jls_7279a04a9e022d9e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__uset_AT(this, jr_str(jls_3eb52e2fb9e0fbf4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__uset_METHOD(this, jr_str(jls_ce62ee0e68994f65))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__uset_ADDING(this, jr_str(jls_a9792fd5820b12f0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__uset_SPACE(this, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__uset_multiSelectPaintable(this, MultiSelectPaintable__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__init_8%(this%, p_gameCanvas%, p_inputList%, p_playerInputId%, p_towerInfoPaintable%, p_rtsPlayerLayerInterface%, p_layerPositionFinderInterface%, p_selectRTSLayerVisitorFactoryInterface%, p_touchButtonsBuilderFactory%)
    Local l_gameCanvas%, l_inputList%, l_playerInputId%, l_towerInfoPaintable%, l_rtsPlayerLayerInterface%
    Local l_layerPositionFinderInterface%, l_selectRTSLayerVisitorFactoryInterface%, l_touchButtonsBuilderFactory%
    Local l_basicColorFactory%
    l_gameCanvas = p_gameCanvas
    l_inputList = p_inputList
    l_playerInputId = p_playerInputId
    l_towerInfoPaintable = p_towerInfoPaintable
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerPositionFinderInterface = p_layerPositionFinderInterface
    l_selectRTSLayerVisitorFactoryInterface = p_selectRTSLayerVisitorFactoryInterface
    l_touchButtonsBuilderFactory = p_touchButtonsBuilderFactory
    RTSPlayerGameInput__init_7(this, l_gameCanvas, l_inputList, l_playerInputId, l_towerInfoPaintable, l_rtsPlayerLayerInterface, l_layerPositionFinderInterface, l_selectRTSLayerVisitorFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__initFields(this)
    HumanRTSPlayerGameInput__uset_touchButtonsBuilderFactory(this, l_touchButtonsBuilderFactory)
    l_basicColorFactory = BasicColorFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    HumanRTSPlayerGameInput__uset_notYoursGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_NOT_YOURS(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 2), jgetf_PINK(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(BasicMotionGesturesHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__new_8%(p_gameCanvas%, p_inputList%, p_playerInputId%, p_towerInfoPaintable%, p_rtsPlayerLayerInterface%, p_layerPositionFinderInterface%, p_selectRTSLayerVisitorFactoryInterface%, p_touchButtonsBuilderFactory%)
    Local this%
    HumanRTSPlayerGameInput__clinit()
    this = jnew(jcid_HumanRTSPlayerGameInput, jsize_HumanRTSPlayerGameInput)
    HumanRTSPlayerGameInput__init_8(this, p_gameCanvas, p_inputList, p_playerInputId, p_towerInfoPaintable, p_rtsPlayerLayerInterface, p_layerPositionFinderInterface, p_selectRTSLayerVisitorFactoryInterface, p_touchButtonsBuilderFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HumanRTSPlayerGameInput__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%, l_geographicMapCompositeInterface%, l_geographicMapInterface%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    l_geographicMapCompositeInterface = l_allBinaryGameLayerManager
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(HumanRTSPlayerGameInput__uget_notYoursGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__m_processDraggingMotionInput_1__pO%(this%, p_layerManager%)
    Local l_layerManager%, l_motionGestureEvent%, l_motionGestureInput%, l_rtsFormInput%, l_point%
    Local l_previousRtsFormInput%
    l_layerManager = p_layerManager
    l_motionGestureEvent = jm_get_1__hI(jm_getMotionGestureInputList_0(this), (jm_size_0(jm_getMotionGestureInputList_0(this)) - 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_motionGestureInput = jm_getMotionGesture_0(l_motionGestureEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rtsFormInput = jm_getSelectedRtsFormInput_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_motionGestureInput = HumanRTSPlayerGameInput__uget_PRESSED(this)) Then
        l_point = jm_getCurrentPoint_0(l_motionGestureEvent)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isInForm_1__hO__xGPoint(jm_getCurrentScrollSelectionForm_0(jm_getRtsPlayerLayerInterface_0(this)), l_point) <> 0) Then
            HumanRTSPlayerGameInput__uset_isDragging(this, jm_processSticky_4__hOUOO(l_rtsFormInput, jm_getSelectedRtsLayer_0(this), jm_getRtsPlayerLayerInterface_0(this), l_layerManager, l_point))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    ElseIf (l_motionGestureInput = HumanRTSPlayerGameInput__uget_RELEASED(this)) Then
        l_point = jm_getCurrentPoint_0(l_motionGestureEvent)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isInForm_1__hO__xGPoint(jm_getCurrentScrollSelectionForm_0(jm_getRtsPlayerLayerInterface_0(this)), l_point) <> 0) Then
            jm_processAtPoint_4__hOUOO(l_rtsFormInput, jm_getSelectedRtsLayer_0(this), jm_getRtsPlayerLayerInterface_0(this), l_layerManager, l_point)
            If (jexc <> 0) Then
                Return 0
            EndIf
        ElseIf (jm_isStickyItemSelected_0(l_rtsFormInput) <> 0) Then
            l_previousRtsFormInput = l_rtsFormInput
            jm_select_1__hO__xMotionGestureEvent(this, l_motionGestureEvent)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_selectAllPreselected_0(jm_getSelectedBuildingPlayerGameInput_0(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_processAtPoint_4__hOUOO(l_previousRtsFormInput, jm_getSelectedRtsLayer_0(this), jm_getRtsPlayerLayerInterface_0(this), l_layerManager, l_point)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_deselectAllPreselected_0(jm_getSelectedBuildingPlayerGameInput_0(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_select_1__hO__xMotionGestureEvent(this, l_motionGestureEvent)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_setStickyItemSelected_1__hZ(l_rtsFormInput, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelectedStickyItem_1__hU(l_rtsFormInput, ABCustomItem__s_getNullInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelectedStickyItemIndex_1__hI(l_rtsFormInput, ($FFFFFFFF))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__m_makeSelection_0%(this%)
    Local l_rtsLayerList%, l_rectX1%, l_rectY1%, l_rectX2%, l_rectY2%, l_stringBuffer%, l_rtsLayer%
    Local l_index%, jfirst_N101017%, l_viewPosition%, l_gameLayer%, l_lastRTSLayer%
    l_rtsLayerList = jgetf_rtsLayerList(jm_getPlayerOwnedRTSLayers_0(jm_getRtsPlayerLayerInterface_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rectX1 = jm_getX_0(HumanRTSPlayerGameInput__uget_startPoint(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rectY1 = jm_getY_0(HumanRTSPlayerGameInput__uget_startPoint(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rectX2 = jm_getX_0(HumanRTSPlayerGameInput__uget_endPoint(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rectY2 = jm_getY_0(HumanRTSPlayerGameInput__uget_endPoint(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_rectX1 > l_rectX2) Then
        l_rectX2 = l_rectX1
        l_rectX1 = jm_getX_0(HumanRTSPlayerGameInput__uget_endPoint(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_rectY1 > l_rectY2) Then
        l_rectY2 = l_rectY1
        l_rectY1 = jm_getY_0(HumanRTSPlayerGameInput__uget_endPoint(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, HumanRTSPlayerGameInput__uget_AT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_rectX1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, HumanRTSPlayerGameInput__uget_SPACE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_rectY1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, HumanRTSPlayerGameInput__uget_SPACE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_rectX2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, HumanRTSPlayerGameInput__uget_SPACE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_rectY2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(HumanRTSPlayerGameInput__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, HumanRTSPlayerGameInput__uget_METHOD(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rtsLayer = 0
    l_index = (jm_size_0(l_rtsLayerList) - 1)
    jfirst_N101017 = 1
    Repeat
        If (Not jfirst_N101017) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N101017 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_rtsLayer = jm_get_1__hI(l_rtsLayerList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_viewPosition = jm_getViewPosition_0(l_rtsLayer)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, HumanRTSPlayerGameInput__uget_POSSIBLE(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(l_rtsLayer))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, HumanRTSPlayerGameInput__uget_SPACE(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, HumanRTSPlayerGameInput__uget_AT(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, ((jm_getX_0(l_viewPosition) + jm_getHalfWidth_0(l_rtsLayer))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, HumanRTSPlayerGameInput__uget_SPACE(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, ((jm_getY_0(l_viewPosition) + jm_getHalfHeight_0(l_rtsLayer))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(HumanRTSPlayerGameInput__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, HumanRTSPlayerGameInput__uget_METHOD(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isInside_6__hIIIIII(HumanRTSPlayerGameInput__uget_rectangleCollisionUtil(this), l_rectX1, l_rectY1, l_rectX2, l_rectY2, (jm_getX_0(l_viewPosition) + jm_getHalfWidth_0(l_rtsLayer)), (jm_getY_0(l_viewPosition) + jm_getHalfHeight_0(l_rtsLayer))) <> 0) Then
            jm_putF_3__hSOS(HumanRTSPlayerGameInput__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), HumanRTSPlayerGameInput__uget_ADDING(this)), jm_getName_0(l_rtsLayer))), this, HumanRTSPlayerGameInput__uget_METHOD(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_select_0(l_rtsLayer)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_addSelectedRTSLayer_1__hO__xRTSLayer(jm_getSelectedBuildingPlayerGameInput_0(this), l_rtsLayer)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameLayer = jm_getLastSelectedRtsLayer_0(jm_getSelectedBuildingPlayerGameInput_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_gameLayer <> CollidableDestroyableDamageableLayer__s_getNullInstance_0()) Then
        l_lastRTSLayer = l_gameLayer
        If (jm_getScrollSelectionForm_0(l_lastRTSLayer) <> ScrollSelectionForm__s_getNullScrollSelectionForm_0()) Then
            jm_updateForm_2__hUU(this, jm_getScrollSelectionForm_0(l_lastRTSLayer), jm_getRTSFormInput_0(l_lastRTSLayer))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setSelectedRtsLayer_1__hO__xRTSLayer(this, l_lastRTSLayer)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    jm_updatePaintable_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__m_processSelectionBoxMotionInput_1__pO%(this%, p_layerManager%)
    Local l_layerManager%, l_index%, jfirst_N102233%, l_motionGestureEvent%, l_motionGestureInput%
    Local l_point%
    l_layerManager = p_layerManager
    l_index = (jm_size_0(jm_getMotionGestureInputList_0(this)) - 1)
    jfirst_N102233 = 1
    Repeat
        If (Not jfirst_N102233) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N102233 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_motionGestureEvent = jm_get_1__hI(jm_getMotionGestureInputList_0(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_motionGestureInput = jm_getMotionGesture_0(l_motionGestureEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_point = jm_getCurrentPoint_0(l_motionGestureEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_motionGestureInput = jgetf_PRESSED(HumanRTSPlayerGameInput__uget_touchMotionGestureFactory(this))) Then
            HumanRTSPlayerGameInput__uset_startPoint(this, l_point)
            HumanRTSPlayerGameInput__uset_endPoint(this, l_point)
        ElseIf (l_motionGestureInput = jgetf_RELEASED(HumanRTSPlayerGameInput__uget_touchMotionGestureFactory(this))) Then
            HumanRTSPlayerGameInput__uset_endPoint(this, l_point)
            jm_makeSelection_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            HumanRTSPlayerGameInput__uset_startPoint(this, jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            HumanRTSPlayerGameInput__uset_endPoint(this, jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            HumanRTSPlayerGameInput__uset_endPoint(this, l_point)
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__m_processMotionInput_1__pO%(this%, p_layerManager%)
    Local l_layerManager%, l_endDrag%
    l_layerManager = p_layerManager
    If (jm_size_0(jm_getMotionGestureInputList_0(this)) > 0) Then
        l_endDrag = jm_processDraggingMotionInput_1__hO__xAllBinaryLayerManager(this, l_layerManager)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (HumanRTSPlayerGameInput__uget_isDragging(this) = 0) Then
            jm_processSelectionBoxMotionInput_1__hO__xAllBinaryLayerManager(this, l_layerManager)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (l_endDrag <> 0) Then
            HumanRTSPlayerGameInput__uset_isDragging(this, 0)
        EndIf
    EndIf
    jm_clear_0(jm_getMotionGestureInputList_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__m_setSelectedRtsFormInput_1__pO%(this%, p_selectedRtsFormInput%)
    Local l_selectedRtsFormInput%, l_logUtil%
    l_selectedRtsFormInput = p_selectedRtsFormInput
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(HumanRTSPlayerGameInput__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START(CommonLabels__s_getInstance_0())), jm_toString_1__hO__xRTSFormInput(StringUtil__s_getInstance_0(), l_selectedRtsFormInput))), this, jr_str(jls_ae4ab42f0c3f40be))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSPlayerGameInput__m_setSelectedRtsFormInput_1__hO__xRTSFormInput(this, l_selectedRtsFormInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelectedRtsLayer_1__hU(this, CollidableDestroyableDamageableLayer__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__m_updateFormForLayer_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%, l_scrollSelectionForm%, jt_0%
    l_rtsLayer = p_rtsLayer
    l_scrollSelectionForm = jm_getScrollSelectionForm_0(l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_scrollSelectionForm <> ScrollSelectionForm__s_getNullScrollSelectionForm_0())
    If jt_0 Then
        jt_0 = (jr_aget(jm_getGroupInterface_0(jm_getRtsPlayerLayerInterface_0(this)), 0) = jr_aget(jm_getGroupInterface_0(l_rtsLayer), 0))
    EndIf
    If jt_0 Then
        jm_updateForm_2__hOU(this, l_scrollSelectionForm, jm_getRTSFormInput_0(l_rtsLayer))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelectedRTSLayer_1__hU(jm_getSelectedBuildingPlayerGameInput_0(this), CollidableDestroyableDamageableLayer__s_getNullInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelectedRtsLayer_1__hO__xRTSLayer(this, l_rtsLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setCurrentScrollSelectionForm_1__hU(jm_getRtsPlayerLayerInterface_0(this), jm_getBuildingScrollSelectionForm_0(jm_getRtsPlayerLayerInterface_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelectedRtsFormInput_1__hU(this, jm_getRTSFormInput_0(jm_getRtsPlayerLayerInterface_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelectedRTSLayer_1__hU(jm_getSelectedBuildingPlayerGameInput_0(this), CollidableDestroyableDamageableLayer__s_getNullInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__m_updateForm_2__pOO%(this%, p_scrollSelectionForm%, p_rtfFormInput%)
    Local l_scrollSelectionForm%, l_rtfFormInput%
    l_scrollSelectionForm = p_scrollSelectionForm
    l_rtfFormInput = p_rtfFormInput
    jm_setCurrentScrollSelectionForm_1__hO__xScrollSelectionForm(jm_getRtsPlayerLayerInterface_0(this), l_scrollSelectionForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelectedRtsFormInput_1__hO__xRTSFormInput(this, l_rtfFormInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__m_setSelectedRTSLayer_2__pOO%(this%, p_rtSLayer%, p_geographicMapCellPosition%)
    Local l_rtSLayer%, l_geographicMapCellPosition%, jt_0%, l_gameCanvas%, l_rtsLayer_c1%, l_endLevelTouchButtonsBuilder%
    Local l_endLevelNoBuildingSelectedTouchButtonsBuilder%
    l_rtSLayer = p_rtSLayer
    l_geographicMapCellPosition = p_geographicMapCellPosition
    jt_0 = (l_rtSLayer <> CollidableDestroyableDamageableLayer__s_getNullInstance_0())
    If jt_0 Then
        jt_0 = (jr_aget(jm_getGroupInterface_0(jm_getRtsPlayerLayerInterface_0(this)), 0) <> jr_aget(jm_getGroupInterface_0(l_rtSLayer), 0))
    EndIf
    If jt_0 Then
        jm_add_1__hU(jm_getRtsPlayerLayerInterface_0(this), ErrorSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), HumanRTSPlayerGameInput__uget_notYoursGameNotificationEvent(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    l_gameCanvas = jm_getGameCanvas_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_rtSLayer <> CollidableDestroyableDamageableLayer__s_getNullInstance_0()) Then
        jm_add_1__hU(jm_getRtsPlayerLayerInterface_0(this), SelectBuildingSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_rtsLayer_c1 = l_rtSLayer
        jm_select_0(l_rtsLayer_c1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateFormForLayer_1__hO__xRTSLayer(this, l_rtsLayer_c1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_getGameState_0(l_gameCanvas) = jgetf_PLAYING_GAME_STATE(HumanRTSPlayerGameInput__uget_gameStateFactory(this))) Then
            If (jm_isSelfUpgradeable_0(l_rtsLayer_c1) <> 0) Then
                jm_updateCurrentTouchInputFactory_1__hO__xRTSTouchButtonsBuilder(l_gameCanvas, RTSTouchButtonsBuilder__new_0())
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                jm_updateCurrentTouchInputFactory_1__hO__xNoBuildingSelectedTouchButtonsBuilder(l_gameCanvas, NoBuildingSelectedTouchButtonsBuilder__new_0())
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            l_endLevelTouchButtonsBuilder = EndLevelTouchButtonsBuilder__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (HumanRTSPlayerGameInput__uget_touchButtonsBuilderFactory(this) <> 0) Then
                jm_add_1__hU(l_endLevelTouchButtonsBuilder, jm_getInstance_0(HumanRTSPlayerGameInput__uget_touchButtonsBuilderFactory(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            jm_updateCurrentTouchInputFactory_1__hO__xEndLevelTouchButtonsBuilder(l_gameCanvas, l_endLevelTouchButtonsBuilder)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jm_putF_3__hSOS(HumanRTSPlayerGameInput__uget_logUtil(this), jr_str(jls_4ace8b228781d70f), this, jr_str(jls_4245b608966df1ea))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setCurrentScrollSelectionForm_1__hU(jm_getRtsPlayerLayerInterface_0(this), jm_getBuildingScrollSelectionForm_0(jm_getRtsPlayerLayerInterface_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelectedRtsFormInput_1__hU(this, jm_getRTSFormInput_0(jm_getRtsPlayerLayerInterface_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelectedRTSLayer_1__hU(jm_getSelectedBuildingPlayerGameInput_0(this), CollidableDestroyableDamageableLayer__s_getNullInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_getGameState_0(l_gameCanvas) = jgetf_PLAYING_GAME_STATE(HumanRTSPlayerGameInput__uget_gameStateFactory(this))) Then
            jm_updateCurrentTouchInputFactory_1__hO__xNoBuildingSelectedTouchButtonsBuilder(l_gameCanvas, NoBuildingSelectedTouchButtonsBuilder__new_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_endLevelNoBuildingSelectedTouchButtonsBuilder = EndLevelNoBuildingSelectedTouchButtonsBuilder__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (HumanRTSPlayerGameInput__uget_touchButtonsBuilderFactory(this) <> 0) Then
                jm_add_1__hU(l_endLevelNoBuildingSelectedTouchButtonsBuilder, jm_getInstance_0(HumanRTSPlayerGameInput__uget_touchButtonsBuilderFactory(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            jm_updateCurrentTouchInputFactory_1__hO__xEndLevelNoBuildingSelectedTouchButtonsBuilder(l_gameCanvas, l_endLevelNoBuildingSelectedTouchButtonsBuilder)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    jm_setSelectedGeographicCellPosition_1__hO__xGeographicMapCellPosition(jm_getSelectedRtsFormInput_0(this), l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelectedRTSLayer_1__hO__xCollidableDestroyableDamageableLayer(jm_getSelectedBuildingPlayerGameInput_0(this), l_rtSLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updatePaintable_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__m_updatePaintable_0%(this%)
    Local l_list%, l_geographicMapCompositeInterface%, l_geographicMapInterface%, l_rtsLayer%
    l_list = jm_getSelectedBasicArrayList_0(jm_getSelectedBuildingPlayerGameInput_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(l_list) > 1) Then
        l_geographicMapCompositeInterface = jm_getGameCanvas_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setBasicColorP_1__hU(HumanRTSPlayerGameInput__uget_multiSelectPaintable(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_update_1__hO__xBasicArrayList(HumanRTSPlayerGameInput__uget_multiSelectPaintable(this), l_list)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateRTSLayerInfoSelection_1__hO(jm_getRTSLayerInfoPaintable_0(this), HumanRTSPlayerGameInput__uget_multiSelectPaintable(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_size_0(l_list) = 1) Then
        l_rtsLayer = jm_get_1__hI(l_list, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateRTSLayerInfoSelection_1__hU(jm_getRTSLayerInfoPaintable_0(this), jm_createHudPaintable_0(l_rtsLayer))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_updateRTSLayerInfoInit_1__hU(jm_getRTSLayerInfoPaintable_0(this), NullInitUpdatePaintable__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, jt_0%, l_rectX1%, l_rectY1%, l_rectX2%, l_rectY2%
    l_graphics = p_graphics
    RTSPlayerGameInput__m_paint_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (HumanRTSPlayerGameInput__uget_startPoint(this) <> jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()))
    If jt_0 Then
        jt_0 = (HumanRTSPlayerGameInput__uget_endPoint(this) <> jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()))
    EndIf
    If jt_0 Then
        jm_setColor_1__hI(l_graphics, jm_intValue_0(jgetf_RED(BasicColorFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_rectX1 = jm_getX_0(HumanRTSPlayerGameInput__uget_startPoint(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_rectY1 = jm_getY_0(HumanRTSPlayerGameInput__uget_startPoint(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_rectX2 = jm_getX_0(HumanRTSPlayerGameInput__uget_endPoint(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_rectY2 = jm_getY_0(HumanRTSPlayerGameInput__uget_endPoint(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_rectX1 > l_rectX2) Then
            l_rectX2 = l_rectX1
            l_rectX1 = jm_getX_0(HumanRTSPlayerGameInput__uget_endPoint(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (l_rectY1 > l_rectY2) Then
            l_rectY2 = l_rectY1
            l_rectY1 = jm_getY_0(HumanRTSPlayerGameInput__uget_endPoint(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_drawRect_4__hIIII(l_graphics, l_rectX1, l_rectY1, (l_rectX2 - l_rectX1), (l_rectY2 - l_rectY1))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__m_onMotionGestureEvent_1__pO%(this%, p_motionGestureEvent%)
    Local l_motionGestureEvent%
    l_motionGestureEvent = p_motionGestureEvent
    jm_add_1__hO__xMotionGestureEvent(jm_getMotionGestureInputList_0(this), l_motionGestureEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__m_onScrolledMotionGestureEvent_1__pO%(this%, p_motionGestureEvent%)
    Local l_motionGestureEvent%
    l_motionGestureEvent = p_motionGestureEvent
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__m_getSelectedRtsLayer_0%(this%)
    Return HumanRTSPlayerGameInput__uget_selectedRtsLayer(this)
    Return 0
    Return 0
End Function
Function HumanRTSPlayerGameInput__m_setSelectedRtsLayer_1__pO%(this%, p_selectedRtsLayer%)
    Local l_selectedRtsLayer%
    l_selectedRtsLayer = p_selectedRtsLayer
    HumanRTSPlayerGameInput__uset_selectedRtsLayer(this, l_selectedRtsLayer)
    Return 0
    Return 0
End Function
; jstr jls_3eb52e2fb9e0fbf4 "At: "
; jstr jls_4245b608966df1ea "setSelectedRTSLayer"
; jstr jls_4ace8b228781d70f "Set Player Default Form"
; jstr jls_7279a04a9e022d9e "Possible: "
; jstr jls_a9792fd5820b12f0 "Adding: "
; jstr jls_ae4ab42f0c3f40be "setSelectedRtsFormInput"
; jstr jls_ce62ee0e68994f65 "makeSelection"

