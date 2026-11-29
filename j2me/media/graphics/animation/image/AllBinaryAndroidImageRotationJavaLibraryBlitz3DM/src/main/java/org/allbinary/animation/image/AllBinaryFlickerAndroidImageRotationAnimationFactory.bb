; jpackage org.allbinary.animation.image
; jclass AllBinaryFlickerAndroidImageRotationAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
; jfield AllBinaryFlickerAndroidImageRotationAnimationFactory image angleIncrement animationBehaviorFactory
Global AllBinaryFlickerAndroidImageRotationAnimationFactory__sinit% = 0
Function AllBinaryFlickerAndroidImageRotationAnimationFactory__clinit%()
    If (AllBinaryFlickerAndroidImageRotationAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryFlickerAndroidImageRotationAnimationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryFlickerAndroidImageRotationAnimationFactory__initFields%(this%)
    AllBinaryFlickerAndroidImageRotationAnimationFactory__uset_image(this, NullImage__sget_NULL_IMAGE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryFlickerAndroidImageRotationAnimationFactory__init_5%(this%, p_image%, p_width%, p_height%, p_angleIncrement%, p_animationBehaviorFactory%)
    Local l_image%, l_width%, l_height%, l_angleIncrement%, l_animationBehaviorFactory%
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_angleIncrement = p_angleIncrement
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryFlickerAndroidImageRotationAnimationFactory__initFields(this)
    jm_setImage_1__hO(this, l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryFlickerAndroidImageRotationAnimationFactory__uset_angleIncrement(this, l_angleIncrement)
    AllBinaryFlickerAndroidImageRotationAnimationFactory__uset_animationBehaviorFactory(this, l_animationBehaviorFactory)
    Return 0
    Return 0
End Function
Function AllBinaryFlickerAndroidImageRotationAnimationFactory__new_5%(p_image%, p_width%, p_height%, p_angleIncrement%, p_animationBehaviorFactory%)
    Local this%
    AllBinaryFlickerAndroidImageRotationAnimationFactory__clinit()
    this = jnew(jcid_AllBinaryFlickerAndroidImageRotationAnimationFactory, jsize_AllBinaryFlickerAndroidImageRotationAnimationFactory)
    AllBinaryFlickerAndroidImageRotationAnimationFactory__init_5(this, p_image, p_width, p_height, p_angleIncrement, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryFlickerAndroidImageRotationAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_image%
    l_instanceId = p_instanceId
    l_image = jm_createImage_1__hO(ImageCopyUtil__s_getInstance_0(), jm_getImage_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AllBinaryFlickerAndroidImageRotationAnimation__new_5(jm_getImage_0(this), l_image, AngleInfo__s_getInstance_1__hI(AllBinaryFlickerAndroidImageRotationAnimationFactory__uget_angleIncrement(this)), jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jm_getOrCreateInstance_0(AllBinaryFlickerAndroidImageRotationAnimationFactory__uget_animationBehaviorFactory(this)))
    Return 0
    Return 0
End Function
Function AllBinaryFlickerAndroidImageRotationAnimationFactory__m_getAngleIncrement_0%(this%)
    Return AllBinaryFlickerAndroidImageRotationAnimationFactory__uget_angleIncrement(this)
    Return 0
    Return 0
End Function
Function AllBinaryFlickerAndroidImageRotationAnimationFactory__m_setImage_1__pO%(this%, p_image%)
    Local l_image%
    l_image = p_image
    AllBinaryFlickerAndroidImageRotationAnimationFactory__uset_image(this, l_image)
    Return 0
    Return 0
End Function
Function AllBinaryFlickerAndroidImageRotationAnimationFactory__m_getImage_0%(this%)
    Return AllBinaryFlickerAndroidImageRotationAnimationFactory__uget_image(this)
    Return 0
    Return 0
End Function
Function AllBinaryFlickerAndroidImageRotationAnimationFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function

