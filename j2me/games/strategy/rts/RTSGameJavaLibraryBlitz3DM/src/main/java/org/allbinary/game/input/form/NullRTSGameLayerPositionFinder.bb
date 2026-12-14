; jpackage org.allbinary.game.input.form
; jclass NullRTSGameLayerPositionFinder extends Object implements LayerPositionFinderInterface
Global NullRTSGameLayerPositionFinder__sinit% = 0
Global NullRTSGameLayerPositionFinder__sv_instance% = 0
Function NullRTSGameLayerPositionFinder__sget_instance%()
    NullRTSGameLayerPositionFinder__clinit()
    Return NullRTSGameLayerPositionFinder__sv_instance
    Return 0
End Function
Function NullRTSGameLayerPositionFinder__sset_instance%(v%)
    NullRTSGameLayerPositionFinder__clinit()
    NullRTSGameLayerPositionFinder__sv_instance = v
    Return v
    Return 0
End Function
Function NullRTSGameLayerPositionFinder__clinit%()
    If (NullRTSGameLayerPositionFinder__sinit <> 0) Then
        Return 0
    EndIf
    NullRTSGameLayerPositionFinder__sinit = 1
    Object__clinit()
    NullRTSGameLayerPositionFinder__sv_instance = NullRTSGameLayerPositionFinder__new_0()
    Return 0
    Return 0
End Function
Function NullRTSGameLayerPositionFinder__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullRTSGameLayerPositionFinder__s_getInstance_0%()
    NullRTSGameLayerPositionFinder__clinit()
    Return NullRTSGameLayerPositionFinder__sget_instance()
    Return 0
    Return 0
End Function
Function NullRTSGameLayerPositionFinder__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullRTSGameLayerPositionFinder__initFields(this)
    Return 0
    Return 0
End Function
Function NullRTSGameLayerPositionFinder__new_0%()
    Local this%
    NullRTSGameLayerPositionFinder__clinit()
    this = jnew(jcid_NullRTSGameLayerPositionFinder, jsize_NullRTSGameLayerPositionFinder)
    NullRTSGameLayerPositionFinder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullRTSGameLayerPositionFinder__m_getLayerInterface_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%, l_layerInterface%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_layerInterface = jm_getLayerInterface_1__hO__xGeographicMapCellPosition(DropCellPositionHistory__s_getInstance_0(), l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_layerInterface
    Return 0
    Return 0
End Function

