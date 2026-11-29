; jpackage org.allbinary.game
; jclass BasicHighScoresGameInfoFactory extends Object
; jfield BasicHighScoresGameInfoFactory MULTI_PLAYER_SERVER SINGLE_PLAYER_SERVER
Global BasicHighScoresGameInfoFactory__sinit% = 0
Global BasicHighScoresGameInfoFactory__sv_SINGLETON% = 0
Function BasicHighScoresGameInfoFactory__sget_SINGLETON%()
    BasicHighScoresGameInfoFactory__clinit()
    Return BasicHighScoresGameInfoFactory__sv_SINGLETON
    Return 0
End Function
Function BasicHighScoresGameInfoFactory__sset_SINGLETON%(v%)
    BasicHighScoresGameInfoFactory__clinit()
    BasicHighScoresGameInfoFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function BasicHighScoresGameInfoFactory__clinit%()
    If (BasicHighScoresGameInfoFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicHighScoresGameInfoFactory__sinit = 1
    Object__clinit()
    BasicHighScoresGameInfoFactory__sv_SINGLETON = BasicHighScoresGameInfoFactory__new_0()
    Return 0
    Return 0
End Function
Function BasicHighScoresGameInfoFactory__initFields%(this%)
    BasicHighScoresGameInfoFactory__uset_MULTI_PLAYER_SERVER(this, GameInfo__new_5(jgetf_MULTI_PLAYER(GameTypeFactory__s_getInstance_0()), GameMode__sget_SERVER(), jgetf_PLAYER_TYPE_ONE(PlayerTypesFactory__s_getInstance_0()), 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicHighScoresGameInfoFactory__uset_SINGLE_PLAYER_SERVER(this, GameInfo__new_5(jgetf_SINGLE_PLAYER(GameTypeFactory__s_getInstance_0()), GameMode__sget_SERVER(), jgetf_PLAYER_TYPE_ONE(PlayerTypesFactory__s_getInstance_0()), 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicHighScoresGameInfoFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicHighScoresGameInfoFactory__initFields(this)
    Return 0
End Function
Function BasicHighScoresGameInfoFactory__new_0%()
    Local this%
    BasicHighScoresGameInfoFactory__clinit()
    this = jnew(jcid_BasicHighScoresGameInfoFactory, jsize_BasicHighScoresGameInfoFactory)
    BasicHighScoresGameInfoFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicHighScoresGameInfoFactory__s_getInstance_0%()
    BasicHighScoresGameInfoFactory__clinit()
    Return BasicHighScoresGameInfoFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function

