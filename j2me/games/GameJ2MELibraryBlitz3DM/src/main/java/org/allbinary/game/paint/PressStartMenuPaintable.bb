; jpackage org.allbinary.game.paint
; jclass PressStartMenuPaintable extends Paintable implements UpdateMyFontInterface
; jfield PressStartMenuPaintable displayInfo PRESS_START KEY_START MENU_START myFontProcessor startString timeDelayHelper flash anchor beginWidth line
Global PressStartMenuPaintable__sinit% = 0
Function PressStartMenuPaintable__clinit%()
    If (PressStartMenuPaintable__sinit <> 0) Then
        Return 0
    EndIf
    PressStartMenuPaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function PressStartMenuPaintable__initFields%(this%)
    PressStartMenuPaintable__uset_displayInfo(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PressStartMenuPaintable__uset_PRESS_START(this, jr_str(jls_e79612b80612e6d8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PressStartMenuPaintable__uset_KEY_START(this, jr_str(jls_eaf396d0434d0e51))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PressStartMenuPaintable__uset_MENU_START(this, jr_str(jls_ea96b6781c8b8e86))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PressStartMenuPaintable__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PressStartMenuPaintable__uset_startString(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PressStartMenuPaintable__uset_timeDelayHelper(this, TimeDelayHelper__new_1(1100))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PressStartMenuPaintable__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PressStartMenuPaintable__init_0%(this%)
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PressStartMenuPaintable__initFields(this)
    If (jm_isTouch_0(TouchScreenFactory__s_getInstance_0()) <> 0) Then
        PressStartMenuPaintable__uset_startString(this, PressStartMenuPaintable__uget_PRESS_START(this))
    ElseIf (AppletUtil__s_isAppletLoader_1__hO(this) <> 0) Then
        PressStartMenuPaintable__uset_startString(this, PressStartMenuPaintable__uget_KEY_START(this))
    Else
        PressStartMenuPaintable__uset_startString(this, PressStartMenuPaintable__uget_MENU_START(this))
    EndIf
    Return 0
    Return 0
End Function
Function PressStartMenuPaintable__new_0%()
    Local this%
    PressStartMenuPaintable__clinit()
    this = jnew(jcid_PressStartMenuPaintable, jsize_PressStartMenuPaintable)
    PressStartMenuPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PressStartMenuPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PressStartMenuPaintable__uset_beginWidth(this, (jishr(jm_stringWidth_1__hS(jm_getFont_0(l_graphics), PressStartMenuPaintable__uget_startString(this)), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PressStartMenuPaintable__uset_line(this, (((4 * MyFontProcessor__s_defaultCharWidth_1__hO__xFont(l_font))) + (jishr(jm_getHeight_0(l_font), 1))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PressStartMenuPaintable__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PressStartMenuPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    If (jm_isTimeTNT_0(PressStartMenuPaintable__uget_timeDelayHelper(this)) <> 0) Then
        If (jm_isFlash_0(this) <> 0) Then
            jm_setFlash_1__hZ(this, 0)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_setFlash_1__hZ(this, 1)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jm_isFlash_0(this) <> 0) Then
        jm_process_1__hO__xGraphics(PressStartMenuPaintable__uget_myFontProcessor(this), l_graphics)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_drawString_4__hSIII(l_graphics, PressStartMenuPaintable__uget_startString(this), (jm_getLastHalfWidth_0(PressStartMenuPaintable__uget_displayInfo(this)) - PressStartMenuPaintable__uget_beginWidth(this)), (jm_getLastHeight_0(PressStartMenuPaintable__uget_displayInfo(this)) - PressStartMenuPaintable__uget_line(this)), PressStartMenuPaintable__uget_anchor(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function PressStartMenuPaintable__m_setFlash_1__pZ%(this%, p_flash%)
    Local l_flash%
    l_flash = p_flash
    PressStartMenuPaintable__uset_flash(this, l_flash)
    Return 0
    Return 0
End Function
Function PressStartMenuPaintable__m_isFlash_0%(this%)
    Return PressStartMenuPaintable__uget_flash(this)
    Return 0
    Return 0
End Function
; jstr jls_e79612b80612e6d8 "Press Screen To Start"
; jstr jls_ea96b6781c8b8e86 "Press Start From The Menu To Begin"
; jstr jls_eaf396d0434d0e51 "Press or Click F2 To Begin"

