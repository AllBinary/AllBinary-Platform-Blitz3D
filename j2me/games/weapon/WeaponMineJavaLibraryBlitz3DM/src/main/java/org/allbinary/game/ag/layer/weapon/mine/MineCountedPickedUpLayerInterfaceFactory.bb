; jpackage org.allbinary.game.ag.layer.weapon.mine
; jclass MineCountedPickedUpLayerInterfaceFactory extends CountedPickedUpLayerInterfaceFactory
; jfield MineCountedPickedUpLayerInterfaceFactory weaponLayerCircularStaticPool weaponProperties smallIntegerSingletonFactory
Global MineCountedPickedUpLayerInterfaceFactory__sinit% = 0
Global MineCountedPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface% = 0
Function MineCountedPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface%()
    MineCountedPickedUpLayerInterfaceFactory__clinit()
    Return MineCountedPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface
    Return 0
End Function
Function MineCountedPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface%(v%)
    MineCountedPickedUpLayerInterfaceFactory__clinit()
    MineCountedPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = v
    Return v
    Return 0
End Function
Function MineCountedPickedUpLayerInterfaceFactory__clinit%()
    If (MineCountedPickedUpLayerInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    MineCountedPickedUpLayerInterfaceFactory__sinit = 1
    CountedPickedUpLayerInterfaceFactory__clinit()
    MineCountedPickedUpLayerInterfaceFactory__sv_pickedUpLayerInterfaceFactoryInterface = CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY()
    Return 0
    Return 0
End Function
Function MineCountedPickedUpLayerInterfaceFactory__initFields%(this%)
    MineCountedPickedUpLayerInterfaceFactory__uset_weaponLayerCircularStaticPool(this, MineLayerCircularStaticPool__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MineCountedPickedUpLayerInterfaceFactory__uset_weaponProperties(this, WeaponProperties__new_5(($FFFFFFFF), ($FFFFFFFF), 0, 8000, jr_i16(10)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MineCountedPickedUpLayerInterfaceFactory__uset_smallIntegerSingletonFactory(this, SmallIntegerSingletonFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MineCountedPickedUpLayerInterfaceFactory__s_init_0%()
    MineCountedPickedUpLayerInterfaceFactory__clinit()
    MineCountedPickedUpLayerInterfaceFactory__sset_pickedUpLayerInterfaceFactoryInterface(MineCountedPickedUpLayerInterfaceFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MineCountedPickedUpLayerInterfaceFactory__init_0%(this%)
    CountedPickedUpLayerInterfaceFactory__init_3(this, jgetf_MINE(PickedUpLayerTypeFactory__s_getInstance_0()), IconLayerFactory__s_getInstance_3__hUII(jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_DROP_ICON_RESOURCE(MineWeaponResources__s_getInstance_0())), 0), 10, 10), jm_getInstance_1__hI(jm_get_1__hS(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0(), jgetf_DROP_RESOURCE(MineWeaponResources__s_getInstance_0())), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MineCountedPickedUpLayerInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function MineCountedPickedUpLayerInterfaceFactory__new_0%()
    Local this%
    MineCountedPickedUpLayerInterfaceFactory__clinit()
    this = jnew(jcid_MineCountedPickedUpLayerInterfaceFactory, jsize_MineCountedPickedUpLayerInterfaceFactory)
    MineCountedPickedUpLayerInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MineCountedPickedUpLayerInterfaceFactory__s_getInstance_0%()
    MineCountedPickedUpLayerInterfaceFactory__clinit()
    Return MineCountedPickedUpLayerInterfaceFactory__sget_pickedUpLayerInterfaceFactoryInterface()
    Return 0
    Return 0
End Function
Function MineCountedPickedUpLayerInterfaceFactory__m_getTotal_0%(this%)
    Return 3
    Return 0
    Return 0
End Function
Function MineCountedPickedUpLayerInterfaceFactory__m_getNextInstance_4__pOIII%(this%, p_hashtable%, p_x%, p_y%, p_z%)
    Local l_hashtable%, l_x%, l_y%, l_z%, l_sourceLayerInterface%, l_angle%, l_scoreableInterface%
    l_hashtable = p_hashtable
    l_x = p_x
    l_y = p_y
    l_z = p_z
    l_sourceLayerInterface = jm_get_1__hO__xAny(l_hashtable, jm_getAt_1__hI(MineCountedPickedUpLayerInterfaceFactory__uget_smallIntegerSingletonFactory(this), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_angle = jm_get_1__hO__xAny(l_hashtable, jm_getAt_1__hI(MineCountedPickedUpLayerInterfaceFactory__uget_smallIntegerSingletonFactory(this), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scoreableInterface = l_sourceLayerInterface
    Return jm_getInstanceWeaponLayer_8__hOIIIIIOO(MineCountedPickedUpLayerInterfaceFactory__uget_weaponLayerCircularStaticPool(this), l_sourceLayerInterface, l_x, l_y, l_z, jm_intValue_0(l_angle), 0, MineCountedPickedUpLayerInterfaceFactory__uget_weaponProperties(this), l_scoreableInterface)
    Return 0
    Return 0
End Function

