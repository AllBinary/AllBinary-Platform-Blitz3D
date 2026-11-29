; jpackage org.allbinary.game.input.mapping
; jclass MotionInputMappingEventListener extends Object implements InputMappingEventListenerInterface
Global MotionInputMappingEventListener__sinit% = 0
Function MotionInputMappingEventListener__clinit%()
    If (MotionInputMappingEventListener__sinit <> 0) Then
        Return 0
    EndIf
    MotionInputMappingEventListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MotionInputMappingEventListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function MotionInputMappingEventListener__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MotionInputMappingEventListener__initFields(this)
    Return 0
End Function
Function MotionInputMappingEventListener__new_0%()
    Local this%
    MotionInputMappingEventListener__clinit()
    this = jnew(jcid_MotionInputMappingEventListener, jsize_MotionInputMappingEventListener)
    MotionInputMappingEventListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionInputMappingEventListener__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionInputMappingEventListener__m_onInputMappingEvent_1__pO%(this%, p_inputMappingEvent%)
    Local l_inputMappingEvent%
    l_inputMappingEvent = p_inputMappingEvent
    jm_updateAll_0(GameKeyCompleteMotionGestureInputEventFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateAll_1__hU(BasicTouchInputFactory__s_getInstance_0(), jm_getInputToGameKeyMapping_0(l_inputMappingEvent))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

