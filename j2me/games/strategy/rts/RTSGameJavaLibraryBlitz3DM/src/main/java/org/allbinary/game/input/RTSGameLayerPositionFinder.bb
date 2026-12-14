; jpackage org.allbinary.game.input
; jclass RTSGameLayerPositionFinder extends Object implements LayerPositionFinderInterface
Global RTSGameLayerPositionFinder__sinit% = 0
Global RTSGameLayerPositionFinder__sv_instance% = 0
Function RTSGameLayerPositionFinder__sget_instance%()
    RTSGameLayerPositionFinder__clinit()
    Return RTSGameLayerPositionFinder__sv_instance
    Return 0
End Function
Function RTSGameLayerPositionFinder__sset_instance%(v%)
    RTSGameLayerPositionFinder__clinit()
    RTSGameLayerPositionFinder__sv_instance = v
    Return v
    Return 0
End Function
Function RTSGameLayerPositionFinder__clinit%()
    If (RTSGameLayerPositionFinder__sinit <> 0) Then
        Return 0
    EndIf
    RTSGameLayerPositionFinder__sinit = 1
    Object__clinit()
    RTSGameLayerPositionFinder__sv_instance = RTSGameLayerPositionFinder__new_0()
    Return 0
    Return 0
End Function
Function RTSGameLayerPositionFinder__initFields%(this%)
    Return 0
    Return 0
End Function
Function RTSGameLayerPositionFinder__s_getInstance_0%()
    RTSGameLayerPositionFinder__clinit()
    Return RTSGameLayerPositionFinder__sget_instance()
    Return 0
    Return 0
End Function
Function RTSGameLayerPositionFinder__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameLayerPositionFinder__initFields(this)
    Return 0
    Return 0
End Function
Function RTSGameLayerPositionFinder__new_0%()
    Local this%
    RTSGameLayerPositionFinder__clinit()
    this = jnew(jcid_RTSGameLayerPositionFinder, jsize_RTSGameLayerPositionFinder)
    RTSGameLayerPositionFinder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSGameLayerPositionFinder__m_getLayerInterface_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    Return jm_getLayerInterface_1__hO__xGeographicMapCellPosition(DropCellPositionHistory__s_getInstance_0(), l_geographicMapCellPosition)
    Return 0
    Return 0
End Function

