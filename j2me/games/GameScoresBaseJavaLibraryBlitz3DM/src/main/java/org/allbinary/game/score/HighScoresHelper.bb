; jpackage org.allbinary.game.score
; jclass HighScoresHelper extends HighScoresHelperBase
; jfield HighScoresHelper circularIndexUtil lastIndex
Global HighScoresHelper__sinit% = 0
Function HighScoresHelper__clinit%()
    If (HighScoresHelper__sinit <> 0) Then
        Return 0
    EndIf
    HighScoresHelper__sinit = 1
    HighScoresHelperBase__clinit()
    Return 0
    Return 0
End Function
Function HighScoresHelper__initFields%(this%)
    HighScoresHelper__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstanceAt_2__hII(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresHelper__uset_lastIndex(this, ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresHelper__init_0%(this%)
    HighScoresHelperBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HighScoresHelper__initFields(this)
    Return 0
End Function
Function HighScoresHelper__new_0%()
    Local this%
    HighScoresHelper__clinit()
    this = jnew(jcid_HighScoresHelper, jsize_HighScoresHelper)
    HighScoresHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoresHelper__m_setHighScoresArray_1__pA%(this%, p_highScoresArrayP%)
    Local l_highScoresArrayP%
    l_highScoresArrayP = p_highScoresArrayP
    HighScoresHelperBase__m_setHighScoresArray_1__hA(this, l_highScoresArrayP)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSize_1__hI(HighScoresHelper__uget_circularIndexUtil(this), jr_alen(HighScoresHelper__uget_highScoresArrayP(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresHelper__m_getNextHighScores_0%(this%)
    Local l_highScores%, l_index%, jt_0%, jt_1%
    l_highScores = jr_aget(HighScoresHelper__uget_highScoresArrayP(this), jm_getIndex_0(HighScoresHelper__uget_circularIndexUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    Repeat
        jt_0 = (jm_getTotal_0(l_highScores) < 1)
        If Not jt_0 Then
            jt_0 = (HighScoresHelper__uget_lastIndex(this) = jm_getIndex_0(HighScoresHelper__uget_circularIndexUtil(this)))
        EndIf
        jt_1 = (jt_0)
        If jt_1 Then
            jt_1 = (l_index < jr_alen(HighScoresHelper__uget_highScoresArrayP(this)))
        EndIf
        If Not jt_1 Then Exit
        jm_next_0(HighScoresHelper__uget_circularIndexUtil(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_highScores = jr_aget(HighScoresHelper__uget_highScoresArrayP(this), jm_getIndex_0(HighScoresHelper__uget_circularIndexUtil(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (l_index + 1)
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresHelper__uset_lastIndex(this, jm_getIndex_0(HighScoresHelper__uget_circularIndexUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_highScores
    Return 0
    Return 0
End Function
Function HighScoresHelper__m_isAnyHighScores_0%(this%)
    Local l_anyScores%, l_highScores%, l_index%, jfirst_N67266%
    If (jr_alen(HighScoresHelper__uget_highScoresArrayP(this)) < 1) Then
        Return 0
    EndIf
    l_anyScores = 0
    l_highScores = 0
    l_index = (jr_alen(HighScoresHelper__uget_highScoresArrayP(this)) - 1)
    jfirst_N67266 = 1
    Repeat
        If (Not jfirst_N67266) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67266 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_highScores = jr_aget(HighScoresHelper__uget_highScoresArrayP(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getTotal_0(l_highScores) > 0) Then
            l_anyScores = 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_anyScores
    Return 0
    Return 0
End Function

