; jpackage org.allbinary.game.layer.pickup
; jclass PickedUpLayerInterfaceFactoryBase extends Object implements PickedUpLayerInterfaceFactoryInterface
Global PickedUpLayerInterfaceFactoryBase__sinit% = 0
Global PickedUpLayerInterfaceFactoryBase__sv_NULL_PICKED_UP_LAYER_FACTORY_BASE% = 0
Function PickedUpLayerInterfaceFactoryBase__sget_NULL_PICKED_UP_LAYER_FACTORY_BASE%()
    PickedUpLayerInterfaceFactoryBase__clinit()
    Return PickedUpLayerInterfaceFactoryBase__sv_NULL_PICKED_UP_LAYER_FACTORY_BASE
    Return 0
End Function
Function PickedUpLayerInterfaceFactoryBase__sset_NULL_PICKED_UP_LAYER_FACTORY_BASE%(v%)
    PickedUpLayerInterfaceFactoryBase__clinit()
    PickedUpLayerInterfaceFactoryBase__sv_NULL_PICKED_UP_LAYER_FACTORY_BASE = v
    Return v
    Return 0
End Function
Function PickedUpLayerInterfaceFactoryBase__clinit%()
    If (PickedUpLayerInterfaceFactoryBase__sinit <> 0) Then
        Return 0
    EndIf
    PickedUpLayerInterfaceFactoryBase__sinit = 1
    Object__clinit()
    PickedUpLayerInterfaceFactoryBase__sv_NULL_PICKED_UP_LAYER_FACTORY_BASE = PickedUpLayerInterfaceFactoryBase__new_0()
    Return 0
    Return 0
End Function
Function PickedUpLayerInterfaceFactoryBase__initFields%(this%)
    Return 0
    Return 0
End Function
Function PickedUpLayerInterfaceFactoryBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PickedUpLayerInterfaceFactoryBase__initFields(this)
    Return 0
End Function
Function PickedUpLayerInterfaceFactoryBase__new_0%()
    Local this%
    PickedUpLayerInterfaceFactoryBase__clinit()
    this = jnew(jcid_PickedUpLayerInterfaceFactoryBase, jsize_PickedUpLayerInterfaceFactoryBase)
    PickedUpLayerInterfaceFactoryBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PickedUpLayerInterfaceFactoryBase__m_getIconLayer_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PickedUpLayerInterfaceFactoryBase__m_getAnimationInterface_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PickedUpLayerInterfaceFactoryBase__m_getPickedUpLayerType_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

