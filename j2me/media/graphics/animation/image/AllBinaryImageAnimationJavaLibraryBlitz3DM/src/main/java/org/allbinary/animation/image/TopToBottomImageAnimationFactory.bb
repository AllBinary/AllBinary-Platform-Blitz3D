; jpackage org.allbinary.animation.image
; jclass TopToBottomImageAnimationFactory extends BaseImageAnimationFactory
Global TopToBottomImageAnimationFactory__sinit% = 0
Function TopToBottomImageAnimationFactory__clinit%()
    If (TopToBottomImageAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    TopToBottomImageAnimationFactory__sinit = 1
    BaseImageAnimationFactory__clinit()
    Return 0
    Return 0
End Function
Function TopToBottomImageAnimationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TopToBottomImageAnimationFactory__init_3%(this%, p_image%, p_sequenceArray%, p_animationBehaviorFactory%)
    Local l_image%, l_sequenceArray%, l_animationBehaviorFactory%
    l_image = p_image
    l_sequenceArray = p_sequenceArray
    l_animationBehaviorFactory = p_animationBehaviorFactory
    BaseImageAnimationFactory__init_7(this, l_image, l_sequenceArray, jm_getWidth_0(l_image), jm_getHeight_0(l_image), 0, 0, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TopToBottomImageAnimationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TopToBottomImageAnimationFactory__new_3%(p_image%, p_sequenceArray%, p_animationBehaviorFactory%)
    Local this%
    TopToBottomImageAnimationFactory__clinit()
    this = jnew(jcid_TopToBottomImageAnimationFactory, jsize_TopToBottomImageAnimationFactory)
    TopToBottomImageAnimationFactory__init_3(this, p_image, p_sequenceArray, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TopToBottomImageAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_scaledImage%
    l_instanceId = p_instanceId
    l_scaledImage = jm_createImage_5__hUIIII(TopToBottomImageAnimationFactory__uget_animationFactoryImageScaleUtil(this), jm_getImage_0(this), jgetf_width(TopToBottomImageAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_height(TopToBottomImageAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_scaleWidth(TopToBottomImageAnimationFactory__uget_scaleProperties(this)), jgetf_scaleHeight(TopToBottomImageAnimationFactory__uget_scaleProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TopToBottomImageAnimation__new_3(l_scaledImage, jm_getSequenceArray_0(this), jm_getOrCreateInstance_0(TopToBottomImageAnimationFactory__uget_animationBehaviorFactory(this)))
    Return 0
    Return 0
End Function

