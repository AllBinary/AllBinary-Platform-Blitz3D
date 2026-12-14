; jpackage org.allbinary.animation.image.sprite
; jclass AllBinarySpriteRotationAnimation extends HackRotationSpriteIndexedAnimation
Global AllBinarySpriteRotationAnimation__sinit% = 0
Function AllBinarySpriteRotationAnimation__clinit%()
    If (AllBinarySpriteRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AllBinarySpriteRotationAnimation__sinit = 1
    HackRotationSpriteIndexedAnimation__clinit()
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimation__init_3%(this%, p_sprite%, p_image%, p_animationBehavior%)
    Local l_sprite%, l_image%, l_animationBehavior%
    l_sprite = p_sprite
    l_image = p_image
    l_animationBehavior = p_animationBehavior
    HackRotationSpriteIndexedAnimation__init_4(this, l_sprite, l_image, AngleInfo__s_getInstance_1__hI(jr_i16((jidiv(jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jm_getRawFrameCount_0(l_sprite))))), l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinarySpriteRotationAnimation__initFields(this)
    jm_adjustAngle_1__hU(AllBinarySpriteRotationAnimation__uget_angleInfo(this), jm_getFrame_0(AllBinarySpriteRotationAnimation__uget_sprite(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimation__new_3%(p_sprite%, p_image%, p_animationBehavior%)
    Local this%
    AllBinarySpriteRotationAnimation__clinit()
    this = jnew(jcid_AllBinarySpriteRotationAnimation, jsize_AllBinarySpriteRotationAnimation)
    AllBinarySpriteRotationAnimation__init_3(this, p_sprite, p_image, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinarySpriteRotationAnimation__m_nextRotation_0%(this%)
    jm_nextFrame_0(AllBinarySpriteRotationAnimation__uget_sprite(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_adjustAngle_1__hU(AllBinarySpriteRotationAnimation__uget_angleInfo(this), jm_getFrame_0(AllBinarySpriteRotationAnimation__uget_sprite(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimation__m_previousRotation_0%(this%)
    jm_prevFrame_0(AllBinarySpriteRotationAnimation__uget_sprite(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_adjustAngle_1__hU(AllBinarySpriteRotationAnimation__uget_angleInfo(this), jm_getFrame_0(AllBinarySpriteRotationAnimation__uget_sprite(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimation__m_setFrameByDirection_1__pO%(this%, p_direction%)
    Local l_direction%, l_angle%
    l_direction = p_direction
    l_angle = jm_getFrameAngle_1__hO__xDirection(AllBinarySpriteRotationAnimation__uget_directionUtil(this), l_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_adjustFrameToAngle_1__hO__xAngle(this, l_angle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimation__m_setFrameToAngle_1__pO%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    jm_adjustFrameToAngle_1__hO__xAngle(this, l_angle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jm_setFrame_1__hI(AllBinarySpriteRotationAnimation__uget_sprite(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_adjustAngle_1__hI(AllBinarySpriteRotationAnimation__uget_angleInfo(this), jm_getFrame_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimation__m_adjustFrameToAngle_1__pO%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    jm_adjustFrame_1__hI(this, jm_getValue_0(l_angle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimation__m_adjustFrame_1__pI%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    jm_setFrame_1__hI(this, jm_getFrameForAngle_2__hII(AllBinarySpriteRotationAnimation__uget_frameUtil(this), l_angle, jm_getAngleIncrement_0(jm_getAngleIncrementInfo_0(AllBinarySpriteRotationAnimation__uget_angleInfo(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

