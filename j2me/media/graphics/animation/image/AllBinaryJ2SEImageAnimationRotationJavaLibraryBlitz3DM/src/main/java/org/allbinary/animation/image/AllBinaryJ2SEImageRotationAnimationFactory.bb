; jpackage org.allbinary.animation.image
; jclass AllBinaryJ2SEImageRotationAnimationFactory extends BaseImageAnimationFactory
; jfield AllBinaryJ2SEImageRotationAnimationFactory angleIncrementP resizeCanvasForRotation
Global AllBinaryJ2SEImageRotationAnimationFactory__sinit% = 0
Function AllBinaryJ2SEImageRotationAnimationFactory__clinit%()
    If (AllBinaryJ2SEImageRotationAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimationFactory__sinit = 1
    BaseImageAnimationFactory__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimationFactory__s_createDXY_8__pOIIIIIOZ%(p_image%, p_width%, p_height%, p_dx%, p_dy%, p_angleIncrement%, p_animationBehaviorFactory%, p_resizeCanvasForRotation%)
    Local l_image%, l_width%, l_height%, l_dx%, l_dy%, l_angleIncrement%, l_animationBehaviorFactory%
    Local l_resizeCanvasForRotation%, l_imageRotationAnimationFactory%
    AllBinaryJ2SEImageRotationAnimationFactory__clinit()
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_dx = p_dx
    l_dy = p_dy
    l_angleIncrement = p_angleIncrement
    l_animationBehaviorFactory = p_animationBehaviorFactory
    l_resizeCanvasForRotation = p_resizeCanvasForRotation
    l_imageRotationAnimationFactory = AllBinaryJ2SEImageRotationAnimationFactory__new_6(l_image, l_width, l_height, l_angleIncrement, l_animationBehaviorFactory, l_resizeCanvasForRotation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_dx(jgetf_animationFactoryInitializationVisitor(l_imageRotationAnimationFactory), l_dx)
    jsetf_dy(jgetf_animationFactoryInitializationVisitor(l_imageRotationAnimationFactory), l_dy)
    jsetf_originalDx(jgetf_animationFactoryInitializationVisitor(l_imageRotationAnimationFactory), l_dx)
    jsetf_originalDy(jgetf_animationFactoryInitializationVisitor(l_imageRotationAnimationFactory), l_dy)
    Return l_imageRotationAnimationFactory
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimationFactory__init_6%(this%, p_image%, p_width%, p_height%, p_angleIncrement%, p_animationBehaviorFactory%, p_resizeCanvasForRotation%)
    Local l_image%, l_width%, l_height%, l_angleIncrement%, l_animationBehaviorFactory%, l_resizeCanvasForRotation%
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_angleIncrement = p_angleIncrement
    l_animationBehaviorFactory = p_animationBehaviorFactory
    l_resizeCanvasForRotation = p_resizeCanvasForRotation
    BaseImageAnimationFactory__init_7(this, l_image, PrimitiveIntUtil__s_getArrayInstance_0(), l_width, l_height, 0, 0, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimationFactory__initFields(this)
    AllBinaryJ2SEImageRotationAnimationFactory__uset_angleIncrementP(this, l_angleIncrement)
    AllBinaryJ2SEImageRotationAnimationFactory__uset_resizeCanvasForRotation(this, l_resizeCanvasForRotation)
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimationFactory__new_6%(p_image%, p_width%, p_height%, p_angleIncrement%, p_animationBehaviorFactory%, p_resizeCanvasForRotation%)
    Local this%
    AllBinaryJ2SEImageRotationAnimationFactory__clinit()
    this = jnew(jcid_AllBinaryJ2SEImageRotationAnimationFactory, jsize_AllBinaryJ2SEImageRotationAnimationFactory)
    AllBinaryJ2SEImageRotationAnimationFactory__init_6(this, p_image, p_width, p_height, p_angleIncrement, p_animationBehaviorFactory, p_resizeCanvasForRotation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimationFactory__m_getCanvasImage_0%(this%)
    Local l_features%, jt_0%
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (AllBinaryJ2SEImageRotationAnimationFactory__uget_resizeCanvasForRotation(this) <> 0)
    If jt_0 Then
        jt_0 = (jm_isDefault_1__hU(l_features, jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) = 0)
    EndIf
    If jt_0 Then
        Return jm_createImageScale_3__hUDZ(ImageCopyUtil__s_getInstance_0(), jm_getImage_0(this), 1069044204, 0)
    Else
        Return jm_getImage_0(this)
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_imageCopyUtil%, l_canvasImage%, l_scaledImage%, l_openGLUtil%, l_copyOfScaledImage%
    Local jt_0%
    l_instanceId = p_instanceId
    l_imageCopyUtil = ImageCopyUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_canvasImage = jm_getCanvasImage_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scaledImage = jm_createImage_5__hOIIII(AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil(this), l_canvasImage, jgetf_width(AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_height(AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_scaleWidth(AllBinaryJ2SEImageRotationAnimationFactory__uget_scaleProperties(this)), jgetf_scaleHeight(AllBinaryJ2SEImageRotationAnimationFactory__uget_scaleProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_openGLUtil = OpenGLUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scaledImage = jm_addImage_1__hO(l_openGLUtil, l_scaledImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_copyOfScaledImage = jm_createImageForRotation_1__hO(l_imageCopyUtil, l_scaledImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jgetf_dx(AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    If Not jt_0 Then
        jt_0 = (jgetf_dy(AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    EndIf
    If jt_0 Then
        jm_processAdjust_1__hO(AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return AllBinaryAdjustedJ2SEImageRotationAnimation__new_7(l_scaledImage, l_copyOfScaledImage, AngleInfo__s_getInstance_1__hI(AllBinaryJ2SEImageRotationAnimationFactory__uget_angleIncrementP(this)), jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jgetf_dx(AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_dy(AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jm_getOrCreateInstance_0(AllBinaryJ2SEImageRotationAnimationFactory__uget_animationBehaviorFactory(this)))
    Else
        Return AllBinaryJ2SEImageRotationAnimation__new_5(l_scaledImage, l_copyOfScaledImage, AngleInfo__s_getInstance_1__hI(AllBinaryJ2SEImageRotationAnimationFactory__uget_angleIncrementP(this)), jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jm_getOrCreateInstance_0(AllBinaryJ2SEImageRotationAnimationFactory__uget_animationBehaviorFactory(this)))
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimationFactory__m_getAngleIncrement_0%(this%)
    Return AllBinaryJ2SEImageRotationAnimationFactory__uget_angleIncrementP(this)
    Return 0
    Return 0
End Function

