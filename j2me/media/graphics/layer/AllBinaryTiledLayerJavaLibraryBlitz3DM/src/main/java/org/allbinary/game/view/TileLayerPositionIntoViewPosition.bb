; jpackage org.allbinary.game.view
; jclass TileLayerPositionIntoViewPosition extends ViewPosition
; jfield TileLayerPositionIntoViewPosition tiledLayer
Global TileLayerPositionIntoViewPosition__sinit% = 0
Function TileLayerPositionIntoViewPosition__clinit%()
    If (TileLayerPositionIntoViewPosition__sinit <> 0) Then
        Return 0
    EndIf
    TileLayerPositionIntoViewPosition__sinit = 1
    ViewPosition__clinit()
    Return 0
    Return 0
End Function
Function TileLayerPositionIntoViewPosition__initFields%(this%)
    TileLayerPositionIntoViewPosition__uset_tiledLayer(this, NullLayer__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TileLayerPositionIntoViewPosition__init_0%(this%)
    ViewPosition__init_3(this, 0, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TileLayerPositionIntoViewPosition__initFields(this)
    Return 0
    Return 0
End Function
Function TileLayerPositionIntoViewPosition__new_0%()
    Local this%
    TileLayerPositionIntoViewPosition__clinit()
    this = jnew(jcid_TileLayerPositionIntoViewPosition, jsize_TileLayerPositionIntoViewPosition)
    TileLayerPositionIntoViewPosition__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TileLayerPositionIntoViewPosition__m_getX_0%(this%)
    Return (ViewPosition__m_getX_0(this) - jm_getXP_0(TileLayerPositionIntoViewPosition__uget_tiledLayer(this)))
    Return 0
    Return 0
End Function
Function TileLayerPositionIntoViewPosition__m_getY_0%(this%)
    Return (ViewPosition__m_getY_0(this) - jm_getYP_0(TileLayerPositionIntoViewPosition__uget_tiledLayer(this)))
    Return 0
    Return 0
End Function
Function TileLayerPositionIntoViewPosition__m_getZ_0%(this%)
    Return (ViewPosition__m_getZ_0(this) - jm_getZP_0(TileLayerPositionIntoViewPosition__uget_tiledLayer(this)))
    Return 0
    Return 0
End Function
Function TileLayerPositionIntoViewPosition__m_setTiledLayer_1__pO%(this%, p_tiledLayer%)
    Local l_tiledLayer%
    l_tiledLayer = p_tiledLayer
    TileLayerPositionIntoViewPosition__uset_tiledLayer(this, l_tiledLayer)
    Return 0
    Return 0
End Function

