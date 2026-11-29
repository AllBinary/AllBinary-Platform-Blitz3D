; jpackage org.allbinary.animation.image.sprite
; jclass OneRowSpriteIndexedAnimationFactory extends BaseImageAnimationFactory
; jfield OneRowSpriteIndexedAnimationFactory animationFactorySpriteScaleUtil
Global OneRowSpriteIndexedAnimationFactory__sinit% = 0
Function OneRowSpriteIndexedAnimationFactory__clinit%()
    If (OneRowSpriteIndexedAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    OneRowSpriteIndexedAnimationFactory__sinit = 1
    BaseImageAnimationFactory__clinit()
    Return 0
    Return 0
End Function
Function OneRowSpriteIndexedAnimationFactory__initFields%(this%)
    OneRowSpriteIndexedAnimationFactory__uset_animationFactorySpriteScaleUtil(this, AnimationFactorySpriteScaleUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OneRowSpriteIndexedAnimationFactory__s_createFactoryDX_3__pOIO%(p_image%, p_dx%, p_animationBehaviorFactory%)
    Local l_image%, l_dx%, l_animationBehaviorFactory%, l_oneRowSpriteIndexedAnimationFactory%
    OneRowSpriteIndexedAnimationFactory__clinit()
    l_image = p_image
    l_dx = p_dx
    l_animationBehaviorFactory = p_animationBehaviorFactory
    l_oneRowSpriteIndexedAnimationFactory = OneRowSpriteIndexedAnimationFactory__new_7(l_image, PrimitiveIntUtil__s_getArrayInstance_0(), jm_getHeight_0(l_image), jm_getHeight_0(l_image), 0, 0, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initW_1__hI(l_oneRowSpriteIndexedAnimationFactory, l_dx)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_oneRowSpriteIndexedAnimationFactory
    Return 0
    Return 0
End Function
Function OneRowSpriteIndexedAnimationFactory__s_createFactoryDXY_4__pOIIO%(p_image%, p_dx%, p_dy%, p_animationBehaviorFactory%)
    Local l_image%, l_dx%, l_dy%, l_animationBehaviorFactory%, l_oneRowSpriteIndexedAnimationFactory%
    OneRowSpriteIndexedAnimationFactory__clinit()
    l_image = p_image
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehaviorFactory = p_animationBehaviorFactory
    l_oneRowSpriteIndexedAnimationFactory = OneRowSpriteIndexedAnimationFactory__new_7(l_image, PrimitiveIntUtil__s_getArrayInstance_0(), jm_getHeight_0(l_image), jm_getHeight_0(l_image), 0, 0, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hII(l_oneRowSpriteIndexedAnimationFactory, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_oneRowSpriteIndexedAnimationFactory
    Return 0
    Return 0
End Function
Function OneRowSpriteIndexedAnimationFactory__s_createFactoryWH_4__pOIIO%(p_image%, p_width%, p_height%, p_animationBehaviorFactory%)
    Local l_image%, l_width%, l_height%, l_animationBehaviorFactory%
    OneRowSpriteIndexedAnimationFactory__clinit()
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Return OneRowSpriteIndexedAnimationFactory__new_7(l_image, PrimitiveIntUtil__s_getArrayInstance_0(), l_width, l_height, 0, 0, l_animationBehaviorFactory)
    Return 0
    Return 0
End Function
Function OneRowSpriteIndexedAnimationFactory__s_createFactory_2__pOO%(p_image%, p_animationBehaviorFactory%)
    Local l_image%, l_animationBehaviorFactory%
    OneRowSpriteIndexedAnimationFactory__clinit()
    l_image = p_image
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Return OneRowSpriteIndexedAnimationFactory__new_7(l_image, PrimitiveIntUtil__s_getArrayInstance_0(), jm_getHeight_0(l_image), jm_getHeight_0(l_image), 0, 0, l_animationBehaviorFactory)
    Return 0
    Return 0
End Function
Function OneRowSpriteIndexedAnimationFactory__init_7%(this%, p_image%, p_sequenceArray%, p_width%, p_height%, p_dx%, p_dy%, p_animationBehaviorFactory%)
    Local l_image%, l_sequenceArray%, l_width%, l_height%, l_dx%, l_dy%, l_animationBehaviorFactory%
    l_image = p_image
    l_sequenceArray = p_sequenceArray
    l_width = p_width
    l_height = p_height
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehaviorFactory = p_animationBehaviorFactory
    BaseImageAnimationFactory__init_7(this, l_image, l_sequenceArray, l_width, l_height, l_dx, l_dy, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OneRowSpriteIndexedAnimationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function OneRowSpriteIndexedAnimationFactory__new_7%(p_image%, p_sequenceArray%, p_width%, p_height%, p_dx%, p_dy%, p_animationBehaviorFactory%)
    Local this%
    OneRowSpriteIndexedAnimationFactory__clinit()
    this = jnew(jcid_OneRowSpriteIndexedAnimationFactory, jsize_OneRowSpriteIndexedAnimationFactory)
    OneRowSpriteIndexedAnimationFactory__init_7(this, p_image, p_sequenceArray, p_width, p_height, p_dx, p_dy, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OneRowSpriteIndexedAnimationFactory__m_init_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    jsetf_dx(OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dx)
    jsetf_dy(OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dy)
    Return 0
    Return 0
End Function
Function OneRowSpriteIndexedAnimationFactory__m_initW_1__pI%(this%, p_dx%)
    Local l_dx%
    l_dx = p_dx
    jm_init_2__hII(this, l_dx, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_dx(OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor(this), (jgetf_dx(OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor(this)) + (0 - (jishr(jgetf_width(OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor(this)), 2)))))
    Return 0
    Return 0
End Function
Function OneRowSpriteIndexedAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_sprite%, jt_0%
    l_instanceId = p_instanceId
    l_sprite = jm_createImage_5__hUIIII(OneRowSpriteIndexedAnimationFactory__uget_animationFactorySpriteScaleUtil(this), jm_getImage_0(this), jgetf_width(OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_height(OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_scaleWidth(OneRowSpriteIndexedAnimationFactory__uget_scaleProperties(this)), jgetf_scaleHeight(OneRowSpriteIndexedAnimationFactory__uget_scaleProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jgetf_dx(OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    If Not jt_0 Then
        jt_0 = (jgetf_dy(OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    EndIf
    If jt_0 Then
        Return AdjustedSpriteIndexedAnimation__new_6(l_sprite, jm_getImage_0(this), jgetf_ZERO_ARRAY(BasicColorUtil__s_getInstance_0()), jgetf_dx(OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_dy(OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jm_getOrCreateInstance_0(OneRowSpriteIndexedAnimationFactory__uget_animationBehaviorFactory(this)))
    Else
        Return SpriteIndexedAnimation__new_4(l_sprite, jm_getImage_0(this), jgetf_ZERO_ARRAY(BasicColorUtil__s_getInstance_0()), jm_getOrCreateInstance_0(OneRowSpriteIndexedAnimationFactory__uget_animationBehaviorFactory(this)))
    EndIf
    Return 0
    Return 0
End Function

