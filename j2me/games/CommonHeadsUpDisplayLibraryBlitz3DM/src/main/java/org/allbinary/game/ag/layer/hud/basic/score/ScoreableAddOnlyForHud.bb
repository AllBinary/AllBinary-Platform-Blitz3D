; jpackage org.allbinary.game.ag.layer.hud.basic.score
; jclass ScoreableAddOnlyForHud extends Scoreable
; jfield ScoreableAddOnlyForHud scoreHudWidget
Global ScoreableAddOnlyForHud__sinit% = 0
Function ScoreableAddOnlyForHud__clinit%()
    If (ScoreableAddOnlyForHud__sinit <> 0) Then
        Return 0
    EndIf
    ScoreableAddOnlyForHud__sinit = 1
    Scoreable__clinit()
    Return 0
    Return 0
End Function
Function ScoreableAddOnlyForHud__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScoreableAddOnlyForHud__init_1%(this%, p_scoreVectorGraphic%)
    Local l_scoreVectorGraphic%
    l_scoreVectorGraphic = p_scoreVectorGraphic
    Scoreable__init_1(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScoreableAddOnlyForHud__initFields(this)
    ScoreableAddOnlyForHud__uset_scoreHudWidget(this, l_scoreVectorGraphic)
    jm_set_1__hI(jm_getScoreHudWidget_0(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScoreableAddOnlyForHud__new_1%(p_scoreVectorGraphic%)
    Local this%
    ScoreableAddOnlyForHud__clinit()
    this = jnew(jcid_ScoreableAddOnlyForHud, jsize_ScoreableAddOnlyForHud)
    ScoreableAddOnlyForHud__init_1(this, p_scoreVectorGraphic)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScoreableAddOnlyForHud__m_removePoints_1__pI%(this%, p_points%)
    Local l_points%
    l_points = p_points
    Return 0
    Return 0
End Function
Function ScoreableAddOnlyForHud__m_addPoints_1__pI%(this%, p_points%)
    Local l_points%
    l_points = p_points
    Scoreable__m_addPoints_1__hI(this, l_points)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hI(jm_getScoreHudWidget_0(this), l_points)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScoreableAddOnlyForHud__m_getScoreHudWidget_0%(this%)
    Return ScoreableAddOnlyForHud__uget_scoreHudWidget(this)
    Return 0
    Return 0
End Function

