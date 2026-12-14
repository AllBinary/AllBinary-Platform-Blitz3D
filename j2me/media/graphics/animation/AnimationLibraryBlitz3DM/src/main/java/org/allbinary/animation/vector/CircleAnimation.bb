; jpackage org.allbinary.animation.vector
; jclass CircleAnimation extends Animation implements ColorCompositeInterface
; jfield CircleAnimation TOTAL_ANGLE width height
Global CircleAnimation__sinit% = 0
Function CircleAnimation__clinit%()
    If (CircleAnimation__sinit <> 0) Then
        Return 0
    EndIf
    CircleAnimation__sinit = 1
    Animation__clinit()
    Return 0
    Return 0
End Function
Function CircleAnimation__initFields%(this%)
    CircleAnimation__uset_TOTAL_ANGLE(this, jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CircleAnimation__init_3%(this%, p_width%, p_height%, p_basicColor%)
    Local l_width%, l_height%, l_basicColor%
    l_width = p_width
    l_height = p_height
    l_basicColor = p_basicColor
    Animation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CircleAnimation__initFields(this)
    CircleAnimation__uset_width(this, l_width)
    CircleAnimation__uset_height(this, l_height)
    jm_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CircleAnimation__new_3%(p_width%, p_height%, p_basicColor%)
    Local this%
    CircleAnimation__clinit()
    this = jnew(jcid_CircleAnimation, jsize_CircleAnimation)
    CircleAnimation__init_3(this, p_width, p_height, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CircleAnimation__m_nextFrame_0%(this%)
    Return 0
    Return 0
End Function
Function CircleAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_setBasicColorP3_3__hOOI(CircleAnimation__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this), jm_getColor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawArc_6__hIIIIII(l_graphics, l_x, l_y, CircleAnimation__uget_width(this), CircleAnimation__uget_height(this), 0, CircleAnimation__uget_TOTAL_ANGLE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CircleAnimation__m_getBasicColorP_0%(this%)
    Return Animation__m_getBasicColorP_0(this)
    Return 0
    Return 0
End Function
Function CircleAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Animation__m_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

