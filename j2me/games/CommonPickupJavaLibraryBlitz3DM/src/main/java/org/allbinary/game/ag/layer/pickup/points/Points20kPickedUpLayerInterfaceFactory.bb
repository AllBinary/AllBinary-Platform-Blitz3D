; jpackage org.allbinary.game.ag.layer.pickup.points
; jclass Points20kPickedUpLayerInterfaceFactory extends PickedUpLayerInterfaceFactory implements PickupProcessorInterface
; jfield Points20kPickedUpLayerInterfaceFactory pool
Global Points20kPickedUpLayerInterfaceFactory__sinit% = 0
Global Points20kPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface% = 0
Function Points20kPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface%()
    Points20kPickedUpLayerInterfaceFactory__clinit()
    Return Points20kPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface
    Return 0
End Function
Function Points20kPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface%(v%)
    Points20kPickedUpLayerInterfaceFactory__clinit()
    Points20kPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = v
    Return v
    Return 0
End Function
Function Points20kPickedUpLayerInterfaceFactory__clinit%()
    If (Points20kPickedUpLayerInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    Points20kPickedUpLayerInterfaceFactory__sinit = 1
    PickedUpLayerInterfaceFactory__clinit()
    Points20kPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY()
    Return 0
    Return 0
End Function
Function Points20kPickedUpLayerInterfaceFactory__initFields%(this%)
    Points20kPickedUpLayerInterfaceFactory__uset_pool(this, PointsLayerCircularStaticPool__new_2(PointsLayerFactory__new_1((jm_getCompetitionValue_0(GameConfigurationUtil__s_getInstance_0()) * 20000)), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Points20kPickedUpLayerInterfaceFactory__s_init_0%()
    Points20kPickedUpLayerInterfaceFactory__clinit()
    Points20kPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface(Points20kPickedUpLayerInterfaceFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Points20kPickedUpLayerInterfaceFactory__init_0%(this%)
    PickedUpLayerInterfaceFactory__init_3(this, jgetf_POINTS(PickedUpLayerTypeFactory__s_getInstance_0()), IconLayerFactory__s_getInstance_3__hUII(jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_RESOURCE_2(PointsResources__s_getInstance_0())), 0), 10, 10), jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_RESOURCE_2(PointsResources__s_getInstance_0())), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Points20kPickedUpLayerInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function Points20kPickedUpLayerInterfaceFactory__new_0%()
    Local this%
    Points20kPickedUpLayerInterfaceFactory__clinit()
    this = jnew(jcid_Points20kPickedUpLayerInterfaceFactory, jsize_Points20kPickedUpLayerInterfaceFactory)
    Points20kPickedUpLayerInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Points20kPickedUpLayerInterfaceFactory__m_getTotal_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function Points20kPickedUpLayerInterfaceFactory__s_getInstance_0%()
    Points20kPickedUpLayerInterfaceFactory__clinit()
    Return Points20kPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface()
    Return 0
    Return 0
End Function
Function Points20kPickedUpLayerInterfaceFactory__m_process_1__pO%(this%, p_sourceLayerInterface%)
    Local l_sourceLayerInterface%
    l_sourceLayerInterface = p_sourceLayerInterface
    jm_visit_1__hO__xAllBinaryLayer(Points20kPickedUpLayerInterfaceFactory__uget_pool(this), l_sourceLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

