; jpackage org.allbinary.animation.image.sprite
; jclass AllBinaryAdjustedSpriteRotationAnimation extends AllBinarySpriteRotationAnimation
; jfield AllBinaryAdjustedSpriteRotationAnimation dx dy
Global AllBinaryAdjustedSpriteRotationAnimation__sinit% = 0
Function AllBinaryAdjustedSpriteRotationAnimation__clinit%()
    If (AllBinaryAdjustedSpriteRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryAdjustedSpriteRotationAnimation__sinit = 1
    AllBinarySpriteRotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedSpriteRotationAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedSpriteRotationAnimation__init_5%(this%, p_sprite%, p_image%, p_dx%, p_dy%, p_animationBehavior%)
    Local l_sprite%, l_image%, l_dx%, l_dy%, l_animationBehavior%
    l_sprite = p_sprite
    l_image = p_image
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehavior = p_animationBehavior
    AllBinarySpriteRotationAnimation__init_3(this, l_sprite, l_image, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryAdjustedSpriteRotationAnimation__initFields(this)
    AllBinaryAdjustedSpriteRotationAnimation__uset_dx(this, l_dx)
    AllBinaryAdjustedSpriteRotationAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AllBinaryAdjustedSpriteRotationAnimation__new_5%(p_sprite%, p_image%, p_dx%, p_dy%, p_animationBehavior%)
    Local this%
    AllBinaryAdjustedSpriteRotationAnimation__clinit()
    this = jnew(jcid_AllBinaryAdjustedSpriteRotationAnimation, jsize_AllBinaryAdjustedSpriteRotationAnimation)
    AllBinaryAdjustedSpriteRotationAnimation__init_5(this, p_sprite, p_image, p_dx, p_dy, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryAdjustedSpriteRotationAnimation__m_paintXY_3__pOII%(this%, p_g%, p_x%, p_y%)
    Local l_g%, l_x%, l_y%
    l_g = p_g
    l_x = p_x
    l_y = p_y
    jm_setPosition_2__hII(AllBinaryAdjustedSpriteRotationAnimation__uget_sprite(this), (l_x + AllBinaryAdjustedSpriteRotationAnimation__uget_dx(this)), (l_y + AllBinaryAdjustedSpriteRotationAnimation__uget_dy(this)))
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

