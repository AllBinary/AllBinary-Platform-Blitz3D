; jpackage org.allbinary.animation.image.sprite
; jclass AllBinarySpriteRotationAnimationFactory extends BaseImageAnimationFactory implements ProceduralAnimationInterfaceFactoryInterface
; jfield AllBinarySpriteRotationAnimationFactory animationFactorySpriteScaleUtil
Global AllBinarySpriteRotationAnimationFactory__sinit% = 0
Function AllBinarySpriteRotationAnimationFactory__clinit%()
    If (AllBinarySpriteRotationAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    AllBinarySpriteRotationAnimationFactory__sinit = 1
    BaseImageAnimationFactory__clinit()
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimationFactory__initFields%(this%)
    AllBinarySpriteRotationAnimationFactory__uset_animationFactorySpriteScaleUtil(this, AnimationFactorySpriteScaleUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimationFactory__s_createWHDY_4__pOIIO%(p_image%, p_dx%, p_dy%, p_animationBehaviorFactory%)
    Local l_image%, l_dx%, l_dy%, l_animationBehaviorFactory%, l_spriteRotationAnimationFactory%
    AllBinarySpriteRotationAnimationFactory__clinit()
    l_image = p_image
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehaviorFactory = p_animationBehaviorFactory
    l_spriteRotationAnimationFactory = AllBinarySpriteRotationAnimationFactory__new_7(l_image, PrimitiveIntUtil__s_getArrayInstance_0(), (jishr(jm_getHeight_0(l_image), 2)), (jishr(jm_getHeight_0(l_image), 2)), 0, 0, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initWH_2__hII(l_spriteRotationAnimationFactory, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_spriteRotationAnimationFactory
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimationFactory__s_createWH_2__pOO%(p_image%, p_animationBehaviorFactory%)
    Local l_image%, l_animationBehaviorFactory%
    AllBinarySpriteRotationAnimationFactory__clinit()
    l_image = p_image
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Return AllBinarySpriteRotationAnimationFactory__s_createWHDY_4__hOIIO__xImage_int_int_AnimationBehaviorFactory(l_image, 0, 0, l_animationBehaviorFactory)
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimationFactory__s_createDXY_4__pOIIO%(p_image%, p_dx%, p_dy%, p_animationBehaviorFactory%)
    Local l_image%, l_dx%, l_dy%, l_animationBehaviorFactory%, l_spriteRotationAnimationFactory%
    AllBinarySpriteRotationAnimationFactory__clinit()
    l_image = p_image
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehaviorFactory = p_animationBehaviorFactory
    l_spriteRotationAnimationFactory = AllBinarySpriteRotationAnimationFactory__new_7(l_image, PrimitiveIntUtil__s_getArrayInstance_0(), jm_getHeight_0(l_image), jm_getHeight_0(l_image), 0, 0, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hII(l_spriteRotationAnimationFactory, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_spriteRotationAnimationFactory
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimationFactory__s_createDXYQ_4__pOIIO%(p_image%, p_dx%, p_dy%, p_animationBehaviorFactory%)
    Local l_image%, l_dx%, l_dy%, l_animationBehaviorFactory%, l_spriteRotationAnimationFactory%
    AllBinarySpriteRotationAnimationFactory__clinit()
    l_image = p_image
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehaviorFactory = p_animationBehaviorFactory
    l_spriteRotationAnimationFactory = AllBinarySpriteRotationAnimationFactory__new_7(l_image, PrimitiveIntUtil__s_getArrayInstance_0(), (jishr(jm_getHeight_0(l_image), 2)), (jishr(jm_getHeight_0(l_image), 2)), 0, 0, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hII(l_spriteRotationAnimationFactory, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_spriteRotationAnimationFactory
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimationFactory__s_createQ_2__pOO%(p_image%, p_animationBehaviorFactory%)
    Local l_image%, l_animationBehaviorFactory%
    AllBinarySpriteRotationAnimationFactory__clinit()
    l_image = p_image
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Return AllBinarySpriteRotationAnimationFactory__new_7(l_image, PrimitiveIntUtil__s_getArrayInstance_0(), (jishr(jm_getHeight_0(l_image), 2)), (jishr(jm_getHeight_0(l_image), 2)), 0, 0, l_animationBehaviorFactory)
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimationFactory__s_createWHF_2__pOO%(p_image%, p_animationBehaviorFactory%)
    Local l_image%, l_animationBehaviorFactory%
    AllBinarySpriteRotationAnimationFactory__clinit()
    l_image = p_image
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Return AllBinarySpriteRotationAnimationFactory__new_7(l_image, PrimitiveIntUtil__s_getArrayInstance_0(), jm_getHeight_0(l_image), jm_getHeight_0(l_image), 0, 0, l_animationBehaviorFactory)
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimationFactory__init_7%(this%, p_image%, p_sequenceArray%, p_width%, p_height%, p_dx%, p_dy%, p_animationBehaviorFactory%)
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
    AllBinarySpriteRotationAnimationFactory__initFields(this)
    If (l_animationBehaviorFactory = AnimationBehaviorFactory__s_getInstance_0()) Then
        ForcedLogUtil__s_log_2__hSO(jr_str(jls_2ee170a416f13c69), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimationFactory__new_7%(p_image%, p_sequenceArray%, p_width%, p_height%, p_dx%, p_dy%, p_animationBehaviorFactory%)
    Local this%
    AllBinarySpriteRotationAnimationFactory__clinit()
    this = jnew(jcid_AllBinarySpriteRotationAnimationFactory, jsize_AllBinarySpriteRotationAnimationFactory)
    AllBinarySpriteRotationAnimationFactory__init_7(this, p_image, p_sequenceArray, p_width, p_height, p_dx, p_dy, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinarySpriteRotationAnimationFactory__m_init_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    jsetf_dx(AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dx)
    jsetf_dy(AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dy)
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimationFactory__m_initWH_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    jm_init_2__hII(this, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_dx(AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), (jgetf_dx(AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) + jidiv((0 - jgetf_width(AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this))), 5)))
    jsetf_dy(AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), (jgetf_dy(AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) + jidiv((0 - jgetf_height(AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this))), 5)))
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_sprite%, jt_0%
    l_instanceId = p_instanceId
    l_sprite = jm_createImage_5__hUIIII(AllBinarySpriteRotationAnimationFactory__uget_animationFactorySpriteScaleUtil(this), jm_getImage_0(this), jgetf_width(AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_height(AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_scaleWidth(AllBinarySpriteRotationAnimationFactory__uget_scaleProperties(this)), jgetf_scaleHeight(AllBinarySpriteRotationAnimationFactory__uget_scaleProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jgetf_dx(AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    If Not jt_0 Then
        jt_0 = (jgetf_dy(AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    EndIf
    If jt_0 Then
        Return AllBinaryAdjustedSpriteRotationAnimation__new_5(l_sprite, jm_getImage_0(this), jgetf_dx(AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_dy(AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jm_getOrCreateInstance_0(AllBinarySpriteRotationAnimationFactory__uget_animationBehaviorFactory(this)))
    Else
        Return AllBinarySpriteRotationAnimation__new_3(l_sprite, jm_getImage_0(this), jm_getOrCreateInstance_0(AllBinarySpriteRotationAnimationFactory__uget_animationBehaviorFactory(this)))
    EndIf
    Return 0
    Return 0
End Function
Function AllBinarySpriteRotationAnimationFactory__m_getInstanceAnimation_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    Return jm_getInstance_1__hI(this, 0)
    Return 0
    Return 0
End Function
; jstr jls_2ee170a416f13c69 "Using default AnimationBehaviorFactory with IndexedAnimationFactory"

