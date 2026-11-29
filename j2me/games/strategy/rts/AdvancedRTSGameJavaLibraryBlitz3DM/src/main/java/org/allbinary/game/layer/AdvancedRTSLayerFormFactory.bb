; jpackage org.allbinary.game.layer
; jclass AdvancedRTSLayerFormFactory extends RTSLayerFormFactory
; jfield AdvancedRTSLayerFormFactory logUtil scrollSelectionForm
Global AdvancedRTSLayerFormFactory__sinit% = 0
Function AdvancedRTSLayerFormFactory__clinit%()
    If (AdvancedRTSLayerFormFactory__sinit <> 0) Then
        Return 0
    EndIf
    AdvancedRTSLayerFormFactory__sinit = 1
    RTSLayerFormFactory__clinit()
    Return 0
    Return 0
End Function
Function AdvancedRTSLayerFormFactory__initFields%(this%)
    AdvancedRTSLayerFormFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedRTSLayerFormFactory__init_2%(this%, p_label%, p_itemArrayFactoryInterface%)
    Local l_label%, l_itemArrayFactoryInterface%, l_scrollSelectionForm%, l_items%, jt_0%, l_e%
    Local l_commonStrings%
    l_label = p_label
    l_itemArrayFactoryInterface = p_itemArrayFactoryInterface
    RTSLayerFormFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedRTSLayerFormFactory__initFields(this)
    l_scrollSelectionForm = ScrollSelectionForm__s_getNullScrollSelectionForm_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_items = jm_getItems_0(l_itemArrayFactoryInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_scrollSelectionForm = RTSScrollSelectionFormFactory__s_getInstance_2__hSA(l_label, l_items)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(AdvancedRTSLayerFormFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedRTSLayerFormFactory__uset_scrollSelectionForm(this, l_scrollSelectionForm)
    Return 0
    Return 0
End Function
Function AdvancedRTSLayerFormFactory__new_2%(p_label%, p_itemArrayFactoryInterface%)
    Local this%
    AdvancedRTSLayerFormFactory__clinit()
    this = jnew(jcid_AdvancedRTSLayerFormFactory, jsize_AdvancedRTSLayerFormFactory)
    AdvancedRTSLayerFormFactory__init_2(this, p_label, p_itemArrayFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvancedRTSLayerFormFactory__m_getInstance_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    Return AdvancedRTSLayerFormFactory__uget_scrollSelectionForm(this)
    Return 0
    Return 0
End Function

