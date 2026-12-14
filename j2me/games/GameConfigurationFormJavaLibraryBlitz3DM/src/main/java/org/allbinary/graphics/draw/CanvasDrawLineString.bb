; jpackage org.allbinary.graphics.draw
; jclass CanvasDrawLineString extends Object implements UpdateMyFontInterface
; jfield CanvasDrawLineString drawStringUtil myFontProcessor x y fontHeight
Global CanvasDrawLineString__sinit% = 0
Global CanvasDrawLineString__sv_NULL_CANVAS_DRAW_LINE_STRING% = 0
Function CanvasDrawLineString__sget_NULL_CANVAS_DRAW_LINE_STRING%()
    CanvasDrawLineString__clinit()
    Return CanvasDrawLineString__sv_NULL_CANVAS_DRAW_LINE_STRING
    Return 0
End Function
Function CanvasDrawLineString__sset_NULL_CANVAS_DRAW_LINE_STRING%(v%)
    CanvasDrawLineString__clinit()
    CanvasDrawLineString__sv_NULL_CANVAS_DRAW_LINE_STRING = v
    Return v
    Return 0
End Function
Function CanvasDrawLineString__clinit%()
    If (CanvasDrawLineString__sinit <> 0) Then
        Return 0
    EndIf
    CanvasDrawLineString__sinit = 1
    Object__clinit()
    CanvasDrawLineString__sv_NULL_CANVAS_DRAW_LINE_STRING = CanvasDrawLineString__new_2(0, 0)
    Return 0
    Return 0
End Function
Function CanvasDrawLineString__initFields%(this%)
    CanvasDrawLineString__uset_drawStringUtil(this, DrawStringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasDrawLineString__uset_myFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasDrawLineString__uset_fontHeight(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasDrawLineString__init_2%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasDrawLineString__initFields(this)
    CanvasDrawLineString__uset_x(this, l_x)
    CanvasDrawLineString__uset_y(this, l_y)
    Return 0
    Return 0
End Function
Function CanvasDrawLineString__new_2%(p_x%, p_y%)
    Local this%
    CanvasDrawLineString__clinit()
    this = jnew(jcid_CanvasDrawLineString, jsize_CanvasDrawLineString)
    CanvasDrawLineString__init_2(this, p_x, p_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasDrawLineString__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasDrawLineString__uset_fontHeight(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasDrawLineString__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasDrawLineString__m_paint_3__pOSI%(this%, p_graphics%, p_string%, p_line%)
    Local l_graphics%, l_string%, l_line%
    l_graphics = p_graphics
    l_string = p_string
    l_line = p_line
    jm_process_1__hO__xGraphics(CanvasDrawLineString__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawCenterString_6__hOSIIII__xGraphics_String_int_int_int_int(CanvasDrawLineString__uget_drawStringUtil(this), l_graphics, l_string, 0, jm_length_0(l_string), CanvasDrawLineString__uget_x(this), (CanvasDrawLineString__uget_y(this) + ((l_line * CanvasDrawLineString__uget_fontHeight(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

