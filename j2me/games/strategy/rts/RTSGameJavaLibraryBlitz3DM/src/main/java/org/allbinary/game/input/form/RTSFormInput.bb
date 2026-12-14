; jpackage org.allbinary.game.input.form
; jclass RTSFormInput extends Object
; jfield RTSFormInput logUtil groupCommonFactory hashtable newUnconstructedRTSLayerInterfaceArray groupInterfaceArray selectedGeographicCellPosition stickyItemSelected selectedStickyItemIndex selectedStickyItem
Global RTSFormInput__sinit% = 0
Function RTSFormInput__clinit%()
    If (RTSFormInput__sinit <> 0) Then
        Return 0
    EndIf
    RTSFormInput__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RTSFormInput__initFields%(this%)
    RTSFormInput__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSFormInput__uset_groupCommonFactory(this, GroupCommonFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSFormInput__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSFormInput__uset_newUnconstructedRTSLayerInterfaceArray(this, jr_newArray(7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSFormInput__uset_selectedGeographicCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSFormInput__uset_selectedStickyItem(this, ABCustomItem__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSFormInput__init_1%(this%, p_groupInterfaceArray%)
    Local l_groupInterfaceArray%, l_size%, l_index%, jfirst_N84405%
    l_groupInterfaceArray = p_groupInterfaceArray
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSFormInput__initFields(this)
    l_size = jr_alen(RTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this))
    l_index = 0
    jfirst_N84405 = 1
    Repeat
        If (Not jfirst_N84405) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N84405 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(RTSFormInput__uget_newUnconstructedRTSLayerInterfaceArray(this), l_index, CollidableDestroyableDamageableLayer__s_getNullInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSFormInput__uset_groupInterfaceArray(this, l_groupInterfaceArray)
    jm_put_2__hSU(RTSFormInput__uget_hashtable(this), jgetf_NAME(DirectionFactory__s_getInstance_0()), jgetf_DOWN(DirectionFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_groupInterfaceArray <> 0) Then
        jm_put_2__hUA(RTSFormInput__uget_hashtable(this), jgetf_ID(RTSFormInput__uget_groupCommonFactory(this)), l_groupInterfaceArray)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function RTSFormInput__new_1%(p_groupInterfaceArray%)
    Local this%
    RTSFormInput__clinit()
    this = jnew(jcid_RTSFormInput, jsize_RTSFormInput)
    RTSFormInput__init_1(this, p_groupInterfaceArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSFormInput__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    Return 0
    Return 0
End Function
Function RTSFormInput__m_processAtPoint_4__pOOOO%(this%, p_associatedRtsLayer%, p_rtsPlayerLayerInterface%, p_layerManager%, p_point%)
    Local l_associatedRtsLayer%, l_rtsPlayerLayerInterface%, l_layerManager%, l_point%, l_index%
    Local l_scrollSelectionForm%, l_item%
    l_associatedRtsLayer = p_associatedRtsLayer
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_point = p_point
    l_index = jm_getIndexAt_2__hOO__xRTSPlayerLayerInterface_GPoint(this, l_rtsPlayerLayerInterface, l_point)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_index < 0) Then
        Return 0
    EndIf
    l_scrollSelectionForm = jm_getCurrentScrollSelectionForm_0(l_rtsPlayerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_item = jm_get_1__hI(l_scrollSelectionForm, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_item = 0) Then
        Return 0
    EndIf
    jm_processGameSpecific_5__hOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int(this, l_associatedRtsLayer, l_rtsPlayerLayerInterface, l_layerManager, l_item, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSFormInput__m_process_1__pO%(this%, p_layerManager%)
    Local l_layerManager%
    l_layerManager = p_layerManager
    jm_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager(this, l_layerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSFormInput__m_processGameSpecific_5__pOOOOI%(this%, p_associatedRtsLayer%, p_rtsPlayerLayerInterface%, p_layerManager%, p_item%, p_index%)
    Local l_associatedRtsLayer%, l_rtsPlayerLayerInterface%, l_layerManager%, l_item%, l_index%
    l_associatedRtsLayer = p_associatedRtsLayer
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_item = p_item
    l_index = p_index
    Return 0
    Return 0
End Function
Function RTSFormInput__m_processSticky_4__pOOOO%(this%, p_associatedRtsLayer%, p_rtsPlayerLayerInterface%, p_layerManager%, p_point%)
    Local l_associatedRtsLayer%, l_rtsPlayerLayerInterface%, l_layerManager%, l_point%, l_index%
    Local l_scrollSelectionForm%, l_item%
    l_associatedRtsLayer = p_associatedRtsLayer
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_point = p_point
    l_index = jm_getIndexAt_2__hOO__xRTSPlayerLayerInterface_GPoint(this, l_rtsPlayerLayerInterface, l_point)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_index < 0) Then
        Return 0
    EndIf
    l_scrollSelectionForm = jm_getCurrentScrollSelectionForm_0(l_rtsPlayerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_item = jm_get_1__hI(l_scrollSelectionForm, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_item = 0) Then
        Return 0
    EndIf
    jm_processStickyGameSpecific_5__hOOOOI__xCollidableDestroyableDamageableLayer_RTSPlayerLayerInterface_AllBinaryLayerManager_ABCustomItem_int(this, l_associatedRtsLayer, l_rtsPlayerLayerInterface, l_layerManager, l_item, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function RTSFormInput__m_processStickyGameSpecific_5__pOOOOI%(this%, p_associatedRtsLayer%, p_rtsPlayerLayerInterface%, p_layerManager%, p_item%, p_index%)
    Local l_associatedRtsLayer%, l_rtsPlayerLayerInterface%, l_layerManager%, l_item%, l_index%
    l_associatedRtsLayer = p_associatedRtsLayer
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_item = p_item
    l_index = p_index
    Return 0
    Return 0
End Function
Function RTSFormInput__m_getItemAt_2__pOO%(this%, p_rtsPlayerLayerInterface%, p_point%)
    Local l_rtsPlayerLayerInterface%, l_point%, l_scrollSelectionForm%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_point = p_point
    jm_putF_3__hSOS(RTSFormInput__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_6211fafcf39bb03d)), jm_toString_1__hO__xGPoint(StringUtil__s_getInstance_0(), l_point))), this, jr_str(jls_f64a6acc83ee4041))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scrollSelectionForm = jm_getCurrentScrollSelectionForm_0(l_rtsPlayerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getSelectedItem_1__hO__xGPoint(l_scrollSelectionForm, l_point)
    Return 0
    Return 0
End Function
Function RTSFormInput__m_getIndexAt_2__pOO%(this%, p_rtsPlayerLayerInterface%, p_point%)
    Local l_rtsPlayerLayerInterface%, l_point%, l_scrollSelectionForm%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_point = p_point
    jm_putF_3__hSOS(RTSFormInput__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_6211fafcf39bb03d)), jm_toString_1__hO__xGPoint(StringUtil__s_getInstance_0(), l_point))), this, jr_str(jls_f64a6acc83ee4041))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scrollSelectionForm = jm_getCurrentScrollSelectionForm_0(l_rtsPlayerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getSelectedIndexForPoint_1__hO__xGPoint(l_scrollSelectionForm, l_point)
    Return 0
    Return 0
End Function
Function RTSFormInput__m_getInstance_3__pOOO%(this%, p_layerManager%, p_aItem%, p_geographicMapCellPosition%)
    Local l_layerManager%, l_aItem%, l_geographicMapCellPosition%, l_item%, l_layerInterfaceFactoryInterface%
    Local l_cellPoint%
    l_layerManager = p_layerManager
    l_aItem = p_aItem
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_item = l_aItem
    l_layerInterfaceFactoryInterface = jm_getLayerInterfaceFactoryInterface_0(l_item)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cellPoint = jm_getPoint_0(l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_layerInterfaceFactoryInterface <> 0) Then
        jm_put_2__hUO(RTSFormInput__uget_hashtable(this), AllBinaryGameLayerManager__sget_ID(), l_layerManager)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_getNextInstance_4__hOIII(l_layerInterfaceFactoryInterface, jm_getHashtable_0(this), jm_getX_0(l_cellPoint), jm_getY_0(l_cellPoint), jm_getZ_0(l_cellPoint))
    EndIf
    Return CollidableDestroyableDamageableLayer__s_getNullInstance_0()
    Return 0
    Return 0
End Function
Function RTSFormInput__m_getSelectedGeographicCellPosition_0%(this%)
    Return RTSFormInput__uget_selectedGeographicCellPosition(this)
    Return 0
    Return 0
End Function
Function RTSFormInput__m_setSelectedGeographicCellPosition_1__pO%(this%, p_selectedGeographicCellPosition%)
    Local l_selectedGeographicCellPosition%
    l_selectedGeographicCellPosition = p_selectedGeographicCellPosition
    jm_putF_3__hSOS(RTSFormInput__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_0a2aafab32248ef4)), jm_toString_0(l_selectedGeographicCellPosition))), this, jr_str(jls_db2ed9c4cf7e1771))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSFormInput__uset_selectedGeographicCellPosition(this, l_selectedGeographicCellPosition)
    Return 0
    Return 0
