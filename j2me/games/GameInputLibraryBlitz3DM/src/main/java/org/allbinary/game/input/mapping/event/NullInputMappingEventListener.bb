; jpackage org.allbinary.game.input.mapping.event
; jclass NullInputMappingEventListener extends Object implements InputMappingEventListenerInterface
Global NullInputMappingEventListener__sinit% = 0
Global NullInputMappingEventListener__sv_NULL_INPUT_MAPPING_EVENT_LISTENER% = 0
Function NullInputMappingEventListener__sget_NULL_INPUT_MAPPING_EVENT_LISTENER%()
    NullInputMappingEventListener__clinit()
    Return NullInputMappingEventListener__sv_NULL_INPUT_MAPPING_EVENT_LISTENER
    Return 0
End Function
Function NullInputMappingEventListener__sset_NULL_INPUT_MAPPING_EVENT_LISTENER%(v%)
    NullInputMappingEventListener__clinit()
    NullInputMappingEventListener__sv_NULL_INPUT_MAPPING_EVENT_LISTENER = v
    Return v
    Return 0
End Function
Function NullInputMappingEventListener__clinit%()
    If (NullInputMappingEventListener__sinit <> 0) Then
        Return 0
    EndIf
    NullInputMappingEventListener__sinit = 1
    Object__clinit()
    NullInputMappingEventListener__sv_NULL_INPUT_MAPPING_EVENT_LISTENER = NullInputMappingEventListener__new_0()
    Return 0
    Return 0
End Function
Function NullInputMappingEventListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullInputMappingEventListener__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullInputMappingEventListener__initFields(this)
    Return 0
End Function
Function NullInputMappingEventListener__new_0%()
    Local this%
    NullInputMappingEventListener__clinit()
    this = jnew(jcid_NullInputMappingEventListener, jsize_NullInputMappingEventListener)
    NullInputMappingEventListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullInputMappingEventListener__m_onInputMappingEvent_1__pO%(this%, p_inputMappingEvent%)
    Local l_inputMappingEvent%
    l_inputMappingEvent = p_inputMappingEvent
    Return 0
    Return 0
End Function
Function NullInputMappingEventListener__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    Return 0
    Return 0
End Function

