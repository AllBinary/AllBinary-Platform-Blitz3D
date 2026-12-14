; jpackage org.allbinary.game.layer.pickup
; jclass RaceTrackPickupLayer extends PickupLayer
; jfield RaceTrackPickupLayer viewPositionEventHandler
Global RaceTrackPickupLayer__sinit% = 0
Global RaceTrackPickupLayer__sv_NAME% = 0
Function RaceTrackPickupLayer__sget_NAME%()
    RaceTrackPickupLayer__clinit()
    Return RaceTrackPickupLayer__sv_NAME
    Return 0
End Function
Function RaceTrackPickupLayer__sset_NAME%(v%)
    RaceTrackPickupLayer__clinit()
    RaceTrackPickupLayer__sv_NAME = v
    Return v
    Return 0
End Function
Function RaceTrackPickupLayer__clinit%()
    If (RaceTrackPickupLayer__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackPickupLayer__sinit = 1
    PickupLayer__clinit()
    RaceTrackPickupLayer__sv_NAME = jr_str(jls_8b83d1cc02898cd2)
    Return 0
    Return 0
End Function
Function RaceTrackPickupLayer__initFields%(this%)
    RaceTrackPickupLayer__uset_viewPositionEventHandler(this, ViewPositionEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackPickupLayer__init_0%(this%)
    PickupLayer__init_7(this, RaceTrackPickupLayer__uget_NAME(this), RemoteInfo__sget_REMOTE_INFO(), 0, CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY(), jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0), Rectangle__new_3(jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()), 0, 0), TileLayerPositionIntoViewPosition__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackPickupLayer__initFields(this)
    Return 0
    Return 0
End Function
Function RaceTrackPickupLayer__new_0%()
    Local this%
    RaceTrackPickupLayer__clinit()
    this = jnew(jcid_RaceTrackPickupLayer, jsize_RaceTrackPickupLayer)
    RaceTrackPickupLayer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTrackPickupLayer__m_setTiledLayer_1__pO%(this%, p_tiledLayer%)
    Local l_tiledLayer%, l_viewPosition%
    l_tiledLayer = p_tiledLayer
    l_viewPosition = jm_getViewPosition_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTiledLayer_1__hO__xAllBinaryTiledLayer(l_viewPosition, l_tiledLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListener_1__hO__xAllBinaryLayer(RaceTrackPickupLayer__uget_viewPositionEventHandler(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackPickupLayer__m_setDestroyed_1__pZ%(this%, p_destroyed%)
    Local l_destroyed%
    l_destroyed = p_destroyed
    PickupLayer__m_setDestroyed_1__hZ(this, l_destroyed)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDestroyed_0(this) <> 0) Then
        jm_removeListener_1__hO(RaceTrackPickupLayer__uget_viewPositionEventHandler(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_8b83d1cc02898cd2 "RaceTrackPickupLayer"

