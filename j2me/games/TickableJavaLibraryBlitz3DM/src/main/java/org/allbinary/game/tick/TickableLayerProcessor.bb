; jpackage org.allbinary.game.tick
; jclass TickableLayerProcessor extends LayerProcessor
Global TickableLayerProcessor__sinit% = 0
Function TickableLayerProcessor__clinit%()
    If (TickableLayerProcessor__sinit <> 0) Then
        Return 0
    EndIf
    TickableLayerProcessor__sinit = 1
    LayerProcessor__clinit()
    Return 0
    Return 0
End Function
Function TickableLayerProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function TickableLayerProcessor__init_0%(this%)
    LayerProcessor__init_1(this, TickableLayerManager__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TickableLayerProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function TickableLayerProcessor__new_0%()
    Local this%
    TickableLayerProcessor__clinit()
    this = jnew(jcid_TickableLayerProcessor, jsize_TickableLayerProcessor)
    TickableLayerProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TickableLayerProcessor__m_processAt_3__pOOI%(this%, p_allBinaryLayerManager%, p_layerInterface%, p_index%)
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
Function TickableLayerProcessor__m_isProcessorLayer_1__pO%(this%, p_layerInterface%)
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

