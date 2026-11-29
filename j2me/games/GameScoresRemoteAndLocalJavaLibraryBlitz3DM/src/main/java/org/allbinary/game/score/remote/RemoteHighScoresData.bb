; jpackage org.allbinary.game.score.remote
; jclass RemoteHighScoresData extends Object
; jfield RemoteHighScoresData HIGH_SCORES CUSTOMER_USER_NAME DISPLAY_NAME SCORE GAME_INFO GAME_CONFIGURATION
Global RemoteHighScoresData__sinit% = 0
Global RemoteHighScoresData__sv_SINGLETON% = 0
Function RemoteHighScoresData__sget_SINGLETON%()
    RemoteHighScoresData__clinit()
    Return RemoteHighScoresData__sv_SINGLETON
    Return 0
End Function
Function RemoteHighScoresData__sset_SINGLETON%(v%)
    RemoteHighScoresData__clinit()
    RemoteHighScoresData__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function RemoteHighScoresData__clinit%()
    If (RemoteHighScoresData__sinit <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresData__sinit = 1
    Object__clinit()
    RemoteHighScoresData__sv_SINGLETON = RemoteHighScoresData__new_0()
    Return 0
    Return 0
End Function
Function RemoteHighScoresData__initFields%(this%)
    RemoteHighScoresData__uset_HIGH_SCORES(this, jr_str(jls_8de6d233b1bc1ffb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresData__uset_CUSTOMER_USER_NAME(this, jr_str(jls_a0e679af0b0fbd35))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresData__uset_DISPLAY_NAME(this, jr_str(jls_f2b995de00777ba5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresData__uset_SCORE(this, jr_str(jls_c9b2281fa6fd4038))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresData__uset_GAME_INFO(this, jr_str(jls_31f630dd80301b63))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoteHighScoresData__uset_GAME_CONFIGURATION(this, jr_str(jls_87a9f5e1ad597328))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RemoteHighScoresData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RemoteHighScoresData__initFields(this)
    Return 0
End Function
Function RemoteHighScoresData__new_0%()
    Local this%
    RemoteHighScoresData__clinit()
    this = jnew(jcid_RemoteHighScoresData, jsize_RemoteHighScoresData)
    RemoteHighScoresData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RemoteHighScoresData__s_getInstance_0%()
    RemoteHighScoresData__clinit()
    Return RemoteHighScoresData__sget_SINGLETON()
    Return 0
    Return 0
End Function
; jstr jls_31f630dd80301b63 "GAME_INFO"
; jstr jls_87a9f5e1ad597328 "GAME_CONFIGURATION"
; jstr jls_8de6d233b1bc1ffb "HIGH_SCORES"
; jstr jls_a0e679af0b0fbd35 "CUSTOMER_USER_NAME"
; jstr jls_c9b2281fa6fd4038 "SCORE"
; jstr jls_f2b995de00777ba5 "DISPLAY_NAME"

