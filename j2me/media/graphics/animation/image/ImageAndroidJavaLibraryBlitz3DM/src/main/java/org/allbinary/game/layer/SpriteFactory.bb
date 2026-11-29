; jpackage org.allbinary.game.layer
; jclass SpriteFactory extends Object implements SpriteFactoryInterface
; jfield SpriteFactory logUtil
Global SpriteFactory__sinit% = 0
Global SpriteFactory__sv_instance% = 0
Function SpriteFactory__sget_instance%()
    SpriteFactory__clinit()
    Return SpriteFactory__sv_instance
    Return 0
End Function
Function SpriteFactory__sset_instance%(v%)
    SpriteFactory__clinit()
    SpriteFactory__sv_instance = v
    Return v
    Return 0
End Function
Function SpriteFactory__clinit%()
    If (SpriteFactory__sinit <> 0) Then
        Return 0
    EndIf
    SpriteFactory__sinit = 1
    Object__clinit()
    SpriteFactory__sv_instance = SpriteFactory__new_0()
    Return 0
    Return 0
End Function
Function SpriteFactory__initFields%(this%)
    SpriteFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SpriteFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SpriteFactory__initFields(this)
    Return 0
End Function
Function SpriteFactory__new_0%()
    Local this%
    SpriteFactory__clinit()
    this = jnew(jcid_SpriteFactory, jsize_SpriteFactory)
    SpriteFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpriteFactory__s_getInstance_0%()
    SpriteFactory__clinit()
    Return SpriteFactory__sget_instance()
    Return 0
    Return 0
End Function
Function SpriteFactory__m_createSprite_3__pOII%(this%, p_image%, p_frameWidth%, p_frameHeight%)
    Local l_image%, l_frameWidth%, l_frameHeight%
    l_image = p_image
    l_frameWidth = p_frameWidth
    l_frameHeight = p_frameHeight
    Return Sprite__new_5(l_image, l_frameWidth, l_frameHeight, jidiv(jm_getWidth_0(l_image), l_frameWidth), jidiv(jm_getHeight_0(l_image), l_frameHeight))
    Return 0
    Return 0
End Function

