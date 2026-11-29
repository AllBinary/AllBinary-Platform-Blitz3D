; jpackage org.allbinary.game.input.form
; jclass PlayersSingletonFactory extends Object
Global PlayersSingletonFactory__sinit% = 0
Global PlayersSingletonFactory__sv_total% = 0
Function PlayersSingletonFactory__sget_total%()
    PlayersSingletonFactory__clinit()
    Return PlayersSingletonFactory__sv_total
    Return 0
End Function
Function PlayersSingletonFactory__sset_total%(v%)
    PlayersSingletonFactory__clinit()
    PlayersSingletonFactory__sv_total = v
    Return v
    Return 0
End Function
Function PlayersSingletonFactory__clinit%()
    If (PlayersSingletonFactory__sinit <> 0) Then
        Return 0
    EndIf
    PlayersSingletonFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PlayersSingletonFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PlayersSingletonFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlayersSingletonFactory__initFields(this)
    Return 0
End Function
Function PlayersSingletonFactory__new_0%()
    Local this%
    PlayersSingletonFactory__clinit()
    this = jnew(jcid_PlayersSingletonFactory, jsize_PlayersSingletonFactory)
    PlayersSingletonFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

