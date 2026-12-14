; jpackage org.allbinary.animation.image
; jclass AdjustedImageBaseRotationAnimation extends ImageBaseRotationAnimation
; jfield AdjustedImageBaseRotationAnimation dx dy
Global AdjustedImageBaseRotationAnimation__sinit% = 0
Function AdjustedImageBaseRotationAnimation__clinit%()
    If (AdjustedImageBaseRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AdjustedImageBaseRotationAnimation__sinit = 1
    ImageBaseRotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function AdjustedImageBaseRotationAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdjustedImageBaseRotationAnimation__init_6%(this%, p_image%, p_angleInfo%, p_totalAngle%, p_dx%, p_dy%, p_animationBehavior%)
    Local l_image%, l_angleInfo%, l_totalAngle%, l_dx%, l_dy%, l_animationBehavior%
    l_image = p_image
    l_angleInfo = p_angleInfo
    l_totalAngle = p_totalAngle
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehavior = p_animationBehavior
    ImageBaseRotationAnimation__init_4(this, l_image, l_angleInfo, l_totalAngle, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdjustedImageBaseRotationAnimation__initFields(this)
    jm_init_2__hII(this, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdjustedImageBaseRotationAnimation__new_6%(p_image%, p_angleInfo%, p_totalAngle%, p_dx%, p_dy%, p_animationBehavior%)
    Local this%
    AdjustedImageBaseRotationAnimation__clinit()
    this = jnew(jcid_AdjustedImageBaseRotationAnimation, jsize_AdjustedImageBaseRotationAnimation)
    AdjustedImageBaseRotationAnimation__init_6(this, p_image, p_angleInfo, p_totalAngle, p_dx, p_dy, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdjustedImageBaseRotationAnimation__m_init_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    AdjustedImageBaseRotationAnimation__uset_dx(this, l_dx)
    AdjustedImageBaseRotationAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AdjustedImageBaseRotationAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    ImageBaseRotationAnimation__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, (l_x + AdjustedImageBaseRotationAnimation__uget_dx(this)), (l_y + AdjustedImageBaseRotationAnimation__uget_dy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

