; jpackage org.allbinary.game.layer
; jinterface PathFindingLayerInterface extends WaypointLayerInterface GameKeyEventSourceInterface GroupInterfaceCompositeInterface DestroyableInterface
; jabstract PathFindingLayerInterface getEndGeographicMapCellPositionList_0
; jabstract PathFindingLayerInterface shouldHandleStartSameAsEnd_0
; jabstract PathFindingLayerInterface getGeographicMapCellPositionArea_0
; jabstract PathFindingLayerInterface getHudPaintable_0
; jabstract PathFindingLayerInterface handleCost_1
; jabstract PathFindingLayerInterface getParentLayer_0
; jabstract PathFindingLayerInterface getRTSLayer2LogHelper_0
; jabstract PathFindingLayerInterface setTarget_1
Global PathFindingLayerInterface__sinit% = 0
Function PathFindingLayerInterface__clinit%()
    If (PathFindingLayerInterface__sinit <> 0) Then
        Return 0
    EndIf
    PathFindingLayerInterface__sinit = 1
    Return 0
    Return 0
End Function

