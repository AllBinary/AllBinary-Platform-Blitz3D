; jpackage org.allbinary.game.health
; jclass HealthBarAnimationInterfaceFactory extends Object implements AnimationInterfaceFactoryInterface ProceduralAnimationInterfaceFactoryInterface
Global HealthBarAnimationInterfaceFactory__sinit% = 0
Function HealthBarAnimationInterfaceFactory__clinit%()
    If (HealthBarAnimationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    HealthBarAnimationInterfaceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HealthBarAnimationInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function HealthBarAnimationInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthBarAnimationInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function HealthBarAnimationInterfaceFactory__new_0%()
    Local this%
    HealthBarAnimationInterfaceFactory__clinit()
    this = jnew(jcid_HealthBarAnimationInterfaceFactory, jsize_HealthBarAnimationInterfaceFactory)
    HealthBarAnimationInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HealthBarAnimationInterfaceFactory__m_getInstanceByLocation_2__pOI%(this%, p_layerInterface%, p_location%)
    Local l_layerInterface%, l_location%
    l_layerInterface = p_layerInterface
    l_location = p_location
    Return HealthBarThreedAnimation__new_2(l_layerInterface, l_location)
    Return 0
    Return 0
End Function
Function HealthBarAnimationInterfaceFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%
    l_instanceId = p_instanceId
    Return 0
    Return 0
    Return 0
End Function
Function HealthBarAnimationInterfaceFactory__m_getInstanceAnimation_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    Return 0
    Return 0
    Return 0
End Function
Function HealthBarAnimationInterfaceFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function

