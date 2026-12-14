; jpackage org.allbinary.animation
; jclass ColorLessVectorAnimation extends VectorAnimation
Global ColorLessVectorAnimation__sinit% = 0
Function ColorLessVectorAnimation__clinit%()
    If (ColorLessVectorAnimation__sinit <> 0) Then
        Return 0
    EndIf
    ColorLessVectorAnimation__sinit = 1
    VectorAnimation__clinit()
    Return 0
    Return 0
End Function
Function ColorLessVectorAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorLessVectorAnimation__init_2%(this%, p_currentPoints%, p_animationBehavior%)
    Local l_currentPoints%, l_animationBehavior%
    l_currentPoints = p_currentPoints
    l_animationBehavior = p_animationBehavior
    VectorAnimation__init_3(this, l_currentPoints, jgetf_WHITE(BasicColorFactory__s_getInstance_0()), l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorLessVectorAnimation__initFields(this)
    Return 0
    Return 0
End Function
Function ColorLessVectorAnimation__new_2%(p_currentPoints%, p_animationBehavior%)
    Local this%
    ColorLessVectorAnimation__clinit()
    this = jnew(jcid_ColorLessVectorAnimation, jsize_ColorLessVectorAnimation)
    ColorLessVectorAnimation__init_2(this, p_currentPoints, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorLessVectorAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_paintVectors_3__hOII__xGraphics_int_int(this, l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

