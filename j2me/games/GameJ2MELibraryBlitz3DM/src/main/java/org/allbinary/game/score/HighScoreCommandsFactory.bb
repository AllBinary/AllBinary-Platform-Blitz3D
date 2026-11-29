; jpackage org.allbinary.game.score
; jclass HighScoreCommandsFactory extends HighScoreCommandsBaseFactory
Global HighScoreCommandsFactory__sinit% = 0
Global HighScoreCommandsFactory__sv_instance% = 0
Function HighScoreCommandsFactory__sget_instance%()
    HighScoreCommandsFactory__clinit()
    Return HighScoreCommandsFactory__sv_instance
    Return 0
End Function
Function HighScoreCommandsFactory__sset_instance%(v%)
    HighScoreCommandsFactory__clinit()
    HighScoreCommandsFactory__sv_instance = v
    Return v
    Return 0
End Function
Function HighScoreCommandsFactory__clinit%()
    If (HighScoreCommandsFactory__sinit <> 0) Then
        Return 0
    EndIf
    HighScoreCommandsFactory__sinit = 1
    HighScoreCommandsBaseFactory__clinit()
    HighScoreCommandsFactory__sv_instance = HighScoreCommandsFactory__new_0()
    Return 0
    Return 0
End Function
Function HighScoreCommandsFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function HighScoreCommandsFactory__s_getInstance_0%()
    HighScoreCommandsFactory__clinit()
    Return HighScoreCommandsFactory__sget_instance()
    Return 0
    Return 0
End Function
Function HighScoreCommandsFactory__init_0%(this%)
    Local jt_0%, jt_1%
    jt_1 = this
    jt_0 = jr_newArray(2)
    jr_aput(jt_0, 0, jgetf_PERSONAL(HighScoreCommands__s_getInstance_0()))
    jr_aput(jt_0, 1, jgetf_WORLD(HighScoreCommands__s_getInstance_0()))
    HighScoreCommandsBaseFactory__init_1(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreCommandsFactory__initFields(this)
    Return 0
    Return 0
End Function
Function HighScoreCommandsFactory__new_0%()
    Local this%
    HighScoreCommandsFactory__clinit()
    this = jnew(jcid_HighScoreCommandsFactory, jsize_HighScoreCommandsFactory)
    HighScoreCommandsFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

