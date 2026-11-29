; jpackage org.allbinary.game.score
; jclass LastFetchHighScoresFactory extends Object
; jfield LastFetchHighScoresFactory highScoresArray
Global LastFetchHighScoresFactory__sinit% = 0
Global LastFetchHighScoresFactory__sv_instance% = 0
Function LastFetchHighScoresFactory__sget_instance%()
    LastFetchHighScoresFactory__clinit()
    Return LastFetchHighScoresFactory__sv_instance
    Return 0
End Function
Function LastFetchHighScoresFactory__sset_instance%(v%)
    LastFetchHighScoresFactory__clinit()
    LastFetchHighScoresFactory__sv_instance = v
    Return v
    Return 0
End Function
Function LastFetchHighScoresFactory__clinit%()
    If (LastFetchHighScoresFactory__sinit <> 0) Then
        Return 0
    EndIf
    LastFetchHighScoresFactory__sinit = 1
    Object__clinit()
    LastFetchHighScoresFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function LastFetchHighScoresFactory__initFields%(this%)
    LastFetchHighScoresFactory__uset_highScoresArray(this, jgetf_NO_HIGH_SCORES(NoHighScoresFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LastFetchHighScoresFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LastFetchHighScoresFactory__initFields(this)
    Return 0
End Function
Function LastFetchHighScoresFactory__new_0%()
    Local this%
    LastFetchHighScoresFactory__clinit()
    this = jnew(jcid_LastFetchHighScoresFactory, jsize_LastFetchHighScoresFactory)
    LastFetchHighScoresFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LastFetchHighScoresFactory__s_getInstance_0%()
    LastFetchHighScoresFactory__clinit()
    If (LastFetchHighScoresFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        LastFetchHighScoresFactory__sset_instance(LastFetchHighScoresFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return LastFetchHighScoresFactory__sget_instance()
    Return 0
    Return 0
End Function

