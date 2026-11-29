; jpackage org.allbinary.game.input
; jclass ScrollMapGameInputProcessor extends GameInputProcessor
; jfield ScrollMapGameInputProcessor scrollMapPlayerGameInput
Global ScrollMapGameInputProcessor__sinit% = 0
Function ScrollMapGameInputProcessor__clinit%()
    If (ScrollMapGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ScrollMapGameInputProcessor__sinit = 1
    GameInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function ScrollMapGameInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScrollMapGameInputProcessor__init_1%(this%, p_scrollMapPlayerGameInput%)
    Local l_scrollMapPlayerGameInput%
    l_scrollMapPlayerGameInput = p_scrollMapPlayerGameInput
    GameInputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScrollMapGameInputProcessor__initFields(this)
    ScrollMapGameInputProcessor__uset_scrollMapPlayerGameInput(this, l_scrollMapPlayerGameInput)
    Return 0
    Return 0
End Function
Function ScrollMapGameInputProcessor__new_1%(p_scrollMapPlayerGameInput%)
    Local this%
    ScrollMapGameInputProcessor__clinit()
    this = jnew(jcid_ScrollMapGameInputProcessor, jsize_ScrollMapGameInputProcessor)
    ScrollMapGameInputProcessor__init_1(this, p_scrollMapPlayerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

