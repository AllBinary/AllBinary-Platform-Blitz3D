; jpackage org.allbinary.game.paint
; jclass ColorFillBasePaintable extends Paintable implements ColorCompositeInterface
; jfield ColorFillBasePaintable basicColor colorP
Global ColorFillBasePaintable__sinit% = 0
Function ColorFillBasePaintable__clinit%()
    If (ColorFillBasePaintable__sinit <> 0) Then
        Return 0
    EndIf
    ColorFillBasePaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function ColorFillBasePaintable__initFields%(this%)
    ColorFillBasePaintable__uset_basicColor(this, jgetf_WHITE(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorFillBasePaintable__init_1%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorFillBasePaintable__initFields(this)
    jm_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorFillBasePaintable__new_1%(p_basicColor%)
    Local this%
    ColorFillBasePaintable__clinit()
    this = jnew(jcid_ColorFillBasePaintable, jsize_ColorFillBasePaintable)
    ColorFillBasePaintable__init_1(this, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorFillBasePaintable__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    ColorFillBasePaintable__uset_basicColor(this, l_basicColor)
    jm_setColor_1__hI(this, jm_intValue_0(jm_getBasicColorP_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorFillBasePaintable__m_getBasicColorP_0%(this%)
    Return ColorFillBasePaintable__uget_basicColor(this)
    Return 0
    Return 0
End Function
Function ColorFillBasePaintable__m_getColor_0%(this%)
    Return ColorFillBasePaintable__uget_colorP(this)
    Return 0
    Return 0
End Function
Function ColorFillBasePaintable__m_setColor_1__pI%(this%, p_color%)
    Local l_color%
    l_color = p_color
    ColorFillBasePaintable__uset_colorP(this, l_color)
    Return 0
    Return 0
End Function
Function ColorFillBasePaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function

