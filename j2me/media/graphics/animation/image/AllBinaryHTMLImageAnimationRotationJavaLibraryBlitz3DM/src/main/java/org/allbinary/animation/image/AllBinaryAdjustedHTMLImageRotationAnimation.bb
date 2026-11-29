; jpackage org.allbinary.animation.image
; jclass AllBinaryAdjustedHTMLImageRotationAnimation extends AllBinaryHTMLImageRotationAnimation
; jfield AllBinaryAdjustedHTMLImageRotationAnimation dx dy
Global AllBinaryAdjustedHTMLImageRotationAnimation__sinit% = 0
Function AllBinaryAdjustedHTMLImageRotationAnimation__clinit%()
    If (AllBinaryAdjustedHTMLImageRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryAdjustedHTMLImageRotationAnimation__sinit = 1
    AllBinaryHTMLImageRotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedHTMLImageRotationAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedHTMLImageRotationAnimation__init_7%(this%, p_originalImage%, p_image%, p_angleInfo%, p_totalAngle%, p_dx%, p_dy%, p_animationBehavior%)
    Local l_originalImage%, l_image%, l_angleInfo%, l_totalAngle%, l_dx%, l_dy%, l_animationBehavior%
    l_originalImage = p_originalImage
    l_image = p_image
    l_angleInfo = p_angleInfo
    l_totalAngle = p_totalAngle
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehavior = p_animationBehavior
    AllBinaryHTMLImageRotationAnimation__init_5(this, l_originalImage, l_image, l_angleInfo, l_totalAngle, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryAdjustedHTMLImageRotationAnimation__initFields(this)
    jm_init_2__hII(this, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedHTMLImageRotationAnimation__new_7%(p_originalImage%, p_image%, p_angleInfo%, p_totalAngle%, p_dx%, p_dy%, p_animationBehavior%)
    Local this%
    AllBinaryAdjustedHTMLImageRotationAnimation__clinit()
    this = jnew(jcid_AllBinaryAdjustedHTMLImageRotationAnimation, jsize_AllBinaryAdjustedHTMLImageRotationAnimation)
    AllBinaryAdjustedHTMLImageRotationAnimation__init_7(this, p_originalImage, p_image, p_angleInfo, p_totalAngle, p_dx, p_dy, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryAdjustedHTMLImageRotationAnimation__m_init_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    AllBinaryAdjustedHTMLImageRotationAnimation__uset_dx(this, l_dx)
    AllBinaryAdjustedHTMLImageRotationAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedHTMLImageRotationAnimation__m_setDx_1__pI%(this%, p_dx%)
    Local l_dx%
    l_dx = p_dx
    AllBinaryAdjustedHTMLImageRotationAnimation__uset_dx(this, l_dx)
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedHTMLImageRotationAnimation__m_getDx_0%(this%)
    Return AllBinaryAdjustedHTMLImageRotationAnimation__uget_dx(this)
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedHTMLImageRotationAnimation__m_setDy_1__pI%(this%, p_dy%)
    Local l_dy%
    l_dy = p_dy
    AllBinaryAdjustedHTMLImageRotationAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedHTMLImageRotationAnimation__m_getDy_0%(this%)
    Return AllBinaryAdjustedHTMLImageRotationAnimation__uget_dy(this)
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedHTMLImageRotationAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    AllBinaryHTMLImageRotationAnimation__m_paintXY_3__hOII(this, l_graphics, (l_x + AllBinaryAdjustedHTMLImageRotationAnimation__uget_dx(this)), (l_y + AllBinaryAdjustedHTMLImageRotationAnimation__uget_dy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

