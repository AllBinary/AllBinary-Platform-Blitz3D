; jpackage org.allbinary.game.midlet
; jclass DemoGameMidletEventHandler extends BasicEventHandler
Global DemoGameMidletEventHandler__sinit% = 0
Global DemoGameMidletEventHandler__sv_gameKeyEventHandler% = 0
Function DemoGameMidletEventHandler__sget_gameKeyEventHandler%()
    DemoGameMidletEventHandler__clinit()
    Return DemoGameMidletEventHandler__sv_gameKeyEventHandler
    Return 0
End Function
Function DemoGameMidletEventHandler__sset_gameKeyEventHandler%(v%)
    DemoGameMidletEventHandler__clinit()
    DemoGameMidletEventHandler__sv_gameKeyEventHandler = v
    Return v
    Return 0
End Function
Function DemoGameMidletEventHandler__clinit%()
    If (DemoGameMidletEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    DemoGameMidletEventHandler__sinit = 1
    BasicEventHandler__clinit()
    DemoGameMidletEventHandler__sv_gameKeyEventHandler = DemoGameMidletEventHandler__new_0()
    Return 0
    Return 0
End Function
Function DemoGameMidletEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function DemoGameMidletEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoGameMidletEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function DemoGameMidletEventHandler__new_0%()
    Local this%
    DemoGameMidletEventHandler__clinit()
    this = jnew(jcid_DemoGameMidletEventHandler, jsize_DemoGameMidletEventHandler)
    DemoGameMidletEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DemoGameMidletEventHandler__s_getInstance_0%()
    DemoGameMidletEventHandler__clinit()
    Return DemoGameMidletEventHandler__sget_gameKeyEventHandler()
    Return 0
    Return 0
End Function
Function DemoGameMidletEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_demoGameMidletEventListener%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_demoGameMidletEventListener = l_eventListenerInterface
    jm_onDemoGameMidletEvent_1__hO__xDemoGameMidletEvent(l_demoGameMidletEventListener, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

