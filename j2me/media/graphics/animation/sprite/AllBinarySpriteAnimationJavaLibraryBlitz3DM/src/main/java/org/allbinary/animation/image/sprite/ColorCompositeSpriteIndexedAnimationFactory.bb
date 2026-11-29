; jpackage org.allbinary.animation.image.sprite
; jclass ColorCompositeSpriteIndexedAnimationFactory extends BaseImageAnimationFactory implements ProceduralAnimationInterfaceFactoryInterface
; jfield ColorCompositeSpriteIndexedAnimationFactory animationFactorySpriteScaleUtil basicColorArray
Global ColorCompositeSpriteIndexedAnimationFactory__sinit% = 0
Function ColorCompositeSpriteIndexedAnimationFactory__clinit%()
    If (ColorCompositeSpriteIndexedAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    ColorCompositeSpriteIndexedAnimationFactory__sinit = 1
    BaseImageAnimationFactory__clinit()
    Return 0
    Return 0
End Function
Function ColorCompositeSpriteIndexedAnimationFactory__initFields%(this%)
    ColorCompositeSpriteIndexedAnimationFactory__uset_animationFactorySpriteScaleUtil(this, AnimationFactorySpriteScaleUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorCompositeSpriteIndexedAnimationFactory__init_5%(this%, p_image%, p_basicColorArray%, p_width%, p_height%, p_animationBehaviorFactory%)
    Local l_image%, l_basicColorArray%, l_width%, l_height%, l_animationBehaviorFactory%
    l_image = p_image
    l_basicColorArray = p_basicColorArray
    l_width = p_width
    l_height = p_height
    l_animationBehaviorFactory = p_animationBehaviorFactory
    BaseImageAnimationFactory__init_7(this, l_image, PrimitiveIntUtil__s_getArrayInstance_0(), l_width, l_height, 0, 0, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorCompositeSpriteIndexedAnimationFactory__initFields(this)
    ColorCompositeSpriteIndexedAnimationFactory__uset_basicColorArray(this, l_basicColorArray)
    Return 0
    Return 0
End Function
Function ColorCompositeSpriteIndexedAnimationFactory__new_5%(p_image%, p_basicColorArray%, p_width%, p_height%, p_animationBehaviorFactory%)
    Local this%
    ColorCompositeSpriteIndexedAnimationFactory__clinit()
    this = jnew(jcid_ColorCompositeSpriteIndexedAnimationFactory, jsize_ColorCompositeSpriteIndexedAnimationFactory)
    ColorCompositeSpriteIndexedAnimationFactory__init_5(this, p_image, p_basicColorArray, p_width, p_height, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorCompositeSpriteIndexedAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_sprite%
    l_instanceId = p_instanceId
    l_sprite = jm_createImage_5__hUIIII(ColorCompositeSpriteIndexedAnimationFactory__uget_animationFactorySpriteScaleUtil(this), jm_getImage_0(this), jgetf_width(ColorCompositeSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_height(ColorCompositeSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_scaleWidth(ColorCompositeSpriteIndexedAnimationFactory__uget_scaleProperties(this)), jgetf_scaleHeight(ColorCompositeSpriteIndexedAnimationFactory__uget_scaleProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SpriteIndexedAnimation__new_4(l_sprite, jm_getImage_0(this), ColorCompositeSpriteIndexedAnimationFactory__uget_basicColorArray(this), jm_getOrCreateInstance_0(ColorCompositeSpriteIndexedAnimationFactory__uget_animationBehaviorFactory(this)))
    Return 0
    Return 0
End Function
Function ColorCompositeSpriteIndexedAnimationFactory__m_getInstanceAnimation_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    Return jm_getInstance_1__hI(this, 0)
    Return 0
    Return 0
End Function

