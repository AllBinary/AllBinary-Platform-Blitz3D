; jpackage org.allbinary.game.paint
; jclass ColorFillPaintable extends ColorFillBasePaintable
; jfield ColorFillPaintable displayInfoSingleton
Global ColorFillPaintable__sinit% = 0
Function ColorFillPaintable__clinit%()
    If (ColorFillPaintable__sinit <> 0) Then
        Return 0
    EndIf
    ColorFillPaintable__sinit = 1
    ColorFillBasePaintable__clinit()
    Return 0
    Return 0
End Function
Function ColorFillPaintable__initFields%(this%)
    ColorFillPaintable__uset_displayInfoSingleton(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorFillPaintable__init_1%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    ColorFillBasePaintable__init_1(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorFillPaintable__initFields(this)
    Return 0
    Return 0
End Function
Function ColorFillPaintable__new_1%(p_basicColor%)
    Local this%
    ColorFillPaintable__clinit()
    this = jnew(jcid_ColorFillPaintable, jsize_ColorFillPaintable)
    ColorFillPaintable__init_1(this, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorFillPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_setColor_1__hU(l_graphics, ColorFillPaintable__uget_colorP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fillRect_4__hIIII(l_graphics, 0, 0, jm_getLastWidth_0(ColorFillPaintable__uget_displayInfoSingleton(this)), jm_getLastHeight_0(ColorFillPaintable__uget_displayInfoSingleton(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

