; jpackage org.allbinary.game.midlet
; jclass DemoGameMidletState extends Object
Global DemoGameMidletState__sinit% = 0
Function DemoGameMidletState__clinit%()
    If (DemoGameMidletState__sinit <> 0) Then
        Return 0
    EndIf
    DemoGameMidletState__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DemoGameMidletState__initFields%(this%)
    Return 0
    Return 0
End Function
Function DemoGameMidletState__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoGameMidletState__initFields(this)
    Return 0
    Return 0
End Function
Function DemoGameMidletState__new_0%()
    Local this%
    DemoGameMidletState__clinit()
    this = jnew(jcid_DemoGameMidletState, jsize_DemoGameMidletState)
    DemoGameMidletState__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

