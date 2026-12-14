; jpackage org.allbinary.layer
; jclass LayerProcessor extends Object implements LayerProcessorInterface
; jfield LayerProcessor commonStrings layerManager
Global LayerProcessor__sinit% = 0
Function LayerProcessor__clinit%()
    If (LayerProcessor__sinit <> 0) Then
        Return 0
    EndIf
    LayerProcessor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LayerProcessor__initFields%(this%)
    LayerProcessor__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerProcessor__init_1%(this%, p_layerManager%)
    Local l_layerManager%
    l_layerManager = p_layerManager
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerProcessor__initFields(this)
    LayerProcessor__uset_layerManager(this, l_layerManager)
    Return 0
    Return 0
End Function
Function LayerProcessor__new_1%(p_layerManager%)
    Local this%
    LayerProcessor__clinit()
    this = jnew(jcid_LayerProcessor, jsize_LayerProcessor)
    LayerProcessor__init_1(this, p_layerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerProcessor__m_processAt_3__pOOI%(this%, p_allBinaryLayerManager%, p_layerInterface%, p_index%)
    Local l_allBinaryLayerManager%, l_layerInterface%, l_index%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_layerInterface = p_layerInterface
    l_index = p_index
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(LayerProcessor__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerProcessor__m_isProcessorLayer_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(LayerProcessor__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerProcessor__m_getLayerManager_0%(this%)
    Return LayerProcessor__uget_layerManager(this)
    Return 0
    Return 0
End Function
Function LayerProcessor__m_process_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_layerManager%, l_size%, l_index%, jfirst_N69940%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_layerManager = jm_getLayerManager_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_getSize_0(l_layerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69940 = 1
    Repeat
        If (Not jfirst_N69940) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69940 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_processAt_3__hOOI__xAllBinaryLayerManager_AllBinaryLayer_int(this, l_allBinaryLayerManager, jm_getLayerAt_1__hI(l_layerManager, l_index), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

