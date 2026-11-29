; jpackage org.allbinary.game.health
; jclass HealthBarFactory extends Object
Global HealthBarFactory__sinit% = 0
Function HealthBarFactory__clinit%()
    If (HealthBarFactory__sinit <> 0) Then
        Return 0
    EndIf
    HealthBarFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HealthBarFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function HealthBarFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HealthBarFactory__initFields(this)
    Return 0
End Function
Function HealthBarFactory__new_0%()
    Local this%
    HealthBarFactory__clinit()
    this = jnew(jcid_HealthBarFactory, jsize_HealthBarFactory)
    HealthBarFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HealthBarFactory__m_getInstance_4__pOOII%(this%, p_layerInterface%, p_healthInterface%, p_location%, p_direction%)
    Local l_layerInterface%, l_healthInterface%, l_location%, l_direction%, l_featuredAnimationInterfaceFactoryInterfaceFactory%
    Local l_healthBarAnimationInterfaceFactory%
    l_layerInterface = p_layerInterface
    l_healthInterface = p_healthInterface
    l_location = p_location
    l_direction = p_direction
    If (jm_isAnyThreed_0(OpenGLFeatureUtil__s_getInstance_0()) <> 0) Then
        l_featuredAnimationInterfaceFactoryInterfaceFactory = FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_healthBarAnimationInterfaceFactory = jm_get_1__hS(l_featuredAnimationInterfaceFactoryInterfaceFactory, Health__sget_NAME())
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return HealthBar__new_4(l_layerInterface, l_healthInterface, jm_getInstanceByLocation_2__hOI(l_healthBarAnimationInterfaceFactory, l_layerInterface, l_location), l_direction)
    Else
        Return HealthBar__new_4(l_layerInterface, l_healthInterface, HealthBarTwodAnimation__new_2(l_layerInterface, l_location), l_direction)
    EndIf
    Return 0
    Return 0
End Function

