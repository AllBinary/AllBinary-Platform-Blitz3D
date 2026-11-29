; jpackage org.allbinary.game.displayable.canvas
; jclass GameEventHandlerUtil extends Object
Global GameEventHandlerUtil__sinit% = 0
Function GameEventHandlerUtil__clinit%()
    If (GameEventHandlerUtil__sinit <> 0) Then
        Return 0
    EndIf
    GameEventHandlerUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameEventHandlerUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameEventHandlerUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameEventHandlerUtil__initFields(this)
    Return 0
End Function
Function GameEventHandlerUtil__new_0%()
    Local this%
    GameEventHandlerUtil__clinit()
    this = jnew(jcid_GameEventHandlerUtil, jsize_GameEventHandlerUtil)
    GameEventHandlerUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameEventHandlerUtil__s_removeAllListeners_0%()
    GameEventHandlerUtil__clinit()
    jm_removeAllListeners_0(BasicMotionGesturesHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAllListeners_0(GameKeyEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListener_0(GameInputMotionEventProcessorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

