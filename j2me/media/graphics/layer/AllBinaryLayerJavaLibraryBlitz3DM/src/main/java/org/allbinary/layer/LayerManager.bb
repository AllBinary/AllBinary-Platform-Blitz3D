; jpackage org.allbinary.layer
; jclass LayerManager extends Object
; jfield LayerManager logUtil commonStrings systemWrapper tsUtil layerManagerLogging list anyType
Global LayerManager__sinit% = 0
Function LayerManager__clinit%()
    If (LayerManager__sinit <> 0) Then
        Return 0
    EndIf
    LayerManager__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LayerManager__initFields%(this%)
    LayerManager__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManager__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManager__uset_systemWrapper(this, ABSystemWrapper__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManager__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManager__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManager__uset_anyType(this, SynchObject__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerManager__init_1%(this%, p_layerManagerLogging%)
    Local l_layerManagerLogging%
    l_layerManagerLogging = p_layerManagerLogging
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManager__initFields(this)
    jm_putF_3__hSOS(LayerManager__uget_logUtil(this), jgetf_START(LayerManager__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(LayerManager__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManager__uset_layerManagerLogging(this, l_layerManagerLogging)
    Return 0
    Return 0
End Function
Function LayerManager__new_1%(p_layerManagerLogging%)
    Local this%
    LayerManager__clinit()
    this = jnew(jcid_LayerManager, jsize_LayerManager)
    LayerManager__init_1(this, p_layerManagerLogging)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerManager__m_contains_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    Return jm_contains_1__hO__xAllBinaryLayer(LayerManager__uget_list(this), l_layerInterface)
    Return 0
    Return 0
End Function
Function LayerManager__m_update_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%, l_had%, l_nextLayerInterface%, l_size%, l_index%, jfirst_N71528%
    l_layerInterface = p_layerInterface
    l_had = jm_remove_1__hO__xAllBinaryLayer(LayerManager__uget_list(this), l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_had <> 0) Then
        l_nextLayerInterface = 0
        l_size = jm_size_0(LayerManager__uget_list(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N71528 = 1
        Repeat
            If (Not jfirst_N71528) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71528 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_nextLayerInterface = jm_get_1__hI(LayerManager__uget_list(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_getZP_0(l_layerInterface) > jm_getZP_0(l_nextLayerInterface)) Then
                jm_addAt_2__hIO__xint_AllBinaryLayer(LayerManager__uget_list(this), l_index, l_layerInterface)
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return 0
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO__xAllBinaryLayer(LayerManager__uget_list(this), l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function LayerManager__m_insert_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%, l_nextLayerInterface%, l_size%, l_index%, jfirst_N71930%
    l_layerInterface = p_layerInterface
    l_nextLayerInterface = 0
    l_size = jm_size_0(LayerManager__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71930 = 1
    Repeat
        If (Not jfirst_N71930) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71930 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextLayerInterface = jm_get_1__hI(LayerManager__uget_list(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getZP_0(l_layerInterface) > jm_getZP_0(l_nextLayerInterface)) Then
            jm_appendAt_2__hOI__xAllBinaryLayer_int(this, l_layerInterface, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hO__xAllBinaryLayer(this, l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerManager__m_append_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    jm_append_1__hO__xAllBinaryLayer(LayerManager__uget_layerManagerLogging(this), l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xAllBinaryLayer(LayerManager__uget_list(this), l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerManager__m_appendAt_2__pOI%(this%, p_layerInterface%, p_index%)
    Local l_layerInterface%, l_index%
    l_layerInterface = p_layerInterface
    l_index = p_index
    jm_appendAt_2__hOI__xAllBinaryLayer_int(LayerManager__uget_layerManagerLogging(this), l_layerInterface, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addAt_2__hIO__xint_AllBinaryLayer(LayerManager__uget_list(this), l_index, l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerManager__m_remove_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%, l_result%
    l_layerInterface = p_layerInterface
    jm_remove_1__hO__xAllBinaryLayer(LayerManager__uget_layerManagerLogging(this), l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jm_remove_1__hO__xAllBinaryLayer(LayerManager__uget_list(this), l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeResult_3__hOOZ(LayerManager__uget_layerManagerLogging(this), this, l_layerInterface, l_result)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerManager__m_getLayerAt_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jr_aget(jgetf_objectArray(LayerManager__uget_list(this)), l_index)
    Return 0
    Return 0
End Function
Function LayerManager__m_getSize_0%(this%)
    Return jm_size_0(LayerManager__uget_list(this))
    Return 0
    Return 0
End Function
Function LayerManager__m_cleanup_0%(this%)
    jm_clear_0(LayerManager__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(LayerManager__uget_layerManagerLogging(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_gc_0(LayerManager__uget_tsUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_gc_0(LayerManager__uget_tsUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerManager__m_paint_3__pOII%(this%, p_g%, p_x%, p_y%)
    Local l_g%, l_x%, l_y%, l_comp%, l_index%, jfirst_N73101%, jt_0%
    l_g = p_g
    l_x = p_x
    l_y = p_y
    l_comp = 0
    l_index = jm_size_0(LayerManager__uget_list(this))
    jfirst_N73101 = 1
    Repeat
        jfirst_N73101 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_comp = jr_aget(jgetf_objectArray(LayerManager__uget_list(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_comp <> 0)
        If jt_0 Then
            jt_0 = (jm_isVisible_0(l_comp) <> 0)
        EndIf
        If jt_0 Then
            jm_paint_1__hO__xGraphics(l_comp, l_g)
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

