; jpackage org.allbinary.game.layer
; jclass AllBinaryTiledLayerFactory extends Object implements AllBinaryTiledLayerFactoryInterface
Global AllBinaryTiledLayerFactory__sinit% = 0
Function AllBinaryTiledLayerFactory__clinit%()
    If (AllBinaryTiledLayerFactory__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryTiledLayerFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AllBinaryTiledLayerFactory__initFields(this)
    Return 0
End Function
Function AllBinaryTiledLayerFactory__new_0%()
    Local this%
    AllBinaryTiledLayerFactory__clinit()
    this = jnew(jcid_AllBinaryTiledLayerFactory, jsize_AllBinaryTiledLayerFactory)
    AllBinaryTiledLayerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryTiledLayerFactory__m_getInstance_2__pOO%(this%, p_raceTrackInfo%, p_raceTrackData%)
    Local l_raceTrackInfo%, l_raceTrackData%, l_allbinaryTiledLayer%, l_tiledLayer%
    l_raceTrackInfo = p_raceTrackInfo
    l_raceTrackData = p_raceTrackData
    l_allbinaryTiledLayer = 0
    l_tiledLayer = jm_getInstance_1__hO__xRaceTrackData(TiledLayerFactory__new_0(), l_raceTrackData)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allbinaryTiledLayer = AllBinaryJ2METiledLayer__new_4(jm_getId_0(l_raceTrackData), l_tiledLayer, jm_getMapArray_0(l_raceTrackData), jm_intValue_0(jgetf_RED(BasicColorFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCells_1__hU(l_allbinaryTiledLayer, jm_getMapArray_0(l_raceTrackData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_allbinaryTiledLayer
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayerFactory__m_getMiniInstance_1__pO%(this%, p_raceTrackData%)
    Local l_raceTrackData%, l_smallIntegerSingletonFactory%, l_tiledLayer%, l_allbinaryTiledLayer%
    l_raceTrackData = p_raceTrackData
    l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tiledLayer = jm_getMiniInstance_1__hO__xRaceTrackData(TiledLayerFactory__new_0(), l_raceTrackData)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allbinaryTiledLayer = AllBinaryJ2METiledLayer__new_4(jm_getAt_1__hI(l_smallIntegerSingletonFactory, ((jm_intValue_0(jm_getId_0(l_raceTrackData)) + 100) + 1)), l_tiledLayer, jm_getMapArray_0(l_raceTrackData), jm_intValue_0(jgetf_RED(BasicColorFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCells_1__hU(l_allbinaryTiledLayer, jm_getMapArray_0(l_raceTrackData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_allbinaryTiledLayer
    Return 0
    Return 0
End Function

