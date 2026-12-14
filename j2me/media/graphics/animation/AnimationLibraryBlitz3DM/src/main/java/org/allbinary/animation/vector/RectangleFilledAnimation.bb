; jpackage org.allbinary.animation.vector
; jclass RectangleFilledAnimation extends Animation implements ColorCompositeInterface
; jfield RectangleFilledAnimation widthP heightP
Global RectangleFilledAnimation__sinit% = 0
Function RectangleFilledAnimation__clinit%()
    If (RectangleFilledAnimation__sinit <> 0) Then
        Return 0
    EndIf
    RectangleFilledAnimation__sinit = 1
    Animation__clinit()
    Return 0
    Return 0
End Function
Function RectangleFilledAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function RectangleFilledAnimation__init_3%(this%, p_width%, p_height%, p_basicColor%)
    Local l_width%, l_height%, l_basicColor%
    l_width = p_width
    l_height = p_height
    l_basicColor = p_basicColor
    Animation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RectangleFilledAnimation__initFields(this)
    RectangleFilledAnimation__uset_widthP(this, l_width)
    RectangleFilledAnimation__uset_heightP(this, l_height)
    jm_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RectangleFilledAnimation__new_3%(p_width%, p_height%, p_basicColor%)
    Local this%
    RectangleFilledAnimation__clinit()
    this = jnew(jcid_RectangleFilledAnimation, jsize_RectangleFilledAnimation)
    RectangleFilledAnimation__init_3(this, p_width, p_height, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RectangleFilledAnimation__m_nextFrame_0%(this%)
    Return 0
    Return 0
End Function
Function RectangleFilledAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_setBasicColorP3_3__hOOI(RectangleFilledAnimation__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this), jm_getColor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fillRect_4__hIIII(l_graphics, l_x, l_y, RectangleFilledAnimation__uget_widthP(this), RectangleFilledAnimation__uget_heightP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RectangleFilledAnimation__m_setWidth_1__pI%(this%, p_width%)
    Local l_width%
    l_width = p_width
    RectangleFilledAnimation__uset_widthP(this, l_width)
    Return 0
    Return 0
End Function
Function RectangleFilledAnimation__m_setHeight_1__pI%(this%, p_height%)
    Local l_height%
    l_height = p_height
    RectangleFilledAnimation__uset_heightP(this, l_height)
    Return 0
    Return 0
End Function
Function RectangleFilledAnimation__m_getBasicColorP_0%(this%)
    Return Animation__m_getBasicColorP_0(this)
    Return 0
    Return 0
End Function
Function RectangleFilledAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Animation__m_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

