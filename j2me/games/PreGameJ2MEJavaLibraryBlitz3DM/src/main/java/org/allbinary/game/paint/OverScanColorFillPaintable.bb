; jpackage org.allbinary.game.paint
; jclass OverScanColorFillPaintable extends ColorFillPaintable
Global OverScanColorFillPaintable__sinit% = 0
Function OverScanColorFillPaintable__clinit%()
    If (OverScanColorFillPaintable__sinit <> 0) Then
        Return 0
    EndIf
    OverScanColorFillPaintable__sinit = 1
    ColorFillPaintable__clinit()
    Return 0
    Return 0
End Function
Function OverScanColorFillPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function OverScanColorFillPaintable__init_1%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    ColorFillPaintable__init_1(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OverScanColorFillPaintable__initFields(this)
    Return 0
    Return 0
End Function
Function OverScanColorFillPaintable__new_1%(p_basicColor%)
    Local this%
    OverScanColorFillPaintable__clinit()
    this = jnew(jcid_OverScanColorFillPaintable, jsize_OverScanColorFillPaintable)
    OverScanColorFillPaintable__init_1(this, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OverScanColorFillPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_setColor_1__hU(l_graphics, OverScanColorFillPaintable__uget_colorP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fillRect_4__hIIII(l_graphics, (0 - jm_getClipX_0(l_graphics)), (0 - jm_getClipY_0(l_graphics)), (jm_getLastWidth_0(OverScanColorFillPaintable__uget_displayInfoSingleton(this)) + ((jm_getClipX_0(l_graphics) * 2))), (jm_getLastHeight_0(OverScanColorFillPaintable__uget_displayInfoSingleton(this)) + ((jm_getClipY_0(l_graphics) * 2))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

