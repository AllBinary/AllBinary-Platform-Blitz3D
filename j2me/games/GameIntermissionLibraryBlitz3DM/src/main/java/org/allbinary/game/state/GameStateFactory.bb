; jpackage org.allbinary.game.state
; jclass GameStateFactory extends Object
; jfield GameStateFactory index NO_GAME_STATE PLAYING_GAME_STATE SHOW_END_RESULT_GAME_STATE SHOW_HIGH_SCORE_GAME_STATE
Global GameStateFactory__sinit% = 0
Global GameStateFactory__sv_instance% = 0
Function GameStateFactory__sget_instance%()
    GameStateFactory__clinit()
    Return GameStateFactory__sv_instance
    Return 0
End Function
Function GameStateFactory__sset_instance%(v%)
    GameStateFactory__clinit()
    GameStateFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GameStateFactory__clinit%()
    If (GameStateFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameStateFactory__sinit = 1
    Object__clinit()
    GameStateFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function GameStateFactory__initFields%(this%)
    GameStateFactory__uset_index(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameStateFactory__uset_NO_GAME_STATE(this, jm_createGameState_1__hS(this, jr_str(jls_2ea31a8947206461)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameStateFactory__uset_PLAYING_GAME_STATE(this, jm_createGameState_1__hS(this, jr_str(jls_e1661052927a4e54)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameStateFactory__uset_SHOW_END_RESULT_GAME_STATE(this, jm_createGameState_1__hS(this, jr_str(jls_6b858ad03035e983)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameStateFactory__uset_SHOW_HIGH_SCORE_GAME_STATE(this, jm_createGameState_1__hS(this, jr_str(jls_99e1a53e36e103f0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameStateFactory__s_getInstance_0%()
    GameStateFactory__clinit()
    If (GameStateFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        GameStateFactory__sset_instance(GameStateFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return GameStateFactory__sget_instance()
    Return 0
    Return 0
End Function
Function GameStateFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameStateFactory__initFields(this)
    Return 0
    Return 0
End Function
Function GameStateFactory__new_0%()
    Local this%
    GameStateFactory__clinit()
    this = jnew(jcid_GameStateFactory, jsize_GameStateFactory)
    GameStateFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameStateFactory__m_createGameState_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Return GameState__new_2(l_name, (GameStateFactory__uset_index(this, (GameStateFactory__uget_index(this) + 1)) - 1))
    Return 0
    Return 0
End Function
; jstr jls_2ea31a8947206461 "NO_GAME_STATE"
; jstr jls_6b858ad03035e983 "SHOW_END_RESULT_GAME_STATE"
; jstr jls_99e1a53e36e103f0 "SHOW_HIGH_SCORE_GAME_STATE"
; jstr jls_e1661052927a4e54 "PLAYING_GAME_STATE"

