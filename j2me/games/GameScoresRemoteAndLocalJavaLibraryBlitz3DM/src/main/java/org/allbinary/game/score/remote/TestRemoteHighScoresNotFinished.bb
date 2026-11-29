; jpackage org.allbinary.game.score.remote
; jclass TestRemoteHighScoresNotFinished extends Object
Global TestRemoteHighScoresNotFinished__sinit% = 0
Global TestRemoteHighScoresNotFinished__sv_PATH% = 0
Function TestRemoteHighScoresNotFinished__sget_PATH%()
    TestRemoteHighScoresNotFinished__clinit()
    Return TestRemoteHighScoresNotFinished__sv_PATH
    Return 0
End Function
Function TestRemoteHighScoresNotFinished__sset_PATH%(v%)
    TestRemoteHighScoresNotFinished__clinit()
    TestRemoteHighScoresNotFinished__sv_PATH = v
    Return v
    Return 0
End Function
Function TestRemoteHighScoresNotFinished__clinit%()
    If (TestRemoteHighScoresNotFinished__sinit <> 0) Then
        Return 0
    EndIf
    TestRemoteHighScoresNotFinished__sinit = 1
    Object__clinit()
    TestRemoteHighScoresNotFinished__sv_PATH = jr_str(jls_e606319630d8e53b)
    Return 0
    Return 0
End Function
Function TestRemoteHighScoresNotFinished__initFields%(this%)
    Return 0
    Return 0
End Function
Function TestRemoteHighScoresNotFinished__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestRemoteHighScoresNotFinished__initFields(this)
    Return 0
    Return 0
End Function
Function TestRemoteHighScoresNotFinished__new_0%()
    Local this%
    TestRemoteHighScoresNotFinished__clinit()
    this = jnew(jcid_TestRemoteHighScoresNotFinished, jsize_TestRemoteHighScoresNotFinished)
    TestRemoteHighScoresNotFinished__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TestRemoteHighScoresNotFinished__s_main_1__pA%(p_args%)
    Local l_args%
    TestRemoteHighScoresNotFinished__clinit()
    l_args = p_args
    TestRemoteHighScoresNotFinished__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_e606319630d8e53b "G:\mnt\bc\mydev\work\allbinary_src\licensing\data\"

