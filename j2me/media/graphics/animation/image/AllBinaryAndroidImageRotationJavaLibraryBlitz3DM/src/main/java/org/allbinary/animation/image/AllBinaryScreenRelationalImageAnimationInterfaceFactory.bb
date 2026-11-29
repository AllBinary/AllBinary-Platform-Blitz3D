; jpackage org.allbinary.animation.image
; jclass AllBinaryScreenRelationalImageAnimationInterfaceFactory extends BaseImageAnimationFactory
; jfield AllBinaryScreenRelationalImageAnimationInterfaceFactory lastImage
Global AllBinaryScreenRelationalImageAnimationInterfaceFactory__sinit% = 0
Function AllBinaryScreenRelationalImageAnimationInterfaceFactory__clinit%()
    If (AllBinaryScreenRelationalImageAnimationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryScreenRelationalImageAnimationInterfaceFactory__sinit = 1
    BaseImageAnimationFactory__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryScreenRelationalImageAnimationInterfaceFactory__initFields%(this%)
    AllBinaryScreenRelationalImageAnimationInterfaceFactory__uset_lastImage(this, NullImage__sget_NULL_IMAGE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryScreenRelationalImageAnimationInterfaceFactory__init_2%(this%, p_image%, p_animationBehaviorFactory%)
    Local l_image%, l_animationBehaviorFactory%, l_androidImageInterface%, l_scale%
    l_image = p_image
    l_animationBehaviorFactory = p_animationBehaviorFactory
    BaseImageAnimationFactory__init_7(this, l_image, PrimitiveIntUtil__s_getArrayInstance_0(), 0, 0, 0, 0, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryScreenRelationalImageAnimationInterfaceFactory__initFields(this)
    If (AllBinaryScreenRelationalImageAnimationInterfaceFactory__uget_lastImage(this) <> NullImage__sget_NULL_IMAGE()) Then
        l_androidImageInterface = AllBinaryScreenRelationalImageAnimationInterfaceFactory__uget_lastImage(this)
        jm_recycle_0(jm_getBitmap_0(l_androidImageInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_scale = jm_getScaleImage_1__hO(ScreenRelationalUtil__s_getInstance_0(), l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryScreenRelationalImageAnimationInterfaceFactory__uset_lastImage(this, jm_createImage_5__hUUDDZ(ImageScaleUtil__s_getInstance_0(), GameFeatureImageCacheFactory__s_getInstance_0(), jm_getImage_0(this), l_scale, l_scale, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryScreenRelationalImageAnimationInterfaceFactory__new_2%(p_image%, p_animationBehaviorFactory%)
    Local this%
    AllBinaryScreenRelationalImageAnimationInterfaceFactory__clinit()
    this = jnew(jcid_AllBinaryScreenRelationalImageAnimationInterfaceFactory, jsize_AllBinaryScreenRelationalImageAnimationInterfaceFactory)
    AllBinaryScreenRelationalImageAnimationInterfaceFactory__init_2(this, p_image, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryScreenRelationalImageAnimationInterfaceFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%
    l_instanceId = p_instanceId
    Return ImageAnimation__new_2(AllBinaryScreenRelationalImageAnimationInterfaceFactory__uget_lastImage(this), jm_getOrCreateInstance_0(AllBinaryScreenRelationalImageAnimationInterfaceFactory__uget_animationBehaviorFactory(this)))
    Return 0
    Return 0
End Function

