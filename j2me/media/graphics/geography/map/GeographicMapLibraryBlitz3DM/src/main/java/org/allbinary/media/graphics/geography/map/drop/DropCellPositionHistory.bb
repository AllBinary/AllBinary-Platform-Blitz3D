; jpackage org.allbinary.media.graphics.geography.map.drop
; jclass DropCellPositionHistory extends Object
; jfield DropCellPositionHistory cellPositionFactory positionList layerList
Global DropCellPositionHistory__sinit% = 0
Global DropCellPositionHistory__sv_SINGLETON% = 0
Function DropCellPositionHistory__sget_SINGLETON%()
    DropCellPositionHistory__clinit()
    Return DropCellPositionHistory__sv_SINGLETON
    Return 0
End Function
Function DropCellPositionHistory__sset_SINGLETON%(v%)
    DropCellPositionHistory__clinit()
    DropCellPositionHistory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function DropCellPositionHistory__clinit%()
    If (DropCellPositionHistory__sinit <> 0) Then
        Return 0
    EndIf
    DropCellPositionHistory__sinit = 1
    Object__clinit()
    DropCellPositionHistory__sv_SINGLETON = DropCellPositionHistory__new_0()
    Return 0
    Return 0
End Function
Function DropCellPositionHistory__initFields%(this%)
    DropCellPositionHistory__uset_cellPositionFactory(this, CellPositionFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DropCellPositionHistory__uset_positionList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DropCellPositionHistory__uset_layerList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DropCellPositionHistory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DropCellPositionHistory__initFields(this)
    Return 0
End Function
Function DropCellPositionHistory__new_0%()
    Local this%
    DropCellPositionHistory__clinit()
    this = jnew(jcid_DropCellPositionHistory, jsize_DropCellPositionHistory)
    DropCellPositionHistory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DropCellPositionHistory__s_getInstance_0%()
    DropCellPositionHistory__clinit()
    Return DropCellPositionHistory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function DropCellPositionHistory__m_add_2__pOO%(this%, p_cellPosition%, p_layerInterface%)
    Local l_cellPosition%, l_layerInterface%
    l_cellPosition = p_cellPosition
    l_layerInterface = p_layerInterface
    jm_add_1__hO__xCellPosition(DropCellPositionHistory__uget_positionList(this), l_cellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xAllBinaryLayer(DropCellPositionHistory__uget_layerList(this), l_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DropCellPositionHistory__m_addAll_2__pOO%(this%, p_list%, p_layerInterface%)
    Local l_list%, l_layerInterface%, l_index%, jfirst_N69163%
    l_list = p_list
    l_layerInterface = p_layerInterface
    l_index = (jm_size_0(l_list) - 1)
    jfirst_N69163 = 1
    Repeat
        If (Not jfirst_N69163) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N69163 = 0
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
Function DropCellPositionHistory__m_remove_1__pO%(this%, p_cellPosition%)
    Local l_cellPosition%, l_index%
    l_cellPosition = p_cellPosition
    l_index = jm_indexOf_1__hO__xCellPosition(DropCellPositionHistory__uget_positionList(this), l_cellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_index >= 0) Then
        jm_removeAt_1__hI(DropCellPositionHistory__uget_positionList(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_removeAt_1__hI(DropCellPositionHistory__uget_layerList(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DropCellPositionHistory__m_removeAll_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%, l_index%
    l_layerInterface = p_layerInterface
    l_index = 0
    While (l_index <> ($FFFFFFFF))
        l_index = jm_indexOf_1__hO__xAllBinaryLayer(DropCellPositionHistory__uget_layerList(this), l_layerInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index >= 0) Then
            jm_removeAt_1__hI(DropCellPositionHistory__uget_positionList(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_removeAt_1__hI(DropCellPositionHistory__uget_layerList(this), l_index)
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
Function DropCellPositionHistory__m_clear_0%(this%)
    jm_clear_0(DropCellPositionHistory__uget_positionList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(DropCellPositionHistory__uget_layerList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DropCellPositionHistory__m_isCellPositionWithDrop_1__pO%(this%, p_cellPosition%)
    Local l_cellPosition%
    l_cellPosition = p_cellPosition
    Return jm_contains_1__hO__xCellPosition(DropCellPositionHistory__uget_positionList(this), l_cellPosition)
    Return 0
    Return 0
End Function
Function DropCellPositionHistory__m_anyCellPositionWithDrop_1__pO%(this%, p_list%)
    Local l_list%, l_index%, jfirst_N70009%
    l_list = p_list
    l_index = (jm_size_0(l_list) - 1)
    jfirst_N70009 = 1
    Repeat
        If (Not jfirst_N70009) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N70009 = 0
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
Function DropCellPositionHistory__m_getCellPositionWithDrop_1__pO%(this%, p_list%)
    Local l_list%, l_cellPosition%, l_index%, jfirst_N70260%
    l_list = p_list
    l_cellPosition = 0
    l_index = (jm_size_0(l_list) - 1)
    jfirst_N70260 = 1
    Repeat
        If (Not jfirst_N70260) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N70260 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_cellPosition = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isCellPositionWithDrop_1__hO__xCellPosition(this, l_cellPosition) <> 0) Then
            Return l_cellPosition
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jgetf_NONE(DropCellPositionHistory__uget_cellPositionFactory(this))
    Return 0
    Return 0
End Function
Function DropCellPositionHistory__m_getLayerInterface_1__pO%(this%, p_cellPosition%)
    Local l_cellPosition%, l_index%
    l_cellPosition = p_cellPosition
    l_index = jm_indexOf_1__hO__xCellPosition(DropCellPositionHistory__uget_positionList(this), l_cellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_index >= 0) Then
        Return jm_get_1__hI(DropCellPositionHistory__uget_layerList(this), l_index)
    Else
        Return AllBinaryLayer__sget_NULL_ALLBINARY_LAYER()
    EndIf
    Return 0
    Return 0
End Function

