; jpackage org.allbinary.game.layer.waypoint
; jclass WaypointCellPositionHistory extends Object
; jfield WaypointCellPositionHistory positionList layerList
Global WaypointCellPositionHistory__sinit% = 0
Global WaypointCellPositionHistory__sv_SINGLETON% = 0
Function WaypointCellPositionHistory__sget_SINGLETON%()
    WaypointCellPositionHistory__clinit()
    Return WaypointCellPositionHistory__sv_SINGLETON
    Return 0
End Function
Function WaypointCellPositionHistory__sset_SINGLETON%(v%)
    WaypointCellPositionHistory__clinit()
    WaypointCellPositionHistory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function WaypointCellPositionHistory__clinit%()
    If (WaypointCellPositionHistory__sinit <> 0) Then
        Return 0
    EndIf
    WaypointCellPositionHistory__sinit = 1
    Object__clinit()
    WaypointCellPositionHistory__sv_SINGLETON = WaypointCellPositionHistory__new_0()
    Return 0
    Return 0
End Function
Function WaypointCellPositionHistory__initFields%(this%)
    WaypointCellPositionHistory__uset_positionList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointCellPositionHistory__uset_layerList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointCellPositionHistory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return WaypointCellPositionHistory__initFields(this)
    Return 0
End Function
Function WaypointCellPositionHistory__new_0%()
    Local this%
    WaypointCellPositionHistory__clinit()
    this = jnew(jcid_WaypointCellPositionHistory, jsize_WaypointCellPositionHistory)
    WaypointCellPositionHistory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WaypointCellPositionHistory__s_getInstance_0%()
    WaypointCellPositionHistory__clinit()
    Return WaypointCellPositionHistory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function WaypointCellPositionHistory__m_add_2__pOO%(this%, p_cellPosition%, p_layerInterface%)
    Local l_cellPosition%, l_layerInterface%
    l_cellPosition = p_cellPosition
    l_layerInterface = p_layerInterface
    jm_add_1__hO__xCellPosition(WaypointCellPositionHistory__uget_positionList(this), l_cellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xAllBinaryLayer(WaypointCellPositionHistory__uget_layerList(this), l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointCellPositionHistory__m_addList_2__pOO%(this%, p_list%, p_layerInterface%)
    Local l_list%, l_layerInterface%, l_index%, jfirst_N68976%
    l_list = p_list
    l_layerInterface = p_layerInterface
    l_index = (jm_size_0(l_list) - 1)
    jfirst_N68976 = 1
    Repeat
        If (Not jfirst_N68976) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N68976 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_add_2__hOO__xCellPosition_AllBinaryLayer(this, jm_get_1__hI(l_list, l_index), l_layerInterface)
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
Function WaypointCellPositionHistory__m_remove_1__pO%(this%, p_cellPosition%)
    Local l_cellPosition%, l_index%
    l_cellPosition = p_cellPosition
    l_index = jm_indexOf_1__hO__xCellPosition(WaypointCellPositionHistory__uget_positionList(this), l_cellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_index >= 0) Then
        jm_removeAt_1__hI(WaypointCellPositionHistory__uget_positionList(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_removeAt_1__hI(WaypointCellPositionHistory__uget_layerList(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WaypointCellPositionHistory__m_removeLayer_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%, l_index%
    l_layerInterface = p_layerInterface
    l_index = 0
    While (l_index <> ($FFFFFFFF))
        l_index = jm_indexOf_1__hO__xAllBinaryLayer(WaypointCellPositionHistory__uget_layerList(this), l_layerInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index >= 0) Then
            jm_removeAt_1__hI(WaypointCellPositionHistory__uget_positionList(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_removeAt_1__hI(WaypointCellPositionHistory__uget_layerList(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointCellPositionHistory__m_clear_0%(this%)
    jm_clear_0(WaypointCellPositionHistory__uget_positionList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(WaypointCellPositionHistory__uget_layerList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointCellPositionHistory__m_isCellPositionWithDrop_1__pO%(this%, p_cellPosition%)
    Local l_cellPosition%
    l_cellPosition = p_cellPosition
    Return jm_contains_1__hO__xCellPosition(WaypointCellPositionHistory__uget_positionList(this), l_cellPosition)
    Return 0
    Return 0
End Function
Function WaypointCellPositionHistory__m_anyCellPositionWithDrop_1__pO%(this%, p_list%)
    Local l_list%, l_index%, jfirst_N69787%
    l_list = p_list
    l_index = (jm_size_0(l_list) - 1)
    jfirst_N69787 = 1
    Repeat
        If (Not jfirst_N69787) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N69787 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        If (jm_isCellPositionWithDrop_1__hO__xCellPosition(this, jm_get_1__hI(l_list, l_index)) <> 0) Then
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function WaypointCellPositionHistory__m_getLayerInterface_1__pO%(this%, p_cellPosition%)
    Local l_cellPosition%, l_index%
    l_cellPosition = p_cellPosition
    l_index = jm_indexOf_1__hO__xCellPosition(WaypointCellPositionHistory__uget_positionList(this), l_cellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_index >= 0) Then
        Return jm_get_1__hI(WaypointCellPositionHistory__uget_layerList(this), l_index)
    Else
        Return AllBinaryLayer__sget_NULL_ALLBINARY_LAYER()
    EndIf
    Return 0
    Return 0
End Function

