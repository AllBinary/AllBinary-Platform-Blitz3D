; jpackage org.allbinary.game.score
; jclass HighScoresHelper2 extends HighScoresHelperBase
; jfield HighScoresHelper2 circularIndexUtil selectedHighScores
Global HighScoresHelper2__sinit% = 0
Function HighScoresHelper2__clinit%()
    If (HighScoresHelper2__sinit <> 0) Then
        Return 0
    EndIf
    HighScoresHelper2__sinit = 1
    HighScoresHelperBase__clinit()
    Return 0
    Return 0
End Function
Function HighScoresHelper2__initFields%(this%)
    HighScoresHelper2__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstanceAt_2__hII(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresHelper2__uset_selectedHighScores(this, NullHighScoresSingletonFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresHelper2__init_0%(this%)
    HighScoresHelperBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HighScoresHelper2__initFields(this)
    Return 0
End Function
Function HighScoresHelper2__new_0%()
    Local this%
    HighScoresHelper2__clinit()
    this = jnew(jcid_HighScoresHelper2, jsize_HighScoresHelper2)
    HighScoresHelper2__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoresHelper2__m_setSelectedHighScores_1__pO%(this%, p_selectedHighScores%)
    Local l_selectedHighScores%
    l_selectedHighScores = p_selectedHighScores
    HighScoresHelper2__uset_selectedHighScores(this, l_selectedHighScores)
    Return 0
    Return 0
End Function
Function HighScoresHelper2__m_getSelectedHighScores_0%(this%)
    Return HighScoresHelper2__uget_selectedHighScores(this)
    Return 0
    Return 0
End Function
Function HighScoresHelper2__m_setHighScoresArray_1__pA%(this%, p_highScoresArrayP%)
    Local l_highScoresArrayP%
    l_highScoresArrayP = p_highScoresArrayP
    HighScoresHelperBase__m_setHighScoresArray_1__hA(this, l_highScoresArrayP)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSize_1__hI(HighScoresHelper2__uget_circularIndexUtil(this), jr_alen(HighScoresHelper2__uget_highScoresArrayP(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_selectHighScores_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresHelper2__m_selectHighScores_0%(this%)
    Local l_highScores%, l_index%, jt_0%
    If (jr_alen(HighScoresHelper2__uget_highScoresArrayP(this)) = 0) Then
        jm_setSelectedHighScores_1__hU(this, NullHighScoresSingletonFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    jm_next_0(HighScoresHelper2__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_highScores = jr_aget(HighScoresHelper2__uget_highScoresArrayP(this), jm_getIndex_0(HighScoresHelper2__uget_circularIndexUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    Repeat
        jt_0 = (jm_getTotal_0(l_highScores) < 1)
        If jt_0 Then
            jt_0 = (l_index < jr_alen(HighScoresHelper2__uget_highScoresArrayP(this)))
        EndIf
        If Not jt_0 Then Exit
        l_highScores = jr_aget(HighScoresHelper2__uget_highScoresArrayP(this), jm_next_0(HighScoresHelper2__uget_circularIndexUtil(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (l_index + 1)
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelectedHighScores_1__hO__xHighScores(this, l_highScores)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

