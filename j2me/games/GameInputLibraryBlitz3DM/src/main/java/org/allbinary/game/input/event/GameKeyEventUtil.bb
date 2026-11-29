; jpackage org.allbinary.game.input.event
; jclass GameKeyEventUtil extends Object
Global GameKeyEventUtil__sinit% = 0
Function GameKeyEventUtil__clinit%()
    If (GameKeyEventUtil__sinit <> 0) Then
        Return 0
    EndIf
    GameKeyEventUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameKeyEventUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameKeyEventUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyEventUtil__initFields(this)
    Return 0
    Return 0
End Function
Function GameKeyEventUtil__new_0%()
    Local this%
    GameKeyEventUtil__clinit()
    this = jnew(jcid_GameKeyEventUtil, jsize_GameKeyEventUtil)
    GameKeyEventUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameKeyEventUtil__s_getKey_1__pO%(p_anyType%)
    Local l_anyType%, l_gameKeyEvent%
    GameKeyEventUtil__clinit()
    l_anyType = p_anyType
    l_gameKeyEvent = l_anyType
    Return jm_getKey_0(l_gameKeyEvent)
    Return 0
    Return 0
End Function

