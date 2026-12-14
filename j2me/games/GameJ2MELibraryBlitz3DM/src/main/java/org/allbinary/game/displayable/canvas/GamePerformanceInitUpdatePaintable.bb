; jpackage org.allbinary.game.displayable.canvas
; jclass GamePerformanceInitUpdatePaintable extends InitUpdatePaintable implements UpdateMyFontInterface
; jfield GamePerformanceInitUpdatePaintable halfHeight yArray myFontProcessor baseRefreshHelperCharArray defaultStringWidth RED
Global GamePerformanceInitUpdatePaintable__sinit% = 0
Function GamePerformanceInitUpdatePaintable__clinit%()
    If (GamePerformanceInitUpdatePaintable__sinit <> 0) Then
        Return 0
    EndIf
    GamePerformanceInitUpdatePaintable__sinit = 1
    InitUpdatePaintable__clinit()
    Return 0
    Return 0
End Function
Function GamePerformanceInitUpdatePaintable__initFields%(this%)
    Local jt_0%, jt_1%
    GamePerformanceInitUpdatePaintable__uset_halfHeight(this, jm_getLastHalfHeight_0(DisplayInfoSingleton__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(8)
    jr_aput(jt_0, 0, (GamePerformanceInitUpdatePaintable__uget_halfHeight(this) + 30))
    jr_aput(jt_0, 1, (GamePerformanceInitUpdatePaintable__uget_halfHeight(this) + 30))
    jr_aput(jt_0, 2, ((GamePerformanceInitUpdatePaintable__uget_halfHeight(this) + 30) + 15))
    jr_aput(jt_0, 3, ((GamePerformanceInitUpdatePaintable__uget_halfHeight(this) + 30) + 15))
    jr_aput(jt_0, 4, ((GamePerformanceInitUpdatePaintable__uget_halfHeight(this) + 30) + 30))
    jr_aput(jt_0, 5, ((GamePerformanceInitUpdatePaintable__uget_halfHeight(this) + 30) + 30))
    jr_aput(jt_0, 6, ((GamePerformanceInitUpdatePaintable__uget_halfHeight(this) + 30) + 45))
    jr_aput(jt_0, 7, ((GamePerformanceInitUpdatePaintable__uget_halfHeight(this) + 30) + 45))
    GamePerformanceInitUpdatePaintable__uset_yArray(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GamePerformanceInitUpdatePaintable__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GamePerformanceInitUpdatePaintable__uset_baseRefreshHelperCharArray(this, jr_newArray2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GamePerformanceInitUpdatePaintable__uset_RED(this, jm_intValue_0(jgetf_RED(BasicColorFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GamePerformanceInitUpdatePaintable__init_0%(this%)
    InitUpdatePaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GamePerformanceInitUpdatePaintable__initFields(this)
    Return 0
End Function
Function GamePerformanceInitUpdatePaintable__new_0%()
    Local this%
    GamePerformanceInitUpdatePaintable__clinit()
    this = jnew(jcid_GamePerformanceInitUpdatePaintable, jsize_GamePerformanceInitUpdatePaintable)
    GamePerformanceInitUpdatePaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GamePerformanceInitUpdatePaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GamePerformanceInitUpdatePaintable__uset_defaultStringWidth(this, MyFontProcessor__s_defaultStringWidth_2__hOI__xFont_int(l_font, 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GamePerformanceInitUpdatePaintable__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GamePerformanceInitUpdatePaintable__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function GamePerformanceInitUpdatePaintable__m_update_0%(this%)
    GamePerformanceInitUpdatePaintable__uset_baseRefreshHelperCharArray(this, jm_to2DCharArray_0(GameStatisticsFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GamePerformanceInitUpdatePaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_charArray%, l_charArray2%, l_size2%, l_size3%, l_size%, l_index%, jfirst_N71240%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(GamePerformanceInitUpdatePaintable__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hI(l_graphics, GamePerformanceInitUpdatePaintable__uget_RED(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_charArray = 0
    l_charArray2 = 0
    l_size2 = 0
    l_size3 = 0
    l_size = (jr_alen(GamePerformanceInitUpdatePaintable__uget_baseRefreshHelperCharArray(this)) - 2)
    l_index = l_size
    jfirst_N71240 = 1
    Repeat
        If (Not jfirst_N71240) Then
            l_index = (l_index - 2)
        EndIf
        jfirst_N71240 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_charArray = jr_aget(GamePerformanceInitUpdatePaintable__uget_baseRefreshHelperCharArray(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_charArray2 = jr_aget(GamePerformanceInitUpdatePaintable__uget_baseRefreshHelperCharArray(this), (l_index + 1))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size2 = jr_alen(l_charArray)
        l_size3 = jr_alen(l_charArray2)
        jm_drawChars_6__hAIIIII(l_graphics, l_charArray, 0, l_size2, 0, jr_aget(GamePerformanceInitUpdatePaintable__uget_yArray(this), l_index), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_drawChars_6__hAIIIII(l_graphics, l_charArray2, 0, l_size3, (l_size2 * GamePerformanceInitUpdatePaintable__uget_defaultStringWidth(this)), jr_aget(GamePerformanceInitUpdatePaintable__uget_yArray(this), (l_index + 1)), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

