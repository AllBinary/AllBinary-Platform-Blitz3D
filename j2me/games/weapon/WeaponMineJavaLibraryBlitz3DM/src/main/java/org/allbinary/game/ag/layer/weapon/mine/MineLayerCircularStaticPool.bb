; jpackage org.allbinary.game.ag.layer.weapon.mine
; jclass MineLayerCircularStaticPool extends Object
Global MineLayerCircularStaticPool__sinit% = 0
Global MineLayerCircularStaticPool__sv_WEAPON_LAYER_CIRCULAR_STATIC_POOL% = 0
Function MineLayerCircularStaticPool__sget_WEAPON_LAYER_CIRCULAR_STATIC_POOL%()
    MineLayerCircularStaticPool__clinit()
    Return MineLayerCircularStaticPool__sv_WEAPON_LAYER_CIRCULAR_STATIC_POOL
    Return 0
End Function
Function MineLayerCircularStaticPool__sset_WEAPON_LAYER_CIRCULAR_STATIC_POOL%(v%)
    MineLayerCircularStaticPool__clinit()
    MineLayerCircularStaticPool__sv_WEAPON_LAYER_CIRCULAR_STATIC_POOL = v
    Return v
    Return 0
End Function
Function MineLayerCircularStaticPool__clinit%()
    If (MineLayerCircularStaticPool__sinit <> 0) Then
        Return 0
    EndIf
    MineLayerCircularStaticPool__sinit = 1
    Object__clinit()
    MineLayerCircularStaticPool__sv_WEAPON_LAYER_CIRCULAR_STATIC_POOL = WeaponLayerCircularPool__new_0()
    Return 0
    Return 0
End Function
Function MineLayerCircularStaticPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function MineLayerCircularStaticPool__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MineLayerCircularStaticPool__initFields(this)
    Return 0
End Function
Function MineLayerCircularStaticPool__new_0%()
    Local this%
    MineLayerCircularStaticPool__clinit()
    this = jnew(jcid_MineLayerCircularStaticPool, jsize_MineLayerCircularStaticPool)
    MineLayerCircularStaticPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MineLayerCircularStaticPool__s_init_1__pO%(p_viewPositionFactoryInterface%)
    Local l_viewPositionFactoryInterface%
    MineLayerCircularStaticPool__clinit()
    l_viewPositionFactoryInterface = p_viewPositionFactoryInterface
    MineCountedPickedUpLayerInterfaceFactory__s_init_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initAllBinaryLayerCircularPool_2__hOI__xMineLayerFactory_int(MineLayerCircularStaticPool__sget_WEAPON_LAYER_CIRCULAR_STATIC_POOL(), MineLayerFactory__new_1(l_viewPositionFactoryInterface), 20)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MineLayerCircularStaticPool__s_getInstance_0%()
    MineLayerCircularStaticPool__clinit()
    Return MineLayerCircularStaticPool__sget_WEAPON_LAYER_CIRCULAR_STATIC_POOL()
    Return 0
    Return 0
End Function