End Function
Function RTSFormInput__m_isStickyItemSelected_0%(this%)
    Return RTSFormInput__uget_stickyItemSelected(this)
    Return 0
    Return 0
End Function
Function RTSFormInput__m_setStickyItemSelected_1__pZ%(this%, p_stickyItemSelected%)
    Local l_stickyItemSelected%
    l_stickyItemSelected = p_stickyItemSelected
    RTSFormInput__uset_stickyItemSelected(this, l_stickyItemSelected)
    Return 0
    Return 0
End Function
Function RTSFormInput__m_getSelectedStickyItem_0%(this%)
    Return RTSFormInput__uget_selectedStickyItem(this)
    Return 0
    Return 0
End Function
Function RTSFormInput__m_setSelectedStickyItem_1__pO%(this%, p_selectedStickyItem%)
    Local l_selectedStickyItem%
    l_selectedStickyItem = p_selectedStickyItem
    RTSFormInput__uset_selectedStickyItem(this, l_selectedStickyItem)
    Return 0
    Return 0
End Function
Function RTSFormInput__m_getSelectedStickyItemIndex_0%(this%)
    Return RTSFormInput__uget_selectedStickyItemIndex(this)
    Return 0
    Return 0
End Function
Function RTSFormInput__m_setSelectedStickyItemIndex_1__pI%(this%, p_selectedStickyItemIndex%)
    Local l_selectedStickyItemIndex%
    l_selectedStickyItemIndex = p_selectedStickyItemIndex
    RTSFormInput__uset_selectedStickyItemIndex(this, l_selectedStickyItemIndex)
    Return 0
    Return 0
End Function
Function RTSFormInput__m_getHashtable_0%(this%)
    Return RTSFormInput__uget_hashtable(this)
    Return 0
    Return 0
End Function
; jstr jls_0a2aafab32248ef4 "Selected GeographicMapCellPosition: "
; jstr jls_6211fafcf39bb03d "Point: "
; jstr jls_db2ed9c4cf7e1771 "setSelectedGeographicCellPosition"
; jstr jls_f64a6acc83ee4041 "getItemAt"

