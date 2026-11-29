; jpackage org.allbinary.game.layer.pickup
; jclass PickedUpLayerInterfaceFactory extends PickedUpLayerInterfaceFactoryBase
; jfield PickedUpLayerInterfaceFactory pickedUpLayerType iconLayer animationInterface
Global PickedUpLayerInterfaceFactory__sinit% = 0
Function PickedUpLayerInterfaceFactory__clinit%()
    If (PickedUpLayerInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    PickedUpLayerInterfaceFactory__sinit = 1
    PickedUpLayerInterfaceFactoryBase__clinit()
    Return 0
    Return 0
End Function
Function PickedUpLayerInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PickedUpLayerInterfaceFactory__init_3%(this%, p_pickeUpLayerType%, p_iconLayer%, p_animationInterface%)
    Local l_pickeUpLayerType%, l_iconLayer%, l_animationInterface%
    l_pickeUpLayerType = p_pickeUpLayerType
    l_iconLayer = p_iconLayer
    l_animationInterface = p_animationInterface
    PickedUpLayerInterfaceFactoryBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PickedUpLayerInterfaceFactory__initFields(this)
    PickedUpLayerInterfaceFactory__uset_pickedUpLayerType(this, l_pickeUpLayerType)
    PickedUpLayerInterfaceFactory__uset_animationInterface(this, l_animationInterface)
    PickedUpLayerInterfaceFactory__uset_iconLayer(this, l_iconLayer)
    Return 0
    Return 0
End Function
Function PickedUpLayerInterfaceFactory__new_3%(p_pickeUpLayerType%, p_iconLayer%, p_animationInterface%)
    Local this%
    PickedUpLayerInterfaceFactory__clinit()
    this = jnew(jcid_PickedUpLayerInterfaceFactory, jsize_PickedUpLayerInterfaceFactory)
    PickedUpLayerInterfaceFactory__init_3(this, p_pickeUpLayerType, p_iconLayer, p_animationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PickedUpLayerInterfaceFactory__m_getIconLayer_0%(this%)
    Return PickedUpLayerInterfaceFactory__uget_iconLayer(this)
    Return 0
    Return 0
End Function
Function PickedUpLayerInterfaceFactory__m_getAnimationInterface_0%(this%)
    Return PickedUpLayerInterfaceFactory__uget_animationInterface(this)
    Return 0
    Return 0
End Function
Function PickedUpLayerInterfaceFactory__m_getPickedUpLayerType_0%(this%)
    Return PickedUpLayerInterfaceFactory__uget_pickedUpLayerType(this)
    Return 0
    Return 0
End Function

