; jpackage org.allbinary.game.input.form
; jclass CompositeRTSFormInput extends RTSFormInput
; jfield CompositeRTSFormInput rtsFormInputArray itemIndex isPrimaryWaypointCreator
Global CompositeRTSFormInput__sinit% = 0
Function CompositeRTSFormInput__clinit%()
    If (CompositeRTSFormInput__sinit <> 0) Then
        Return 0
    EndIf
    CompositeRTSFormInput__sinit = 1
    RTSFormInput__clinit()
    Return 0
    Return 0
End Function
Function CompositeRTSFormInput__initFields%(this%)
    Return 0
    Return 0
End Function
Function CompositeRTSFormInput__init_3%(this%, p_groupInterface%, p_isPrimaryWaypointCreator%, p_itemIndex%)
    Local l_groupInterface%, l_isPrimaryWaypointCreator%, l_itemIndex%
    l_groupInterface = p_groupInterface
    l_isPrimaryWaypointCreator = p_isPrimaryWaypointCreator
    l_itemIndex = p_itemIndex
    RTSFormInput__init_1(this, l_groupInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompositeRTSFormInput__initFields(this)
    CompositeRTSFormInput__uset_itemIndex(this, l_itemIndex)
    CompositeRTSFormInput__uset_isPrimaryWaypointCreator(this, l_isPrimaryWaypointCreator)
    CompositeRTSFormInput__uset_rtsFormInputArray(this, jr_newArray(2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(CompositeRTSFormInput__uget_rtsFormInputArray(this), 0, WaypointRTSFormInput__new_2(CompositeRTSFormInput__uget_groupInterfaceArray(this), l_isPrimaryWaypointCreator))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(CompositeRTSFormInput__uget_rtsFormInputArray(this), 1, UnitRTSFormInput__new_1(CompositeRTSFormInput__uget_groupInterfaceArray(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompositeRTSFormInput__new_3%(p_groupInterface%, p_isPrimaryWaypointCreator%, p_itemIndex%)
    Local this%
    CompositeRTSFormInput__clinit()
    this = jnew(jcid_CompositeRTSFormInput, jsize_CompositeRTSFormInput)
    CompositeRTSFormInput__init_3(this, p_groupInterface, p_isPrimaryWaypointCreator, p_itemIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompositeRTSFormInput__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%, l_geographicMapCompositeInterface%, l_geographicMapInterface%
    Local l_size%, l_index%, jfirst_N81676%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    RTSFormInput__m_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager(this, l_allBinaryGameLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCompositeInterface = l_allBinaryGameLayerManager
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(CompositeRTSFormInput__uget_rtsFormInputArray(this))
    l_index = 0
    jfirst_N81676 = 1
    Repeat
        If (Not jfirst_N81676) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N81676 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager(jr_aget(CompositeRTSFormInput__uget_rtsFormInputArray(this), l_index), l_allBinaryGameLayerManager)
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
Function CompositeRTSFormInput__m_processAtPoint_4__pOOOO%(this%, p_associatedRtsLayer%, p_rtsPlayerLayerInterface%, p_layerManager%, p_point%)
    Local l_associatedRtsLayer%, l_rtsPlayerLayerInterface%, l_layerManager%, l_point%, l_scrollSelectionForm%
    Local l_index%, jt_0%
    l_associatedRtsLayer = p_associatedRtsLayer
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_point = p_point
    l_scrollSelectionForm = jm_getCurrentScrollSelectionForm_0(l_rtsPlayerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jm_getSelectedIndexForPoint_1__hO__xGPoint(l_scrollSelectionForm, l_point)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isStickyItemSelected_0(this) <> 0)
    If jt_0 Then
        jt_0 = (l_associatedRtsLayer = CollidableDestroyableDamageableLayer__s_getNullInstance_0())
    EndIf
    If jt_0 Then
        If (jm_getSelectedStickyItemIndex_0(this) <= jr_aget(CompositeRTSFormInput__uget_itemIndex(this), 0)) Then
            jm_processAtPoint_4__hOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint(jr_aget(CompositeRTSFormInput__uget_rtsFormInputArray(this), 0), l_associatedRtsLayer, l_rtsPlayerLayerInterface, l_layerManager, l_point)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    ElseIf (l_index > jr_aget(CompositeRTSFormInput__uget_itemIndex(this), 0)) Then
        jm_processAtPoint_4__hOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint(jr_aget(CompositeRTSFormInput__uget_rtsFormInputArray(this), 1), l_associatedRtsLayer, l_rtsPlayerLayerInterface, l_layerManager, l_point)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CompositeRTSFormInput__m_processGameSpecific_5__pOOOOI%(this%, p_associatedRtsLayer%, p_rtsPlayerLayerInterface%, p_layerManager%, p_item%, p_index%)
    Local l_associatedRtsLayer%, l_rtsPlayerLayerInterface%, l_layerManager%, l_item%, l_index%
    Local l_commonStrings%, jt_0%
    l_associatedRtsLayer = p_associatedRtsLayer
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_item = p_item
    l_index = p_index
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(CompositeRTSFormInput__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jgetf_INDEX_LABEL(CommonLabels__s_getInstance_0()), jr_strOfLong(l_index)), jr_str(jls_c30787c07468ff74)), jr_strOfLong(jr_aget(CompositeRTSFormInput__uget_itemIndex(this), 0))), this, jgetf_PROCESS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isStickyItemSelected_0(this) <> 0)
    If jt_0 Then
        jt_0 = (l_associatedRtsLayer = CollidableDestroyableDamageableLayer__s_getNullInstance_0())
    EndIf
    If jt_0 Then
        If (jm_getSelectedStickyItemIndex_0(this) <= jr_aget(CompositeRTSFormInput__uget_itemIndex(this), 0)) Then
            jm_processGameSpecific_5__hOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int(jr_aget(CompositeRTSFormInput__uget_rtsFormInputArray(this), 0), l_associatedRtsLayer, l_rtsPlayerLayerInterface, l_layerManager, l_item, l_index)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    ElseIf (l_index > jr_aget(CompositeRTSFormInput__uget_itemIndex(this), 0)) Then
        jm_processGameSpecific_5__hOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int(jr_aget(CompositeRTSFormInput__uget_rtsFormInputArray(this), 1), l_associatedRtsLayer, l_rtsPlayerLayerInterface, l_layerManager, l_item, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CompositeRTSFormInput__m_processSticky_4__pOOOO%(this%, p_associatedRtsLayer%, p_rtsPlayerLayerInterface%, p_layerManager%, p_point%)
    Local l_associatedRtsLayer%, l_rtsPlayerLayerInterface%, l_layerManager%, l_point%
    l_associatedRtsLayer = p_associatedRtsLayer
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_point = p_point
    Return jm_processSticky_4__hOOOO__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_GPoint(jr_aget(CompositeRTSFormInput__uget_rtsFormInputArray(this), 0), l_associatedRtsLayer, l_rtsPlayerLayerInterface, l_layerManager, l_point)
    Return 0
    Return 0
End Function
Function CompositeRTSFormInput__m_processStickyGameSpecific_5__pOOOOI%(this%, p_associatedRtsLayer%, p_rtsPlayerLayerInterface%, p_layerManager%, p_item%, p_index%)
    Local l_associatedRtsLayer%, l_rtsPlayerLayerInterface%, l_layerManager%, l_item%, l_index%
    l_associatedRtsLayer = p_associatedRtsLayer
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_item = p_item
    l_index = p_index
    jm_processStickyGameSpecific_5__hOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int(jr_aget(CompositeRTSFormInput__uget_rtsFormInputArray(this), 0), l_associatedRtsLayer, l_rtsPlayerLayerInterface, l_layerManager, l_item, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompositeRTSFormInput__m_getSelectedStickyItemIndex_0%(this%)
    Return jm_getSelectedStickyItemIndex_0(jr_aget(CompositeRTSFormInput__uget_rtsFormInputArray(this), 0))
    Return 0
    Return 0
End Function
Function CompositeRTSFormInput__m_isStickyItemSelected_0%(this%)
    Return jm_isStickyItemSelected_0(jr_aget(CompositeRTSFormInput__uget_rtsFormInputArray(this), 0))
    Return 0
    Return 0
End Function
Function CompositeRTSFormInput__m_setStickyItemSelected_1__pZ%(this%, p_stickyItemSelected%)
    Local l_stickyItemSelected%
    l_stickyItemSelected = p_stickyItemSelected
    jm_setStickyItemSelected_1__hZ(jr_aget(CompositeRTSFormInput__uget_rtsFormInputArray(this), 0), l_stickyItemSelected)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompositeRTSFormInput__m_getSelectedStickyItem_0%(this%)
    Return jm_getSelectedStickyItem_0(jr_aget(CompositeRTSFormInput__uget_rtsFormInputArray(this), 0))
    Return 0
    Return 0
End Function
Function CompositeRTSFormInput__m_setSelectedStickyItem_1__pO%(this%, p_selectedStickyItem%)
    Local l_selectedStickyItem%
    l_selectedStickyItem = p_selectedStickyItem
    jm_setSelectedStickyItem_1__hO__xABCustomItem(jr_aget(CompositeRTSFormInput__uget_rtsFormInputArray(this), 0), l_selectedStickyItem)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_c30787c07468ff74 " > "

