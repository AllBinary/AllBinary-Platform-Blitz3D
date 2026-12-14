; jpackage org.allbinary.game.input
; jclass GameInputLayerProcessor extends LayerProcessor
Global GameInputLayerProcessor__sinit% = 0
Function GameInputLayerProcessor__clinit%()
    If (GameInputLayerProcessor__sinit <> 0) Then
        Return 0
    EndIf
    GameInputLayerProcessor__sinit = 1
    LayerProcessor__clinit()
    Return 0
    Return 0
End Function
Function GameInputLayerProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameInputLayerProcessor__init_0%(this%)
    LayerProcessor__init_1(this, GameInputLayerManager__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputLayerProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function GameInputLayerProcessor__new_0%()
    Local this%
    GameInputLayerProcessor__clinit()
    this = jnew(jcid_GameInputLayerProcessor, jsize_GameInputLayerProcessor)
    GameInputLayerProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInputLayerProcessor__m_processAt_3__pOOI%(this%, p_allBinaryLayerManager%, p_layerInterface%, p_index%)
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
Function GameInputLayerProcessor__m_isProcessorLayer_1__pO%(this%, p_layerInterface%)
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

