; jpackage org.allbinary.ai
; jclass ArtificialIntelligenceLayerProcessor extends LayerProcessor
Global ArtificialIntelligenceLayerProcessor__sinit% = 0
Function ArtificialIntelligenceLayerProcessor__clinit%()
    If (ArtificialIntelligenceLayerProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ArtificialIntelligenceLayerProcessor__sinit = 1
    LayerProcessor__clinit()
    Return 0
    Return 0
End Function
Function ArtificialIntelligenceLayerProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function ArtificialIntelligenceLayerProcessor__init_0%(this%)
    LayerProcessor__init_1(this, ArtificialIntelligenceLayerManager__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ArtificialIntelligenceLayerProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function ArtificialIntelligenceLayerProcessor__new_0%()
    Local this%
    ArtificialIntelligenceLayerProcessor__clinit()
    this = jnew(jcid_ArtificialIntelligenceLayerProcessor, jsize_ArtificialIntelligenceLayerProcessor)
    ArtificialIntelligenceLayerProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ArtificialIntelligenceLayerProcessor__m_processAt_3__pOOI%(this%, p_allBinaryLayerManager%, p_layerInterface%, p_index%)
    Local l_allBinaryLayerManager%, l_layerInterface%, l_index%, l_artificialIntelligenceCompositeInterface%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_layerInterface = p_layerInterface
    l_index = p_index
    l_artificialIntelligenceCompositeInterface = l_layerInterface
    jm_processAI_1__hO__xAllBinaryLayerManager(jm_getArtificialIntelligenceInterface_0(l_artificialIntelligenceCompositeInterface), l_allBinaryLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ArtificialIntelligenceLayerProcessor__m_isProcessorLayer_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_layerInterface) <> 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function

