; jpackage org.allbinary.layer.event
; jinterface LayerManagerEventListenerInterface extends EventListenerInterface
; jabstract LayerManagerEventListenerInterface onCreateLayerManagerEvent_1
; jabstract LayerManagerEventListenerInterface onDeleteLayerManagerEvent_1
Global LayerManagerEventListenerInterface__sinit% = 0
Function LayerManagerEventListenerInterface__clinit%()
    If (LayerManagerEventListenerInterface__sinit <> 0) Then
        Return 0
    EndIf
    LayerManagerEventListenerInterface__sinit = 1
    Return 0
    Return 0
End Function

