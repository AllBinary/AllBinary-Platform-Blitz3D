; jpackage org.allbinary.game.score
; jclass HighScoreCommands extends Object
; jfield HighScoreCommands DISPLAY PERSONAL WORLD
Global HighScoreCommands__sinit% = 0
Global HighScoreCommands__sv_instance% = 0
Function HighScoreCommands__sget_instance%()
    HighScoreCommands__clinit()
    Return HighScoreCommands__sv_instance
    Return 0
End Function
Function HighScoreCommands__sset_instance%(v%)
    HighScoreCommands__clinit()
    HighScoreCommands__sv_instance = v
    Return v
    Return 0
End Function
Function HighScoreCommands__clinit%()
    If (HighScoreCommands__sinit <> 0) Then
        Return 0
    EndIf
    HighScoreCommands__sinit = 1
    Object__clinit()
    HighScoreCommands__sv_instance = HighScoreCommands__new_0()
    Return 0
    Return 0
End Function
Function HighScoreCommands__initFields%(this%)
    HighScoreCommands__uset_DISPLAY(this, Command__new_4(jr_str(jls_6660e1da424d138f), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreCommands__uset_PERSONAL(this, Command__new_4(jr_str(jls_184daff620aca4ad), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreCommands__uset_WORLD(this, Command__new_4(jr_str(jls_f5a7924e621e84c9), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreCommands__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HighScoreCommands__initFields(this)
    Return 0
End Function
Function HighScoreCommands__new_0%()
    Local this%
    HighScoreCommands__clinit()
    this = jnew(jcid_HighScoreCommands, jsize_HighScoreCommands)
    HighScoreCommands__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoreCommands__s_getInstance_0%()
    HighScoreCommands__clinit()
    Return HighScoreCommands__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_184daff620aca4ad "Personal"
; jstr jls_6660e1da424d138f "Scores"
; jstr jls_f5a7924e621e84c9 "World"

