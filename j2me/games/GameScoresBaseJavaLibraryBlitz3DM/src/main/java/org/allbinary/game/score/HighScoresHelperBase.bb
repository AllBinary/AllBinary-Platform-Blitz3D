; jpackage org.allbinary.game.score
; jclass HighScoresHelperBase extends Object implements HighScoresHelperBaseInterface
; jfield HighScoresHelperBase logUtil highScoresArrayP
Global HighScoresHelperBase__sinit% = 0
Function HighScoresHelperBase__clinit%()
    If (HighScoresHelperBase__sinit <> 0) Then
        Return 0
    EndIf
    HighScoresHelperBase__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HighScoresHelperBase__initFields%(this%)
    HighScoresHelperBase__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresHelperBase__uset_highScoresArrayP(this, jgetf_highScoresArray(LastFetchHighScoresFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresHelperBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HighScoresHelperBase__initFields(this)
    Return 0
End Function
Function HighScoresHelperBase__new_0%()
    Local this%
    HighScoresHelperBase__clinit()
    this = jnew(jcid_HighScoresHelperBase, jsize_HighScoresHelperBase)
    HighScoresHelperBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoresHelperBase__m_setHighScoresArray_1__pA%(this%, p_highScoresArrayP%)
    Local l_highScoresArrayP%, l_commonStrings%
    l_highScoresArrayP = p_highScoresArrayP
    If (l_highScoresArrayP <> 0) Then
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(HighScoresHelperBase__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_START(l_commonStrings)), jr_alen(l_highScoresArrayP))), this, jr_str(jls_ffa7d67dc74efd76))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(HighScoresHelperBase__uget_logUtil(this), jgetf_START(l_commonStrings), this, jr_str(jls_ffa7d67dc74efd76))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    HighScoresHelperBase__uset_highScoresArrayP(this, l_highScoresArrayP)
    Return 0
    Return 0
End Function
Function HighScoresHelperBase__m_getNextHighScores_0%(this%)
    Return NullHighScoresSingletonFactory__s_getInstance_0()
    Return 0
    Return 0
End Function
Function HighScoresHelperBase__m_isAnyHighScores_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresHelperBase__m_setSelectedHighScores_1__pO%(this%, p_selectedHighScores%)
    Local l_selectedHighScores%
    l_selectedHighScores = p_selectedHighScores
    Return 0
    Return 0
End Function
Function HighScoresHelperBase__m_getSelectedHighScores_0%(this%)
    Return NullHighScoresSingletonFactory__s_getInstance_0()
    Return 0
    Return 0
End Function
Function HighScoresHelperBase__m_getHighScoresArray_0%(this%)
    Return HighScoresHelperBase__uget_highScoresArrayP(this)
    Return 0
    Return 0
End Function
Function HighScoresHelperBase__m_selectHighScores_0%(this%)
    Return 0
    Return 0
End Function
; jstr jls_ffa7d67dc74efd76 "setHighScoresArray"

