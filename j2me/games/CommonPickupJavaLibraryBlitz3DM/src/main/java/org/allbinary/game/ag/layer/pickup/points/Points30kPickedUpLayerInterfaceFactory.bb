; jpackage org.allbinary.game.ag.layer.pickup.points
; jclass Points30kPickedUpLayerInterfaceFactory extends PickedUpLayerInterfaceFactory implements PickupProcessorInterface
; jfield Points30kPickedUpLayerInterfaceFactory pool
Global Points30kPickedUpLayerInterfaceFactory__sinit% = 0
Global Points30kPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface% = 0
Function Points30kPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface%()
    Points30kPickedUpLayerInterfaceFactory__clinit()
    Return Points30kPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface
    Return 0
End Function
Function Points30kPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface%(v%)
    Points30kPickedUpLayerInterfaceFactory__clinit()
    Points30kPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = v
    Return v
    Return 0
End Function
Function Points30kPickedUpLayerInterfaceFactory__clinit%()
    If (Points30kPickedUpLayerInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    Points30kPickedUpLayerInterfaceFactory__sinit = 1
    PickedUpLayerInterfaceFactory__clinit()
    Points30kPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY()
    Return 0
    Return 0
End Function
Function Points30kPickedUpLayerInterfaceFactory__initFields%(this%)
    Points30kPickedUpLayerInterfaceFactory__uset_pool(this, PointsLayerCircularStaticPool__new_2(PointsLayerFactory__new_1((jm_getCompetitionValue_0(GameConfigurationUtil__s_getInstance_0()) * 30000)), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Points30kPickedUpLayerInterfaceFactory__s_init_0%()
    Points30kPickedUpLayerInterfaceFactory__clinit()
    Points30kPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface(Points30kPickedUpLayerInterfaceFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Points30kPickedUpLayerInterfaceFactory__init_0%(this%)
    PickedUpLayerInterfaceFactory__init_3(this, jgetf_POINTS(PickedUpLayerTypeFactory__s_getInstance_0()), IconLayerFactory__s_getInstance_3__hUII(jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_RESOURCE_3(PointsResources__s_getInstance_0())), 0), 10, 10), jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_RESOURCE_3(PointsResources__s_getInstance_0())), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Points30kPickedUpLayerInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function Points30kPickedUpLayerInterfaceFactory__new_0%()
    Local this%
    Points30kPickedUpLayerInterfaceFactory__clinit()
    this = jnew(jcid_Points30kPickedUpLayerInterfaceFactory, jsize_Points30kPickedUpLayerInterfaceFactory)
    Points30kPickedUpLayerInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Points30kPickedUpLayerInterfaceFactory__m_getTotal_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function Points30kPickedUpLayerInterfaceFactory__s_getInstance_0%()
    Points30kPickedUpLayerInterfaceFactory__clinit()
    Return Points30kPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface()
    Return 0
    Return 0
End Function
Function Points30kPickedUpLayerInterfaceFactory__m_process_1__pO%(this%, p_sourceLayerInterface%)
    Local l_sourceLayerInterface%
    l_sourceLayerInterface = p_sourceLayerInterface
    jm_visit_1__hO__xAllBinaryLayer(Points30kPickedUpLayerInterfaceFactory__uget_pool(this), l_sourceLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

