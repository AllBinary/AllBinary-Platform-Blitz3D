; jpackage org.allbinary.animation.text
; jclass AdjustCustomTextAnimation extends CustomTextAnimation
; jfield AdjustCustomTextAnimation dx dy
Global AdjustCustomTextAnimation__sinit% = 0
Function AdjustCustomTextAnimation__clinit%()
    If (AdjustCustomTextAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AdjustCustomTextAnimation__sinit = 1
    CustomTextAnimation__clinit()
    Return 0
    Return 0
End Function
Function AdjustCustomTextAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdjustCustomTextAnimation__init_5%(this%, p_text%, p_fontSize%, p_dx%, p_dy%, p_animationBehavior%)
    Local l_text%, l_fontSize%, l_dx%, l_dy%, l_animationBehavior%
    l_text = p_text
    l_fontSize = p_fontSize
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehavior = p_animationBehavior
    CustomTextAnimation__init_3(this, l_text, l_fontSize, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdjustCustomTextAnimation__initFields(this)
    AdjustCustomTextAnimation__uset_dx(this, l_dx)
    AdjustCustomTextAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AdjustCustomTextAnimation__new_5%(p_text%, p_fontSize%, p_dx%, p_dy%, p_animationBehavior%)
    Local this%
    AdjustCustomTextAnimation__clinit()
    this = jnew(jcid_AdjustCustomTextAnimation, jsize_AdjustCustomTextAnimation)
    AdjustCustomTextAnimation__init_5(this, p_text, p_fontSize, p_dx, p_dy, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdjustCustomTextAnimation__m_getDx_0%(this%)
    Return AdjustCustomTextAnimation__uget_dx(this)
    Return 0
    Return 0
End Function
Function AdjustCustomTextAnimation__m_setDx_1__pI%(this%, p_dx%)
    Local l_dx%
    l_dx = p_dx
    AdjustCustomTextAnimation__uset_dx(this, l_dx)
    Return 0
    Return 0
End Function
Function AdjustCustomTextAnimation__m_getDy_0%(this%)
    Return AdjustCustomTextAnimation__uget_dy(this)
    Return 0
    Return 0
End Function
Function AdjustCustomTextAnimation__m_setDy_1__pI%(this%, p_dy%)
    Local l_dy%
    l_dy = p_dy
    AdjustCustomTextAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AdjustCustomTextAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    CustomTextAnimation__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, (l_x + AdjustCustomTextAnimation__uget_dx(this)), (l_y + AdjustCustomTextAnimation__uget_dy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

