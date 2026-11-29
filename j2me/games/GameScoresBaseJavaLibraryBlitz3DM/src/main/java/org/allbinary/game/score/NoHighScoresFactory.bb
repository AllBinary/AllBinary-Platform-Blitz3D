; jpackage org.allbinary.game.score
; jclass NoHighScoresFactory extends HighScoresBase
; jfield NoHighScoresFactory logUtil NO_HIGH_SCORES
Global NoHighScoresFactory__sinit% = 0
Global NoHighScoresFactory__sv_instance% = 0
Function NoHighScoresFactory__sget_instance%()
    NoHighScoresFactory__clinit()
    Return NoHighScoresFactory__sv_instance
    Return 0
End Function
Function NoHighScoresFactory__sset_instance%(v%)
    NoHighScoresFactory__clinit()
    NoHighScoresFactory__sv_instance = v
    Return v
    Return 0
End Function
Function NoHighScoresFactory__clinit%()
    If (NoHighScoresFactory__sinit <> 0) Then
        Return 0
    EndIf
    NoHighScoresFactory__sinit = 1
    HighScoresBase__clinit()
    NoHighScoresFactory__sv_instance = NoHighScoresFactory__new_0()
    Return 0
    Return 0
End Function
Function NoHighScoresFactory__initFields%(this%)
    NoHighScoresFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoHighScoresFactory__uset_NO_HIGH_SCORES(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoHighScoresFactory__s_getInstance_0%()
    NoHighScoresFactory__clinit()
    Return NoHighScoresFactory__sget_instance()
    Return 0
    Return 0
End Function
Function NoHighScoresFactory__init_0%(this%)
    HighScoresBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoHighScoresFactory__initFields(this)
    Return 0
    Return 0
End Function
Function NoHighScoresFactory__new_0%()
    Local this%
    NoHighScoresFactory__clinit()
    this = jnew(jcid_NoHighScoresFactory, jsize_NoHighScoresFactory)
    NoHighScoresFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoHighScoresFactory__m_fetchHighScores_2__pOO%(this%, p_gameInfo%, p_highScoresResultsListener%)
    Local l_gameInfo%, l_highScoresResultsListener%
    l_gameInfo = p_gameInfo
    l_highScoresResultsListener = p_highScoresResultsListener
    jm_putF_3__hSOS(NoHighScoresFactory__uget_logUtil(this), jr_str(jls_a78e3364b9c6b33d), this, jr_str(jls_487f989a9c8a942d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHighScoresArray_1__hA(l_highScoresResultsListener, NoHighScoresFactory__uget_NO_HIGH_SCORES(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoHighScoresFactory__m_createHighScoresHelper_0%(this%)
    Return HighScoresHelperBase__new_0()
    Return 0
    Return 0
End Function
; jstr jls_487f989a9c8a942d "fetchHighScores"
; jstr jls_a78e3364b9c6b33d "Getting No HighScores"

