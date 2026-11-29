; jpackage org.allbinary.layer
; jinterface LayerProcessorInterface extends BasicLayerProcessorInterface
; jabstract LayerProcessorInterface getLayerManager_0
; jabstract LayerProcessorInterface processAt_3
; jabstract LayerProcessorInterface isProcessorLayer_1
Global LayerProcessorInterface__sinit% = 0
Function LayerProcessorInterface__clinit%()
    If (LayerProcessorInterface__sinit <> 0) Then
        Return 0
    EndIf
    LayerProcessorInterface__sinit = 1
    Return 0
    Return 0
End Function

