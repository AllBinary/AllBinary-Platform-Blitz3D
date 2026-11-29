; jpackage org.allbinary.game.score
; jclass RemoteErrorHighScoresSingletonFactory extends Object
Global RemoteErrorHighScoresSingletonFactory__sinit% = 0
Global RemoteErrorHighScoresSingletonFactory__sv_SINGLETON% = 0
Function RemoteErrorHighScoresSingletonFactory__sget_SINGLETON%()
    RemoteErrorHighScoresSingletonFactory__clinit()
    Return RemoteErrorHighScoresSingletonFactory__sv_SINGLETON
    Return 0
End Function
Function RemoteErrorHighScoresSingletonFactory__sset_SINGLETON%(v%)
    RemoteErrorHighScoresSingletonFactory__clinit()
    RemoteErrorHighScoresSingletonFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function RemoteErrorHighScoresSingletonFactory__clinit%()
    If (RemoteErrorHighScoresSingletonFactory__sinit <> 0) Then
        Return 0
    EndIf
    RemoteErrorHighScoresSingletonFactory__sinit = 1
    Object__clinit()
    RemoteErrorHighScoresSingletonFactory__sv_SINGLETON = HighScores__new_3(jgetf_LOADING(CommonStrings__s_getInstance_0()), jr_str(jls_fe8f7c113d703fa5), jgetf_PERIODS(CommonStrings__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function RemoteErrorHighScoresSingletonFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function RemoteErrorHighScoresSingletonFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RemoteErrorHighScoresSingletonFactory__initFields(this)
    Return 0
End Function
Function RemoteErrorHighScoresSingletonFactory__new_0%()
    Local this%
    RemoteErrorHighScoresSingletonFactory__clinit()
    this = jnew(jcid_RemoteErrorHighScoresSingletonFactory, jsize_RemoteErrorHighScoresSingletonFactory)
    RemoteErrorHighScoresSingletonFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RemoteErrorHighScoresSingletonFactory__s_getInstance_0%()
    RemoteErrorHighScoresSingletonFactory__clinit()
    Return RemoteErrorHighScoresSingletonFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
; jstr jls_fe8f7c113d703fa5 "Remote High Scores Did Not Load"

