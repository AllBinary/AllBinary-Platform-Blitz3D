; jpackage org.allbinary.animation.image
; jclass VectorToImageArrayRotationAnimationFactory extends BaseImageAnimationFactory
; jfield VectorToImageArrayRotationAnimationFactory imageArray angleIncrement
Global VectorToImageArrayRotationAnimationFactory__sinit% = 0
Function VectorToImageArrayRotationAnimationFactory__clinit%()
    If (VectorToImageArrayRotationAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    VectorToImageArrayRotationAnimationFactory__sinit = 1
    BaseImageAnimationFactory__clinit()
    Return 0
    Return 0
End Function
Function VectorToImageArrayRotationAnimationFactory__initFields%(this%)
    VectorToImageArrayRotationAnimationFactory__uset_imageArray(this, NullImage__sget_NULL_IMAGE_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorToImageArrayRotationAnimationFactory__init_3%(this%, p_vectorInfo%, p_basicColor%, p_animationBehaviorFactory%)
    Local l_vectorInfo%, l_basicColor%, l_animationBehaviorFactory%
    l_vectorInfo = p_vectorInfo
    l_basicColor = p_basicColor
    l_animationBehaviorFactory = p_animationBehaviorFactory
    BaseImageAnimationFactory__init_7(this, jm_getInstanceTranslate_3__hIIU(AnimationFrameToImageUtil__s_getInstance_0(), jm_getWidth_0(l_vectorInfo), jm_getHeight_0(l_vectorInfo), VectorAnimation__s_createVectorAnimation_3__hUOU(jm_getPoints_0(l_vectorInfo), l_basicColor, jm_getOrCreateInstance_0(l_animationBehaviorFactory))), PrimitiveIntUtil__s_getArrayInstance_0(), 0, 0, 0, 0, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorToImageArrayRotationAnimationFactory__initFields(this)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorToImageArrayRotationAnimationFactory__new_3%(p_vectorInfo%, p_basicColor%, p_animationBehaviorFactory%)
    Local this%
    VectorToImageArrayRotationAnimationFactory__clinit()
    this = jnew(jcid_VectorToImageArrayRotationAnimationFactory, jsize_VectorToImageArrayRotationAnimationFactory)
    VectorToImageArrayRotationAnimationFactory__init_3(this, p_vectorInfo, p_basicColor, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VectorToImageArrayRotationAnimationFactory__m_init_0%(this%)
    Local l_angleFactory%
    l_angleFactory = AngleFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorToImageArrayRotationAnimationFactory__uset_angleIncrement(this, jidiv(jgetf_TOTAL_ANGLE(l_angleFactory), jm_getGameControlFidelity_0(GameConfigurationCentral__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorToImageArrayRotationAnimationFactory__uset_imageArray(this, jm_generate_3__hUII(ImageToRotationImageArrayUtil__s_getInstance_0(), jm_getImage_0(this), jm_getAngleIncrement_0(this), jgetf_TOTAL_ANGLE(l_angleFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorToImageArrayRotationAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, jt_0%
    l_instanceId = p_instanceId
    jt_0 = (jgetf_dx(VectorToImageArrayRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    If Not jt_0 Then
        jt_0 = (jgetf_dy(VectorToImageArrayRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    EndIf
    If jt_0 Then
        Return AdjustedImageArrayRotationAnimation__new_6(VectorToImageArrayRotationAnimationFactory__uget_imageArray(this), AngleInfo__s_getInstance_1__hI(jr_i16(jm_getAngleIncrement_0(this))), jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jgetf_dx(VectorToImageArrayRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_dy(VectorToImageArrayRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jm_getOrCreateInstance_0(VectorToImageArrayRotationAnimationFactory__uget_animationBehaviorFactory(this)))
    Else
        Return AdjustedImageArrayRotationAnimation__s_createAnimation_4__hAUIU(VectorToImageArrayRotationAnimationFactory__uget_imageArray(this), AngleInfo__s_getInstance_1__hI(jr_i16(VectorToImageArrayRotationAnimationFactory__uget_angleIncrement(this))), jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jm_getOrCreateInstance_0(VectorToImageArrayRotationAnimationFactory__uget_animationBehaviorFactory(this)))
    EndIf
    Return 0
    Return 0
End Function
Function VectorToImageArrayRotationAnimationFactory__m_getAngleIncrement_0%(this%)
    Return VectorToImageArrayRotationAnimationFactory__uget_angleIncrement(this)
    Return 0
    Return 0
End Function
Function VectorToImageArrayRotationAnimationFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function

