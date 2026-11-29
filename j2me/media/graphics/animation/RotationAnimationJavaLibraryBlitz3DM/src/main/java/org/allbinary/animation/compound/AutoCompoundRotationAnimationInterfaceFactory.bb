; jpackage org.allbinary.animation.compound
; jclass AutoCompoundRotationAnimationInterfaceFactory extends CompoundAnimationInterfaceFactory
Global AutoCompoundRotationAnimationInterfaceFactory__sinit% = 0
Function AutoCompoundRotationAnimationInterfaceFactory__clinit%()
    If (AutoCompoundRotationAnimationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    AutoCompoundRotationAnimationInterfaceFactory__sinit = 1
    CompoundAnimationInterfaceFactory__clinit()
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimationInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimationInterfaceFactory__init_2%(this%, p_basicAnimationInterfaceFactoryInterfaceArray%, p_animationBehaviorFactory%)
    Local l_basicAnimationInterfaceFactoryInterfaceArray%, l_animationBehaviorFactory%
    l_basicAnimationInterfaceFactoryInterfaceArray = p_basicAnimationInterfaceFactoryInterfaceArray
    l_animationBehaviorFactory = p_animationBehaviorFactory
    CompoundAnimationInterfaceFactory__init_2(this, l_basicAnimationInterfaceFactoryInterfaceArray, l_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AutoCompoundRotationAnimationInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimationInterfaceFactory__new_2%(p_basicAnimationInterfaceFactoryInterfaceArray%, p_animationBehaviorFactory%)
    Local this%
    AutoCompoundRotationAnimationInterfaceFactory__clinit()
    this = jnew(jcid_AutoCompoundRotationAnimationInterfaceFactory, jsize_AutoCompoundRotationAnimationInterfaceFactory)
    AutoCompoundRotationAnimationInterfaceFactory__init_2(this, p_basicAnimationInterfaceFactoryInterfaceArray, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AutoCompoundRotationAnimationInterfaceFactory__m_createArray_1__pI%(this%, p_size%)
    Local l_size%
    l_size = p_size
    Return jr_newArray(l_size)
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimationInterfaceFactory__m_createAnimation_1__pA%(this%, p_animationInterfaceArray%)
    Local l_animationInterfaceArray%
    l_animationInterfaceArray = p_animationInterfaceArray
    Return AutoCompoundRotationAnimation__new_2(l_animationInterfaceArray, jm_getOrCreateInstance_0(AutoCompoundRotationAnimationInterfaceFactory__uget_animationBehaviorFactory(this)))
    Return 0
    Return 0
End Function

