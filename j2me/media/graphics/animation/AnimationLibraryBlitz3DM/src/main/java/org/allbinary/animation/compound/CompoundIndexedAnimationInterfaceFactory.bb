; jpackage org.allbinary.animation.compound
; jclass CompoundIndexedAnimationInterfaceFactory extends CompoundAnimationInterfaceFactory
Global CompoundIndexedAnimationInterfaceFactory__sinit% = 0
Function CompoundIndexedAnimationInterfaceFactory__clinit%()
    If (CompoundIndexedAnimationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    CompoundIndexedAnimationInterfaceFactory__sinit = 1
    CompoundAnimationInterfaceFactory__clinit()
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimationInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimationInterfaceFactory__init_2%(this%, p_basicAnimationInterfaceFactoryInterfaceArray%, p_animationBehaviorFactory%)
    Local l_basicAnimationInterfaceFactoryInterfaceArray%, l_animationBehaviorFactory%
    l_basicAnimationInterfaceFactoryInterfaceArray = p_basicAnimationInterfaceFactoryInterfaceArray
    l_animationBehaviorFactory = p_animationBehaviorFactory
    CompoundAnimationInterfaceFactory__init_2(this, l_basicAnimationInterfaceFactoryInterfaceArray, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompoundIndexedAnimationInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimationInterfaceFactory__new_2%(p_basicAnimationInterfaceFactoryInterfaceArray%, p_animationBehaviorFactory%)
    Local this%
    CompoundIndexedAnimationInterfaceFactory__clinit()
    this = jnew(jcid_CompoundIndexedAnimationInterfaceFactory, jsize_CompoundIndexedAnimationInterfaceFactory)
    CompoundIndexedAnimationInterfaceFactory__init_2(this, p_basicAnimationInterfaceFactoryInterfaceArray, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompoundIndexedAnimationInterfaceFactory__m_createArray_1__pI%(this%, p_size%)
    Local l_size%
    l_size = p_size
    Return jr_newArray(l_size)
    Return 0
    Return 0
End Function
Function CompoundIndexedAnimationInterfaceFactory__m_createAnimation_1__pA%(this%, p_animationArray%)
    Local l_animationArray%
    l_animationArray = p_animationArray
    Return CompoundIndexedAnimation__new_2(l_animationArray, jm_getOrCreateInstance_0(CompoundIndexedAnimationInterfaceFactory__uget_animationBehaviorFactory(this)))
    Return 0
    Return 0
End Function

