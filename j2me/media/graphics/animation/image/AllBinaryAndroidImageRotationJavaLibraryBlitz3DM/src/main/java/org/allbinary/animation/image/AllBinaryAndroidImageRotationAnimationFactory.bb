; jpackage org.allbinary.animation.image
; jclass AllBinaryAndroidImageRotationAnimationFactory extends BaseImageAnimationFactory
; jfield AllBinaryAndroidImageRotationAnimationFactory angleIncrement resizeCanvasForRotation
Global AllBinaryAndroidImageRotationAnimationFactory__sinit% = 0
Function AllBinaryAndroidImageRotationAnimationFactory__clinit%()
    If (AllBinaryAndroidImageRotationAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryAndroidImageRotationAnimationFactory__sinit = 1
    BaseImageAnimationFactory__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryAndroidImageRotationAnimationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryAndroidImageRotationAnimationFactory__s_createFactory_4__pOIIO%(p_image%, p_width%, p_height%, p_animationBehaviorFactory%)
    Local l_image%, l_width%, l_height%, l_animationBehaviorFactory%
    AllBinaryAndroidImageRotationAnimationFactory__clinit()
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Return AllBinaryAndroidImageRotationAnimationFactory__new_6(l_image, l_width, l_height, jr_i16((jidiv(jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jm_getGameControlFidelity_0(GameConfigurationCentral__s_getInstance_0())))), l_animationBehaviorFactory, 0)
    Return 0
    Return 0
End Function
Function AllBinaryAndroidImageRotationAnimationFactory__s_createFactoryA_5__pOIIIO%(p_image%, p_width%, p_height%, p_angleIncrement%, p_animationBehaviorFactory%)
    Local l_image%, l_width%, l_height%, l_angleIncrement%, l_animationBehaviorFactory%
    AllBinaryAndroidImageRotationAnimationFactory__clinit()
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_angleIncrement = p_angleIncrement
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Return AllBinaryAndroidImageRotationAnimationFactory__new_6(l_image, l_width, l_height, l_angleIncrement, l_animationBehaviorFactory, 0)
    Return 0
    Return 0
End Function
Function AllBinaryAndroidImageRotationAnimationFactory__s_createFactoryU_2__pOO%(p_image%, p_animationBehaviorFactory%)
    Local l_image%, l_animationBehaviorFactory%, l_androidImageRotationAnimationFactory%
    AllBinaryAndroidImageRotationAnimationFactory__clinit()
    l_image = p_image
    l_animationBehaviorFactory = p_animationBehaviorFactory
    l_androidImageRotationAnimationFactory = AllBinaryAndroidImageRotationAnimationFactory__new_6(l_image, jm_getWidth_0(l_image), jm_getHeight_0(l_image), jr_i16((jidiv(jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jm_getGameControlFidelity_0(GameConfigurationCentral__s_getInstance_0())))), l_animationBehaviorFactory, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hII(l_androidImageRotationAnimationFactory, (0 - (jishr(jm_getWidth_0(l_image), 2))), (0 - (jishr(jm_getHeight_0(l_image), 2))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_androidImageRotationAnimationFactory
    Return 0
    Return 0
End Function
Function AllBinaryAndroidImageRotationAnimationFactory__s_createFactoryDXYU_4__pOIIO%(p_image%, p_dx%, p_dy%, p_animationBehaviorFactory%)
    Local l_image%, l_dx%, l_dy%, l_animationBehaviorFactory%, l_androidImageRotationAnimationFactory%
    AllBinaryAndroidImageRotationAnimationFactory__clinit()
    l_image = p_image
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehaviorFactory = p_animationBehaviorFactory
    l_androidImageRotationAnimationFactory = AllBinaryAndroidImageRotationAnimationFactory__new_6(l_image, jm_getWidth_0(l_image), jm_getHeight_0(l_image), jr_i16((jidiv(jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jm_getGameControlFidelity_0(GameConfigurationCentral__s_getInstance_0())))), l_animationBehaviorFactory, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hII(l_androidImageRotationAnimationFactory, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_androidImageRotationAnimationFactory
    Return 0
    Return 0
End Function
Function AllBinaryAndroidImageRotationAnimationFactory__s_createFactoryADXY_8__pOIIIIIOZ%(p_image%, p_width%, p_height%, p_dx%, p_dy%, p_angleIncrement%, p_animationBehaviorFactory%, p_resizeCanvasForRotation%)
    Local l_image%, l_width%, l_height%, l_dx%, l_dy%, l_angleIncrement%, l_animationBehaviorFactory%
    Local l_resizeCanvasForRotation%, l_androidImageRotationAnimationFactory%
    AllBinaryAndroidImageRotationAnimationFactory__clinit()
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_dx = p_dx
    l_dy = p_dy
    l_angleIncrement = p_angleIncrement
    l_animationBehaviorFactory = p_animationBehaviorFactory
    l_resizeCanvasForRotation = p_resizeCanvasForRotation
    l_androidImageRotationAnimationFactory = AllBinaryAndroidImageRotationAnimationFactory__new_6(l_image, l_width, l_height, l_angleIncrement, l_animationBehaviorFactory, l_resizeCanvasForRotation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hII(l_androidImageRotationAnimationFactory, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_androidImageRotationAnimationFactory
    Return 0
    Return 0
End Function
Function AllBinaryAndroidImageRotationAnimationFactory__m_init_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    jsetf_dx(AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dx)
    jsetf_dy(AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dy)
    jsetf_originalDx(AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dx)
    jsetf_originalDy(AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dy)
    Return 0
    Return 0
End Function
Function AllBinaryAndroidImageRotationAnimationFactory__init_6%(this%, p_image%, p_width%, p_height%, p_angleIncrement%, p_animationBehaviorFactory%, p_resizeCanvasForRotation%)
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
    AllBinaryAndroidImageRotationAnimationFactory__initFields(this)
    AllBinaryAndroidImageRotationAnimationFactory__uset_angleIncrement(this, l_angleIncrement)
    AllBinaryAndroidImageRotationAnimationFactory__uset_resizeCanvasForRotation(this, l_resizeCanvasForRotation)
    Return 0
    Return 0
End Function
Function AllBinaryAndroidImageRotationAnimationFactory__new_6%(p_image%, p_width%, p_height%, p_angleIncrement%, p_animationBehaviorFactory%, p_resizeCanvasForRotation%)
    Local this%
    AllBinaryAndroidImageRotationAnimationFactory__clinit()
    this = jnew(jcid_AllBinaryAndroidImageRotationAnimationFactory, jsize_AllBinaryAndroidImageRotationAnimationFactory)
    AllBinaryAndroidImageRotationAnimationFactory__init_6(this, p_image, p_width, p_height, p_angleIncrement, p_animationBehaviorFactory, p_resizeCanvasForRotation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryAndroidImageRotationAnimationFactory__m_getCanvasImage_0%(this%)
    Local l_features%, jt_0%
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (AllBinaryAndroidImageRotationAnimationFactory__uget_resizeCanvasForRotation(this) <> 0)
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
Function AllBinaryAndroidImageRotationAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_canvasImage%, l_scaledImage%, l_copyOfScaledImage%, jt_0%
    l_instanceId = p_instanceId
    l_canvasImage = jm_getCanvasImage_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scaledImage = jm_createImage_5__hOIIII(AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil(this), l_canvasImage, jgetf_width(AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_height(AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_scaleWidth(AllBinaryAndroidImageRotationAnimationFactory__uget_scaleProperties(this)), jgetf_scaleHeight(AllBinaryAndroidImageRotationAnimationFactory__uget_scaleProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_copyOfScaledImage = jm_createImage_1__hO(ImageCopyUtil__s_getInstance_0(), l_scaledImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jgetf_dx(AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    If Not jt_0 Then
        jt_0 = (jgetf_dy(AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    EndIf
    If jt_0 Then
        jm_processAdjust_1__hO(AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return AllBinaryAdjustedAndroidImageRotationAnimation__new_7(l_scaledImage, l_copyOfScaledImage, AngleInfo__s_getInstance_1__hI(AllBinaryAndroidImageRotationAnimationFactory__uget_angleIncrement(this)), jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jgetf_dx(AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_dy(AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jm_getOrCreateInstance_0(AllBinaryAndroidImageRotationAnimationFactory__uget_animationBehaviorFactory(this)))
    Else
        Return AllBinaryFlickerAndroidImageRotationAnimation__new_5(l_scaledImage, l_copyOfScaledImage, AngleInfo__s_getInstance_1__hI(AllBinaryAndroidImageRotationAnimationFactory__uget_angleIncrement(this)), jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jm_getOrCreateInstance_0(AllBinaryAndroidImageRotationAnimationFactory__uget_animationBehaviorFactory(this)))
    EndIf
    Return 0
    Return 0
End Function

