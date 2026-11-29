; jpackage org.allbinary.animation.image
; jclass AllBinaryAdjustedAndroidImageRotationAnimation extends AllBinaryFlickerAndroidImageRotationAnimation
; jfield AllBinaryAdjustedAndroidImageRotationAnimation dx dy
Global AllBinaryAdjustedAndroidImageRotationAnimation__sinit% = 0
Function AllBinaryAdjustedAndroidImageRotationAnimation__clinit%()
    If (AllBinaryAdjustedAndroidImageRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryAdjustedAndroidImageRotationAnimation__sinit = 1
    AllBinaryFlickerAndroidImageRotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedAndroidImageRotationAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedAndroidImageRotationAnimation__init_7%(this%, p_originalImage%, p_image%, p_angleInfo%, p_totalAngle%, p_dx%, p_dy%, p_animationBehavior%)
    Local l_originalImage%, l_image%, l_angleInfo%, l_totalAngle%, l_dx%, l_dy%, l_animationBehavior%
    l_originalImage = p_originalImage
    l_image = p_image
    l_angleInfo = p_angleInfo
    l_totalAngle = p_totalAngle
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehavior = p_animationBehavior
    AllBinaryFlickerAndroidImageRotationAnimation__init_5(this, l_originalImage, l_image, l_angleInfo, l_totalAngle, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryAdjustedAndroidImageRotationAnimation__initFields(this)
    jm_init_2__hII(this, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedAndroidImageRotationAnimation__new_7%(p_originalImage%, p_image%, p_angleInfo%, p_totalAngle%, p_dx%, p_dy%, p_animationBehavior%)
    Local this%
    AllBinaryAdjustedAndroidImageRotationAnimation__clinit()
    this = jnew(jcid_AllBinaryAdjustedAndroidImageRotationAnimation, jsize_AllBinaryAdjustedAndroidImageRotationAnimation)
    AllBinaryAdjustedAndroidImageRotationAnimation__init_7(this, p_originalImage, p_image, p_angleInfo, p_totalAngle, p_dx, p_dy, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryAdjustedAndroidImageRotationAnimation__m_init_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    AllBinaryAdjustedAndroidImageRotationAnimation__uset_dx(this, l_dx)
    AllBinaryAdjustedAndroidImageRotationAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedAndroidImageRotationAnimation__m_setDx_1__pI%(this%, p_dx%)
    Local l_dx%
    l_dx = p_dx
    AllBinaryAdjustedAndroidImageRotationAnimation__uset_dx(this, l_dx)
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedAndroidImageRotationAnimation__m_getDx_0%(this%)
    Return AllBinaryAdjustedAndroidImageRotationAnimation__uget_dx(this)
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedAndroidImageRotationAnimation__m_setDy_1__pI%(this%, p_dy%)
    Local l_dy%
    l_dy = p_dy
    AllBinaryAdjustedAndroidImageRotationAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedAndroidImageRotationAnimation__m_getDy_0%(this%)
    Return AllBinaryAdjustedAndroidImageRotationAnimation__uget_dy(this)
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedAndroidImageRotationAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    AllBinaryFlickerAndroidImageRotationAnimation__m_paintXY_3__hOII(this, l_graphics, (l_x + AllBinaryAdjustedAndroidImageRotationAnimation__uget_dx(this)), (l_y + AllBinaryAdjustedAndroidImageRotationAnimation__uget_dy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

