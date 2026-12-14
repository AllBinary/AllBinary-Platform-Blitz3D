; jpackage org.allbinary.animation.vector
; jclass RectangleAdjustedAnimation extends Animation implements ColorCompositeInterface
; jfield RectangleAdjustedAnimation width height offsetX offsetY
Global RectangleAdjustedAnimation__sinit% = 0
Function RectangleAdjustedAnimation__clinit%()
    If (RectangleAdjustedAnimation__sinit <> 0) Then
        Return 0
    EndIf
    RectangleAdjustedAnimation__sinit = 1
    Animation__clinit()
    Return 0
    Return 0
End Function
Function RectangleAdjustedAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function RectangleAdjustedAnimation__init_5%(this%, p_width%, p_height%, p_offsetX%, p_offsetY%, p_basicColor%)
    Local l_width%, l_height%, l_offsetX%, l_offsetY%, l_basicColor%
    l_width = p_width
    l_height = p_height
    l_offsetX = p_offsetX
    l_offsetY = p_offsetY
    l_basicColor = p_basicColor
    Animation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RectangleAdjustedAnimation__initFields(this)
    RectangleAdjustedAnimation__uset_width(this, l_width)
    RectangleAdjustedAnimation__uset_height(this, l_height)
    RectangleAdjustedAnimation__uset_offsetX(this, l_offsetX)
    RectangleAdjustedAnimation__uset_offsetY(this, l_offsetY)
    jm_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RectangleAdjustedAnimation__new_5%(p_width%, p_height%, p_offsetX%, p_offsetY%, p_basicColor%)
    Local this%
    RectangleAdjustedAnimation__clinit()
    this = jnew(jcid_RectangleAdjustedAnimation, jsize_RectangleAdjustedAnimation)
    RectangleAdjustedAnimation__init_5(this, p_width, p_height, p_offsetX, p_offsetY, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RectangleAdjustedAnimation__m_nextFrame_0%(this%)
    Return 0
    Return 0
End Function
Function RectangleAdjustedAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_setBasicColorP3_3__hOOI(RectangleAdjustedAnimation__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this), jm_getColor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawRect_4__hIIII(l_graphics, (l_x + RectangleAdjustedAnimation__uget_offsetX(this)), (l_y + RectangleAdjustedAnimation__uget_offsetY(this)), RectangleAdjustedAnimation__uget_width(this), RectangleAdjustedAnimation__uget_height(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RectangleAdjustedAnimation__m_setWidth_1__pI%(this%, p_width%)
    Local l_width%
    l_width = p_width
    RectangleAdjustedAnimation__uset_width(this, l_width)
    Return 0
    Return 0
End Function
Function RectangleAdjustedAnimation__m_setHeight_1__pI%(this%, p_height%)
    Local l_height%
    l_height = p_height
    RectangleAdjustedAnimation__uset_height(this, l_height)
    Return 0
    Return 0
End Function
Function RectangleAdjustedAnimation__m_setOffsetX_1__pI%(this%, p_offsetX%)
    Local l_offsetX%
    l_offsetX = p_offsetX
    RectangleAdjustedAnimation__uset_offsetX(this, l_offsetX)
    Return 0
    Return 0
End Function
Function RectangleAdjustedAnimation__m_setOffsetY_1__pI%(this%, p_offsetY%)
    Local l_offsetY%
    l_offsetY = p_offsetY
    RectangleAdjustedAnimation__uset_offsetY(this, l_offsetY)
    Return 0
    Return 0
End Function
Function RectangleAdjustedAnimation__m_getBasicColorP_0%(this%)
    Return Animation__m_getBasicColorP_0(this)
    Return 0
    Return 0
End Function
Function RectangleAdjustedAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Animation__m_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

