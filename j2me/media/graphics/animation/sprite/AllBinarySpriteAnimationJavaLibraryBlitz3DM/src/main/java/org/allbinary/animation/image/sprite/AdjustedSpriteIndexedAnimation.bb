; jpackage org.allbinary.animation.image.sprite
; jclass AdjustedSpriteIndexedAnimation extends SpriteIndexedAnimation
; jfield AdjustedSpriteIndexedAnimation dx dy
Global AdjustedSpriteIndexedAnimation__sinit% = 0
Function AdjustedSpriteIndexedAnimation__clinit%()
    If (AdjustedSpriteIndexedAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AdjustedSpriteIndexedAnimation__sinit = 1
    SpriteIndexedAnimation__clinit()
    Return 0
    Return 0
End Function
Function AdjustedSpriteIndexedAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdjustedSpriteIndexedAnimation__init_6%(this%, p_sprite%, p_image%, p_basicColorArray%, p_dx%, p_dy%, p_animationBehavior%)
    Local l_sprite%, l_image%, l_basicColorArray%, l_dx%, l_dy%, l_animationBehavior%
    l_sprite = p_sprite
    l_image = p_image
    l_basicColorArray = p_basicColorArray
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehavior = p_animationBehavior
    SpriteIndexedAnimation__init_4(this, l_sprite, l_image, l_basicColorArray, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdjustedSpriteIndexedAnimation__initFields(this)
    AdjustedSpriteIndexedAnimation__uset_dx(this, l_dx)
    AdjustedSpriteIndexedAnimation__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AdjustedSpriteIndexedAnimation__new_6%(p_sprite%, p_image%, p_basicColorArray%, p_dx%, p_dy%, p_animationBehavior%)
    Local this%
    AdjustedSpriteIndexedAnimation__clinit()
    this = jnew(jcid_AdjustedSpriteIndexedAnimation, jsize_AdjustedSpriteIndexedAnimation)
    AdjustedSpriteIndexedAnimation__init_6(this, p_sprite, p_image, p_basicColorArray, p_dx, p_dy, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdjustedSpriteIndexedAnimation__m_paintFrame_4__pOIII%(this%, p_graphics%, p_frame%, p_x%, p_y%)
    Local l_graphics%, l_frame%, l_x%, l_y%
    l_graphics = p_graphics
    l_frame = p_frame
    l_x = p_x
    l_y = p_y
    jm_setFrame_1__hI(this, l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPosition_2__hII(AdjustedSpriteIndexedAnimation__uget_sprite(this), (l_x + AdjustedSpriteIndexedAnimation__uget_dx(this)), (l_y + AdjustedSpriteIndexedAnimation__uget_dy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpriteIndexedAnimation__m_paint_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdjustedSpriteIndexedAnimation__m_paintXY_3__pOII%(this%, p_g%, p_x%, p_y%)
    Local l_g%, l_x%, l_y%
    l_g = p_g
    l_x = p_x
    l_y = p_y
    jm_setPosition_2__hII(AdjustedSpriteIndexedAnimation__uget_sprite(this), (l_x + AdjustedSpriteIndexedAnimation__uget_dx(this)), (l_y + AdjustedSpriteIndexedAnimation__uget_dy(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpriteIndexedAnimation__m_paint_1__hO__xGraphics(this, l_g)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdjustedSpriteIndexedAnimation__m_paint_1__pO%(this%, p_g%)
    Local l_g%
    l_g = p_g
    jm_setPosition_2__hII(AdjustedSpriteIndexedAnimation__uget_sprite(this), AdjustedSpriteIndexedAnimation__uget_dx(this), AdjustedSpriteIndexedAnimation__uget_dy(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpriteIndexedAnimation__m_paint_1__hO__xGraphics(this, l_g)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

