; jpackage org.allbinary.game.input.mapping.event
; jclass InputMappingEventHandler extends BasicEventHandler
Global InputMappingEventHandler__sinit% = 0
Global InputMappingEventHandler__sv_gameKeyEventHandler% = 0
Function InputMappingEventHandler__sget_gameKeyEventHandler%()
    InputMappingEventHandler__clinit()
    Return InputMappingEventHandler__sv_gameKeyEventHandler
    Return 0
End Function
Function InputMappingEventHandler__sset_gameKeyEventHandler%(v%)
    InputMappingEventHandler__clinit()
    InputMappingEventHandler__sv_gameKeyEventHandler = v
    Return v
    Return 0
End Function
Function InputMappingEventHandler__clinit%()
    If (InputMappingEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    InputMappingEventHandler__sinit = 1
    BasicEventHandler__clinit()
    InputMappingEventHandler__sv_gameKeyEventHandler = InputMappingEventHandler__new_0()
    Return 0
    Return 0
End Function
Function InputMappingEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputMappingEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMappingEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function InputMappingEventHandler__new_0%()
    Local this%
    InputMappingEventHandler__clinit()
    this = jnew(jcid_InputMappingEventHandler, jsize_InputMappingEventHandler)
    InputMappingEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputMappingEventHandler__s_getInstance_0%()
    InputMappingEventHandler__clinit()
    Return InputMappingEventHandler__sget_gameKeyEventHandler()
    Return 0
    Return 0
End Function
Function InputMappingEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_inputMappingEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_inputMappingEventListenerInterface = l_eventListenerInterface
    jm_onInputMappingEvent_1__hO__xInputMappingEvent(l_inputMappingEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

