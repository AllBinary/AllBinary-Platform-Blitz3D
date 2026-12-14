; jpackage org.allbinary.animation.image
; jclass AdjustedImageArrayAnimation extends ImageArrayAnimation
; jfield AdjustedImageArrayAnimation dx dy
Global AdjustedImageArrayAnimation__sinit% = 0
Function AdjustedImageArrayAnimation__clinit%()
    If (AdjustedImageArrayAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AdjustedImageArrayAnimation__sinit = 1
    ImageArrayAnimation__clinit()
    Return 0
    Return 0
End Function
Function AdjustedImageArrayAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdjustedImageArrayAnimation__init_4%(this%, p_imageArray%, p_dx%, p_dy%, p_animationBehavior%)
    Local l_imageArray%, l_dx%, l_dy%, l_animationBehavior%
    l_imageArray = p_imageArray
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehavior = p_animationBehavior
    ImageArrayAnimation__init_2(this, l_imageArray, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdjustedImageArrayAnimation__initFields(this)
    jm_init_2__hII(this, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdjustedImageArrayAnimation__new_4%(p_imageArray%, p_dx%, p_dy%, p_animationBehavior%)
    Local this%
    AdjustedImageArrayAnimation__clinit()
    this = jnew(jcid_AdjustedImageArrayAnimation, jsize_AdjustedImageArrayAnimation)
    AdjustedImageArrayAnimation__init_4(this, p_imageArray, p_dx, p_dy, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdjustedImageArrayAnimation__m_init_2__pII%(this%, p_dx%, p_dy%)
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
Function AdjustedImageArrayAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    ImageArrayAnimation__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, (l_x + AdjustedImageArrayAnimation__uget_dx(this)), (l_y + AdjustedImageArrayAnimation__uget_dy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdjustedImageArrayAnimation__m_setDx_1__pI%(this%, p_dx%)
    Local l_dx%
    l_dx = p_dx
    AdjustedImageArrayAnimation__uset_dx(this, l_dx)
    Return 0
    Return 0
End Function
Function AdjustedImageArrayAnimation__m_getDx_0%(this%)
    Return AdjustedImageArrayAnimation__uget_dx(this)
    Return 0
    Return 0
End Function
Function AdjustedImageArrayAnimation__m_setDy_1__pI%(this%, p_dy%)
    Local l_dy%
    l_dy = p_dy
    AdjustedImageArrayAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AdjustedImageArrayAnimation__m_getDy_0%(this%)
    Return AdjustedImageArrayAnimation__uget_dy(this)
    Return 0
    Return 0
End Function

