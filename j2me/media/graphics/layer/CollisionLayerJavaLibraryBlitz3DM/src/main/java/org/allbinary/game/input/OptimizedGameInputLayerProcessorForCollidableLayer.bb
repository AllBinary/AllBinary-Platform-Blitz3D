; jpackage org.allbinary.game.input
; jclass OptimizedGameInputLayerProcessorForCollidableLayer extends LayerProcessor
Global OptimizedGameInputLayerProcessorForCollidableLayer__sinit% = 0
Function OptimizedGameInputLayerProcessorForCollidableLayer__clinit%()
    If (OptimizedGameInputLayerProcessorForCollidableLayer__sinit <> 0) Then
        Return 0
    EndIf
    OptimizedGameInputLayerProcessorForCollidableLayer__sinit = 1
    LayerProcessor__clinit()
    Return 0
    Return 0
End Function
Function OptimizedGameInputLayerProcessorForCollidableLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function OptimizedGameInputLayerProcessorForCollidableLayer__init_0%(this%)
    LayerProcessor__init_1(this, OptimizedGameInputLayerManager__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OptimizedGameInputLayerProcessorForCollidableLayer__initFields(this)
    Return 0
    Return 0
End Function
Function OptimizedGameInputLayerProcessorForCollidableLayer__new_0%()
    Local this%
    OptimizedGameInputLayerProcessorForCollidableLayer__clinit()
    this = jnew(jcid_OptimizedGameInputLayerProcessorForCollidableLayer, jsize_OptimizedGameInputLayerProcessorForCollidableLayer)
    OptimizedGameInputLayerProcessorForCollidableLayer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OptimizedGameInputLayerProcessorForCollidableLayer__m_processAt_3__pOOI%(this%, p_allBinaryLayerManager%, p_layerInterface%, p_index%)
    Local l_allBinaryLayerManager%, l_layerInterface%, l_index%, l_gameInputInterface%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_layerInterface = p_layerInterface
    l_index = p_index
    l_gameInputInterface = l_layerInterface
    jm_processInput_1__hO__xAllBinaryLayerManager(l_gameInputInterface, l_allBinaryLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OptimizedGameInputLayerProcessorForCollidableLayer__m_isProcessorLayer_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    If (jm_implmentsGameInputInterface_0(l_layerInterface) <> 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function

