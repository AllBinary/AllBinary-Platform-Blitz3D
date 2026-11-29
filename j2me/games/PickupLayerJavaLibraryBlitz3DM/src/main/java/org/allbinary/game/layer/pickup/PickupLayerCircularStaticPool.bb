; jpackage org.allbinary.game.layer.pickup
; jclass PickupLayerCircularStaticPool extends AllBinaryLayerCircularPool
Global PickupLayerCircularStaticPool__sinit% = 0
Global PickupLayerCircularStaticPool__sv_SINGLETON% = 0
Function PickupLayerCircularStaticPool__sget_SINGLETON%()
    PickupLayerCircularStaticPool__clinit()
    Return PickupLayerCircularStaticPool__sv_SINGLETON
    Return 0
End Function
Function PickupLayerCircularStaticPool__sset_SINGLETON%(v%)
    PickupLayerCircularStaticPool__clinit()
    PickupLayerCircularStaticPool__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function PickupLayerCircularStaticPool__clinit%()
    If (PickupLayerCircularStaticPool__sinit <> 0) Then
        Return 0
    EndIf
    PickupLayerCircularStaticPool__sinit = 1
    AllBinaryLayerCircularPool__clinit()
    PickupLayerCircularStaticPool__sv_SINGLETON = PickupLayerCircularStaticPool__new_0()
    Return 0
    Return 0
End Function
Function PickupLayerCircularStaticPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function PickupLayerCircularStaticPool__init_0%(this%)
    AllBinaryLayerCircularPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickupLayerCircularStaticPool__initFields(this)
    Return 0
    Return 0
End Function
Function PickupLayerCircularStaticPool__new_0%()
    Local this%
    PickupLayerCircularStaticPool__clinit()
    this = jnew(jcid_PickupLayerCircularStaticPool, jsize_PickupLayerCircularStaticPool)
    PickupLayerCircularStaticPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PickupLayerCircularStaticPool__s_getInstance_0%()
    PickupLayerCircularStaticPool__clinit()
    Return PickupLayerCircularStaticPool__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function PickupLayerCircularStaticPool__m_getInstanceXYZ_4__pOIII%(this%, p_pickedUpLayerInterfaceFactoryInterface%, p_x%, p_y%, p_z%)
    Local l_pickedUpLayerInterfaceFactoryInterface%, l_x%, l_y%, l_z%, l_pickupLayer%
    l_pickedUpLayerInterfaceFactoryInterface = p_pickedUpLayerInterfaceFactoryInterface
    l_x = p_x
    l_y = p_y
    l_z = p_z
    l_pickupLayer = jm_getNextInstance_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initXYZ_3__hIII(l_pickupLayer, l_x, l_y, l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hOU(l_pickupLayer, l_pickedUpLayerInterfaceFactoryInterface, jm_getAnimationInterface_0(l_pickedUpLayerInterfaceFactoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_pickupLayer
    Return 0
    Return 0
End Function

