; jpackage org.allbinary.animation.compound
; jclass CompoundRotationAnimationInterfaceFactory extends CompoundAnimationInterfaceFactory
Global CompoundRotationAnimationInterfaceFactory__sinit% = 0
Function CompoundRotationAnimationInterfaceFactory__clinit%()
    If (CompoundRotationAnimationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    CompoundRotationAnimationInterfaceFactory__sinit = 1
    CompoundAnimationInterfaceFactory__clinit()
    Return 0
    Return 0
End Function
Function CompoundRotationAnimationInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CompoundRotationAnimationInterfaceFactory__init_2%(this%, p_basicAnimationInterfaceFactoryInterfaceArray%, p_animationBehaviorFactory%)
    Local l_basicAnimationInterfaceFactoryInterfaceArray%, l_animationBehaviorFactory%
    l_basicAnimationInterfaceFactoryInterfaceArray = p_basicAnimationInterfaceFactoryInterfaceArray
    l_animationBehaviorFactory = p_animationBehaviorFactory
    CompoundAnimationInterfaceFactory__init_2(this, l_basicAnimationInterfaceFactoryInterfaceArray, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompoundRotationAnimationInterfaceFactory__initFields(this)
    If (l_animationBehaviorFactory = AnimationBehaviorFactory__s_getInstance_0()) Then
        ForcedLogUtil__s_log_2__hSO(jr_str(jls_2ee170a416f13c69), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CompoundRotationAnimationInterfaceFactory__new_2%(p_basicAnimationInterfaceFactoryInterfaceArray%, p_animationBehaviorFactory%)
    Local this%
    CompoundRotationAnimationInterfaceFactory__clinit()
    this = jnew(jcid_CompoundRotationAnimationInterfaceFactory, jsize_CompoundRotationAnimationInterfaceFactory)
    CompoundRotationAnimationInterfaceFactory__init_2(this, p_basicAnimationInterfaceFactoryInterfaceArray, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompoundRotationAnimationInterfaceFactory__m_createArray_1__pI%(this%, p_size%)
    Local l_size%
    l_size = p_size
    Return jr_newArray(l_size)
    Return 0
    Return 0
End Function
Function CompoundRotationAnimationInterfaceFactory__m_createAnimation_1__pA%(this%, p_animationInterfaceArray%)
    Local l_animationInterfaceArray%
    l_animationInterfaceArray = p_animationInterfaceArray
    Return CompoundRotationAnimation__new_2(l_animationInterfaceArray, jm_getOrCreateInstance_0(CompoundRotationAnimationInterfaceFactory__uget_animationBehaviorFactory(this)))
    Return 0
    Return 0
End Function
; jstr jls_2ee170a416f13c69 "Using default AnimationBehaviorFactory with IndexedAnimationFactory"

