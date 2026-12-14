; jpackage org.allbinary.game.ag.layer.hud.basic.score
; jclass ScoreHudWidget extends NumberStringHud
Global ScoreHudWidget__sinit% = 0
Function ScoreHudWidget__clinit%()
    If (ScoreHudWidget__sinit <> 0) Then
        Return 0
    EndIf
    ScoreHudWidget__sinit = 1
    NumberStringHud__clinit()
    Return 0
    Return 0
End Function
Function ScoreHudWidget__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScoreHudWidget__s_getInstance_3__pIII%(p_maxscore%, p_location%, p_direction%)
    Local l_maxscore%, l_location%, l_direction%
    ScoreHudWidget__clinit()
    l_maxscore = p_maxscore
    l_location = p_location
    l_direction = p_direction
    Return ScoreHudWidget__new_5(l_maxscore, l_location, l_direction, 2, jgetf_GREY(BasicColorFactory__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function ScoreHudWidget__init_5%(this%, p_maxscore%, p_location%, p_direction%, p_bufferZone%, p_basicColor%)
    Local l_maxscore%, l_location%, l_direction%, l_bufferZone%, l_basicColor%
    l_maxscore = p_maxscore
    l_location = p_location
    l_direction = p_direction
    l_bufferZone = p_bufferZone
    l_basicColor = p_basicColor
    NumberStringHud__init_6(this, jr_str(jls_a40f6ea3356d1a3f), l_maxscore, l_location, l_direction, l_bufferZone, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScoreHudWidget__initFields(this)
    ScoreHudWidget__uset_updateMaxHeight(this, 14)
    Return 0
    Return 0
End Function
Function ScoreHudWidget__new_5%(p_maxscore%, p_location%, p_direction%, p_bufferZone%, p_basicColor%)
    Local this%
    ScoreHudWidget__clinit()
    this = jnew(jcid_ScoreHudWidget, jsize_ScoreHudWidget)
    ScoreHudWidget__init_5(this, p_maxscore, p_location, p_direction, p_bufferZone, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScoreHudWidget__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScoreHudWidget__uset_updateMaxWidth(this, (jm_getSize_0(l_font) * 5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NumberStringHud__m_updateMeasurement_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_a40f6ea3356d1a3f "Pts "

