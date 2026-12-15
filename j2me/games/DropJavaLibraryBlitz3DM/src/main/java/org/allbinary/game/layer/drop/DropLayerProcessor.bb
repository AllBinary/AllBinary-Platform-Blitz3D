; jpackage org.allbinary.game.layer.drop
; jclass DropLayerProcessor extends BasicLayerProcessor
Global DropLayerProcessor__sinit% = 0
Global DropLayerProcessor__sv_LAYER_PROCESSOR% = 0
Function DropLayerProcessor__sget_LAYER_PROCESSOR%()
    DropLayerProcessor__clinit()
    Return DropLayerProcessor__sv_LAYER_PROCESSOR
    Return 0
End Function
Function DropLayerProcessor__sset_LAYER_PROCESSOR%(v%)
    DropLayerProcessor__clinit()
    DropLayerProcessor__sv_LAYER_PROCESSOR = v
    Return v
    Return 0
End Function
Function DropLayerProcessor__clinit%()
    If (DropLayerProcessor__sinit <> 0) Then
        Return 0
    EndIf
    DropLayerProcessor__sinit = 1
    BasicLayerProcessor__clinit()
    DropLayerProcessor__sv_LAYER_PROCESSOR = DropLayerProcessor__new_0()
    Return 0
    Return 0
End Function
Function DropLayerProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function DropLayerProcessor__init_0%(this%)
    BasicLayerProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DropLayerProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function DropLayerProcessor__new_0%()
    Local this%
    DropLayerProcessor__clinit()
    this = jnew(jcid_DropLayerProcessor, jsize_DropLayerProcessor)
    DropLayerProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DropLayerProcessor__s_getInstance_0%()
    DropLayerProcessor__clinit()
    Return DropLayerProcessor__sget_LAYER_PROCESSOR()
    Return 0
    Return 0
End Function
Function DropLayerProcessor__m_process_1__pO__xAllBinaryLayerManager%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_list%, l_size%, l_layerInterface%, l_dropLayerInterface%
    Local l_index%, jfirst_N67918%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_list = jm_getList_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layerInterface = 0
    l_dropLayerInterface = 0
    l_index = 0
    jfirst_N67918 = 1
    Repeat
        If (Not jfirst_N67918) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67918 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_layerInterface = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_dropLayerInterface = l_layerInterface
        l_layerInterface = jm_getDroppedLayer_0(l_dropLayerInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hO__xAllBinaryLayer(l_allBinaryLayerManager, l_layerInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

