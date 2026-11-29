; jpackage org.allbinary.animation.compound
; jclass SimultaneousCompoundRotationAnimationInterfaceFactory extends CompoundAnimationInterfaceFactory
Global SimultaneousCompoundRotationAnimationInterfaceFactory__sinit% = 0
Function SimultaneousCompoundRotationAnimationInterfaceFactory__clinit%()
    If (SimultaneousCompoundRotationAnimationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    SimultaneousCompoundRotationAnimationInterfaceFactory__sinit = 1
    CompoundAnimationInterfaceFactory__clinit()
    Return 0
    Return 0
End Function
Function SimultaneousCompoundRotationAnimationInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SimultaneousCompoundRotationAnimationInterfaceFactory__init_2%(this%, p_basicAnimationInterfaceFactoryInterfaceArray%, p_animationBehaviorFactory%)
    Local l_basicAnimationInterfaceFactoryInterfaceArray%, l_animationBehaviorFactory%
    l_basicAnimationInterfaceFactoryInterfaceArray = p_basicAnimationInterfaceFactoryInterfaceArray
    l_animationBehaviorFactory = p_animationBehaviorFactory
    CompoundAnimationInterfaceFactory__init_2(this, l_basicAnimationInterfaceFactoryInterfaceArray, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimultaneousCompoundRotationAnimationInterfaceFactory__initFields(this)
    If (l_animationBehaviorFactory = AnimationBehaviorFactory__s_getInstance_0()) Then
        ForcedLogUtil__s_log_2__hSO(jr_str(jls_2ee170a416f13c69), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function SimultaneousCompoundRotationAnimationInterfaceFactory__new_2%(p_basicAnimationInterfaceFactoryInterfaceArray%, p_animationBehaviorFactory%)
    Local this%
    SimultaneousCompoundRotationAnimationInterfaceFactory__clinit()
    this = jnew(jcid_SimultaneousCompoundRotationAnimationInterfaceFactory, jsize_SimultaneousCompoundRotationAnimationInterfaceFactory)
    SimultaneousCompoundRotationAnimationInterfaceFactory__init_2(this, p_basicAnimationInterfaceFactoryInterfaceArray, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimultaneousCompoundRotationAnimationInterfaceFactory__m_createArray_1__pI%(this%, p_size%)
    Local l_size%
    l_size = p_size
    Return jr_newArray(l_size)
    Return 0
    Return 0
End Function
Function SimultaneousCompoundRotationAnimationInterfaceFactory__m_createAnimation_1__pA%(this%, p_animationInterfaceArray%)
    Local l_animationInterfaceArray%
    l_animationInterfaceArray = p_animationInterfaceArray
    Return SimultaneousCompoundRotationAnimation__new_2(l_animationInterfaceArray, jm_getOrCreateInstance_0(SimultaneousCompoundRotationAnimationInterfaceFactory__uget_animationBehaviorFactory(this)))
    Return 0
    Return 0
End Function
; jstr jls_2ee170a416f13c69 "Using default AnimationBehaviorFactory with IndexedAnimationFactory"

