; jpackage org.allbinary.animation.image
; jclass AllBinaryHTMLImageRotationAnimationFactory extends BaseImageAnimationFactory
; jfield AllBinaryHTMLImageRotationAnimationFactory angleIncrement
Global AllBinaryHTMLImageRotationAnimationFactory__sinit% = 0
Function AllBinaryHTMLImageRotationAnimationFactory__clinit%()
    If (AllBinaryHTMLImageRotationAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryHTMLImageRotationAnimationFactory__sinit = 1
    BaseImageAnimationFactory__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimationFactory__s_createFactoryADXY_7__pOIIIIIO%(p_image%, p_width%, p_height%, p_dx%, p_dy%, p_angleIncrement%, p_animationBehaviorFactory%)
    Local l_image%, l_width%, l_height%, l_dx%, l_dy%, l_angleIncrement%, l_animationBehaviorFactory%
    Local l_htmlImageRotationAnimationFactory%
    AllBinaryHTMLImageRotationAnimationFactory__clinit()
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_dx = p_dx
    l_dy = p_dy
    l_angleIncrement = p_angleIncrement
    l_animationBehaviorFactory = p_animationBehaviorFactory
    l_htmlImageRotationAnimationFactory = AllBinaryHTMLImageRotationAnimationFactory__new_5(l_image, l_width, l_height, l_angleIncrement, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hII(l_htmlImageRotationAnimationFactory, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_htmlImageRotationAnimationFactory
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimationFactory__init_5%(this%, p_image%, p_width%, p_height%, p_angleIncrement%, p_animationBehaviorFactory%)
    Local l_image%, l_width%, l_height%, l_angleIncrement%, l_animationBehaviorFactory%
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_angleIncrement = p_angleIncrement
    l_animationBehaviorFactory = p_animationBehaviorFactory
    BaseImageAnimationFactory__init_7(this, l_image, PrimitiveIntUtil__s_getArrayInstance_0(), l_width, l_height, 0, 0, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryHTMLImageRotationAnimationFactory__initFields(this)
    AllBinaryHTMLImageRotationAnimationFactory__uset_angleIncrement(this, l_angleIncrement)
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimationFactory__new_5%(p_image%, p_width%, p_height%, p_angleIncrement%, p_animationBehaviorFactory%)
    Local this%
    AllBinaryHTMLImageRotationAnimationFactory__clinit()
    this = jnew(jcid_AllBinaryHTMLImageRotationAnimationFactory, jsize_AllBinaryHTMLImageRotationAnimationFactory)
    AllBinaryHTMLImageRotationAnimationFactory__init_5(this, p_image, p_width, p_height, p_angleIncrement, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimationFactory__m_init_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    jsetf_dx(AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dx)
    jsetf_dy(AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dy)
    jsetf_originalDx(AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dx)
    jsetf_originalDy(AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dy)
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_scaledImage%, l_copyOfScaledImage%, jt_0%
    l_instanceId = p_instanceId
    l_scaledImage = jm_createImage_5__hUIIII(AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil(this), jm_getImage_0(this), jgetf_width(AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_height(AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_scaleWidth(AllBinaryHTMLImageRotationAnimationFactory__uget_scaleProperties(this)), jgetf_scaleHeight(AllBinaryHTMLImageRotationAnimationFactory__uget_scaleProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_copyOfScaledImage = jm_createImage_1__hO(ImageCopyUtil__s_getInstance_0(), l_scaledImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jgetf_dx(AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    If Not jt_0 Then
        jt_0 = (jgetf_dy(AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    EndIf
    If jt_0 Then
        jm_processAdjust_1__hO(AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return AllBinaryAdjustedHTMLImageRotationAnimation__new_7(l_scaledImage, l_copyOfScaledImage, AngleInfo__s_getInstance_1__hI(jm_getAngleIncrement_0(this)), jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jgetf_dx(AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_dy(AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jm_getOrCreateInstance_0(AllBinaryHTMLImageRotationAnimationFactory__uget_animationBehaviorFactory(this)))
    Else
        Return AllBinaryHTMLImageRotationAnimation__new_5(l_scaledImage, l_copyOfScaledImage, AngleInfo__s_getInstance_1__hI(AllBinaryHTMLImageRotationAnimationFactory__uget_angleIncrement(this)), jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jm_getOrCreateInstance_0(AllBinaryHTMLImageRotationAnimationFactory__uget_animationBehaviorFactory(this)))
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryHTMLImageRotationAnimationFactory__m_getAngleIncrement_0%(this%)
    Return AllBinaryHTMLImageRotationAnimationFactory__uget_angleIncrement(this)
    Return 0
    Return 0
End Function

