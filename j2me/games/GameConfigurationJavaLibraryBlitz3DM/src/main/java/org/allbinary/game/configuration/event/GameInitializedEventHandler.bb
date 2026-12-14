; jpackage org.allbinary.game.configuration.event
; jclass GameInitializedEventHandler extends BasicEventHandler
Global GameInitializedEventHandler__sinit% = 0
Global GameInitializedEventHandler__sv_gameKeyEventHandler% = 0
Function GameInitializedEventHandler__sget_gameKeyEventHandler%()
    GameInitializedEventHandler__clinit()
    Return GameInitializedEventHandler__sv_gameKeyEventHandler
    Return 0
End Function
Function GameInitializedEventHandler__sset_gameKeyEventHandler%(v%)
    GameInitializedEventHandler__clinit()
    GameInitializedEventHandler__sv_gameKeyEventHandler = v
    Return v
    Return 0
End Function
Function GameInitializedEventHandler__clinit%()
    If (GameInitializedEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    GameInitializedEventHandler__sinit = 1
    BasicEventHandler__clinit()
    GameInitializedEventHandler__sv_gameKeyEventHandler = GameInitializedEventHandler__new_0()
    Return 0
    Return 0
End Function
Function GameInitializedEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameInitializedEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInitializedEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function GameInitializedEventHandler__new_0%()
    Local this%
    GameInitializedEventHandler__clinit()
    this = jnew(jcid_GameInitializedEventHandler, jsize_GameInitializedEventHandler)
    GameInitializedEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInitializedEventHandler__s_getInstance_0%()
    GameInitializedEventHandler__clinit()
    Return GameInitializedEventHandler__sget_gameKeyEventHandler()
    Return 0
    Return 0
End Function
Function GameInitializedEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_gameInitializedListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_gameInitializedListenerInterface = (l_eventListenerInterface)
    jm_onGameInitialized_1__hO__xGameInitializedEvent(l_gameInitializedListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

