; jpackage org.allbinary.game.ag.layer.pickup
; jclass FallingPickupLayerFactory extends Object implements AllBinaryLayerFactoryInterface
Global FallingPickupLayerFactory__sinit% = 0
Function FallingPickupLayerFactory__clinit%()
    If (FallingPickupLayerFactory__sinit <> 0) Then
        Return 0
    EndIf
    FallingPickupLayerFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function FallingPickupLayerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function FallingPickupLayerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FallingPickupLayerFactory__initFields(this)
    Return 0
End Function
Function FallingPickupLayerFactory__new_0%()
    Local this%
    FallingPickupLayerFactory__clinit()
    this = jnew(jcid_FallingPickupLayerFactory, jsize_FallingPickupLayerFactory)
    FallingPickupLayerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FallingPickupLayerFactory__m_getInstance_0%(this%)
    Return FallingPickupLayer__new_1(RemoteInfo__sget_REMOTE_INFO())
    Return 0
    Return 0
End Function

