; jpackage org.allbinary.animation.vector
; jclass RectangleFilledAdjustedAnimation extends RectangleFilledAnimation implements ColorCompositeInterface
; jfield RectangleFilledAdjustedAnimation offsetX offsetY
Global RectangleFilledAdjustedAnimation__sinit% = 0
Function RectangleFilledAdjustedAnimation__clinit%()
    If (RectangleFilledAdjustedAnimation__sinit <> 0) Then
        Return 0
    EndIf
    RectangleFilledAdjustedAnimation__sinit = 1
    RectangleFilledAnimation__clinit()
    Return 0
    Return 0
End Function
Function RectangleFilledAdjustedAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function RectangleFilledAdjustedAnimation__init_5%(this%, p_width%, p_height%, p_offsetX%, p_offsetY%, p_basicColor%)
    Local l_width%, l_height%, l_offsetX%, l_offsetY%, l_basicColor%
    l_width = p_width
    l_height = p_height
    l_offsetX = p_offsetX
    l_offsetY = p_offsetY
    l_basicColor = p_basicColor
    RectangleFilledAnimation__init_3(this, l_width, l_height, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RectangleFilledAdjustedAnimation__initFields(this)
    RectangleFilledAdjustedAnimation__uset_offsetX(this, l_offsetX)
    RectangleFilledAdjustedAnimation__uset_offsetY(this, l_offsetY)
    jm_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RectangleFilledAdjustedAnimation__new_5%(p_width%, p_height%, p_offsetX%, p_offsetY%, p_basicColor%)
    Local this%
    RectangleFilledAdjustedAnimation__clinit()
    this = jnew(jcid_RectangleFilledAdjustedAnimation, jsize_RectangleFilledAdjustedAnimation)
    RectangleFilledAdjustedAnimation__init_5(this, p_width, p_height, p_offsetX, p_offsetY, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RectangleFilledAdjustedAnimation__m_nextFrame_0%(this%)
    Return 0
    Return 0
End Function
Function RectangleFilledAdjustedAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_setBasicColorP3_3__hOOI(RectangleFilledAdjustedAnimation__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this), jm_getColor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RectangleFilledAnimation__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, (l_x + RectangleFilledAdjustedAnimation__uget_offsetX(this)), (l_y + RectangleFilledAdjustedAnimation__uget_offsetY(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RectangleFilledAdjustedAnimation__m_setOffsetX_1__pI%(this%, p_offsetX%)
    Local l_offsetX%
    l_offsetX = p_offsetX
    RectangleFilledAdjustedAnimation__uset_offsetX(this, l_offsetX)
    Return 0
    Return 0
End Function
Function RectangleFilledAdjustedAnimation__m_setOffsetY_1__pI%(this%, p_offsetY%)
    Local l_offsetY%
    l_offsetY = p_offsetY
    RectangleFilledAdjustedAnimation__uset_offsetY(this, l_offsetY)
    Return 0
    Return 0
End Function
Function RectangleFilledAdjustedAnimation__m_getBasicColorP_0%(this%)
    Return RectangleFilledAnimation__m_getBasicColorP_0(this)
    Return 0
    Return 0
End Function
Function RectangleFilledAdjustedAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    RectangleFilledAnimation__m_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

