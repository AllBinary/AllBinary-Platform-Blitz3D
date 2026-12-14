; jpackage org.allbinary.game.tick
; jclass OptimizedTickableLayerProcessor extends LayerProcessor
Global OptimizedTickableLayerProcessor__sinit% = 0
Function OptimizedTickableLayerProcessor__clinit%()
    If (OptimizedTickableLayerProcessor__sinit <> 0) Then
        Return 0
    EndIf
    OptimizedTickableLayerProcessor__sinit = 1
    LayerProcessor__clinit()
    Return 0
    Return 0
End Function
Function OptimizedTickableLayerProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function OptimizedTickableLayerProcessor__init_0%(this%)
    LayerProcessor__init_1(this, OptimizedTickableLayerManager__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OptimizedTickableLayerProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function OptimizedTickableLayerProcessor__new_0%()
    Local this%
    OptimizedTickableLayerProcessor__clinit()
    this = jnew(jcid_OptimizedTickableLayerProcessor, jsize_OptimizedTickableLayerProcessor)
    OptimizedTickableLayerProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OptimizedTickableLayerProcessor__m_processAt_3__pOOI%(this%, p_allBinaryLayerManager%, p_layerInterface%, p_index%)
    Local l_allBinaryLayerManager%, l_layerInterface%, l_index%, l_tickableInterface%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_layerInterface = p_layerInterface
    l_index = p_index
    l_tickableInterface = l_layerInterface
    jm_processTick_1__hO__xAllBinaryLayerManager(l_tickableInterface, l_allBinaryLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OptimizedTickableLayerProcessor__m_isProcessorLayer_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    If (jm_implmentsTickableInterface_0(l_layerInterface) <> 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function

