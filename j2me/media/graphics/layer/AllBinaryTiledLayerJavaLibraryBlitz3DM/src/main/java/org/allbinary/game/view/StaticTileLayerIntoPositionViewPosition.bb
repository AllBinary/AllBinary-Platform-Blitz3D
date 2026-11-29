; jpackage org.allbinary.game.view
; jclass StaticTileLayerIntoPositionViewPosition extends ViewPosition
Global StaticTileLayerIntoPositionViewPosition__sinit% = 0
Global StaticTileLayerIntoPositionViewPosition__sv_tiledLayer% = 0
Function StaticTileLayerIntoPositionViewPosition__sget_tiledLayer%()
    StaticTileLayerIntoPositionViewPosition__clinit()
    Return StaticTileLayerIntoPositionViewPosition__sv_tiledLayer
    Return 0
End Function
Function StaticTileLayerIntoPositionViewPosition__sset_tiledLayer%(v%)
    StaticTileLayerIntoPositionViewPosition__clinit()
    StaticTileLayerIntoPositionViewPosition__sv_tiledLayer = v
    Return v
    Return 0
End Function
Global StaticTileLayerIntoPositionViewPosition__sv_layer% = 0
Function StaticTileLayerIntoPositionViewPosition__sget_layer%()
    StaticTileLayerIntoPositionViewPosition__clinit()
    Return StaticTileLayerIntoPositionViewPosition__sv_layer
    Return 0
End Function
Function StaticTileLayerIntoPositionViewPosition__sset_layer%(v%)
    StaticTileLayerIntoPositionViewPosition__clinit()
    StaticTileLayerIntoPositionViewPosition__sv_layer = v
    Return v
    Return 0
End Function
Function StaticTileLayerIntoPositionViewPosition__clinit%()
    If (StaticTileLayerIntoPositionViewPosition__sinit <> 0) Then
        Return 0
    EndIf
    StaticTileLayerIntoPositionViewPosition__sinit = 1
    ViewPosition__clinit()
    StaticTileLayerIntoPositionViewPosition__sv_tiledLayer = NullLayer__s_getInstance_0()
    StaticTileLayerIntoPositionViewPosition__sv_layer = AllBinaryLayer__sget_NULL_ALLBINARY_LAYER()
    Return 0
    Return 0
End Function
Function StaticTileLayerIntoPositionViewPosition__initFields%(this%)
    Return 0
    Return 0
End Function
Function StaticTileLayerIntoPositionViewPosition__init_0%(this%)
    ViewPosition__init_3(this, 0, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticTileLayerIntoPositionViewPosition__initFields(this)
    Return 0
    Return 0
End Function
Function StaticTileLayerIntoPositionViewPosition__new_0%()
    Local this%
    StaticTileLayerIntoPositionViewPosition__clinit()
    this = jnew(jcid_StaticTileLayerIntoPositionViewPosition, jsize_StaticTileLayerIntoPositionViewPosition)
    StaticTileLayerIntoPositionViewPosition__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StaticTileLayerIntoPositionViewPosition__m_getX_0%(this%)
    Return (ViewPosition__m_getX_0(this) - jm_getXP_0(StaticTileLayerIntoPositionViewPosition__sget_tiledLayer()))
    Return 0
    Return 0
End Function
Function StaticTileLayerIntoPositionViewPosition__m_getY_0%(this%)
    Return (ViewPosition__m_getY_0(this) - jm_getYP_0(StaticTileLayerIntoPositionViewPosition__sget_tiledLayer()))
    Return 0
    Return 0
End Function
Function StaticTileLayerIntoPositionViewPosition__m_getZ_0%(this%)
    Return (ViewPosition__m_getZ_0(this) - jm_getZP_0(StaticTileLayerIntoPositionViewPosition__sget_tiledLayer()))
    Return 0
    Return 0
End Function
Function StaticTileLayerIntoPositionViewPosition__s_setTiledLayer_1__pO%(p_tiledLayer%)
    Local l_tiledLayer%
    StaticTileLayerIntoPositionViewPosition__clinit()
    l_tiledLayer = p_tiledLayer
    StaticTileLayerIntoPositionViewPosition__sset_tiledLayer(l_tiledLayer)
    Return 0
    Return 0
End Function

