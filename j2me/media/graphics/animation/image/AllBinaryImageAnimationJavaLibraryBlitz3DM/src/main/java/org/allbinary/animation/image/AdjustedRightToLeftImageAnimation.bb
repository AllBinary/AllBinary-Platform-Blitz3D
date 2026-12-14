; jpackage org.allbinary.animation.image
; jclass AdjustedRightToLeftImageAnimation extends RightToLeftImageAnimation
; jfield AdjustedRightToLeftImageAnimation dx dy
Global AdjustedRightToLeftImageAnimation__sinit% = 0
Function AdjustedRightToLeftImageAnimation__clinit%()
    If (AdjustedRightToLeftImageAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AdjustedRightToLeftImageAnimation__sinit = 1
    RightToLeftImageAnimation__clinit()
    Return 0
    Return 0
End Function
Function AdjustedRightToLeftImageAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdjustedRightToLeftImageAnimation__init_4%(this%, p_image%, p_dx%, p_dy%, p_animationBehavior%)
    Local l_image%, l_dx%, l_dy%, l_animationBehavior%
    l_image = p_image
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehavior = p_animationBehavior
    RightToLeftImageAnimation__init_2(this, l_image, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdjustedRightToLeftImageAnimation__initFields(this)
    jm_init_2__hII(this, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdjustedRightToLeftImageAnimation__new_4%(p_image%, p_dx%, p_dy%, p_animationBehavior%)
    Local this%
    AdjustedRightToLeftImageAnimation__clinit()
    this = jnew(jcid_AdjustedRightToLeftImageAnimation, jsize_AdjustedRightToLeftImageAnimation)
    AdjustedRightToLeftImageAnimation__init_4(this, p_image, p_dx, p_dy, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdjustedRightToLeftImageAnimation__m_init_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    AdjustedRightToLeftImageAnimation__uset_dx(this, l_dx)
    AdjustedRightToLeftImageAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AdjustedRightToLeftImageAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    RightToLeftImageAnimation__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, (l_x + AdjustedRightToLeftImageAnimation__uget_dx(this)), (l_y + AdjustedRightToLeftImageAnimation__uget_dy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

