; jpackage org.allbinary.game.ag.layer.pickup.health
; jclass HealPickedUpLayerInterfaceFactory extends PickedUpLayerInterfaceFactory implements PickupProcessorInterface
; jfield HealPickedUpLayerInterfaceFactory pool
Global HealPickedUpLayerInterfaceFactory__sinit% = 0
Global HealPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface% = 0
Function HealPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface%()
    HealPickedUpLayerInterfaceFactory__clinit()
    Return HealPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface
    Return 0
End Function
Function HealPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface%(v%)
    HealPickedUpLayerInterfaceFactory__clinit()
    HealPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = v
    Return v
    Return 0
End Function
Function HealPickedUpLayerInterfaceFactory__clinit%()
    If (HealPickedUpLayerInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    HealPickedUpLayerInterfaceFactory__sinit = 1
    PickedUpLayerInterfaceFactory__clinit()
    HealPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY()
    Return 0
    Return 0
End Function
Function HealPickedUpLayerInterfaceFactory__initFields%(this%)
    HealPickedUpLayerInterfaceFactory__uset_pool(this, HealLayerCircularStaticPool__new_2(HealLayerFactory__new_0(), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealPickedUpLayerInterfaceFactory__s_init_0%()
    HealPickedUpLayerInterfaceFactory__clinit()
    HealPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface(HealPickedUpLayerInterfaceFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealPickedUpLayerInterfaceFactory__init_0%(this%)
    PickedUpLayerInterfaceFactory__init_3(this, jgetf_HEAL(PickedUpLayerTypeFactory__s_getInstance_0()), IconLayerFactory__s_getInstance_3__hUII(jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_RESOURCE(HealthResources__s_getInstance_0())), 0), 10, 10), jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_RESOURCE(HealthResources__s_getInstance_0())), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealPickedUpLayerInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function HealPickedUpLayerInterfaceFactory__new_0%()
    Local this%
    HealPickedUpLayerInterfaceFactory__clinit()
    this = jnew(jcid_HealPickedUpLayerInterfaceFactory, jsize_HealPickedUpLayerInterfaceFactory)
    HealPickedUpLayerInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HealPickedUpLayerInterfaceFactory__m_getTotal_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function HealPickedUpLayerInterfaceFactory__s_getInstance_0%()
    HealPickedUpLayerInterfaceFactory__clinit()
    Return HealPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface()
    Return 0
    Return 0
End Function
Function HealPickedUpLayerInterfaceFactory__m_process_1__pO%(this%, p_sourceLayerInterface%)
    Local l_sourceLayerInterface%
    l_sourceLayerInterface = p_sourceLayerInterface
    jm_visit_1__hO__xAllBinaryLayer(HealPickedUpLayerInterfaceFactory__uget_pool(this), l_sourceLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

