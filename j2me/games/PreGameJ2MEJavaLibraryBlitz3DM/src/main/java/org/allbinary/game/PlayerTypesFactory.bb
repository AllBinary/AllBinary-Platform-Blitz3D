; jpackage org.allbinary.game
; jclass PlayerTypesFactory extends Object
; jfield PlayerTypesFactory PLAYER_TYPE_ONE PLAYER_TYPE_TWO PLAYER_TYPE_THREE
Global PlayerTypesFactory__sinit% = 0
Global PlayerTypesFactory__sv_SINGLETON% = 0
Function PlayerTypesFactory__sget_SINGLETON%()
    PlayerTypesFactory__clinit()
    Return PlayerTypesFactory__sv_SINGLETON
    Return 0
End Function
Function PlayerTypesFactory__sset_SINGLETON%(v%)
    PlayerTypesFactory__clinit()
    PlayerTypesFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function PlayerTypesFactory__clinit%()
    If (PlayerTypesFactory__sinit <> 0) Then
        Return 0
    EndIf
    PlayerTypesFactory__sinit = 1
    Object__clinit()
    PlayerTypesFactory__sv_SINGLETON = PlayerTypesFactory__new_0()
    Return 0
    Return 0
End Function
Function PlayerTypesFactory__initFields%(this%)
    PlayerTypesFactory__uset_PLAYER_TYPE_ONE(this, PlayerType__new_2(jr_str(jls_4e61ae9fcc2581aa), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerTypesFactory__uset_PLAYER_TYPE_TWO(this, PlayerType__new_2(jr_str(jls_3999913a8d2d76eb), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerTypesFactory__uset_PLAYER_TYPE_THREE(this, PlayerType__new_2(jr_str(jls_f8091041aa4ea2de), 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerTypesFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlayerTypesFactory__initFields(this)
    Return 0
End Function
Function PlayerTypesFactory__new_0%()
    Local this%
    PlayerTypesFactory__clinit()
    this = jnew(jcid_PlayerTypesFactory, jsize_PlayerTypesFactory)
    PlayerTypesFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlayerTypesFactory__s_getInstance_0%()
    PlayerTypesFactory__clinit()
    Return PlayerTypesFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
; jstr jls_3999913a8d2d76eb "Player Type Two"
; jstr jls_4e61ae9fcc2581aa "Player Type One"
; jstr jls_f8091041aa4ea2de "Player Type Three"

