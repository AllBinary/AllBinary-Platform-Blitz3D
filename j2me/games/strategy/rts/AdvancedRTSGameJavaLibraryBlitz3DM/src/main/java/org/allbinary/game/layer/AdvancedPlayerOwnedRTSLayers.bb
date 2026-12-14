; jpackage org.allbinary.game.layer
; jclass AdvancedPlayerOwnedRTSLayers extends PlayerOwnedRTSLayers
; jfield AdvancedPlayerOwnedRTSLayers unitsList waypointsList buildingList baseList garrisonList houseList labList factoryList
Global AdvancedPlayerOwnedRTSLayers__sinit% = 0
Function AdvancedPlayerOwnedRTSLayers__clinit%()
    If (AdvancedPlayerOwnedRTSLayers__sinit <> 0) Then
        Return 0
    EndIf
    AdvancedPlayerOwnedRTSLayers__sinit = 1
    PlayerOwnedRTSLayers__clinit()
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__initFields%(this%)
    AdvancedPlayerOwnedRTSLayers__uset_unitsList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedPlayerOwnedRTSLayers__uset_waypointsList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedPlayerOwnedRTSLayers__uset_buildingList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedPlayerOwnedRTSLayers__uset_baseList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedPlayerOwnedRTSLayers__uset_garrisonList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedPlayerOwnedRTSLayers__uset_houseList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedPlayerOwnedRTSLayers__uset_labList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedPlayerOwnedRTSLayers__uset_factoryList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__init_0%(this%)
    PlayerOwnedRTSLayers__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AdvancedPlayerOwnedRTSLayers__initFields(this)
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__new_0%()
    Local this%
    AdvancedPlayerOwnedRTSLayers__clinit()
    this = jnew(jcid_AdvancedPlayerOwnedRTSLayers, jsize_AdvancedPlayerOwnedRTSLayers)
    AdvancedPlayerOwnedRTSLayers__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_addUnit_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_unitsList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_addWaypoint_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_waypointsList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_addBase_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_baseList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_buildingList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_addGarrison_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_garrisonList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_buildingList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_addHouse_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_houseList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_buildingList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_addLab_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_labList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_buildingList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_addFactory_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_factoryList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_buildingList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xRTSLayer(AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList(this), l_rtsLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_removeUnit_1__pO%(this%, p_gameLayer%)
    Local l_gameLayer%
    l_gameLayer = p_gameLayer
    jm_remove_1__hO__xAllBinaryGameLayer(AdvancedPlayerOwnedRTSLayers__uget_unitsList(this), l_gameLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_remove_1__hO__xAllBinaryGameLayer(AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList(this), l_gameLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_removeWaypoint_1__pO%(this%, p_gameLayer%)
    Local l_gameLayer%
    l_gameLayer = p_gameLayer
    jm_remove_1__hO__xAllBinaryGameLayer(AdvancedPlayerOwnedRTSLayers__uget_waypointsList(this), l_gameLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_remove_1__hO__xAllBinaryGameLayer(AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList(this), l_gameLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_getUnitsList_0%(this%)
    Return AdvancedPlayerOwnedRTSLayers__uget_unitsList(this)
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_getWaypointsList_0%(this%)
    Return AdvancedPlayerOwnedRTSLayers__uget_waypointsList(this)
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_getBaseList_0%(this%)
    Return AdvancedPlayerOwnedRTSLayers__uget_baseList(this)
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_getGarrisonList_0%(this%)
    Return AdvancedPlayerOwnedRTSLayers__uget_garrisonList(this)
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_getHouseList_0%(this%)
    Return AdvancedPlayerOwnedRTSLayers__uget_houseList(this)
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_getLabList_0%(this%)
    Return AdvancedPlayerOwnedRTSLayers__uget_labList(this)
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_getFactoryList_0%(this%)
    Return AdvancedPlayerOwnedRTSLayers__uget_factoryList(this)
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_getTotalBuildings_0%(this%)
    Return ((((jm_size_0(AdvancedPlayerOwnedRTSLayers__uget_baseList(this)) + jm_size_0(AdvancedPlayerOwnedRTSLayers__uget_garrisonList(this))) + jm_size_0(AdvancedPlayerOwnedRTSLayers__uget_houseList(this))) + jm_size_0(AdvancedPlayerOwnedRTSLayers__uget_labList(this))) + jm_size_0(AdvancedPlayerOwnedRTSLayers__uget_factoryList(this)))
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_removeBuilding_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    jm_add_1__hO__xAllBinaryGameLayer(AdvancedPlayerOwnedRTSLayers__uget_buildingList(this), l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_remove_1__hO__xAllBinaryGameLayer(jm_getBaseList_0(this), l_layerInterface) <> 0) Then
        jm_remove_1__hO__xAllBinaryGameLayer(AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList(this), l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_remove_1__hO__xAllBinaryGameLayer(jm_getFactoryList_0(this), l_layerInterface) <> 0) Then
        jm_remove_1__hO__xAllBinaryGameLayer(AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList(this), l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_remove_1__hO__xAllBinaryGameLayer(jm_getGarrisonList_0(this), l_layerInterface) <> 0) Then
        jm_remove_1__hO__xAllBinaryGameLayer(AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList(this), l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_remove_1__hO__xAllBinaryGameLayer(jm_getLabList_0(this), l_layerInterface) <> 0) Then
        jm_remove_1__hO__xAllBinaryGameLayer(AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList(this), l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_remove_1__hO__xAllBinaryGameLayer(jm_getHouseList_0(this), l_layerInterface) <> 0) Then
        jm_remove_1__hO__xAllBinaryGameLayer(AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList(this), l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PlayerOwnedRTSLayers__m_toString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_cfe5ee4d140608f5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(jm_getBaseList_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_cfb387e30e14ea0d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(jm_getFactoryList_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_c83f25086e3624fa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(jm_getGarrisonList_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_fa47f69adff5297e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(jm_getLabList_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_d53b6d13b7226c4a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(jm_getHouseList_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_91aa998451a49cb2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(jm_getWaypointsList_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_86a72189f7fb1d76))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(jm_getUnitsList_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function AdvancedPlayerOwnedRTSLayers__m_getBuildingList_0%(this%)
    Return AdvancedPlayerOwnedRTSLayers__uget_buildingList(this)
    Return 0
    Return 0
End Function
; jstr jls_86a72189f7fb1d76 " Units: "
; jstr jls_91aa998451a49cb2 " Waypoints: "
; jstr jls_c83f25086e3624fa " Garrison: "
; jstr jls_cfb387e30e14ea0d " Factory: "
; jstr jls_cfe5ee4d140608f5 " Bases: "
; jstr jls_d53b6d13b7226c4a " Houses: "
; jstr jls_fa47f69adff5297e " Labs: "

