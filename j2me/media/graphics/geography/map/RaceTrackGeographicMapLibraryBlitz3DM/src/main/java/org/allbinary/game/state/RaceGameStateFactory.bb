; jpackage org.allbinary.game.state
; jclass RaceGameStateFactory extends Object
; jfield RaceGameStateFactory START_GAME_STATE YELLOW_LIGHT_GAME_STATE RED_LIGHT_GAME_STATE
Global RaceGameStateFactory__sinit% = 0
Global RaceGameStateFactory__sv_instance% = 0
Function RaceGameStateFactory__sget_instance%()
    RaceGameStateFactory__clinit()
    Return RaceGameStateFactory__sv_instance
    Return 0
End Function
Function RaceGameStateFactory__sset_instance%(v%)
    RaceGameStateFactory__clinit()
    RaceGameStateFactory__sv_instance = v
    Return v
    Return 0
End Function
Function RaceGameStateFactory__clinit%()
    If (RaceGameStateFactory__sinit <> 0) Then
        Return 0
    EndIf
    RaceGameStateFactory__sinit = 1
    Object__clinit()
    RaceGameStateFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function RaceGameStateFactory__initFields%(this%)
    RaceGameStateFactory__uset_START_GAME_STATE(this, jm_createGameState_1__hS(GameStateFactory__s_getInstance_0(), jr_str(jls_7b87f7c3b395c990)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceGameStateFactory__uset_YELLOW_LIGHT_GAME_STATE(this, jm_createGameState_1__hS(GameStateFactory__s_getInstance_0(), jr_str(jls_3c3cd0dc9a686ce1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceGameStateFactory__uset_RED_LIGHT_GAME_STATE(this, jm_createGameState_1__hS(GameStateFactory__s_getInstance_0(), jr_str(jls_004ae335157882ff)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceGameStateFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RaceGameStateFactory__initFields(this)
    Return 0
End Function
Function RaceGameStateFactory__new_0%()
    Local this%
    RaceGameStateFactory__clinit()
    this = jnew(jcid_RaceGameStateFactory, jsize_RaceGameStateFactory)
    RaceGameStateFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceGameStateFactory__s_getInstance_0%()
    RaceGameStateFactory__clinit()
    If (RaceGameStateFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        RaceGameStateFactory__sset_instance(RaceGameStateFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return RaceGameStateFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_004ae335157882ff "RED_LIGHT_GAME_STATE"
; jstr jls_3c3cd0dc9a686ce1 "YELLOW_LIGHT_GAME_STATE"
; jstr jls_7b87f7c3b395c990 "START_GAME_STATE"

