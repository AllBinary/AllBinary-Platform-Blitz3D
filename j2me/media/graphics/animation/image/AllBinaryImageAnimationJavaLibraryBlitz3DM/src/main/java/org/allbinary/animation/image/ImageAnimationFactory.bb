; jpackage org.allbinary.animation.image
; jclass ImageAnimationFactory extends BaseImageAnimationFactory
Global ImageAnimationFactory__sinit% = 0
Function ImageAnimationFactory__clinit%()
    If (ImageAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    ImageAnimationFactory__sinit = 1
    BaseImageAnimationFactory__clinit()
    Return 0
    Return 0
End Function
Function ImageAnimationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageAnimationFactory__s_createFactory_1__pO%(p_image%)
    Local l_image%
    ImageAnimationFactory__clinit()
    l_image = p_image
    Return ImageAnimationFactory__new_6(l_image, jm_getWidth_0(l_image), jm_getHeight_0(l_image), 0, 0, AnimationBehaviorFactory__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ImageAnimationFactory__init_6%(this%, p_image%, p_width%, p_height%, p_dx%, p_dy%, p_animationBehaviorFactory%)
    Local l_image%, l_width%, l_height%, l_dx%, l_dy%, l_animationBehaviorFactory%
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehaviorFactory = p_animationBehaviorFactory
    BaseImageAnimationFactory__init_7(this, l_image, PrimitiveIntUtil__s_getArrayInstance_0(), l_width, l_height, l_dx, l_dy, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnimationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ImageAnimationFactory__new_6%(p_image%, p_width%, p_height%, p_dx%, p_dy%, p_animationBehaviorFactory%)
    Local this%
    ImageAnimationFactory__clinit()
    this = jnew(jcid_ImageAnimationFactory, jsize_ImageAnimationFactory)
    ImageAnimationFactory__init_6(this, p_image, p_width, p_height, p_dx, p_dy, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_scaledImage%, l_openGLUtil%, jt_0%
    l_instanceId = p_instanceId
    l_scaledImage = jm_createImage_5__hUIIII(ImageAnimationFactory__uget_animationFactoryImageScaleUtil(this), jm_getImage_0(this), jgetf_width(ImageAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_height(ImageAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_scaleWidth(ImageAnimationFactory__uget_scaleProperties(this)), jgetf_scaleHeight(ImageAnimationFactory__uget_scaleProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_openGLUtil = OpenGLUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scaledImage = jm_addImage_1__hO__xImage(l_openGLUtil, l_scaledImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jgetf_dx(ImageAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    If Not jt_0 Then
        jt_0 = (jgetf_dy(ImageAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    EndIf
    If jt_0 Then
        jm_processAdjust_1__hO(ImageAnimationFactory__uget_animationFactoryImageScaleUtil(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return AdjustedImageAnimation__new_4(l_scaledImage, jgetf_dx(ImageAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_dy(ImageAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jm_getOrCreateInstance_0(ImageAnimationFactory__uget_animationBehaviorFactory(this)))
    Else
        Return ImageAnimation__new_2(l_scaledImage, jm_getOrCreateInstance_0(ImageAnimationFactory__uget_animationBehaviorFactory(this)))
    EndIf
    Return 0
    Return 0
End Function

