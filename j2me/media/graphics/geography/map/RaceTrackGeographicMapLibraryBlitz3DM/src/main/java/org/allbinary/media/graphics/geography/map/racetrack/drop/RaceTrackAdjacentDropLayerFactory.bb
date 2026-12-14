; jpackage org.allbinary.media.graphics.geography.map.racetrack.drop
; jclass RaceTrackAdjacentDropLayerFactory extends Object
; jfield RaceTrackAdjacentDropLayerFactory list basicArrayListUtil
Global RaceTrackAdjacentDropLayerFactory__sinit% = 0
Global RaceTrackAdjacentDropLayerFactory__sv_DROP_LAYER_FACTORY% = 0
Function RaceTrackAdjacentDropLayerFactory__sget_DROP_LAYER_FACTORY%()
    RaceTrackAdjacentDropLayerFactory__clinit()
    Return RaceTrackAdjacentDropLayerFactory__sv_DROP_LAYER_FACTORY
    Return 0
End Function
Function RaceTrackAdjacentDropLayerFactory__sset_DROP_LAYER_FACTORY%(v%)
    RaceTrackAdjacentDropLayerFactory__clinit()
    RaceTrackAdjacentDropLayerFactory__sv_DROP_LAYER_FACTORY = v
    Return v
    Return 0
End Function
Function RaceTrackAdjacentDropLayerFactory__clinit%()
    If (RaceTrackAdjacentDropLayerFactory__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackAdjacentDropLayerFactory__sinit = 1
    Object__clinit()
    RaceTrackAdjacentDropLayerFactory__sv_DROP_LAYER_FACTORY = RaceTrackAdjacentDropLayerFactory__new_0()
    Return 0
    Return 0
End Function
Function RaceTrackAdjacentDropLayerFactory__initFields%(this%)
    RaceTrackAdjacentDropLayerFactory__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackAdjacentDropLayerFactory__uset_basicArrayListUtil(this, BasicArrayListUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackAdjacentDropLayerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackAdjacentDropLayerFactory__initFields(this)
    Return 0
    Return 0
End Function
Function RaceTrackAdjacentDropLayerFactory__new_0%()
    Local this%
    RaceTrackAdjacentDropLayerFactory__clinit()
    this = jnew(jcid_RaceTrackAdjacentDropLayerFactory, jsize_RaceTrackAdjacentDropLayerFactory)
    RaceTrackAdjacentDropLayerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTrackAdjacentDropLayerFactory__m_clear_0%(this%)
    jm_clear_0(RaceTrackAdjacentDropLayerFactory__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackAdjacentDropLayerFactory__s_getInstance_0%()
    RaceTrackAdjacentDropLayerFactory__clinit()
    Return RaceTrackAdjacentDropLayerFactory__sget_DROP_LAYER_FACTORY()
    Return 0
    Return 0
End Function
Function RaceTrackAdjacentDropLayerFactory__m_getSize_0%(this%)
    Return jm_size_0(RaceTrackAdjacentDropLayerFactory__uget_list(this))
    Return 0
    Return 0
End Function
Function RaceTrackAdjacentDropLayerFactory__m_getRandomInstance_0%(this%)
    Return jm_getRandom_1__hO(RaceTrackAdjacentDropLayerFactory__uget_basicArrayListUtil(this), RaceTrackAdjacentDropLayerFactory__uget_list(this))
    Return 0
    Return 0
End Function
Function RaceTrackAdjacentDropLayerFactory__m_add_1__pO%(this%, p_layerInterfaceFactoryInterface%)
    Local l_layerInterfaceFactoryInterface%
    l_layerInterfaceFactoryInterface = p_layerInterfaceFactoryInterface
    jm_add_1__hO__xLayerInterfaceFactoryInterface(RaceTrackAdjacentDropLayerFactory__uget_list(this), l_layerInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

