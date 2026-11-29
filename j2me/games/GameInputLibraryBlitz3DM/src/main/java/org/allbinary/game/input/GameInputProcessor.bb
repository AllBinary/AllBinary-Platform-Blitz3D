; jpackage org.allbinary.game.input
; jclass GameInputProcessor extends Object
Global GameInputProcessor__sinit% = 0
Global GameInputProcessor__sv_instance% = 0
Function GameInputProcessor__sget_instance%()
    GameInputProcessor__clinit()
    Return GameInputProcessor__sv_instance
    Return 0
End Function
Function GameInputProcessor__sset_instance%(v%)
    GameInputProcessor__clinit()
    GameInputProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function GameInputProcessor__clinit%()
    If (GameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    GameInputProcessor__sinit = 1
    Object__clinit()
    GameInputProcessor__sv_instance = GameInputProcessor__new_0()
    Return 0
    Return 0
End Function
Function GameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameInputProcessor__s_getInstance_0%()
    GameInputProcessor__clinit()
    Return GameInputProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function GameInputProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function GameInputProcessor__new_0%()
    Local this%
    GameInputProcessor__clinit()
    this = jnew(jcid_GameInputProcessor, jsize_GameInputProcessor)
    GameInputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInputProcessor__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    Return 0
    Return 0
End Function
Function GameInputProcessor__m_processReleasedEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    Return 0
    Return 0
End Function
Function GameInputProcessor__m_processAnalog_3__pOOI%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%, p_analogValue%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%, l_analogValue%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    l_analogValue = p_analogValue
    Return 0
    Return 0
End Function
Function GameInputProcessor__m_process_2__pOO%(this%, p_allbinaryLayerManager%, p_keyAsInteger%)
    Local l_allbinaryLayerManager%, l_keyAsInteger%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_keyAsInteger = p_keyAsInteger
    Return 0
    Return 0
End Function
Function GameInputProcessor__m_processReleased_2__pOO%(this%, p_allbinaryLayerManager%, p_keyAsInteger%)
    Local l_allbinaryLayerManager%, l_keyAsInteger%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_keyAsInteger = p_keyAsInteger
    Return 0
    Return 0
End Function

