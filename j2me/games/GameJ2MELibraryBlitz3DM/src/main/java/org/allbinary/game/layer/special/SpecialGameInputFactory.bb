; jpackage org.allbinary.game.layer.special
; jclass SpecialGameInputFactory extends Object
Global SpecialGameInputFactory__sinit% = 0
Global SpecialGameInputFactory__sv_NO_SPECIAL_GAME_INPUT% = 0
Function SpecialGameInputFactory__sget_NO_SPECIAL_GAME_INPUT%()
    SpecialGameInputFactory__clinit()
    Return SpecialGameInputFactory__sv_NO_SPECIAL_GAME_INPUT
    Return 0
End Function
Function SpecialGameInputFactory__sset_NO_SPECIAL_GAME_INPUT%(v%)
    SpecialGameInputFactory__clinit()
    SpecialGameInputFactory__sv_NO_SPECIAL_GAME_INPUT = v
    Return v
    Return 0
End Function
Function SpecialGameInputFactory__clinit%()
    If (SpecialGameInputFactory__sinit <> 0) Then
        Return 0
    EndIf
    SpecialGameInputFactory__sinit = 1
    Object__clinit()
    SpecialGameInputFactory__sv_NO_SPECIAL_GAME_INPUT = SpecialGameInput__new_0()
    Return 0
    Return 0
End Function
Function SpecialGameInputFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialGameInputFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SpecialGameInputFactory__initFields(this)
    Return 0
End Function
Function SpecialGameInputFactory__new_0%()
    Local this%
    SpecialGameInputFactory__clinit()
    this = jnew(jcid_SpecialGameInputFactory, jsize_SpecialGameInputFactory)
    SpecialGameInputFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

