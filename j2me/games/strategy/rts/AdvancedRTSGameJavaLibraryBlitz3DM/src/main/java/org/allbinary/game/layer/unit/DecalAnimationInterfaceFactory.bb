; jpackage org.allbinary.game.layer.unit
; jclass DecalAnimationInterfaceFactory extends Object
Global DecalAnimationInterfaceFactory__sinit% = 0
Global DecalAnimationInterfaceFactory__sv_instance% = 0
Function DecalAnimationInterfaceFactory__sget_instance%()
    DecalAnimationInterfaceFactory__clinit()
    Return DecalAnimationInterfaceFactory__sv_instance
    Return 0
End Function
Function DecalAnimationInterfaceFactory__sset_instance%(v%)
    DecalAnimationInterfaceFactory__clinit()
    DecalAnimationInterfaceFactory__sv_instance = v
    Return v
    Return 0
End Function
Function DecalAnimationInterfaceFactory__clinit%()
    If (DecalAnimationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    DecalAnimationInterfaceFactory__sinit = 1
    Object__clinit()
    DecalAnimationInterfaceFactory__sv_instance = DecalAnimationInterfaceFactory__new_0()
    Return 0
    Return 0
End Function
Function DecalAnimationInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function DecalAnimationInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DecalAnimationInterfaceFactory__initFields(this)
    Return 0
End Function
Function DecalAnimationInterfaceFactory__new_0%()
    Local this%
    DecalAnimationInterfaceFactory__clinit()
    this = jnew(jcid_DecalAnimationInterfaceFactory, jsize_DecalAnimationInterfaceFactory)
    DecalAnimationInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DecalAnimationInterfaceFactory__s_getInstance_0%()
    DecalAnimationInterfaceFactory__clinit()
    Return DecalAnimationInterfaceFactory__sget_instance()
    Return 0
    Return 0
End Function
Function DecalAnimationInterfaceFactory__m_getAnimationFactory_2__pOO%(this%, p_basicGameResources%, p_basicColor%)
    Local l_basicGameResources%, l_basicColor%, l_animationInterfaceFactoryInterface%
    l_basicGameResources = p_basicGameResources
    l_basicColor = p_basicColor
    l_animationInterfaceFactoryInterface = 0
    If (l_basicColor = jgetf_RED(BasicColorFactory__s_getInstance_0())) Then
        l_animationInterfaceFactoryInterface = jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_RESOURCE(l_basicGameResources))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_animationInterfaceFactoryInterface = NullRotationAnimationFactory__s_getFactoryInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_animationInterfaceFactoryInterface
    Return 0
    Return 0
End Function

