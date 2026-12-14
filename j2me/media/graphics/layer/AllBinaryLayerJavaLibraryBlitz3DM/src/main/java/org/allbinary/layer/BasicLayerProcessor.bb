; jpackage org.allbinary.layer
; jclass BasicLayerProcessor extends Object
; jfield BasicLayerProcessor logUtil list
Global BasicLayerProcessor__sinit% = 0
Global BasicLayerProcessor__sv_NULL_LAYER_PROCESSOR% = 0
Function BasicLayerProcessor__sget_NULL_LAYER_PROCESSOR%()
    BasicLayerProcessor__clinit()
    Return BasicLayerProcessor__sv_NULL_LAYER_PROCESSOR
    Return 0
End Function
Function BasicLayerProcessor__sset_NULL_LAYER_PROCESSOR%(v%)
    BasicLayerProcessor__clinit()
    BasicLayerProcessor__sv_NULL_LAYER_PROCESSOR = v
    Return v
    Return 0
End Function
Function BasicLayerProcessor__clinit%()
    If (BasicLayerProcessor__sinit <> 0) Then
        Return 0
    EndIf
    BasicLayerProcessor__sinit = 1
    Object__clinit()
    BasicLayerProcessor__sv_NULL_LAYER_PROCESSOR = BasicLayerProcessor__new_0()
    Return 0
    Return 0
End Function
Function BasicLayerProcessor__initFields%(this%)
    BasicLayerProcessor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicLayerProcessor__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicLayerProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicLayerProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function BasicLayerProcessor__new_0%()
    Local this%
    BasicLayerProcessor__clinit()
    this = jnew(jcid_BasicLayerProcessor, jsize_BasicLayerProcessor)
    BasicLayerProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicLayerProcessor__m_add_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    If (jm_contains_1__hO__xAllBinaryLayer(BasicLayerProcessor__uget_list(this), l_layerInterface) = 0) Then
        jm_add_1__hO__xAllBinaryLayer(BasicLayerProcessor__uget_list(this), l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BasicLayerProcessor__m_process_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(CommonStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicLayerProcessor__m_getList_0%(this%)
    Return BasicLayerProcessor__uget_list(this)
    Return 0
    Return 0
End Function

