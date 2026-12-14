; jpackage org.allbinary.game.combat.destroy
; jclass DestroyedLayerProcessor extends BasicLayerProcessor
Global DestroyedLayerProcessor__sinit% = 0
Global DestroyedLayerProcessor__sv_DESTROYED_LAYER_PROCESSOR% = 0
Function DestroyedLayerProcessor__sget_DESTROYED_LAYER_PROCESSOR%()
    DestroyedLayerProcessor__clinit()
    Return DestroyedLayerProcessor__sv_DESTROYED_LAYER_PROCESSOR
    Return 0
End Function
Function DestroyedLayerProcessor__sset_DESTROYED_LAYER_PROCESSOR%(v%)
    DestroyedLayerProcessor__clinit()
    DestroyedLayerProcessor__sv_DESTROYED_LAYER_PROCESSOR = v
    Return v
    Return 0
End Function
Function DestroyedLayerProcessor__clinit%()
    If (DestroyedLayerProcessor__sinit <> 0) Then
        Return 0
    EndIf
    DestroyedLayerProcessor__sinit = 1
    BasicLayerProcessor__clinit()
    DestroyedLayerProcessor__sv_DESTROYED_LAYER_PROCESSOR = BasicLayerProcessor__sget_NULL_LAYER_PROCESSOR()
    Return 0
    Return 0
End Function
Function DestroyedLayerProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function DestroyedLayerProcessor__init_0%(this%)
    BasicLayerProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DestroyedLayerProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function DestroyedLayerProcessor__new_0%()
    Local this%
    DestroyedLayerProcessor__clinit()
    this = jnew(jcid_DestroyedLayerProcessor, jsize_DestroyedLayerProcessor)
    DestroyedLayerProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DestroyedLayerProcessor__s_init_0%()
    DestroyedLayerProcessor__clinit()
    DestroyedLayerProcessor__sset_DESTROYED_LAYER_PROCESSOR(DestroyedLayerProcessor__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DestroyedLayerProcessor__s_getInstance_0%()
    DestroyedLayerProcessor__clinit()
    Return DestroyedLayerProcessor__sget_DESTROYED_LAYER_PROCESSOR()
    Return 0
    Return 0
End Function
Function DestroyedLayerProcessor__m_process_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_list%, l_size%, l_destroyedEventHandler%, l_destroyEventCircularStaticPool%
    Local l_destroyedEvent%, l_layerInterface%, l_index%, jfirst_N74061%, l_layerInterfaceCanBeNull%
    Local l_commonStrings%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_list = jm_getList_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_destroyedEventHandler = DestroyedEventHandler__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_destroyEventCircularStaticPool = DestroyEventCircularStaticPool__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_destroyedEvent = 0
    l_layerInterface = 0
    l_index = 0
    jfirst_N74061 = 1
    Repeat
        If (Not jfirst_N74061) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74061 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_layerInterfaceCanBeNull = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_layerInterfaceCanBeNull <> 0) Then
            l_layerInterface = l_layerInterfaceCanBeNull
            jm_remove_1__hO__xAllBinaryLayer(l_allBinaryLayerManager, l_layerInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_destroyedEvent = jm_getInstanceForLayer_1__hO__xAllBinaryLayer(l_destroyEventCircularStaticPool, l_layerInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_fireEvent_1__hO__xDestroyedEvent(l_destroyedEventHandler, l_destroyedEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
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

