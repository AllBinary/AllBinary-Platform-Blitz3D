; jpackage org.allbinary.game.view
; jclass TileLayerPositionIntoViewPositionUtil extends Object
Global TileLayerPositionIntoViewPositionUtil__sinit% = 0
Function TileLayerPositionIntoViewPositionUtil__clinit%()
    If (TileLayerPositionIntoViewPositionUtil__sinit <> 0) Then
        Return 0
    EndIf
    TileLayerPositionIntoViewPositionUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TileLayerPositionIntoViewPositionUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function TileLayerPositionIntoViewPositionUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TileLayerPositionIntoViewPositionUtil__initFields(this)
    Return 0
End Function
Function TileLayerPositionIntoViewPositionUtil__new_0%()
    Local this%
    TileLayerPositionIntoViewPositionUtil__clinit()
    this = jnew(jcid_TileLayerPositionIntoViewPositionUtil, jsize_TileLayerPositionIntoViewPositionUtil)
    TileLayerPositionIntoViewPositionUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TileLayerPositionIntoViewPositionUtil__s_init_2__pOO%(p_gameCanvasInterface%, p_viewPosition%)
    Local l_gameCanvasInterface%, l_viewPosition%, l_geographicMapCompositeInterface%, l_geographicMapInterface%
    Local l_tiledLayer%
    TileLayerPositionIntoViewPositionUtil__clinit()
    l_gameCanvasInterface = p_gameCanvasInterface
    l_viewPosition = p_viewPosition
    l_geographicMapCompositeInterface = jm_getLayerManager_0(l_gameCanvasInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTiledLayer_1__hO__xAllBinaryTiledLayer(l_viewPosition, l_tiledLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

