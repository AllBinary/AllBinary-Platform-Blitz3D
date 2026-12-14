; jpackage org.allbinary.animation.image
; jclass AdjustedLeftToRightImageAnimation extends LeftToRightImageAnimation
; jfield AdjustedLeftToRightImageAnimation dx dy
Global AdjustedLeftToRightImageAnimation__sinit% = 0
Function AdjustedLeftToRightImageAnimation__clinit%()
    If (AdjustedLeftToRightImageAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AdjustedLeftToRightImageAnimation__sinit = 1
    LeftToRightImageAnimation__clinit()
    Return 0
    Return 0
End Function
Function AdjustedLeftToRightImageAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdjustedLeftToRightImageAnimation__init_5%(this%, p_image%, p_sequenceArray%, p_dx%, p_dy%, p_animationBehavior%)
    Local l_image%, l_sequenceArray%, l_dx%, l_dy%, l_animationBehavior%
    l_image = p_image
    l_sequenceArray = p_sequenceArray
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehavior = p_animationBehavior
    LeftToRightImageAnimation__init_3(this, l_image, l_sequenceArray, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdjustedLeftToRightImageAnimation__initFields(this)
    jm_init_2__hII(this, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdjustedLeftToRightImageAnimation__new_5%(p_image%, p_sequenceArray%, p_dx%, p_dy%, p_animationBehavior%)
    Local this%
    AdjustedLeftToRightImageAnimation__clinit()
    this = jnew(jcid_AdjustedLeftToRightImageAnimation, jsize_AdjustedLeftToRightImageAnimation)
    AdjustedLeftToRightImageAnimation__init_5(this, p_image, p_sequenceArray, p_dx, p_dy, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdjustedLeftToRightImageAnimation__m_init_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    AdjustedLeftToRightImageAnimation__uset_dx(this, l_dx)
    AdjustedLeftToRightImageAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AdjustedLeftToRightImageAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    LeftToRightImageAnimation__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, (l_x + AdjustedLeftToRightImageAnimation__uget_dx(this)), (l_y + AdjustedLeftToRightImageAnimation__uget_dy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

