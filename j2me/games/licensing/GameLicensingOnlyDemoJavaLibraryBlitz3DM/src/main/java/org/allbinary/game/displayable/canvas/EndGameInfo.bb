; jpackage org.allbinary.game.displayable.canvas
; jclass EndGameInfo extends Object
; jfield EndGameInfo NORMAL_GAME_OVER_WIN TEASER_DEMO_GAME_END_LAST_LEVEL TEASER_DEMO_GAME_END gameOverStr winStr
Global EndGameInfo__sinit% = 0
Function EndGameInfo__clinit%()
    If (EndGameInfo__sinit <> 0) Then
        Return 0
    EndIf
    EndGameInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function EndGameInfo__initFields%(this%)
    EndGameInfo__uset_NORMAL_GAME_OVER_WIN(this, jr_str(jls_fe5c79b3d433b217))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EndGameInfo__uset_TEASER_DEMO_GAME_END_LAST_LEVEL(this, jr_str(jls_6fee2a41c33cb767))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EndGameInfo__uset_TEASER_DEMO_GAME_END(this, jr_str(jls_3ac8ae43a13b54e9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EndGameInfo__uset_gameOverStr(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EndGameInfo__uset_winStr(this, EndGameInfo__uget_gameOverStr(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EndGameInfo__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return EndGameInfo__initFields(this)
    Return 0
End Function
Function EndGameInfo__new_0%()
    Local this%
    EndGameInfo__clinit()
    this = jnew(jcid_EndGameInfo, jsize_EndGameInfo)
    EndGameInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EndGameInfo__m_update_2__pOO%(this%, p_gameInfo%, p_myCanvas%)
    Local l_gameInfo%, l_myCanvas%
    l_gameInfo = p_gameInfo
    l_myCanvas = p_myCanvas
    If (jm_isLastLevel_0(l_gameInfo) <> 0) Then
        jm_setWinStr_1__hS(this, EndGameInfo__uget_TEASER_DEMO_GAME_END_LAST_LEVEL(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setGameOverStr_1__hS(this, EndGameInfo__uget_TEASER_DEMO_GAME_END_LAST_LEVEL(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setWinStr_1__hS(this, EndGameInfo__uget_NORMAL_GAME_OVER_WIN(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setGameOverStr_1__hS(this, EndGameInfo__uget_TEASER_DEMO_GAME_END(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function EndGameInfo__m_getGameOverStr_0%(this%)
    Return EndGameInfo__uget_gameOverStr(this)
    Return 0
    Return 0
End Function
Function EndGameInfo__m_setGameOverStr_1__pS%(this%, p_gameOverStr%)
    Local l_gameOverStr%
    l_gameOverStr = p_gameOverStr
    EndGameInfo__uset_gameOverStr(this, l_gameOverStr)
    Return 0
    Return 0
End Function
Function EndGameInfo__m_getWinStr_0%(this%)
    Return EndGameInfo__uget_winStr(this)
    Return 0
    Return 0
End Function
Function EndGameInfo__m_setWinStr_1__pS%(this%, p_winStr%)
    Local l_winStr%
    l_winStr = p_winStr
    EndGameInfo__uset_winStr(this, l_winStr)
    Return 0
    Return 0
End Function
; jstr jls_3ac8ae43a13b54e9 "Demo Game Over."
; jstr jls_6fee2a41c33cb767 "End of Demo."
; jstr jls_fe5c79b3d433b217 "You Won"

