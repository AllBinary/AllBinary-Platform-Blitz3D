; jpackage org.allbinary.game.score.remote
; jclass RemoteHighScoresProcessorFactory extends Object
Global RemoteHighScoresProcessorFactory__sinit% = 0
Global RemoteHighScoresProcessorFactory__sv_SINGLETON% = 0
Function RemoteHighScoresProcessorFactory__sget_SINGLETON%()
    RemoteHighScoresProcessorFactory__clinit()
    Return RemoteHighScoresProcessorFactory__sv_SINGLETON
    Return 0
End Function
Function RemoteHighScoresProcessorFactory__sset_SINGLETON%(v%)
    RemoteHighScoresProcessorFactory__clinit()
    RemoteHighScoresProcessorFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function RemoteHighScoresProcessorFactory__clinit%()
    If (RemoteHighScoresProcessorFactory__sinit <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresProcessorFactory__sinit = 1
    Object__clinit()
    RemoteHighScoresProcessorFactory__sv_SINGLETON = RemoteHighScoresProcessor__new_0()
    Return 0
    Return 0
End Function
Function RemoteHighScoresProcessorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function RemoteHighScoresProcessorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RemoteHighScoresProcessorFactory__initFields(this)
    Return 0
End Function
Function RemoteHighScoresProcessorFactory__new_0%()
    Local this%
    RemoteHighScoresProcessorFactory__clinit()
    this = jnew(jcid_RemoteHighScoresProcessorFactory, jsize_RemoteHighScoresProcessorFactory)
    RemoteHighScoresProcessorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RemoteHighScoresProcessorFactory__s_getInstance_0%()
    RemoteHighScoresProcessorFactory__clinit()
    Return RemoteHighScoresProcessorFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function

