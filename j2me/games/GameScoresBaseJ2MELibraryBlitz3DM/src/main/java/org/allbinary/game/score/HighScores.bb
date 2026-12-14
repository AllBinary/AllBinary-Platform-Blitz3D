; jpackage org.allbinary.game.score
; jclass HighScores extends Object implements HighScoresInterface
; jfield HighScores orderedHighScoresList name heading columnOneHeading columnTwoHeading
Global HighScores__sinit% = 0
Function HighScores__clinit%()
    If (HighScores__sinit <> 0) Then
        Return 0
    EndIf
    HighScores__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HighScores__initFields%(this%)
    HighScores__uset_orderedHighScoresList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScores__uset_columnOneHeading(this, jr_str(jls_49ee3087348e8d44))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScores__init_3%(this%, p_name%, p_heading%, p_columnTwoHeading%)
    Local l_name%, l_heading%, l_columnTwoHeading%
    l_name = p_name
    l_heading = p_heading
    l_columnTwoHeading = p_columnTwoHeading
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScores__initFields(this)
    HighScores__uset_name(this, l_name)
    HighScores__uset_heading(this, l_heading)
    HighScores__uset_columnTwoHeading(this, l_columnTwoHeading)
    Return 0
    Return 0
End Function
Function HighScores__new_3%(p_name%, p_heading%, p_columnTwoHeading%)
    Local this%
    HighScores__clinit()
    this = jnew(jcid_HighScores, jsize_HighScores)
    HighScores__init_3(this, p_name, p_heading, p_columnTwoHeading)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScores__m_setList_1__pO%(this%, p_orderedHighScoresList%)
    Local l_orderedHighScoresList%
    l_orderedHighScoresList = p_orderedHighScoresList
    HighScores__uset_orderedHighScoresList(this, l_orderedHighScoresList)
    Return 0
    Return 0
End Function
Function HighScores__m_getList_0%(this%)
    Return HighScores__uget_orderedHighScoresList(this)
    Return 0
    Return 0
End Function
Function HighScores__m_getName_0%(this%)
    Return HighScores__uget_name(this)
    Return 0
    Return 0
End Function
Function HighScores__m_getTotal_0%(this%)
    Return jm_size_0(jm_getList_0(this))
    Return 0
    Return 0
End Function
Function HighScores__m_addHighScore_1__pO%(this%, p_newHighScore%)
    Local l_newHighScore%
    l_newHighScore = p_newHighScore
    jm_add_1__hO__xHighScore(HighScores__uget_orderedHighScoresList(this), l_newHighScore)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScores__m_getHeading_0%(this%)
    Return HighScores__uget_heading(this)
    Return 0
    Return 0
End Function
Function HighScores__m_getColumnOneHeading_0%(this%)
    Return HighScores__uget_columnOneHeading(this)
    Return 0
    Return 0
End Function
Function HighScores__m_getColumnTwoHeading_0%(this%)
    Return HighScores__uget_columnTwoHeading(this)
    Return 0
    Return 0
End Function
Function HighScores__m_isBestScore_1__pO%(this%, p_newHighScore%)
    Local l_newHighScore%
    l_newHighScore = p_newHighScore
    Return 0
    Return 0
    Return 0
End Function
Function HighScores__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_11ee7ef42922803e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, HighScores__uget_heading(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TOTAL_LABEL(CommonLabels__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(HighScores__uget_orderedHighScoresList(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_11ee7ef42922803e "HighScores: "
; jstr jls_49ee3087348e8d44 "Name"

