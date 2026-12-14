; jpackage org.allbinary.animation.image.sprite
; jclass HackRotationSpriteIndexedAnimation extends RotationAnimation
; jfield HackRotationSpriteIndexedAnimation sprite image
Global HackRotationSpriteIndexedAnimation__sinit% = 0
Function HackRotationSpriteIndexedAnimation__clinit%()
    If (HackRotationSpriteIndexedAnimation__sinit <> 0) Then
        Return 0
    EndIf
    HackRotationSpriteIndexedAnimation__sinit = 1
    RotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function HackRotationSpriteIndexedAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function HackRotationSpriteIndexedAnimation__init_4%(this%, p_sprite%, p_image%, p_angleInfo%, p_animationBehavior%)
    Local l_sprite%, l_image%, l_angleInfo%, l_animationBehavior%
    l_sprite = p_sprite
    l_image = p_image
    l_angleInfo = p_angleInfo
    l_animationBehavior = p_animationBehavior
    RotationAnimation__init_3(this, l_angleInfo, CircularIndexUtil__s_createInstance_1__hI(jidiv(360, jm_getAngleIncrement_0(jm_getAngleIncrementInfo_0(l_angleInfo)))), l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HackRotationSpriteIndexedAnimation__initFields(this)
    HackRotationSpriteIndexedAnimation__uset_sprite(this, l_sprite)
    HackRotationSpriteIndexedAnimation__uset_image(this, l_image)
    Return 0
    Return 0
End Function
Function HackRotationSpriteIndexedAnimation__new_4%(p_sprite%, p_image%, p_angleInfo%, p_animationBehavior%)
    Local this%
    HackRotationSpriteIndexedAnimation__clinit()
    this = jnew(jcid_HackRotationSpriteIndexedAnimation, jsize_HackRotationSpriteIndexedAnimation)
    HackRotationSpriteIndexedAnimation__init_4(this, p_sprite, p_image, p_angleInfo, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HackRotationSpriteIndexedAnimation__m_getAnimationSize_0%(this%)
    Return jm_getSize_0(this)
    Return 0
    Return 0
End Function
Function HackRotationSpriteIndexedAnimation__m_paintFrame_4__pOIII%(this%, p_g%, p_frame%, p_x%, p_y%)
    Local l_g%, l_frame%, l_x%, l_y%
    l_g = p_g
    l_frame = p_frame
    l_x = p_x
    l_y = p_y
    jm_setFrame_1__hI(this, l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOII__xGraphics_int_int(this, l_g, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HackRotationSpriteIndexedAnimation__m_paintXY_3__pOII%(this%, p_g%, p_x%, p_y%)
    Local l_g%, l_x%, l_y%
    l_g = p_g
    l_x = p_x
    l_y = p_y
    jm_setPosition_2__hII(HackRotationSpriteIndexedAnimation__uget_sprite(this), l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(this, l_g)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HackRotationSpriteIndexedAnimation__m_paint_1__pO%(this%, p_g%)
    Local l_g%
    l_g = p_g
    jm_paint_1__hO__xGraphics(HackRotationSpriteIndexedAnimation__uget_sprite(this), l_g)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HackRotationSpriteIndexedAnimation__m_nextRotation_0%(this%)
    jm_nextFrame_0(HackRotationSpriteIndexedAnimation__uget_sprite(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HackRotationSpriteIndexedAnimation__m_previousRotation_0%(this%)
    jm_prevFrame_0(HackRotationSpriteIndexedAnimation__uget_sprite(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HackRotationSpriteIndexedAnimation__m_getSize_0%(this%)
    Return jm_getRawFrameCount_0(HackRotationSpriteIndexedAnimation__uget_sprite(this))
    Return 0
    Return 0
End Function
Function HackRotationSpriteIndexedAnimation__m_setFrame_1__pI%(this%, p_frame%)
    Local l_frame%
    l_frame = p_frame
    jm_setFrame_1__hI(HackRotationSpriteIndexedAnimation__uget_sprite(this), l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HackRotationSpriteIndexedAnimation__m_getFrame_0%(this%)
    Return jm_getFrame_0(HackRotationSpriteIndexedAnimation__uget_sprite(this))
    Return 0
    Return 0
End Function
Function HackRotationSpriteIndexedAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    Return 0
    Return 0
End Function
Function HackRotationSpriteIndexedAnimation__m_getSequence_0%(this%)
    Return PrimitiveIntUtil__s_getArrayInstance_0()
    Return 0
    Return 0
End Function

