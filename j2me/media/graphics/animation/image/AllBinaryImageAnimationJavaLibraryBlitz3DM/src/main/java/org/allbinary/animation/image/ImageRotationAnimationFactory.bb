; jpackage org.allbinary.animation.image
; jclass ImageRotationAnimationFactory extends BaseImageAnimationFactory
; jfield ImageRotationAnimationFactory angleIncrement
Global ImageRotationAnimationFactory__sinit% = 0
Function ImageRotationAnimationFactory__clinit%()
    If (ImageRotationAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    ImageRotationAnimationFactory__sinit = 1
    BaseImageAnimationFactory__clinit()
    Return 0
    Return 0
End Function
Function ImageRotationAnimationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageRotationAnimationFactory__init_7%(this%, p_image%, p_width%, p_height%, p_dx%, p_dy%, p_angleIncrement%, p_animationBehaviorFactory%)
    Local l_image%, l_width%, l_height%, l_dx%, l_dy%, l_angleIncrement%, l_animationBehaviorFactory%
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_dx = p_dx
    l_dy = p_dy
    l_angleIncrement = p_angleIncrement
    l_animationBehaviorFactory = p_animationBehaviorFactory
    BaseImageAnimationFactory__init_7(this, l_image, PrimitiveIntUtil__s_getArrayInstance_0(), l_width, l_height, 0, 0, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageRotationAnimationFactory__initFields(this)
    ImageRotationAnimationFactory__uset_angleIncrement(this, l_angleIncrement)
    jsetf_dx(ImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dx)
    jsetf_dy(ImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dy)
    Return 0
    Return 0
End Function
Function ImageRotationAnimationFactory__new_7%(p_image%, p_width%, p_height%, p_dx%, p_dy%, p_angleIncrement%, p_animationBehaviorFactory%)
    Local this%
    ImageRotationAnimationFactory__clinit()
    this = jnew(jcid_ImageRotationAnimationFactory, jsize_ImageRotationAnimationFactory)
    ImageRotationAnimationFactory__init_7(this, p_image, p_width, p_height, p_dx, p_dy, p_angleIncrement, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageRotationAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, jt_0%
    l_instanceId = p_instanceId
    jt_0 = (jgetf_dx(ImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    If Not jt_0 Then
        jt_0 = (jgetf_dy(ImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    EndIf
    If jt_0 Then
        jm_processAdjust_1__hO(ImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return AdjustedImageBaseRotationAnimation__new_6(jm_getImage_0(this), AngleInfo__s_getInstance_1__hI(ImageRotationAnimationFactory__uget_angleIncrement(this)), jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jgetf_dx(ImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_dy(ImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jm_getOrCreateInstance_0(ImageRotationAnimationFactory__uget_animationBehaviorFactory(this)))
    Else
        Return ImageBaseRotationAnimation__new_4(jm_getImage_0(this), AngleInfo__s_getInstance_1__hI(ImageRotationAnimationFactory__uget_angleIncrement(this)), jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jm_getOrCreateInstance_0(ImageRotationAnimationFactory__uget_animationBehaviorFactory(this)))
    EndIf
    Return 0
    Return 0
End Function
Function ImageRotationAnimationFactory__m_getAngleIncrementP_0%(this%)
    Return ImageRotationAnimationFactory__uget_angleIncrement(this)
    Return 0
    Return 0
End Function

