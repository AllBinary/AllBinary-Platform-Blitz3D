; jpackage org.allbinary.game.midlet
; jclass GameMidletEventHandler extends BasicEventHandler
Global GameMidletEventHandler__sinit% = 0
Global GameMidletEventHandler__sv_gameKeyEventHandler% = 0
Function GameMidletEventHandler__sget_gameKeyEventHandler%()
    GameMidletEventHandler__clinit()
    Return GameMidletEventHandler__sv_gameKeyEventHandler
    Return 0
End Function
Function GameMidletEventHandler__sset_gameKeyEventHandler%(v%)
    GameMidletEventHandler__clinit()
    GameMidletEventHandler__sv_gameKeyEventHandler = v
    Return v
    Return 0
End Function
Function GameMidletEventHandler__clinit%()
    If (GameMidletEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    GameMidletEventHandler__sinit = 1
    BasicEventHandler__clinit()
    GameMidletEventHandler__sv_gameKeyEventHandler = GameMidletEventHandler__new_0()
    Return 0
    Return 0
End Function
Function GameMidletEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameMidletEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidletEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function GameMidletEventHandler__new_0%()
    Local this%
    GameMidletEventHandler__clinit()
    this = jnew(jcid_GameMidletEventHandler, jsize_GameMidletEventHandler)
    GameMidletEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameMidletEventHandler__s_getInstance_0%()
    GameMidletEventHandler__clinit()
    Return GameMidletEventHandler__sget_gameKeyEventHandler()
    Return 0
    Return 0
End Function
Function GameMidletEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_gameMidletEventListener%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_gameMidletEventListener = l_eventListenerInterface
    jm_onGameEnd_1__hO__xAllBinaryEventObject(l_gameMidletEventListener, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

