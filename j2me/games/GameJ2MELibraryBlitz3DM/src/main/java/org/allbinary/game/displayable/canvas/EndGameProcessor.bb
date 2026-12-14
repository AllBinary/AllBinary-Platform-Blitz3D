; jpackage org.allbinary.game.displayable.canvas
; jclass EndGameProcessor extends Processor
; jfield EndGameProcessor gameStateFactory gameCanvas WAIT
Global EndGameProcessor__sinit% = 0
Function EndGameProcessor__clinit%()
    If (EndGameProcessor__sinit <> 0) Then
        Return 0
    EndIf
    EndGameProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function EndGameProcessor__initFields%(this%)
    EndGameProcessor__uset_gameStateFactory(this, GameStateFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    EndGameProcessor__uset_WAIT(this, 5000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EndGameProcessor__init_1%(this%, p_gameCanvas%)
    Local l_gameCanvas%
    l_gameCanvas = p_gameCanvas
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EndGameProcessor__initFields(this)
    EndGameProcessor__uset_gameCanvas(this, l_gameCanvas)
    Return 0
    Return 0
End Function
Function EndGameProcessor__new_1%(p_gameCanvas%)
    Local this%
    EndGameProcessor__clinit()
    this = jnew(jcid_EndGameProcessor, jsize_EndGameProcessor)
    EndGameProcessor__init_1(this, p_gameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EndGameProcessor__m_process_0%(this%)
    Local l_highScoresBase%, l_highScores%
    If (jm_isHighScoreSubmitted_0(EndGameProcessor__uget_gameCanvas(this)) <> 0) Then
        If (jm_isElapsedTNT_1__hL(jm_getGameStateTimeHelper_0(EndGameProcessor__uget_gameCanvas(this)), EndGameProcessor__uget_WAIT(this)) <> 0) Then
            If (jm_getGameState_0(EndGameProcessor__uget_gameCanvas(this)) = jgetf_SHOW_END_RESULT_GAME_STATE(EndGameProcessor__uget_gameStateFactory(this))) Then
                l_highScoresBase = jgetf_highScoresHelper(EndGameProcessor__uget_gameCanvas(this))
                l_highScores = jm_getSelectedHighScores_0(l_highScoresBase)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                If (l_highScores <> NullHighScoresSingletonFactory__s_getInstance_0()) Then
                    jm_selectHighScores_0(l_highScoresBase)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_setHighScores_1__hO__xHighScores(jm_getRealHighScoresPaintable_0(EndGameProcessor__uget_gameCanvas(this)), l_highScores)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_setGameState_1__hU(EndGameProcessor__uget_gameCanvas(this), jgetf_SHOW_HIGH_SCORE_GAME_STATE(EndGameProcessor__uget_gameStateFactory(this)))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_setHighScoresPaintable_1__hU(EndGameProcessor__uget_gameCanvas(this), jm_getRealHighScoresPaintable_0(EndGameProcessor__uget_gameCanvas(this)))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
            ElseIf (jm_getGameState_0(EndGameProcessor__uget_gameCanvas(this)) = jgetf_SHOW_HIGH_SCORE_GAME_STATE(EndGameProcessor__uget_gameStateFactory(this))) Then
                jm_setGameState_1__hU(EndGameProcessor__uget_gameCanvas(this), jgetf_SHOW_END_RESULT_GAME_STATE(EndGameProcessor__uget_gameStateFactory(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_setHighScoresPaintable_1__hU(EndGameProcessor__uget_gameCanvas(this), NullPaintable__s_getInstance_0())
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function

