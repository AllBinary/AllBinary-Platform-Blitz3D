; jpackage org.allbinary.animation.image
; jclass ImageBaseRotationAnimation extends RotationAnimation
; jfield ImageBaseRotationAnimation image anchor
Global ImageBaseRotationAnimation__sinit% = 0
Function ImageBaseRotationAnimation__clinit%()
    If (ImageBaseRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    ImageBaseRotationAnimation__sinit = 1
    RotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function ImageBaseRotationAnimation__initFields%(this%)
    ImageBaseRotationAnimation__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageBaseRotationAnimation__init_4%(this%, p_image%, p_angleInfo%, p_totalAngle%, p_animationBehavior%)
    Local l_image%, l_angleInfo%, l_totalAngle%, l_animationBehavior%
    l_image = p_image
    l_angleInfo = p_angleInfo
    l_totalAngle = p_totalAngle
    l_animationBehavior = p_animationBehavior
    RotationAnimation__init_3(this, l_angleInfo, CircularIndexUtil__s_createInstance_1__hI(jidiv(l_totalAngle, jm_getAngleIncrement_0(jm_getAngleIncrementInfo_0(l_angleInfo)))), l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageBaseRotationAnimation__initFields(this)
    ImageBaseRotationAnimation__uset_image(this, l_image)
    Return 0
    Return 0
End Function
Function ImageBaseRotationAnimation__new_4%(p_image%, p_angleInfo%, p_totalAngle%, p_animationBehavior%)
    Local this%
    ImageBaseRotationAnimation__clinit()
    this = jnew(jcid_ImageBaseRotationAnimation, jsize_ImageBaseRotationAnimation)
    ImageBaseRotationAnimation__init_4(this, p_image, p_angleInfo, p_totalAngle, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageBaseRotationAnimation__m_getAnimationSize_0%(this%)
    Return jm_getSize_0(this)
    Return 0
    Return 0
End Function
Function ImageBaseRotationAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    Return 0
    Return 0
End Function
Function ImageBaseRotationAnimation__m_getSequence_0%(this%)
    Return PrimitiveIntUtil__s_getArrayInstance_0()
    Return 0
    Return 0
End Function
Function ImageBaseRotationAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_drawImage_4__hOIII(l_graphics, ImageBaseRotationAnimation__uget_image(this), l_x, l_y, ImageBaseRotationAnimation__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageBaseRotationAnimation__m_getImage_0%(this%)
    Return ImageBaseRotationAnimation__uget_image(this)
    Return 0
    Return 0
End Function
Function ImageBaseRotationAnimation__m_getWidth_0%(this%)
    Return jm_getWidth_0(ImageBaseRotationAnimation__uget_image(this))
    Return 0
    Return 0
End Function
Function ImageBaseRotationAnimation__m_getHeight_0%(this%)
    Return jm_getHeight_0(ImageBaseRotationAnimation__uget_image(this))
    Return 0
    Return 0
End Function
Function ImageBaseRotationAnimation__m_close_0%(this%)
    jm_disposeImage_1__hO(DisposalUtil__s_getInstance_0(), ImageBaseRotationAnimation__uget_image(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageBaseRotationAnimation__m_finalize_0%(this%)
    jm_disposeImage_1__hO(DisposalUtil__s_getInstance_0(), ImageBaseRotationAnimation__uget_image(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

