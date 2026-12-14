; jpackage org.allbinary.game.displayable.canvas
; jclass StartIntermissionPaintable extends InitUpdatePaintable implements UpdateMyFontInterface
; jfield StartIntermissionPaintable fontDebugFactory basicSetColorUtil gameCanvas stringArray fontSize font lastWidth updateMyFontProcessor myFontProcessor basicColor color lineYOffsetArray hasChanged anchor fontHeightP BEGIN_LEVEL EMPTY_STRING
Global StartIntermissionPaintable__sinit% = 0
Function StartIntermissionPaintable__clinit%()
    If (StartIntermissionPaintable__sinit <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__sinit = 1
    InitUpdatePaintable__clinit()
    Return 0
    Return 0
End Function
Function StartIntermissionPaintable__initFields%(this%)
    StartIntermissionPaintable__uset_fontDebugFactory(this, FontDebugFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__uset_basicSetColorUtil(this, BasicColorSetUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__uset_updateMyFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__uset_myFontProcessor(this, StartIntermissionPaintable__uget_updateMyFontProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__uset_basicColor(this, jgetf_BLACK(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__uset_lineYOffsetArray(this, jgetf_NULL_INT_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__uset_hasChanged(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__uset_BEGIN_LEVEL(this, jr_str(jls_638d799480f1083d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__uset_EMPTY_STRING(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartIntermissionPaintable__init_4%(this%, p_gameCanvas%, p_stringArray%, p_basicColor%, p_font%)
    Local l_gameCanvas%, l_stringArray%, l_basicColor%, l_font%
    l_gameCanvas = p_gameCanvas
    l_stringArray = p_stringArray
    l_basicColor = p_basicColor
    l_font = p_font
    InitUpdatePaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__initFields(this)
    StartIntermissionPaintable__uset_gameCanvas(this, l_gameCanvas)
    StartIntermissionPaintable__uset_stringArray(this, l_stringArray)
    StartIntermissionPaintable__uset_lastWidth(this, jr_newArray(jr_alen(StartIntermissionPaintable__uget_stringArray(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__uset_color(this, jm_intValue_0(l_basicColor))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__uset_fontSize(this, jm_getSize_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__uset_font(this, l_font)
    Return 0
    Return 0
End Function
Function StartIntermissionPaintable__new_4%(p_gameCanvas%, p_stringArray%, p_basicColor%, p_font%)
    Local this%
    StartIntermissionPaintable__clinit()
    this = jnew(jcid_StartIntermissionPaintable, jsize_StartIntermissionPaintable)
    StartIntermissionPaintable__init_4(this, p_gameCanvas, p_stringArray, p_basicColor, p_font)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StartIntermissionPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__uset_fontHeightP(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartIntermissionPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_existingFont%, l_displayInfo%, l_beginWidth%, l_index%, jfirst_N83800%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(StartIntermissionPaintable__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_existingFont = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFont_2__hOO(StartIntermissionPaintable__uget_fontDebugFactory(this), StartIntermissionPaintable__uget_font(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP3_3__hOOI(StartIntermissionPaintable__uget_basicSetColorUtil(this), l_graphics, StartIntermissionPaintable__uget_basicColor(this), StartIntermissionPaintable__uget_color(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_beginWidth = 0
    l_index = (jr_alen(StartIntermissionPaintable__uget_lineYOffsetArray(this)) - 1)
    jfirst_N83800 = 1
    Repeat
        If (Not jfirst_N83800) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N83800 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        If (StartIntermissionPaintable__uget_hasChanged(this) <> 0) Then
            jr_aset(StartIntermissionPaintable__uget_lastWidth(this), l_index, (jishr(jm_stringWidth_1__hS(jm_getFont_0(l_graphics), jr_aget(StartIntermissionPaintable__uget_stringArray(this), l_index)), 1)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_beginWidth = jr_aget(StartIntermissionPaintable__uget_lastWidth(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_drawString_4__hSIII(l_graphics, jr_aget(StartIntermissionPaintable__uget_stringArray(this), l_index), (jm_getLastHalfWidth_0(l_displayInfo) - l_beginWidth), (jm_getLastHalfHeight_0(l_displayInfo) - jr_aget(StartIntermissionPaintable__uget_lineYOffsetArray(this), l_index)), StartIntermissionPaintable__uget_anchor(this))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartIntermissionPaintable__uset_hasChanged(this, 0)
    jm_setFont_2__hOO__xFont_Graphics(StartIntermissionPaintable__uget_fontDebugFactory(this), l_existingFont, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartIntermissionPaintable__m_update_0%(this%)
    Local l_level%, l_index%, jfirst_N84546%
    l_level = jm_getCurrentLevel_0(jm_getGameInfo_0(jm_getLayerManager_0(StartIntermissionPaintable__uget_gameCanvas(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(StartIntermissionPaintable__uget_stringArray(this), 0, jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), StartIntermissionPaintable__uget_BEGIN_LEVEL(this)), l_level)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(StartIntermissionPaintable__uget_stringArray(this)) - 1)
    jfirst_N84546 = 1
    Repeat
        If (Not jfirst_N84546) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N84546 = 0
        If (Not (l_index >= 1)) Then
            Exit
        EndIf
        jr_aset(StartIntermissionPaintable__uget_stringArray(this), l_index, StartIntermissionPaintable__uget_EMPTY_STRING(this))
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
Function StartIntermissionPaintable__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    StartIntermissionPaintable__uset_basicColor(this, l_basicColor)
    Return 0
    Return 0
End Function
Function StartIntermissionPaintable__m_getBasicColorP_0%(this%)
    Return StartIntermissionPaintable__uget_basicColor(this)
    Return 0
    Return 0
End Function
; jstr jls_638d799480f1083d "Begin Level "

