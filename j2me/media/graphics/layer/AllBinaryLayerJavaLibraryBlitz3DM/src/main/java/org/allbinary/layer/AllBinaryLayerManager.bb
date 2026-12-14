; jpackage org.allbinary.layer
; jclass AllBinaryLayerManager extends LayerManager
; jfield AllBinaryLayerManager layerManagerEventHandler createLayerManagerEvent deleteLayerManagerEvent basicLayerProcessorArray
Global AllBinaryLayerManager__sinit% = 0
Function AllBinaryLayerManager__clinit%()
    If (AllBinaryLayerManager__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryLayerManager__sinit = 1
    LayerManager__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryLayerManager__initFields%(this%)
    AllBinaryLayerManager__uset_layerManagerEventHandler(this, LayerManagerEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryLayerManager__uset_createLayerManagerEvent(this, LayerManagerEvent__new_2(this, jgetf_CREATE(AllBinaryLayerManager__uget_layerManagerEventHandler(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryLayerManager__uset_deleteLayerManagerEvent(this, LayerManagerEvent__new_2(this, jgetf_DELETE(AllBinaryLayerManager__uget_layerManagerEventHandler(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryLayerManager__uset_basicLayerProcessorArray(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryLayerManager__init_0%(this%)
    LayerManager__init_1(this, LayerManagerNoDebug__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryLayerManager__initFields(this)
    Return 0
    Return 0
End Function
Function AllBinaryLayerManager__new_0%()
    Local this%
    AllBinaryLayerManager__clinit()
    this = jnew(jcid_AllBinaryLayerManager, jsize_AllBinaryLayerManager)
    AllBinaryLayerManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryLayerManager__m_getLayerProcessorArray_0%(this%)
    Return AllBinaryLayerManager__uget_basicLayerProcessorArray(this)
    Return 0
    Return 0
End Function
Function AllBinaryLayerManager__m_setLayerProcessorArray_1__pA%(this%, p_layerProcessorArray%)
    Local l_layerProcessorArray%
    l_layerProcessorArray = p_layerProcessorArray
    AllBinaryLayerManager__uset_basicLayerProcessorArray(this, l_layerProcessorArray)
    Return 0
    Return 0
End Function
Function AllBinaryLayerManager__m_log_0%(this%)
    Local l_size%, l_index%, jfirst_N70023%, l_layerProcessorInterface%
    l_size = jr_alen(AllBinaryLayerManager__uget_basicLayerProcessorArray(this))
    l_index = 0
    jfirst_N70023 = 1
    Repeat
        If (Not jfirst_N70023) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70023 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_layerProcessorInterface = jr_aget(AllBinaryLayerManager__uget_basicLayerProcessorArray(this), l_index)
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
Function AllBinaryLayerManager__m_append_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    If (jm_contains_1__hO__xAllBinaryLayer(this, l_layerInterface) = 0) Then
        jm_appendProcessors_1__hO__xAllBinaryLayer(this, l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        LayerManager__m_append_1__hO__xAllBinaryLayer(this, l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryLayerManager__m_appendAt_2__pOI%(this%, p_layerInterface%, p_index%)
    Local l_layerInterface%, l_index%
    l_layerInterface = p_layerInterface
    l_index = p_index
    If (jm_contains_1__hO__xAllBinaryLayer(this, l_layerInterface) = 0) Then
        jm_appendProcessors_1__hO__xAllBinaryLayer(this, l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        LayerManager__m_appendAt_2__hOI__xAllBinaryLayer_int(this, l_layerInterface, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryLayerManager__m_appendProcessors_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%, l_layerProcessorInterface%, l_index%, jfirst_N70634%
    l_layerInterface = p_layerInterface
    jm_setLayerInterface_1__hO__xAllBinaryLayer(AllBinaryLayerManager__uget_createLayerManagerEvent(this), l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO(AllBinaryLayerManager__uget_layerManagerEventHandler(this), AllBinaryLayerManager__uget_createLayerManagerEvent(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layerProcessorInterface = 0
    l_index = jr_alen(AllBinaryLayerManager__uget_basicLayerProcessorArray(this))
    jfirst_N70634 = 1
    Repeat
        jfirst_N70634 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_layerProcessorInterface = jr_aget(AllBinaryLayerManager__uget_basicLayerProcessorArray(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isProcessorLayer_1__hO__xAllBinaryLayer(l_layerProcessorInterface, l_layerInterface) <> 0) Then
            jm_append_1__hO__xAllBinaryLayer(jm_getLayerManager_0(l_layerProcessorInterface), l_layerInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryLayerManager__m_remove_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%, l_layerProcessorInterface%, l_index%, jfirst_N71002%
    l_layerInterface = p_layerInterface
    jm_setLayerInterface_1__hO__xAllBinaryLayer(AllBinaryLayerManager__uget_deleteLayerManagerEvent(this), l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireDeleteEvent_1__hO(AllBinaryLayerManager__uget_layerManagerEventHandler(this), AllBinaryLayerManager__uget_deleteLayerManagerEvent(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layerProcessorInterface = 0
    l_index = jr_alen(AllBinaryLayerManager__uget_basicLayerProcessorArray(this))
    jfirst_N71002 = 1
    Repeat
        jfirst_N71002 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_layerProcessorInterface = jr_aget(AllBinaryLayerManager__uget_basicLayerProcessorArray(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_remove_1__hO__xAllBinaryLayer(jm_getLayerManager_0(l_layerProcessorInterface), l_layerInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManager__m_remove_1__hO__xAllBinaryLayer(this, l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryLayerManager__m_process_0%(this%)
    Local l_layerProcessorInterface%, l_size%, l_index%, jfirst_N71332%
    l_layerProcessorInterface = 0
    l_size = jr_alen(AllBinaryLayerManager__uget_basicLayerProcessorArray(this))
    l_index = 0
    jfirst_N71332 = 1
    Repeat
        If (Not jfirst_N71332) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71332 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_layerProcessorInterface = jr_aget(AllBinaryLayerManager__uget_basicLayerProcessorArray(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_process_1__hO(l_layerProcessorInterface, this)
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
Function AllBinaryLayerManager__m_cleanup_0%(this%)
    Local l_layerProcessorInterface%, l_size%, l_index%, jfirst_N71589%
    l_layerProcessorInterface = 0
    l_size = jr_alen(AllBinaryLayerManager__uget_basicLayerProcessorArray(this))
    l_index = 0
    jfirst_N71589 = 1
    Repeat
        If (Not jfirst_N71589) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71589 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_layerProcessorInterface = jr_aget(AllBinaryLayerManager__uget_basicLayerProcessorArray(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_cleanup_0(jm_getLayerManager_0(l_layerProcessorInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManager__m_cleanup_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

