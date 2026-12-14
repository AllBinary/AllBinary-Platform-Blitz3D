; jpackage org.allbinary.animation.image
; jclass AdjustedImageAnimation extends ImageAnimation
; jfield AdjustedImageAnimation dx dy
Global AdjustedImageAnimation__sinit% = 0
Function AdjustedImageAnimation__clinit%()
    If (AdjustedImageAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AdjustedImageAnimation__sinit = 1
    ImageAnimation__clinit()
    Return 0
    Return 0
End Function
Function AdjustedImageAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdjustedImageAnimation__init_4%(this%, p_image%, p_dx%, p_dy%, p_animationBehavior%)
    Local l_image%, l_dx%, l_dy%, l_animationBehavior%
    l_image = p_image
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehavior = p_animationBehavior
    ImageAnimation__init_2(this, l_image, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdjustedImageAnimation__initFields(this)
    jm_init_2__hII(this, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdjustedImageAnimation__new_4%(p_image%, p_dx%, p_dy%, p_animationBehavior%)
    Local this%
    AdjustedImageAnimation__clinit()
    this = jnew(jcid_AdjustedImageAnimation, jsize_AdjustedImageAnimation)
    AdjustedImageAnimation__init_4(this, p_image, p_dx, p_dy, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdjustedImageAnimation__m_init_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    jm_setDx_1__hI(this, l_dx)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDy_1__hI(this, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdjustedImageAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    ImageAnimation__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, (l_x + AdjustedImageAnimation__uget_dx(this)), (l_y + AdjustedImageAnimation__uget_dy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdjustedImageAnimation__m_setDx_1__pI%(this%, p_dx%)
    Local l_dx%
    l_dx = p_dx
    AdjustedImageAnimation__uset_dx(this, l_dx)
    Return 0
    Return 0
End Function
Function AdjustedImageAnimation__m_getDx_0%(this%)
    Return AdjustedImageAnimation__uget_dx(this)
    Return 0
    Return 0
End Function
Function AdjustedImageAnimation__m_setDy_1__pI%(this%, p_dy%)
    Local l_dy%
    l_dy = p_dy
    AdjustedImageAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AdjustedImageAnimation__m_getDy_0%(this%)
    Return AdjustedImageAnimation__uget_dy(this)
    Return 0
    Return 0
End Function

