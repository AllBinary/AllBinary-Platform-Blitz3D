; jpackage org.allbinary.game.score
; jclass HighScoreCommandsBaseFactory extends Object
; jfield HighScoreCommandsBaseFactory logUtil HIGH_SCORE_COMMANDS
Global HighScoreCommandsBaseFactory__sinit% = 0
Function HighScoreCommandsBaseFactory__clinit%()
    If (HighScoreCommandsBaseFactory__sinit <> 0) Then
        Return 0
    EndIf
    HighScoreCommandsBaseFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HighScoreCommandsBaseFactory__initFields%(this%)
    HighScoreCommandsBaseFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreCommandsBaseFactory__init_1%(this%, p_HIGH_SCORE_COMMANDS%)
    Local l_HIGH_SCORE_COMMANDS%
    l_HIGH_SCORE_COMMANDS = p_HIGH_SCORE_COMMANDS
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreCommandsBaseFactory__initFields(this)
    HighScoreCommandsBaseFactory__uset_HIGH_SCORE_COMMANDS(this, l_HIGH_SCORE_COMMANDS)
    Return 0
    Return 0
End Function
Function HighScoreCommandsBaseFactory__new_1%(p_HIGH_SCORE_COMMANDS%)
    Local this%
    HighScoreCommandsBaseFactory__clinit()
    this = jnew(jcid_HighScoreCommandsBaseFactory, jsize_HighScoreCommandsBaseFactory)
    HighScoreCommandsBaseFactory__init_1(this, p_HIGH_SCORE_COMMANDS)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoreCommandsBaseFactory__m_isHighScoreCommand_1__pO%(this%, p_command%)
    Local l_command%, l_index%, jfirst_N69092%
    l_command = p_command
    l_index = (jr_alen(HighScoreCommandsBaseFactory__uget_HIGH_SCORE_COMMANDS(this)) - 1)
    jfirst_N69092 = 1
    Repeat
        If (Not jfirst_N69092) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N69092 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        If (l_command = jr_aget(HighScoreCommandsBaseFactory__uget_HIGH_SCORE_COMMANDS(this), l_index)) Then
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function HighScoreCommandsBaseFactory__m_getIndex_1__pO%(this%, p_command%)
    Local l_command%, l_index%, jfirst_N69295%
    l_command = p_command
    l_index = (jr_alen(HighScoreCommandsBaseFactory__uget_HIGH_SCORE_COMMANDS(this)) - 1)
    jfirst_N69295 = 1
    Repeat
        If (Not jfirst_N69295) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N69295 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        If (l_command = jr_aget(HighScoreCommandsBaseFactory__uget_HIGH_SCORE_COMMANDS(this), l_index)) Then
            Return l_index
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(Exception__new_1(jr_str(jls_ac98f604232cdf93)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_ac98f604232cdf93 "No Such Command"

