; jpackage org.allbinary.game
; jclass IntermissionFactory extends Object
; jfield IntermissionFactory START_LEVEL_INTERMISSION_GAME_STATE WAIT_LEVEL_INTERMISSION_GAME_STATE SHOW_RESULTS_LEVEL_INTERMISSION_GAME_STATE SHOW_HIGH_SCORE_LEVEL_INTERMISSION_GAME_STATE
Global IntermissionFactory__sinit% = 0
Global IntermissionFactory__sv_instance% = 0
Function IntermissionFactory__sget_instance%()
    IntermissionFactory__clinit()
    Return IntermissionFactory__sv_instance
    Return 0
End Function
Function IntermissionFactory__sset_instance%(v%)
    IntermissionFactory__clinit()
    IntermissionFactory__sv_instance = v
    Return v
    Return 0
End Function
Function IntermissionFactory__clinit%()
    If (IntermissionFactory__sinit <> 0) Then
        Return 0
    EndIf
    IntermissionFactory__sinit = 1
    Object__clinit()
    IntermissionFactory__sv_instance = IntermissionFactory__new_0()
    Return 0
    Return 0
End Function
Function IntermissionFactory__initFields%(this%)
    IntermissionFactory__uset_START_LEVEL_INTERMISSION_GAME_STATE(this, jm_createGameState_1__hS(GameStateFactory__s_getInstance_0(), jr_str(jls_ad92e6c3ea2d9273)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    IntermissionFactory__uset_WAIT_LEVEL_INTERMISSION_GAME_STATE(this, jm_createGameState_1__hS(GameStateFactory__s_getInstance_0(), jr_str(jls_c1dba9348308a43e)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    IntermissionFactory__uset_SHOW_RESULTS_LEVEL_INTERMISSION_GAME_STATE(this, jm_createGameState_1__hS(GameStateFactory__s_getInstance_0(), jr_str(jls_9b538152e8ce2b49)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    IntermissionFactory__uset_SHOW_HIGH_SCORE_LEVEL_INTERMISSION_GAME_STATE(this, jm_createGameState_1__hS(GameStateFactory__s_getInstance_0(), jr_str(jls_a3ec9fed9362cea7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IntermissionFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return IntermissionFactory__initFields(this)
    Return 0
End Function
Function IntermissionFactory__new_0%()
    Local this%
    IntermissionFactory__clinit()
    this = jnew(jcid_IntermissionFactory, jsize_IntermissionFactory)
    IntermissionFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IntermissionFactory__s_getInstance_0%()
    IntermissionFactory__clinit()
    Return IntermissionFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_9b538152e8ce2b49 "SHOW_RESULTS_LEVEL_INTERMISSION_GAME_STATE"
; jstr jls_a3ec9fed9362cea7 "SHOW_HIGH_SCORE_LEVEL_INTERMISSION_GAME_STATE"
; jstr jls_ad92e6c3ea2d9273 "START_LEVEL_INTERMISSION_GAME_STATE"
; jstr jls_c1dba9348308a43e "WAIT_LEVEL_INTERMISSION_GAME_STATE"

