; jpackage org.allbinary.game.paint
; jclass FullScreenPaintable extends Paintable implements UpdateMyFontInterface
; jfield FullScreenPaintable displayInfo myFontProcessor FULLSCREEN_TEXT anchor Y beginWidth
Global FullScreenPaintable__sinit% = 0
Function FullScreenPaintable__clinit%()
    If (FullScreenPaintable__sinit <> 0) Then
        Return 0
    EndIf
    FullScreenPaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function FullScreenPaintable__initFields%(this%)
    FullScreenPaintable__uset_displayInfo(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FullScreenPaintable__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FullScreenPaintable__uset_FULLSCREEN_TEXT(this, jr_str(jls_bb4a6546d316c44a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FullScreenPaintable__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FullScreenPaintable__s_getInstance_0%()
    FullScreenPaintable__clinit()
    Return FullScreenPaintable__new_0()
    Return 0
    Return 0
End Function
Function FullScreenPaintable__init_0%(this%)
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FullScreenPaintable__initFields(this)
    Return 0
    Return 0
End Function
Function FullScreenPaintable__new_0%()
    Local this%
    FullScreenPaintable__clinit()
    this = jnew(jcid_FullScreenPaintable, jsize_FullScreenPaintable)
    FullScreenPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FullScreenPaintable__m_updateMeasurement_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FullScreenPaintable__uset_Y(this, (4 * jm_getHeight_0(l_font)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FullScreenPaintable__uset_beginWidth(this, (jishr(jm_stringWidth_1__hS(l_font, FullScreenPaintable__uget_FULLSCREEN_TEXT(this)), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FullScreenPaintable__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FullScreenPaintable__m_paint_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%, l_halfWidth%, l_height%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(FullScreenPaintable__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_halfWidth = jm_getLastHalfWidth_0(FullScreenPaintable__uget_displayInfo(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getLastHeight_0(FullScreenPaintable__uget_displayInfo(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, FullScreenPaintable__uget_FULLSCREEN_TEXT(this), (l_halfWidth - FullScreenPaintable__uget_beginWidth(this)), (l_height - FullScreenPaintable__uget_Y(this)), FullScreenPaintable__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_bb4a6546d316c44a "F11 - Toggle Fullscreen"

