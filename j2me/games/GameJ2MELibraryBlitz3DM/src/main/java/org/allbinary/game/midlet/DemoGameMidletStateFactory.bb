; jpackage org.allbinary.game.midlet
; jclass DemoGameMidletStateFactory extends Object
; jfield DemoGameMidletStateFactory NONE START_DEMO START_GAME START_INPUT_MAPPING
Global DemoGameMidletStateFactory__sinit% = 0
Global DemoGameMidletStateFactory__sv_STATE% = 0
Function DemoGameMidletStateFactory__sget_STATE%()
    DemoGameMidletStateFactory__clinit()
    Return DemoGameMidletStateFactory__sv_STATE
    Return 0
End Function
Function DemoGameMidletStateFactory__sset_STATE%(v%)
    DemoGameMidletStateFactory__clinit()
    DemoGameMidletStateFactory__sv_STATE = v
    Return v
    Return 0
End Function
Function DemoGameMidletStateFactory__clinit%()
    If (DemoGameMidletStateFactory__sinit <> 0) Then
        Return 0
    EndIf
    DemoGameMidletStateFactory__sinit = 1
    Object__clinit()
    DemoGameMidletStateFactory__sv_STATE = DemoGameMidletStateFactory__new_0()
    Return 0
    Return 0
End Function
Function DemoGameMidletStateFactory__initFields%(this%)
    DemoGameMidletStateFactory__uset_NONE(this, DemoGameMidletState__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoGameMidletStateFactory__uset_START_DEMO(this, DemoGameMidletState__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoGameMidletStateFactory__uset_START_GAME(this, DemoGameMidletState__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoGameMidletStateFactory__uset_START_INPUT_MAPPING(this, DemoGameMidletState__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoGameMidletStateFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoGameMidletStateFactory__initFields(this)
    Return 0
    Return 0
End Function
Function DemoGameMidletStateFactory__new_0%()
    Local this%
    DemoGameMidletStateFactory__clinit()
    this = jnew(jcid_DemoGameMidletStateFactory, jsize_DemoGameMidletStateFactory)
    DemoGameMidletStateFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DemoGameMidletStateFactory__s_getInstance_0%()
    DemoGameMidletStateFactory__clinit()
    Return DemoGameMidletStateFactory__sget_STATE()
    Return 0
    Return 0
End Function

