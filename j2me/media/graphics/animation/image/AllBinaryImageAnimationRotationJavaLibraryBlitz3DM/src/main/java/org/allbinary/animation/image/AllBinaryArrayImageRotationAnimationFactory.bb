; jpackage org.allbinary.animation.image
; jclass AllBinaryArrayImageRotationAnimationFactory extends BaseImageAnimationFactory
; jfield AllBinaryArrayImageRotationAnimationFactory imageArray angleIncrement
Global AllBinaryArrayImageRotationAnimationFactory__sinit% = 0
Function AllBinaryArrayImageRotationAnimationFactory__clinit%()
    If (AllBinaryArrayImageRotationAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryArrayImageRotationAnimationFactory__sinit = 1
    BaseImageAnimationFactory__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryArrayImageRotationAnimationFactory__initFields%(this%)
    AllBinaryArrayImageRotationAnimationFactory__uset_imageArray(this, NullImage__sget_NULL_IMAGE_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryArrayImageRotationAnimationFactory__s_createFactory_3__pOII%(p_image%, p_dx%, p_dy%)
    Local l_image%, l_dx%, l_dy%, l_arrayImageRotationAnimationFactory%
    AllBinaryArrayImageRotationAnimationFactory__clinit()
    l_image = p_image
    l_dx = p_dx
    l_dy = p_dy
    l_arrayImageRotationAnimationFactory = AllBinaryArrayImageRotationAnimationFactory__new_5(l_image, jm_getWidth_0(l_image), jm_getHeight_0(l_image), jidiv(jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jm_getGameControlFidelity_0(GameConfigurationCentral__s_getInstance_0())), AnimationBehaviorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initDXY_2__hII(l_arrayImageRotationAnimationFactory, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_arrayImageRotationAnimationFactory
    Return 0
    Return 0
End Function
Function AllBinaryArrayImageRotationAnimationFactory__s_createFactoryA_4__pOIII%(p_image%, p_dx%, p_dy%, p_angleIncrement%)
    Local l_image%, l_dx%, l_dy%, l_angleIncrement%, l_arrayImageRotationAnimationFactory%
    AllBinaryArrayImageRotationAnimationFactory__clinit()
    l_image = p_image
    l_dx = p_dx
    l_dy = p_dy
    l_angleIncrement = p_angleIncrement
    l_arrayImageRotationAnimationFactory = AllBinaryArrayImageRotationAnimationFactory__new_5(l_image, jm_getWidth_0(l_image), jm_getHeight_0(l_image), l_angleIncrement, AnimationBehaviorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initDXY_2__hII(l_arrayImageRotationAnimationFactory, l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_arrayImageRotationAnimationFactory
    Return 0
    Return 0
End Function
Function AllBinaryArrayImageRotationAnimationFactory__init_5%(this%, p_image%, p_width%, p_height%, p_angleIncrement%, p_animationBehaviorFactory%)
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
    AllBinaryArrayImageRotationAnimationFactory__initFields(this)
    AllBinaryArrayImageRotationAnimationFactory__uset_angleIncrement(this, l_angleIncrement)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryArrayImageRotationAnimationFactory__new_5%(p_image%, p_width%, p_height%, p_angleIncrement%, p_animationBehaviorFactory%)
    Local this%
    AllBinaryArrayImageRotationAnimationFactory__clinit()
    this = jnew(jcid_AllBinaryArrayImageRotationAnimationFactory, jsize_AllBinaryArrayImageRotationAnimationFactory)
    AllBinaryArrayImageRotationAnimationFactory__init_5(this, p_image, p_width, p_height, p_angleIncrement, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryArrayImageRotationAnimationFactory__m_init_0%(this%)
    jm_setImageArray_1__hU(this, jm_generate_3__hUII(ImageToRotationImageArrayUtil__s_getInstance_0(), jm_getImage_0(this), jm_getAngleIncrement_0(this), jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryArrayImageRotationAnimationFactory__m_initDXY_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    jsetf_dx(AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dx)
    jsetf_dy(AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dy)
    jsetf_originalDx(AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dx)
    jsetf_originalDy(AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this), l_dy)
    Return 0
    Return 0
End Function
Function AllBinaryArrayImageRotationAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_scaledImageArray%, l_size%, l_image%, l_index%, jfirst_N74418%, jt_0%
    l_instanceId = p_instanceId
    l_scaledImageArray = jr_newArray(jr_alen(AllBinaryArrayImageRotationAnimationFactory__uget_imageArray(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_scaledImageArray)
    l_image = jm_getImage_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N74418 = 1
    Repeat
        If (Not jfirst_N74418) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74418 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(l_scaledImageArray, l_index, jm_createImage_5__hOIIII__xImage_int_int_int_int(AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil(this), l_image, jm_getWidth_0(l_image), jm_getHeight_0(l_image), jgetf_scaleWidth(AllBinaryArrayImageRotationAnimationFactory__uget_scaleProperties(this)), jgetf_scaleHeight(AllBinaryArrayImageRotationAnimationFactory__uget_scaleProperties(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jgetf_dx(AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    If Not jt_0 Then
        jt_0 = (jgetf_dy(AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)) <> 0)
    EndIf
    If jt_0 Then
        jm_processAdjust_1__hO(AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return AdjustedImageArrayRotationAnimation__new_6(l_scaledImageArray, AngleInfo__s_getInstance_1__hI(jr_i16(jm_getAngleIncrement_0(this))), jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jgetf_dx(AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jgetf_dy(AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor(this)), jm_getOrCreateInstance_0(AllBinaryArrayImageRotationAnimationFactory__uget_animationBehaviorFactory(this)))
    Else
        Return ImageArrayRotationAnimation__new_4(l_scaledImageArray, AngleInfo__s_getInstance_1__hI(jr_i16(jm_getAngleIncrement_0(this))), jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jm_getOrCreateInstance_0(AllBinaryArrayImageRotationAnimationFactory__uget_animationBehaviorFactory(this)))
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryArrayImageRotationAnimationFactory__m_setImageArray_1__pA%(this%, p_imageArray%)
    Local l_imageArray%
    l_imageArray = p_imageArray
    AllBinaryArrayImageRotationAnimationFactory__uset_imageArray(this, l_imageArray)
    Return 0
    Return 0
End Function
Function AllBinaryArrayImageRotationAnimationFactory__m_getAngleIncrement_0%(this%)
    Return AllBinaryArrayImageRotationAnimationFactory__uget_angleIncrement(this)
    Return 0
    Return 0
End Function

