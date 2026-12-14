; jpackage org.allbinary.game.ag.layer.pickup.life
; jclass LifePickedUpLayerInterfaceFactory extends PickedUpLayerInterfaceFactory implements PickupProcessorInterface
; jfield LifePickedUpLayerInterfaceFactory pool
Global LifePickedUpLayerInterfaceFactory__sinit% = 0
Global LifePickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface% = 0
Function LifePickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface%()
    LifePickedUpLayerInterfaceFactory__clinit()
    Return LifePickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface
    Return 0
End Function
Function LifePickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface%(v%)
    LifePickedUpLayerInterfaceFactory__clinit()
    LifePickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = v
    Return v
    Return 0
End Function
Function LifePickedUpLayerInterfaceFactory__clinit%()
    If (LifePickedUpLayerInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    LifePickedUpLayerInterfaceFactory__sinit = 1
    PickedUpLayerInterfaceFactory__clinit()
    LifePickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY()
    Return 0
    Return 0
End Function
Function LifePickedUpLayerInterfaceFactory__initFields%(this%)
    LifePickedUpLayerInterfaceFactory__uset_pool(this, LifeLayerCircularStaticPool__new_2(LifeLayerFactory__new_0(), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LifePickedUpLayerInterfaceFactory__s_init_0%()
    LifePickedUpLayerInterfaceFactory__clinit()
    LifePickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface(LifePickedUpLayerInterfaceFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LifePickedUpLayerInterfaceFactory__init_0%(this%)
    PickedUpLayerInterfaceFactory__init_3(this, jgetf_LIFE(PickedUpLayerTypeFactory__s_getInstance_0()), IconLayerFactory__s_getInstance_3__hUII(jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_RESOURCE(LifeResources__s_getInstance_0())), 0), 10, 10), jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_RESOURCE(LifeResources__s_getInstance_0())), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LifePickedUpLayerInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function LifePickedUpLayerInterfaceFactory__new_0%()
    Local this%
    LifePickedUpLayerInterfaceFactory__clinit()
    this = jnew(jcid_LifePickedUpLayerInterfaceFactory, jsize_LifePickedUpLayerInterfaceFactory)
    LifePickedUpLayerInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LifePickedUpLayerInterfaceFactory__m_getTotal_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function LifePickedUpLayerInterfaceFactory__s_getInstance_0%()
    LifePickedUpLayerInterfaceFactory__clinit()
    Return LifePickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface()
    Return 0
    Return 0
End Function
Function LifePickedUpLayerInterfaceFactory__m_process_1__pO%(this%, p_sourceLayerInterface%)
    Local l_sourceLayerInterface%
    l_sourceLayerInterface = p_sourceLayerInterface
    jm_visit_1__hO__xAllBinaryLayer(LifePickedUpLayerInterfaceFactory__uget_pool(this), l_sourceLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

