; jpackage org.allbinary.game.configuration.event
; jclass GameFeatureEventHandler extends BasicEventHandler
Global GameFeatureEventHandler__sinit% = 0
Global GameFeatureEventHandler__sv_gameKeyEventHandler% = 0
Function GameFeatureEventHandler__sget_gameKeyEventHandler%()
    GameFeatureEventHandler__clinit()
    Return GameFeatureEventHandler__sv_gameKeyEventHandler
    Return 0
End Function
Function GameFeatureEventHandler__sset_gameKeyEventHandler%(v%)
    GameFeatureEventHandler__clinit()
    GameFeatureEventHandler__sv_gameKeyEventHandler = v
    Return v
    Return 0
End Function
Function GameFeatureEventHandler__clinit%()
    If (GameFeatureEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    GameFeatureEventHandler__sinit = 1
    BasicEventHandler__clinit()
    GameFeatureEventHandler__sv_gameKeyEventHandler = GameFeatureEventHandler__new_0()
    Return 0
    Return 0
End Function
Function GameFeatureEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameFeatureEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameFeatureEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function GameFeatureEventHandler__new_0%()
    Local this%
    GameFeatureEventHandler__clinit()
    this = jnew(jcid_GameFeatureEventHandler, jsize_GameFeatureEventHandler)
    GameFeatureEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameFeatureEventHandler__s_getInstance_0%()
    GameFeatureEventHandler__clinit()
    Return GameFeatureEventHandler__sget_gameKeyEventHandler()
    Return 0
    Return 0
End Function
Function GameFeatureEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_gameFeatureListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_gameFeatureListenerInterface = (l_eventListenerInterface)
    jm_onGameFeatureChange_1__hO__xGameFeatureEvent(l_gameFeatureListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

