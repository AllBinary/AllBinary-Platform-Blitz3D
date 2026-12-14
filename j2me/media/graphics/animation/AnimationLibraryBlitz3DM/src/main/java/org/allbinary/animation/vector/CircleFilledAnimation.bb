; jpackage org.allbinary.animation.vector
; jclass CircleFilledAnimation extends Animation implements ColorCompositeInterface
; jfield CircleFilledAnimation width height
Global CircleFilledAnimation__sinit% = 0
Function CircleFilledAnimation__clinit%()
    If (CircleFilledAnimation__sinit <> 0) Then
        Return 0
    EndIf
    CircleFilledAnimation__sinit = 1
    Animation__clinit()
    Return 0
    Return 0
End Function
Function CircleFilledAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function CircleFilledAnimation__init_3%(this%, p_width%, p_height%, p_basicColor%)
    Local l_width%, l_height%, l_basicColor%
    l_width = p_width
    l_height = p_height
    l_basicColor = p_basicColor
    Animation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CircleFilledAnimation__initFields(this)
    CircleFilledAnimation__uset_width(this, l_width)
    CircleFilledAnimation__uset_height(this, l_height)
    jm_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CircleFilledAnimation__new_3%(p_width%, p_height%, p_basicColor%)
    Local this%
    CircleFilledAnimation__clinit()
    this = jnew(jcid_CircleFilledAnimation, jsize_CircleFilledAnimation)
    CircleFilledAnimation__init_3(this, p_width, p_height, p_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CircleFilledAnimation__m_nextFrame_0%(this%)
    Return 0
    Return 0
End Function
Function CircleFilledAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_setBasicColorP3_3__hOOI(CircleFilledAnimation__uget_basicSetColorUtil(this), l_graphics, jm_getBasicColorP_0(this), jm_getColor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fillRect_4__hIIII(l_graphics, l_x, l_y, CircleFilledAnimation__uget_width(this), CircleFilledAnimation__uget_height(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CircleFilledAnimation__m_getBasicColorP_0%(this%)
    Return Animation__m_getBasicColorP_0(this)
    Return 0
    Return 0
End Function
Function CircleFilledAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Animation__m_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

