; jpackage org.allbinary.game.layer
; jclass NullRTSLayer extends NullPathFindingLayer implements RTSPlayerLayerInterface
Global NullRTSLayer__sinit% = 0
Global NullRTSLayer__sv_NULL_RTS_LAYER% = 0
Function NullRTSLayer__sget_NULL_RTS_LAYER%()
    NullRTSLayer__clinit()
    Return NullRTSLayer__sv_NULL_RTS_LAYER
    Return 0
End Function
Function NullRTSLayer__sset_NULL_RTS_LAYER%(v%)
    NullRTSLayer__clinit()
    NullRTSLayer__sv_NULL_RTS_LAYER = v
    Return v
    Return 0
End Function
Function NullRTSLayer__clinit%()
    If (NullRTSLayer__sinit <> 0) Then
        Return 0
    EndIf
    NullRTSLayer__sinit = 1
    NullPathFindingLayer__clinit()
    NullRTSLayer__sv_NULL_RTS_LAYER = NullRTSLayer__new_0()
    Return 0
    Return 0
End Function
Function NullRTSLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullRTSLayer__init_0%(this%)
    NullPathFindingLayer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullRTSLayer__initFields(this)
    Return 0
End Function
Function NullRTSLayer__new_0%()
    Local this%
    NullRTSLayer__clinit()
    this = jnew(jcid_NullRTSLayer, jsize_NullRTSLayer)
    NullRTSLayer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullRTSLayer__m_getName_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullRTSLayer__m_processInput_1__pO%(this%, p_layerManager%)
    Local l_layerManager%
    l_layerManager = p_layerManager
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullRTSLayer__m_initInputProcessors_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullRTSLayer__m_getGameNotificationHud_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullRTSLayer__m_getCurrentScrollSelectionForm_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullRTSLayer__m_setCurrentScrollSelectionForm_1__pO%(this%, p_currentScrollSelectionForm%)
    Local l_currentScrollSelectionForm%
    l_currentScrollSelectionForm = p_currentScrollSelectionForm
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullRTSLayer__m_getBuildingScrollSelectionForm_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullRTSLayer__m_getPlayerGameInput_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullRTSLayer__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullRTSLayer__m_onDestroyed_1__pO%(this%, p_destroyedEvent%)
    Local l_destroyedEvent%
    l_destroyedEvent = p_destroyedEvent
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullRTSLayer__m_processTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullRTSLayer__m_getCapital_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullRTSLayer__m_getRTSFormInput_0%(this%)
    Return NullRTSFormInputFactory__s_getInstance_0()
    Return 0
    Return 0
End Function
Function NullRTSLayer__m_add_1__pO%(this%, p_sound%)
    Local l_sound%
    l_sound = p_sound
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullRTSLayer__m_getPlayerOwnedRTSLayers_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullRTSLayer__m_implmentsArtificialIntelligenceCompositeInterface_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

