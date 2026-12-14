; jpackage org.allbinary.animation.image
; jclass AdjustedImageArrayRotationAnimation extends ImageArrayRotationAnimation
; jfield AdjustedImageArrayRotationAnimation dx dy
Global AdjustedImageArrayRotationAnimation__sinit% = 0
Function AdjustedImageArrayRotationAnimation__clinit%()
    If (AdjustedImageArrayRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AdjustedImageArrayRotationAnimation__sinit = 1
    ImageArrayRotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function AdjustedImageArrayRotationAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdjustedImageArrayRotationAnimation__s_createAdjustedImageArrayRotationAnimationInfo_2__pOO%(p_anyType%, p_animationBehavior%)
    Local l_anyType%, l_animationBehavior%, l_imageRotationAnimationInfo%
    AdjustedImageArrayRotationAnimation__clinit()
    l_anyType = p_anyType
    l_animationBehavior = p_animationBehavior
    l_imageRotationAnimationInfo = l_anyType
    Return AdjustedImageArrayRotationAnimation__new_6(jm_getImageArray_0(l_imageRotationAnimationInfo), jm_getAngleInfoP_0(l_imageRotationAnimationInfo), jm_getTotalAngle_0(l_imageRotationAnimationInfo), jm_getDx_0(l_imageRotationAnimationInfo), jm_getDy_0(l_imageRotationAnimationInfo), l_animationBehavior)
    Return 0
    Return 0
End Function
Function AdjustedImageArrayRotationAnimation__s_createAnimation_4__pAOIO%(p_imageArray%, p_angleInfo%, p_totalAngle%, p_animationBehavior%)
    Local l_imageArray%, l_angleInfo%, l_totalAngle%, l_animationBehavior%
    AdjustedImageArrayRotationAnimation__clinit()
    l_imageArray = p_imageArray
    l_angleInfo = p_angleInfo
    l_totalAngle = p_totalAngle
    l_animationBehavior = p_animationBehavior
    Return AdjustedImageArrayRotationAnimation__new_6(l_imageArray, l_angleInfo, l_totalAngle, (0 - (jishr(jm_getWidth_0(jr_aget(l_imageArray, 0)), 2))), (0 - (jishr(jm_getHeight_0(jr_aget(l_imageArray, 0)), 2))), l_animationBehavior)
    Return 0
    Return 0
End Function
Function AdjustedImageArrayRotationAnimation__init_6%(this%, p_imageArray%, p_angleInfo%, p_totalAngle%, p_dx%, p_dy%, p_animationBehavior%)
    Local l_imageArray%, l_angleInfo%, l_totalAngle%, l_dx%, l_dy%, l_animationBehavior%
    l_imageArray = p_imageArray
    l_angleInfo = p_angleInfo
    l_totalAngle = p_totalAngle
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehavior = p_animationBehavior
    ImageArrayRotationAnimation__init_4(this, l_imageArray, l_angleInfo, l_totalAngle, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdjustedImageArrayRotationAnimation__initFields(this)
    jm_init_2__hII(this, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdjustedImageArrayRotationAnimation__new_6%(p_imageArray%, p_angleInfo%, p_totalAngle%, p_dx%, p_dy%, p_animationBehavior%)
    Local this%
    AdjustedImageArrayRotationAnimation__clinit()
    this = jnew(jcid_AdjustedImageArrayRotationAnimation, jsize_AdjustedImageArrayRotationAnimation)
    AdjustedImageArrayRotationAnimation__init_6(this, p_imageArray, p_angleInfo, p_totalAngle, p_dx, p_dy, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdjustedImageArrayRotationAnimation__m_init_2__pII%(this%, p_dx%, p_dy%)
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
Function AdjustedImageArrayRotationAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    ImageArrayRotationAnimation__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, (l_x + AdjustedImageArrayRotationAnimation__uget_dx(this)), (l_y + AdjustedImageArrayRotationAnimation__uget_dy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdjustedImageArrayRotationAnimation__m_setDx_1__pI%(this%, p_dx%)
    Local l_dx%
    l_dx = p_dx
    AdjustedImageArrayRotationAnimation__uset_dx(this, l_dx)
    Return 0
    Return 0
End Function
Function AdjustedImageArrayRotationAnimation__m_getDx_0%(this%)
    Return AdjustedImageArrayRotationAnimation__uget_dx(this)
    Return 0
    Return 0
End Function
Function AdjustedImageArrayRotationAnimation__m_setDy_1__pI%(this%, p_dy%)
    Local l_dy%
    l_dy = p_dy
    AdjustedImageArrayRotationAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AdjustedImageArrayRotationAnimation__m_getDy_0%(this%)
    Return AdjustedImageArrayRotationAnimation__uget_dy(this)
    Return 0
    Return 0
End Function

