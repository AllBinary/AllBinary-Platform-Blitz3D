; jpackage org.allbinary.game.midlet
; jclass GameMidletStateFactory extends Object
; jfield GameMidletStateFactory logUtil currentGameState
Global GameMidletStateFactory__sinit% = 0
Global GameMidletStateFactory__sv_INSTANCE% = 0
Function GameMidletStateFactory__sget_INSTANCE%()
    GameMidletStateFactory__clinit()
    Return GameMidletStateFactory__sv_INSTANCE
    Return 0
End Function
Function GameMidletStateFactory__sset_INSTANCE%(v%)
    GameMidletStateFactory__clinit()
    GameMidletStateFactory__sv_INSTANCE = v
    Return v
    Return 0
End Function
Function GameMidletStateFactory__clinit%()
    If (GameMidletStateFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameMidletStateFactory__sinit = 1
    Object__clinit()
    GameMidletStateFactory__sv_INSTANCE = GameMidletStateFactory__new_0()
    Return 0
    Return 0
End Function
Function GameMidletStateFactory__initFields%(this%)
    GameMidletStateFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidletStateFactory__uset_currentGameState(this, jgetf_NO_GAME_STATE(GameStateFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidletStateFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidletStateFactory__initFields(this)
    Return 0
    Return 0
End Function
Function GameMidletStateFactory__new_0%()
    Local this%
    GameMidletStateFactory__clinit()
    this = jnew(jcid_GameMidletStateFactory, jsize_GameMidletStateFactory)
    GameMidletStateFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameMidletStateFactory__s_getInstance_0%()
    GameMidletStateFactory__clinit()
    Return GameMidletStateFactory__sget_INSTANCE()
    Return 0
    Return 0
End Function
Function GameMidletStateFactory__m_getCurrentGameState_0%(this%)
    Return GameMidletStateFactory__uget_currentGameState(this)
    Return 0
    Return 0
End Function
Function GameMidletStateFactory__m_setCurrentGameState_1__pO%(this%, p_currentGameState%)
    Local l_currentGameState%
    l_currentGameState = p_currentGameState
    jm_putF_3__hSOS(GameMidletStateFactory__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_CURRENT(CommonLabels__s_getInstance_0())), jr_str(jls_546d49effc3a47ee)), jm_toString_1__hO__xGameState(StringUtil__s_getInstance_0(), l_currentGameState))), this, jr_str(jls_5a58c799fb7f78b4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidletStateFactory__uset_currentGameState(this, l_currentGameState)
    Return 0
    Return 0
End Function
; jstr jls_546d49effc3a47ee " GameState: "
; jstr jls_5a58c799fb7f78b4 "setCurrentGameState"

