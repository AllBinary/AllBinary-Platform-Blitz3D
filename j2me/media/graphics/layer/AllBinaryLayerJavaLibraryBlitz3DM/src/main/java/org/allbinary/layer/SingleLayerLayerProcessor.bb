; jpackage org.allbinary.layer
; jclass SingleLayerLayerProcessor extends LayerProcessor
Global SingleLayerLayerProcessor__sinit% = 0
Function SingleLayerLayerProcessor__clinit%()
    If (SingleLayerLayerProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SingleLayerLayerProcessor__sinit = 1
    LayerProcessor__clinit()
    Return 0
    Return 0
End Function
Function SingleLayerLayerProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SingleLayerLayerProcessor__init_0%(this%)
    LayerProcessor__init_1(this, SingleLayerLayerManager__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SingleLayerLayerProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function SingleLayerLayerProcessor__new_0%()
    Local this%
    SingleLayerLayerProcessor__clinit()
    this = jnew(jcid_SingleLayerLayerProcessor, jsize_SingleLayerLayerProcessor)
    SingleLayerLayerProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SingleLayerLayerProcessor__m_process_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_layerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_layerManager = jm_getLayerManager_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_processAt_3__hOOI__xAllBinaryLayerManager_AllBinaryLayer_int(this, l_allBinaryLayerManager, jm_getLayerAt_1__hI(l_layerManager, 0), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

