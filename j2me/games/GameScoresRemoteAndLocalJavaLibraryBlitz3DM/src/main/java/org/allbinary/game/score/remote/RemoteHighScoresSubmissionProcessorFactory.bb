; jpackage org.allbinary.game.score.remote
; jclass RemoteHighScoresSubmissionProcessorFactory extends Object
Global RemoteHighScoresSubmissionProcessorFactory__sinit% = 0
Global RemoteHighScoresSubmissionProcessorFactory__sv_SINGLETON% = 0
Function RemoteHighScoresSubmissionProcessorFactory__sget_SINGLETON%()
    RemoteHighScoresSubmissionProcessorFactory__clinit()
    Return RemoteHighScoresSubmissionProcessorFactory__sv_SINGLETON
    Return 0
End Function
Function RemoteHighScoresSubmissionProcessorFactory__sset_SINGLETON%(v%)
    RemoteHighScoresSubmissionProcessorFactory__clinit()
    RemoteHighScoresSubmissionProcessorFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function RemoteHighScoresSubmissionProcessorFactory__clinit%()
    If (RemoteHighScoresSubmissionProcessorFactory__sinit <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresSubmissionProcessorFactory__sinit = 1
    Object__clinit()
    RemoteHighScoresSubmissionProcessorFactory__sv_SINGLETON = RemoteHighScoresSubmissionProcessor__new_0()
    Return 0
    Return 0
End Function
Function RemoteHighScoresSubmissionProcessorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function RemoteHighScoresSubmissionProcessorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RemoteHighScoresSubmissionProcessorFactory__initFields(this)
    Return 0
End Function
Function RemoteHighScoresSubmissionProcessorFactory__new_0%()
    Local this%
    RemoteHighScoresSubmissionProcessorFactory__clinit()
    this = jnew(jcid_RemoteHighScoresSubmissionProcessorFactory, jsize_RemoteHighScoresSubmissionProcessorFactory)
    RemoteHighScoresSubmissionProcessorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RemoteHighScoresSubmissionProcessorFactory__s_getInstance_0%()
    RemoteHighScoresSubmissionProcessorFactory__clinit()
    Return RemoteHighScoresSubmissionProcessorFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function

