; jpackage org.allbinary.animation
; jclass VectorRotationAnimationInterfaceFactory extends Object implements AnimationInterfaceFactoryInterface
; jfield VectorRotationAnimationInterfaceFactory currentPoints basicColor animationBehaviorFactory
Global VectorRotationAnimationInterfaceFactory__sinit% = 0
Function VectorRotationAnimationInterfaceFactory__clinit%()
    If (VectorRotationAnimationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    VectorRotationAnimationInterfaceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function VectorRotationAnimationInterfaceFactory__initFields%(this%)
    VectorRotationAnimationInterfaceFactory__uset_currentPoints(this, jgetf_NULL_INT_ARRAY_ARRAY_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorRotationAnimationInterfaceFactory__uset_basicColor(this, jgetf_WHITE(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorRotationAnimationInterfaceFactory__init_3%(this%, p_currentPoints%, p_basicColor%, p_animationBehaviorFactory%)
    Local l_currentPoints%, l_basicColor%, l_animationBehaviorFactory%
    l_currentPoints = p_currentPoints
    l_basicColor = p_basicColor
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorRotationAnimationInterfaceFactory__initFields(this)
    VectorRotationAnimationInterfaceFactory__uset_currentPoints(this, l_currentPoints)
    jm_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorRotationAnimationInterfaceFactory__uset_animationBehaviorFactory(this, l_animationBehaviorFactory)
    Return 0
    Return 0
End Function
Function VectorRotationAnimationInterfaceFactory__new_3%(p_currentPoints%, p_basicColor%, p_animationBehaviorFactory%)
    Local this%
    VectorRotationAnimationInterfaceFactory__clinit()
    this = jnew(jcid_VectorRotationAnimationInterfaceFactory, jsize_VectorRotationAnimationInterfaceFactory)
    VectorRotationAnimationInterfaceFactory__init_3(this, p_currentPoints, p_basicColor, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VectorRotationAnimationInterfaceFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%
    l_instanceId = p_instanceId
    Return VectorRotationAnimation__new_3(VectorRotationAnimationInterfaceFactory__uget_currentPoints(this), jm_getBasicColorP_0(this), jm_getOrCreateInstance_0(VectorRotationAnimationInterfaceFactory__uget_animationBehaviorFactory(this)))
    Return 0
    Return 0
End Function
Function VectorRotationAnimationInterfaceFactory__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    VectorRotationAnimationInterfaceFactory__uset_basicColor(this, l_basicColor)
    Return 0
    Return 0
End Function
Function VectorRotationAnimationInterfaceFactory__m_getBasicColorP_0%(this%)
    Return VectorRotationAnimationInterfaceFactory__uget_basicColor(this)
    Return 0
    Return 0
End Function
Function VectorRotationAnimationInterfaceFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function

