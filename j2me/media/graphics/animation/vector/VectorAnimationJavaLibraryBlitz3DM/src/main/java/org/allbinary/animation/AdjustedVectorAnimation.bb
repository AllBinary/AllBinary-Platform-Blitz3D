; jpackage org.allbinary.animation
; jclass AdjustedVectorAnimation extends VectorAnimation
; jfield AdjustedVectorAnimation dx dy
Global AdjustedVectorAnimation__sinit% = 0
Function AdjustedVectorAnimation__clinit%()
    If (AdjustedVectorAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AdjustedVectorAnimation__sinit = 1
    VectorAnimation__clinit()
    Return 0
    Return 0
End Function
Function AdjustedVectorAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdjustedVectorAnimation__init_5%(this%, p_currentPoints%, p_basicColor%, p_dx%, p_dy%, p_animationBehavior%)
    Local l_currentPoints%, l_basicColor%, l_dx%, l_dy%, l_animationBehavior%
    l_currentPoints = p_currentPoints
    l_basicColor = p_basicColor
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehavior = p_animationBehavior
    VectorAnimation__init_3(this, l_currentPoints, l_basicColor, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdjustedVectorAnimation__initFields(this)
    AdjustedVectorAnimation__uset_dx(this, l_dx)
    AdjustedVectorAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AdjustedVectorAnimation__new_5%(p_currentPoints%, p_basicColor%, p_dx%, p_dy%, p_animationBehavior%)
    Local this%
    AdjustedVectorAnimation__clinit()
    this = jnew(jcid_AdjustedVectorAnimation, jsize_AdjustedVectorAnimation)
    AdjustedVectorAnimation__init_5(this, p_currentPoints, p_basicColor, p_dx, p_dy, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdjustedVectorAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    VectorAnimation__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, (l_x + AdjustedVectorAnimation__uget_dx(this)), (l_y + AdjustedVectorAnimation__uget_dy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

