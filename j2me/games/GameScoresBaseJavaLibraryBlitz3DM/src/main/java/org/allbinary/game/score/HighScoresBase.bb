; jpackage org.allbinary.game.score
; jclass HighScoresBase extends Object implements HighScoresFactoryInterface
; jfield HighScoresBase commonStrings
Global HighScoresBase__sinit% = 0
Function HighScoresBase__clinit%()
    If (HighScoresBase__sinit <> 0) Then
        Return 0
    EndIf
    HighScoresBase__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HighScoresBase__initFields%(this%)
    HighScoresBase__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresBase__initFields(this)
    Return 0
    Return 0
End Function
Function HighScoresBase__new_0%()
    Local this%
    HighScoresBase__clinit()
    this = jnew(jcid_HighScoresBase, jsize_HighScoresBase)
    HighScoresBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoresBase__m_fetchHighScores_2__pOO%(this%, p_gameInfo%, p_highScoresResultsListener%)
    Local l_gameInfo%, l_highScoresResultsListener%
    l_gameInfo = p_gameInfo
    l_highScoresResultsListener = p_highScoresResultsListener
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresBase__m_fetchHighScoresPreload_3__pOOZ%(this%, p_gameInfo%, p_highScoresResultsListener%, p_preload%)
    Local l_gameInfo%, l_highScoresResultsListener%, l_preload%
    l_gameInfo = p_gameInfo
    l_highScoresResultsListener = p_highScoresResultsListener
    l_preload = p_preload
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresBase__m_createHighScoresHelper_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

