; jpackage org.allbinary.animation.image
; jclass BottomToTopImageAnimationFactory extends BaseImageAnimationFactory
Global BottomToTopImageAnimationFactory__sinit% = 0
Function BottomToTopImageAnimationFactory__clinit%()
    If (BottomToTopImageAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    BottomToTopImageAnimationFactory__sinit = 1
    BaseImageAnimationFactory__clinit()
    Return 0
    Return 0
End Function
Function BottomToTopImageAnimationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BottomToTopImageAnimationFactory__init_2%(this%, p_image%, p_animationBehaviorFactory%)
    Local l_image%, l_animationBehaviorFactory%
    l_image = p_image
    l_animationBehaviorFactory = p_animationBehaviorFactory
    BaseImageAnimationFactory__init_7(this, l_image, PrimitiveIntUtil__s_getArrayInstance_0(), jm_getWidth_0(l_image), jm_getHeight_0(l_image), 0, 0, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BottomToTopImageAnimationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BottomToTopImageAnimationFactory__new_2%(p_image%, p_animationBehaviorFactory%)
    Local this%
    BottomToTopImageAnimationFactory__clinit()
    this = jnew(jcid_BottomToTopImageAnimationFactory, jsize_BottomToTopImageAnimationFactory)
    BottomToTopImageAnimationFactory__init_2(this, p_image, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BottomToTopImageAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_scaledImage%
    l_instanceId = p_instanceId
    l_scaledImage = jm_createImage_5__hUIIII(BottomToTopImageAnimationFactory__uget_animationFactoryImageScaleUtil(this), jm_getImage_0(this), jgetf_width(BottomToTopImageAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_height(BottomToTopImageAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_scaleWidth(BottomToTopImageAnimationFactory__uget_scaleProperties(this)), jgetf_scaleHeight(BottomToTopImageAnimationFactory__uget_scaleProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BottomToTopImageAnimation__new_2(l_scaledImage, jm_getOrCreateInstance_0(BottomToTopImageAnimationFactory__uget_animationBehaviorFactory(this)))
    Return 0
    Return 0
End Function

