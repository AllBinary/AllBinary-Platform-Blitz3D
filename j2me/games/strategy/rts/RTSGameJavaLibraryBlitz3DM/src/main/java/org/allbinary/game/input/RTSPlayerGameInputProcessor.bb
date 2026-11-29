; jpackage org.allbinary.game.input
; jclass RTSPlayerGameInputProcessor extends GameInputProcessor
; jfield RTSPlayerGameInputProcessor rtsPlayerGameInput
Global RTSPlayerGameInputProcessor__sinit% = 0
Function RTSPlayerGameInputProcessor__clinit%()
    If (RTSPlayerGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    RTSPlayerGameInputProcessor__sinit = 1
    GameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function RTSPlayerGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function RTSPlayerGameInputProcessor__init_1%(this%, p_rtsPlayerGameInput%)
    Local l_rtsPlayerGameInput%
    l_rtsPlayerGameInput = p_rtsPlayerGameInput
    GameInputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSPlayerGameInputProcessor__initFields(this)
    RTSPlayerGameInputProcessor__uset_rtsPlayerGameInput(this, l_rtsPlayerGameInput)
    Return 0
    Return 0
End Function
Function RTSPlayerGameInputProcessor__new_1%(p_rtsPlayerGameInput%)
    Local this%
    RTSPlayerGameInputProcessor__clinit()
    this = jnew(jcid_RTSPlayerGameInputProcessor, jsize_RTSPlayerGameInputProcessor)
    RTSPlayerGameInputProcessor__init_1(this, p_rtsPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

