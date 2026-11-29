; jpackage org.allbinary.game.layer
; jinterface RTSPlayerLayerInterface extends GameNotificationHudCompositeInterface BuildMenuCompositeInterface PlayerGameInputCompositeInterface DestroyedEventListenerInterface TickableInterface PathFindingLayerInterface
; jabstract RTSPlayerLayerInterface getCapital_0
; jabstract RTSPlayerLayerInterface getRTSFormInput_0
; jabstract RTSPlayerLayerInterface add_1
; jabstract RTSPlayerLayerInterface getPlayerOwnedRTSLayers_0
; jabstract RTSPlayerLayerInterface implmentsArtificialIntelligenceCompositeInterface_0
Global RTSPlayerLayerInterface__sinit% = 0
Function RTSPlayerLayerInterface__clinit%()
    If (RTSPlayerLayerInterface__sinit <> 0) Then
        Return 0
    EndIf
    RTSPlayerLayerInterface__sinit = 1
    Return 0
    Return 0
End Function

