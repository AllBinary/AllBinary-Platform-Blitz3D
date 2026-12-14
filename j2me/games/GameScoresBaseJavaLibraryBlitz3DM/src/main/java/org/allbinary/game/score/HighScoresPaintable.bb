; jpackage org.allbinary.game.score
; jclass HighScoresPaintable extends Paintable implements ColorChangeListener UpdateMyFontInterface
; jfield HighScoresPaintable displayInfoSingleton myFontProcessor basicColor highScores anchor charHeight
Global HighScoresPaintable__sinit% = 0
Function HighScoresPaintable__clinit%()
    If (HighScoresPaintable__sinit <> 0) Then
        Return 0
    EndIf
    HighScoresPaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function HighScoresPaintable__initFields%(this%)
    HighScoresPaintable__uset_displayInfoSingleton(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresPaintable__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresPaintable__uset_basicColor(this, jgetf_WHITE(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresPaintable__uset_highScores(this, NullHighScoresSingletonFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresPaintable__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresPaintable__init_0%(this%)
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresPaintable__initFields(this)
    Return 0
    Return 0
End Function
Function HighScoresPaintable__new_0%()
    Local this%
    HighScoresPaintable__clinit()
    this = jnew(jcid_HighScoresPaintable, jsize_HighScoresPaintable)
    HighScoresPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoresPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresPaintable__uset_charHeight(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresPaintable__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresPaintable__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%, l_colorChangeEvent%
    l_eventObject = p_eventObject
    l_colorChangeEvent = l_eventObject
    HighScoresPaintable__uset_basicColor(this, jm_getBasicColorP_0(l_colorChangeEvent))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_width%, l_height%, l_heading%, l_topScoresWidth%, l_charHeight%, l_columnTwoHeading%
    Local l_columnTwoHeadingWidth%, l_index%, l_largestSecondColumnWidth%, l_list%, l_size%
    Local l_vectorIndex%, l_highScore%, l_nextScoreWidth%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(HighScoresPaintable__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = jm_getLastWidth_0(HighScoresPaintable__uget_displayInfoSingleton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getLastHeight_0(HighScoresPaintable__uget_displayInfoSingleton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hI(l_graphics, jm_intValue_0(jm_getBasicColorP_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_heading = jm_getHeading_0(HighScoresPaintable__uget_highScores(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_topScoresWidth = (jishr(jm_stringWidth_1__hS(jm_getFont_0(l_graphics), l_heading), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_charHeight = HighScoresPaintable__uget_charHeight(this)
    jm_drawString_4__hSIII(l_graphics, l_heading, ((jishr(l_width, 1)) - l_topScoresWidth), l_charHeight, HighScoresPaintable__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, jm_getColumnOneHeading_0(HighScoresPaintable__uget_highScores(this)), 10, (l_charHeight * 3), HighScoresPaintable__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_columnTwoHeading = jm_getColumnTwoHeading_0(HighScoresPaintable__uget_highScores(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_columnTwoHeadingWidth = jm_stringWidth_1__hS(jm_getFont_0(l_graphics), l_columnTwoHeading)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, l_columnTwoHeading, ((l_width - 10) - l_columnTwoHeadingWidth), (l_charHeight * 3), HighScoresPaintable__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 4
    l_largestSecondColumnWidth = l_columnTwoHeadingWidth
    l_list = jm_getList_0(HighScoresPaintable__uget_highScores(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vectorIndex = 0
    l_highScore = 0
    While ((l_vectorIndex < l_size) And ((l_charHeight * l_index) < (l_height - ((l_charHeight * 2)))))
        l_highScore = jr_aget(jgetf_objectArray(l_list), l_vectorIndex)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_nextScoreWidth = jm_stringWidth_1__hS(jm_getFont_0(l_graphics), jm_getScoreString_0(l_highScore))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_nextScoreWidth > l_largestSecondColumnWidth) Then
            l_largestSecondColumnWidth = l_nextScoreWidth
        EndIf
        l_vectorIndex = (l_vectorIndex + 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vectorIndex = 0
    While ((l_vectorIndex < l_size) And ((l_charHeight * l_index) < (l_height - ((l_charHeight * 2)))))
        l_highScore = jr_aget(jgetf_objectArray(l_list), l_vectorIndex)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_drawString_4__hSIII(l_graphics, jm_getName_0(l_highScore), 10, (l_charHeight * l_index), HighScoresPaintable__uget_anchor(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_drawString_4__hSIII(l_graphics, jm_getScoreString_0(l_highScore), ((l_width - 10) - l_largestSecondColumnWidth), (l_charHeight * l_index), HighScoresPaintable__uget_anchor(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (l_index + 1)
        l_vectorIndex = (l_vectorIndex + 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresPaintable__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    HighScoresPaintable__uset_basicColor(this, l_basicColor)
    Return 0
    Return 0
End Function
Function HighScoresPaintable__m_getBasicColorP_0%(this%)
    Return HighScoresPaintable__uget_basicColor(this)
    Return 0
    Return 0
End Function
Function HighScoresPaintable__m_setHighScores_1__pO%(this%, p_highScores%)
    Local l_highScores%
    l_highScores = p_highScores
    HighScoresPaintable__uset_highScores(this, l_highScores)
    Return 0
    Return 0
End Function

