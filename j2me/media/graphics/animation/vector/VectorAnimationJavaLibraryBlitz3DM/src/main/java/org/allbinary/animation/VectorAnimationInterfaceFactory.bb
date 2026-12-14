; jpackage org.allbinary.animation
; jclass VectorAnimationInterfaceFactory extends Object implements AnimationInterfaceFactoryInterface
; jfield VectorAnimationInterfaceFactory currentPoints basicColor animationBehaviorFactory
Global VectorAnimationInterfaceFactory__sinit% = 0
Function VectorAnimationInterfaceFactory__clinit%()
    If (VectorAnimationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    VectorAnimationInterfaceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function VectorAnimationInterfaceFactory__initFields%(this%)
    VectorAnimationInterfaceFactory__uset_basicColor(this, jgetf_WHITE(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorAnimationInterfaceFactory__init_3%(this%, p_currentPoints%, p_basicColor%, p_animationBehaviorFactory%)
    Local l_currentPoints%, l_basicColor%, l_animationBehaviorFactory%
    l_currentPoints = p_currentPoints
    l_basicColor = p_basicColor
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorAnimationInterfaceFactory__initFields(this)
    VectorAnimationInterfaceFactory__uset_currentPoints(this, l_currentPoints)
    jm_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorAnimationInterfaceFactory__uset_animationBehaviorFactory(this, l_animationBehaviorFactory)
    Return 0
    Return 0
End Function
Function VectorAnimationInterfaceFactory__new_3%(p_currentPoints%, p_basicColor%, p_animationBehaviorFactory%)
    Local this%
    VectorAnimationInterfaceFactory__clinit()
    this = jnew(jcid_VectorAnimationInterfaceFactory, jsize_VectorAnimationInterfaceFactory)
    VectorAnimationInterfaceFactory__init_3(this, p_currentPoints, p_basicColor, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VectorAnimationInterfaceFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%
    l_instanceId = p_instanceId
    Return VectorAnimation__new_3(VectorAnimationInterfaceFactory__uget_currentPoints(this), jm_getBasicColorP_0(this), jm_getOrCreateInstance_0(VectorAnimationInterfaceFactory__uget_animationBehaviorFactory(this)))
    Return 0
    Return 0
End Function
Function VectorAnimationInterfaceFactory__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    VectorAnimationInterfaceFactory__uset_basicColor(this, l_basicColor)
    Return 0
    Return 0
End Function
Function VectorAnimationInterfaceFactory__m_getBasicColorP_0%(this%)
    Return VectorAnimationInterfaceFactory__uget_basicColor(this)
    Return 0
    Return 0
End Function
Function VectorAnimationInterfaceFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function

