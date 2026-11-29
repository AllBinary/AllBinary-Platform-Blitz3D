; jpackage org.allbinary.animation.compound
; jclass SimultaneousCompoundIndexedAnimationInterfaceFactory extends CompoundAnimationInterfaceFactory
Global SimultaneousCompoundIndexedAnimationInterfaceFactory__sinit% = 0
Function SimultaneousCompoundIndexedAnimationInterfaceFactory__clinit%()
    If (SimultaneousCompoundIndexedAnimationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    SimultaneousCompoundIndexedAnimationInterfaceFactory__sinit = 1
    CompoundAnimationInterfaceFactory__clinit()
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimationInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimationInterfaceFactory__init_2%(this%, p_basicAnimationInterfaceFactoryInterfaceArray%, p_animationBehaviorFactory%)
    Local l_basicAnimationInterfaceFactoryInterfaceArray%, l_animationBehaviorFactory%
    l_basicAnimationInterfaceFactoryInterfaceArray = p_basicAnimationInterfaceFactoryInterfaceArray
    l_animationBehaviorFactory = p_animationBehaviorFactory
    CompoundAnimationInterfaceFactory__init_2(this, l_basicAnimationInterfaceFactoryInterfaceArray, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimultaneousCompoundIndexedAnimationInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimationInterfaceFactory__new_2%(p_basicAnimationInterfaceFactoryInterfaceArray%, p_animationBehaviorFactory%)
    Local this%
    SimultaneousCompoundIndexedAnimationInterfaceFactory__clinit()
    this = jnew(jcid_SimultaneousCompoundIndexedAnimationInterfaceFactory, jsize_SimultaneousCompoundIndexedAnimationInterfaceFactory)
    SimultaneousCompoundIndexedAnimationInterfaceFactory__init_2(this, p_basicAnimationInterfaceFactoryInterfaceArray, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimationInterfaceFactory__m_createArray_1__pI%(this%, p_size%)
    Local l_size%
    l_size = p_size
    Return jr_newArray(l_size)
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexedAnimationInterfaceFactory__m_createAnimation_1__pA%(this%, p_animationArray%)
    Local l_animationArray%
    l_animationArray = p_animationArray
    Return SimultaneousCompoundIndexedAnimation__new_2(l_animationArray, jm_getOrCreateInstance_0(SimultaneousCompoundIndexedAnimationInterfaceFactory__uget_animationBehaviorFactory(this)))
    Return 0
    Return 0
End Function

