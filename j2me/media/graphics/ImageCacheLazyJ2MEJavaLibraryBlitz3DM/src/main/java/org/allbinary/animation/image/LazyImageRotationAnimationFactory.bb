; jpackage org.allbinary.animation.image
; jclass LazyImageRotationAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
; jfield LazyImageRotationAnimationFactory layoutIndex animationInterfaceFactoryInterface scaleProperties
Global LazyImageRotationAnimationFactory__sinit% = 0
Function LazyImageRotationAnimationFactory__clinit%()
    If (LazyImageRotationAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    LazyImageRotationAnimationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimationFactory__initFields%(this%)
    LazyImageRotationAnimationFactory__uset_scaleProperties(this, ScaleProperties__sget_instance())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimationFactory__init_3%(this%, p_layoutIndex%, p_associatedLazyAnimationId%, p_animationInterfaceFactoryInterface%)
    Local l_layoutIndex%, l_associatedLazyAnimationId%, l_animationInterfaceFactoryInterface%
    l_layoutIndex = p_layoutIndex
    l_associatedLazyAnimationId = p_associatedLazyAnimationId
    l_animationInterfaceFactoryInterface = p_animationInterfaceFactoryInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LazyImageRotationAnimationFactory__initFields(this)
    LazyImageRotationAnimationFactory__uset_layoutIndex(this, l_layoutIndex)
    LazyImageRotationAnimationFactory__uset_animationInterfaceFactoryInterface(this, l_animationInterfaceFactoryInterface)
    jsetf_hasAnyLazyAnimationFactories(ImageCacheFactory__s_getInstance_0(), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jgetf_animationBehaviorFactory(LazyImageRotationAnimationFactory__uget_animationInterfaceFactoryInterface(this)) = AnimationBehaviorFactory__s_getInstance_0()) Then
        ForcedLogUtil__s_log_2__hSO(jr_str(jls_2ee170a416f13c69), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimationFactory__new_3%(p_layoutIndex%, p_associatedLazyAnimationId%, p_animationInterfaceFactoryInterface%)
    Local this%
    LazyImageRotationAnimationFactory__clinit()
    this = jnew(jcid_LazyImageRotationAnimationFactory, jsize_LazyImageRotationAnimationFactory)
    LazyImageRotationAnimationFactory__init_3(this, p_layoutIndex, p_associatedLazyAnimationId, p_animationInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LazyImageRotationAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%
    l_instanceId = p_instanceId
    If (jm_isReady_0(jm_getImage_0(LazyImageRotationAnimationFactory__uget_animationInterfaceFactoryInterface(this))) <> 0) Then
        jm_setInitialScale_1__hO(LazyImageRotationAnimationFactory__uget_animationInterfaceFactoryInterface(this), LazyImageRotationAnimationFactory__uget_scaleProperties(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_getInstance_1__hI(LazyImageRotationAnimationFactory__uget_animationInterfaceFactoryInterface(this), l_instanceId)
    Else
        Return LazyImageRotationAnimation__new_5(LazyImageRotationAnimationFactory__uget_layoutIndex(this), l_instanceId, LazyImageRotationAnimationFactory__uget_scaleProperties(this), LazyImageRotationAnimationFactory__uget_animationInterfaceFactoryInterface(this), jm_getOrCreateInstance_0(jgetf_animationBehaviorFactory(LazyImageRotationAnimationFactory__uget_animationInterfaceFactoryInterface(this))))
    EndIf
    Return 0
    Return 0
End Function
Function LazyImageRotationAnimationFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    LazyImageRotationAnimationFactory__uset_scaleProperties(this, l_scaleProperties)
    Return 0
    Return 0
End Function
; jstr jls_2ee170a416f13c69 "Using default AnimationBehaviorFactory with IndexedAnimationFactory"

