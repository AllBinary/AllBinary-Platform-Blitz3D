; jpackage org.allbinary.game.score
; jclass NullHighScoresSingletonFactory extends Object
Global NullHighScoresSingletonFactory__sinit% = 0
Global NullHighScoresSingletonFactory__sv_SINGLETON% = 0
Function NullHighScoresSingletonFactory__sget_SINGLETON%()
    NullHighScoresSingletonFactory__clinit()
    Return NullHighScoresSingletonFactory__sv_SINGLETON
    Return 0
End Function
Function NullHighScoresSingletonFactory__sset_SINGLETON%(v%)
    NullHighScoresSingletonFactory__clinit()
    NullHighScoresSingletonFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function NullHighScoresSingletonFactory__clinit%()
    If (NullHighScoresSingletonFactory__sinit <> 0) Then
        Return 0
    EndIf
    NullHighScoresSingletonFactory__sinit = 1
    Object__clinit()
    NullHighScoresSingletonFactory__sv_SINGLETON = HighScores__new_3(jgetf_LOADING(CommonStrings__s_getInstance_0()), jr_str(jls_eeccb951aeb812ea), jgetf_PERIODS(CommonStrings__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function NullHighScoresSingletonFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullHighScoresSingletonFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullHighScoresSingletonFactory__initFields(this)
    Return 0
End Function
Function NullHighScoresSingletonFactory__new_0%()
    Local this%
    NullHighScoresSingletonFactory__clinit()
    this = jnew(jcid_NullHighScoresSingletonFactory, jsize_NullHighScoresSingletonFactory)
    NullHighScoresSingletonFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullHighScoresSingletonFactory__s_getInstance_0%()
    NullHighScoresSingletonFactory__clinit()
    Return NullHighScoresSingletonFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
; jstr jls_eeccb951aeb812ea "High Scores Not Loaded"

