; jpackage org.allbinary.animation
; jclass SingletonAnimationInterfaceFactory extends Object implements AnimationInterfaceFactoryInterface ProceduralAnimationInterfaceFactoryInterface
; jfield SingletonAnimationInterfaceFactory animationInterface
Global SingletonAnimationInterfaceFactory__sinit% = 0
Function SingletonAnimationInterfaceFactory__clinit%()
    If (SingletonAnimationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    SingletonAnimationInterfaceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SingletonAnimationInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SingletonAnimationInterfaceFactory__init_1%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SingletonAnimationInterfaceFactory__initFields(this)
    SingletonAnimationInterfaceFactory__uset_animationInterface(this, l_animationInterface)
    Return 0
    Return 0
End Function
Function SingletonAnimationInterfaceFactory__new_1%(p_animationInterface%)
    Local this%
    SingletonAnimationInterfaceFactory__clinit()
    this = jnew(jcid_SingletonAnimationInterfaceFactory, jsize_SingletonAnimationInterfaceFactory)
    SingletonAnimationInterfaceFactory__init_1(this, p_animationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SingletonAnimationInterfaceFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%
    l_instanceId = p_instanceId
    Return SingletonAnimationInterfaceFactory__uget_animationInterface(this)
    Return 0
    Return 0
End Function
Function SingletonAnimationInterfaceFactory__m_getInstanceAnimation_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    Return SingletonAnimationInterfaceFactory__uget_animationInterface(this)
    Return 0
    Return 0
End Function
Function SingletonAnimationInterfaceFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function

