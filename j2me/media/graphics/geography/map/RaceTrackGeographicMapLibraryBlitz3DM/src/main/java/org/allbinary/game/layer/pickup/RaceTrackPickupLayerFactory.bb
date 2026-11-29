; jpackage org.allbinary.game.layer.pickup
; jclass RaceTrackPickupLayerFactory extends Object implements AllBinaryLayerFactoryInterface
Global RaceTrackPickupLayerFactory__sinit% = 0
Function RaceTrackPickupLayerFactory__clinit%()
    If (RaceTrackPickupLayerFactory__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackPickupLayerFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RaceTrackPickupLayerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function RaceTrackPickupLayerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RaceTrackPickupLayerFactory__initFields(this)
    Return 0
End Function
Function RaceTrackPickupLayerFactory__new_0%()
    Local this%
    RaceTrackPickupLayerFactory__clinit()
    this = jnew(jcid_RaceTrackPickupLayerFactory, jsize_RaceTrackPickupLayerFactory)
    RaceTrackPickupLayerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTrackPickupLayerFactory__m_getInstance_0%(this%)
    Return RaceTrackPickupLayer__new_0()
    Return 0
    Return 0
End Function

