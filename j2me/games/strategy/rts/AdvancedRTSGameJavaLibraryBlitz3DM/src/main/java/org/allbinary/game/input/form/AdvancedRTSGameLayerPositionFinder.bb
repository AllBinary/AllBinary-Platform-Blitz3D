; jpackage org.allbinary.game.input.form
; jclass AdvancedRTSGameLayerPositionFinder extends Object implements LayerPositionFinderInterface
Global AdvancedRTSGameLayerPositionFinder__sinit% = 0
Global AdvancedRTSGameLayerPositionFinder__sv_instance% = 0
Function AdvancedRTSGameLayerPositionFinder__sget_instance%()
    AdvancedRTSGameLayerPositionFinder__clinit()
    Return AdvancedRTSGameLayerPositionFinder__sv_instance
    Return 0
End Function
Function AdvancedRTSGameLayerPositionFinder__sset_instance%(v%)
    AdvancedRTSGameLayerPositionFinder__clinit()
    AdvancedRTSGameLayerPositionFinder__sv_instance = v
    Return v
    Return 0
End Function
Function AdvancedRTSGameLayerPositionFinder__clinit%()
    If (AdvancedRTSGameLayerPositionFinder__sinit <> 0) Then
        Return 0
    EndIf
    AdvancedRTSGameLayerPositionFinder__sinit = 1
    Object__clinit()
    AdvancedRTSGameLayerPositionFinder__sv_instance = AdvancedRTSGameLayerPositionFinder__new_0()
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayerPositionFinder__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayerPositionFinder__s_getInstance_0%()
    AdvancedRTSGameLayerPositionFinder__clinit()
    Return AdvancedRTSGameLayerPositionFinder__sget_instance()
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayerPositionFinder__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedRTSGameLayerPositionFinder__initFields(this)
    Return 0
    Return 0
End Function
Function AdvancedRTSGameLayerPositionFinder__new_0%()
    Local this%
    AdvancedRTSGameLayerPositionFinder__clinit()
    this = jnew(jcid_AdvancedRTSGameLayerPositionFinder, jsize_AdvancedRTSGameLayerPositionFinder)
    AdvancedRTSGameLayerPositionFinder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvancedRTSGameLayerPositionFinder__m_getLayerInterface_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%, l_layerInterface%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_layerInterface = jm_getLayerInterface_1__hO__xGeographicMapCellPosition(DropCellPositionHistory__s_getInstance_0(), l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_layerInterface = AllBinaryLayer__sget_NULL_ALLBINARY_LAYER()) Then
        l_layerInterface = jm_getLayerInterface_1__hO__xGeographicMapCellPosition(WaypointCellPositionHistory__s_getInstance_0(), l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_layerInterface
    Return 0
    Return 0
End Function

