; jpackage org.allbinary.ai
; jclass ArtificialIntelligenceLayerManager extends LayerManager
Global ArtificialIntelligenceLayerManager__sinit% = 0
Function ArtificialIntelligenceLayerManager__clinit%()
    If (ArtificialIntelligenceLayerManager__sinit <> 0) Then
        Return 0
    EndIf
    ArtificialIntelligenceLayerManager__sinit = 1
    LayerManager__clinit()
    Return 0
    Return 0
End Function
Function ArtificialIntelligenceLayerManager__initFields%(this%)
    Return 0
    Return 0
End Function
Function ArtificialIntelligenceLayerManager__init_0%(this%)
    LayerManager__init_1(this, LayerManagerNoDebug__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ArtificialIntelligenceLayerManager__initFields(this)
    Return 0
    Return 0
End Function
Function ArtificialIntelligenceLayerManager__new_0%()
    Local this%
    ArtificialIntelligenceLayerManager__clinit()
    this = jnew(jcid_ArtificialIntelligenceLayerManager, jsize_ArtificialIntelligenceLayerManager)
    ArtificialIntelligenceLayerManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

