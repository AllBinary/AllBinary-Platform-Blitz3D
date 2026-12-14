; jpackage org.allbinary.animation.vector
; jclass RectangleAnimation extends Animation implements ColorCompositeInterface
; jfield RectangleAnimation width height
Global RectangleAnimation__sinit% = 0
Function RectangleAnimation__clinit%()
    If (RectangleAnimation__sinit <> 0) Then
        Return 0
    EndIf
    RectangleAnimation__sinit = 1
    Animation__clinit()
    Return 0
    Return 0
End Function
Function RectangleAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function RectangleAnimation__init_3%(this%, p_width%, p_height%, p_basicColor%)
    Local l_width%, l_height%, l_basicColor%
    l_width = p_width
    l_height = p_height
    l_basicColor = p_basicColor
    Animation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RectangleAnimation__initFields(this)
    RectangleAnimation__uset_width(this, l_width)
    RectangleAnimation__uset_height(this, l_height)
    jm_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RectangleAnimation__new_3%(p_width%, p_height%, p_basicColor%)
    Local this%
    RectangleAnimation__clinit()
    this = jnew(jcid_RectangleAnimation, jsize_RectangleAnimation)
    RectangleAnimation__init_3(this, p_width, p_height, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RectangleAnimation__m_nextFrame_0%(this%)
    Return 0
    Return 0
End Function
Function RectangleAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_setBasicColorP3_3__hOOI(RectangleAnimation__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this), jm_getColor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawRect_4__hIIII(l_graphics, l_x, l_y, RectangleAnimation__uget_width(this), RectangleAnimation__uget_height(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RectangleAnimation__m_setWidth_1__pI%(this%, p_width%)
    Local l_width%
    l_width = p_width
    RectangleAnimation__uset_width(this, l_width)
    Return 0
    Return 0
End Function
Function RectangleAnimation__m_setHeight_1__pI%(this%, p_height%)
    Local l_height%
    l_height = p_height
    RectangleAnimation__uset_height(this, l_height)
    Return 0
    Return 0
End Function
Function RectangleAnimation__m_getBasicColorP_0%(this%)
    Return Animation__m_getBasicColorP_0(this)
    Return 0
    Return 0
End Function
Function RectangleAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Animation__m_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

