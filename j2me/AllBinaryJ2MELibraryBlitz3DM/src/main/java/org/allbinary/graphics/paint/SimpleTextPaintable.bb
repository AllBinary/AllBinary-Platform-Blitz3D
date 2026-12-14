; jpackage org.allbinary.graphics.paint
; jclass SimpleTextPaintable extends Paintable implements UpdateMyFontInterface
; jfield SimpleTextPaintable displayInfoSingleton updateMyFontProcessor myFontProcessor text basicColor topScoresWidth fontHeight anchor
Global SimpleTextPaintable__sinit% = 0
Function SimpleTextPaintable__clinit%()
    If (SimpleTextPaintable__sinit <> 0) Then
        Return 0
    EndIf
    SimpleTextPaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function SimpleTextPaintable__initFields%(this%)
    SimpleTextPaintable__uset_displayInfoSingleton(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleTextPaintable__uset_updateMyFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleTextPaintable__uset_myFontProcessor(this, SimpleTextPaintable__uget_updateMyFontProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleTextPaintable__uset_topScoresWidth(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleTextPaintable__uset_fontHeight(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleTextPaintable__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SimpleTextPaintable__init_2%(this%, p_text%, p_basicColor%)
    Local l_text%, l_basicColor%
    l_text = p_text
    l_basicColor = p_basicColor
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleTextPaintable__initFields(this)
    SimpleTextPaintable__uset_text(this, l_text)
    SimpleTextPaintable__uset_basicColor(this, l_basicColor)
    Return 0
    Return 0
End Function
Function SimpleTextPaintable__new_2%(p_text%, p_basicColor%)
    Local this%
    SimpleTextPaintable__clinit()
    this = jnew(jcid_SimpleTextPaintable, jsize_SimpleTextPaintable)
    SimpleTextPaintable__init_2(this, p_text, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimpleTextPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleTextPaintable__uset_topScoresWidth(this, (jishr(jm_stringWidth_1__hS(l_font, SimpleTextPaintable__uget_text(this)), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleTextPaintable__uset_fontHeight(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleTextPaintable__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SimpleTextPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_width%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(SimpleTextPaintable__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = jr_aget(jm_getLast_0(SimpleTextPaintable__uget_displayInfoSingleton(this)), jgetf_WIDTH(SimpleTextPaintable__uget_displayInfoSingleton(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hI(l_graphics, jm_intValue_0(jm_getBasicColorP_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawString_4__hSIII(l_graphics, SimpleTextPaintable__uget_text(this), ((jishr(l_width, 1)) - SimpleTextPaintable__uget_topScoresWidth(this)), SimpleTextPaintable__uget_fontHeight(this), SimpleTextPaintable__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SimpleTextPaintable__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    SimpleTextPaintable__uset_basicColor(this, l_basicColor)
    Return 0
    Return 0
End Function
Function SimpleTextPaintable__m_getBasicColorP_0%(this%)
    Return SimpleTextPaintable__uget_basicColor(this)
    Return 0
    Return 0
End Function
Function SimpleTextPaintable__m_setText_1__pS%(this%, p_text%)
    Local l_text%
    l_text = p_text
    SimpleTextPaintable__uset_text(this, l_text)
    SimpleTextPaintable__uset_myFontProcessor(this, SimpleTextPaintable__uget_updateMyFontProcessor(this))
    Return 0
    Return 0
End Function
Function SimpleTextPaintable__m_getText_0%(this%)
    Return SimpleTextPaintable__uget_text(this)
    Return 0
    Return 0
End Function

