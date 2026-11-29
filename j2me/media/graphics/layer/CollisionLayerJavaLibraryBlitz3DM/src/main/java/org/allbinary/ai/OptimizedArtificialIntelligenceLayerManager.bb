; jpackage org.allbinary.ai
; jclass OptimizedArtificialIntelligenceLayerManager extends LayerManager
Global OptimizedArtificialIntelligenceLayerManager__sinit% = 0
Function OptimizedArtificialIntelligenceLayerManager__clinit%()
    If (OptimizedArtificialIntelligenceLayerManager__sinit <> 0) Then
        Return 0
    EndIf
    OptimizedArtificialIntelligenceLayerManager__sinit = 1
    LayerManager__clinit()
    Return 0
    Return 0
End Function
Function OptimizedArtificialIntelligenceLayerManager__initFields%(this%)
    Return 0
    Return 0
End Function
Function OptimizedArtificialIntelligenceLayerManager__init_0%(this%)
    LayerManager__init_1(this, LayerManagerNoDebug__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OptimizedArtificialIntelligenceLayerManager__initFields(this)
    Return 0
    Return 0
End Function
Function OptimizedArtificialIntelligenceLayerManager__new_0%()
    Local this%
    OptimizedArtificialIntelligenceLayerManager__clinit()
    this = jnew(jcid_OptimizedArtificialIntelligenceLayerManager, jsize_OptimizedArtificialIntelligenceLayerManager)
    OptimizedArtificialIntelligenceLayerManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

