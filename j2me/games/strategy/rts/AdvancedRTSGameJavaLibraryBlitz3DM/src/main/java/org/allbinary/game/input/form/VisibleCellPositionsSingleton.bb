; jpackage org.allbinary.game.input.form
; jclass VisibleCellPositionsSingleton extends Object implements BuildingEventListenerInterface ScrollMapEventListenerInterface
; jfield VisibleCellPositionsSingleton stationaryVisibleCellPositions visibleCellPositions currentlyVisibleCellPositions ALL_VISIBLE_TILEDLAYER simpleTiledLayer paintSimpleTiledLayer currentIndex
Global VisibleCellPositionsSingleton__sinit% = 0
Global VisibleCellPositionsSingleton__sv_instance% = 0
Function VisibleCellPositionsSingleton__sget_instance%()
    VisibleCellPositionsSingleton__clinit()
    Return VisibleCellPositionsSingleton__sv_instance
    Return 0
End Function
Function VisibleCellPositionsSingleton__sset_instance%(v%)
    VisibleCellPositionsSingleton__clinit()
    VisibleCellPositionsSingleton__sv_instance = v
    Return v
    Return 0
End Function
Function VisibleCellPositionsSingleton__clinit%()
    If (VisibleCellPositionsSingleton__sinit <> 0) Then
        Return 0
    EndIf
    VisibleCellPositionsSingleton__sinit = 1
    Object__clinit()
    VisibleCellPositionsSingleton__sv_instance = VisibleCellPositionsSingleton__new_0()
    Return 0
    Return 0
End Function
Function VisibleCellPositionsSingleton__initFields%(this%)
    VisibleCellPositionsSingleton__uset_stationaryVisibleCellPositions(this, jgetf_NULL_SHORT_ARRAY_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VisibleCellPositionsSingleton__uset_visibleCellPositions(this, jgetf_NULL_SHORT_ARRAY_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VisibleCellPositionsSingleton__uset_currentlyVisibleCellPositions(this, jgetf_NULL_SHORT_ARRAY_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VisibleCellPositionsSingleton__uset_ALL_VISIBLE_TILEDLAYER(this, SimpleTiledLayer__new_4(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VisibleCellPositionsSingleton__uset_simpleTiledLayer(this, VisibleCellPositionsSingleton__uget_ALL_VISIBLE_TILEDLAYER(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VisibleCellPositionsSingleton__uset_paintSimpleTiledLayer(this, VisibleCellPositionsSingleton__uget_ALL_VISIBLE_TILEDLAYER(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VisibleCellPositionsSingleton__s_getInstance_0%()
    VisibleCellPositionsSingleton__clinit()
    Return VisibleCellPositionsSingleton__sget_instance()
    Return 0
    Return 0
End Function
Function VisibleCellPositionsSingleton__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VisibleCellPositionsSingleton__initFields(this)
    jm_addListenerInterface_1__hO(LocalPlayerBuildingEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(ScrollMapEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VisibleCellPositionsSingleton__new_0%()
    Local this%
    VisibleCellPositionsSingleton__clinit()
    this = jnew(jcid_VisibleCellPositionsSingleton, jsize_VisibleCellPositionsSingleton)
    VisibleCellPositionsSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VisibleCellPositionsSingleton__m_init_1__pO%(this%, p_simpleTiledLayer%)
    Local l_simpleTiledLayer%, l_rows%, l_columns%
    l_simpleTiledLayer = p_simpleTiledLayer
    VisibleCellPositionsSingleton__uset_paintSimpleTiledLayer(this, VisibleCellPositionsSingleton__uget_ALL_VISIBLE_TILEDLAYER(this))
    VisibleCellPositionsSingleton__uset_currentIndex(this, 0)
    l_rows = jm_getRows_0(l_simpleTiledLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_columns = jm_getColumns_0(l_simpleTiledLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VisibleCellPositionsSingleton__uset_stationaryVisibleCellPositions(this, jr_newArray2(l_rows, l_columns))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VisibleCellPositionsSingleton__uset_visibleCellPositions(this, jr_newArray2(l_rows, l_columns))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VisibleCellPositionsSingleton__uset_currentlyVisibleCellPositions(this, jr_newArray2(l_rows, l_columns))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSimpleTiledLayer_1__hO__xSimpleTiledLayer(this, l_simpleTiledLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VisibleCellPositionsSingleton__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VisibleCellPositionsSingleton__m_onBuildingEvent_1__pO%(this%, p_event%)
    Local l_event%
    l_event = p_event
    VisibleCellPositionsSingleton__uset_paintSimpleTiledLayer(this, VisibleCellPositionsSingleton__uget_simpleTiledLayer(this))
    Return 0
    Return 0
End Function
Function VisibleCellPositionsSingleton__m_onMoveEvent_1__pO%(this%, p_scrollMapEvent%)
    Local l_scrollMapEvent%
    l_scrollMapEvent = p_scrollMapEvent
    jm_move_2__hII(this, jm_getDx_0(l_scrollMapEvent), jm_getDy_0(l_scrollMapEvent))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VisibleCellPositionsSingleton__m_addStationaryCellPositions_1__pO%(this%, p_list%)
    Local l_list%, l_index%, jfirst_N71092%, l_cellPosition%
    l_list = p_list
    l_index = (jm_size_0(l_list) - 1)
    jfirst_N71092 = 1
    Repeat
        If (Not jfirst_N71092) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N71092 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_cellPosition = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(jr_aget(VisibleCellPositionsSingleton__uget_stationaryVisibleCellPositions(this), jm_getRow_0(l_cellPosition)), jm_getColumn_0(l_cellPosition), (jr_aget(jr_aget(VisibleCellPositionsSingleton__uget_stationaryVisibleCellPositions(this), jm_getRow_0(l_cellPosition)), jm_getColumn_0(l_cellPosition)) + 1))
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
Function VisibleCellPositionsSingleton__m_removeStationaryCellPositions_1__pO%(this%, p_list%)
    Local l_list%, l_index%, jfirst_N71354%, l_cellPosition%
    l_list = p_list
    l_index = (jm_size_0(l_list) - 1)
    jfirst_N71354 = 1
    Repeat
        If (Not jfirst_N71354) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N71354 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_cellPosition = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(jr_aget(VisibleCellPositionsSingleton__uget_stationaryVisibleCellPositions(this), jm_getRow_0(l_cellPosition)), jm_getColumn_0(l_cellPosition), (jr_aget(jr_aget(VisibleCellPositionsSingleton__uget_stationaryVisibleCellPositions(this), jm_getRow_0(l_cellPosition)), jm_getColumn_0(l_cellPosition)) - 1))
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
Function VisibleCellPositionsSingleton__m_update_0%(this%)
    Local l_temp%, l_index%, jfirst_N71754%, l_index2%, jfirst_N71762%
    If (VisibleCellPositionsSingleton__uget_currentIndex(this) = 0) Then
        l_temp = VisibleCellPositionsSingleton__uget_currentlyVisibleCellPositions(this)
        VisibleCellPositionsSingleton__uset_currentlyVisibleCellPositions(this, VisibleCellPositionsSingleton__uget_visibleCellPositions(this))
        VisibleCellPositionsSingleton__uset_visibleCellPositions(this, l_temp)
        l_index = (jr_alen(VisibleCellPositionsSingleton__uget_visibleCellPositions(this)) - 1)
        jfirst_N71754 = 1
        Repeat
            If (Not jfirst_N71754) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N71754 = 0
            If (Not (l_index >= 0)) Then
                Exit
            EndIf
            l_index2 = (jr_alen(jr_aget(VisibleCellPositionsSingleton__uget_visibleCellPositions(this), 0)) - 1)
            jfirst_N71762 = 1
            Repeat
                If (Not jfirst_N71762) Then
                    l_index2 = (l_index2 - 1)
                EndIf
                jfirst_N71762 = 0
                If (Not (l_index2 >= 0)) Then
                    Exit
                EndIf
                jr_aset(jr_aget(VisibleCellPositionsSingleton__uget_visibleCellPositions(this), l_index), l_index2, jr_aget(jr_aget(VisibleCellPositionsSingleton__uget_stationaryVisibleCellPositions(this), l_index), l_index2))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    VisibleCellPositionsSingleton__uset_currentIndex(this, (VisibleCellPositionsSingleton__uget_currentIndex(this) + 1))
    If (VisibleCellPositionsSingleton__uget_currentIndex(this) > 10) Then
        VisibleCellPositionsSingleton__uset_currentIndex(this, 0)
    EndIf
    Return 0
    Return 0
End Function
Function VisibleCellPositionsSingleton__m_shouldProcess_0%(this%)
    If (VisibleCellPositionsSingleton__uget_currentIndex(this) = 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VisibleCellPositionsSingleton__m_addCellPositions_1__pO%(this%, p_list%)
    Local l_list%, l_index%, jfirst_N72216%, l_cellPosition%
    l_list = p_list
    l_index = (jm_size_0(l_list) - 1)
    jfirst_N72216 = 1
    Repeat
        If (Not jfirst_N72216) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N72216 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_cellPosition = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(jr_aget(VisibleCellPositionsSingleton__uget_visibleCellPositions(this), jm_getRow_0(l_cellPosition)), jm_getColumn_0(l_cellPosition), (jr_aget(jr_aget(VisibleCellPositionsSingleton__uget_visibleCellPositions(this), jm_getRow_0(l_cellPosition)), jm_getColumn_0(l_cellPosition)) + 1))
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
Function VisibleCellPositionsSingleton__m_isVisible_1__pO%(this%, p_cellPosition%)
    Local l_cellPosition%
    l_cellPosition = p_cellPosition
    If (jr_aget(jr_aget(VisibleCellPositionsSingleton__uget_visibleCellPositions(this), jm_getRow_0(l_cellPosition)), jm_getColumn_0(l_cellPosition)) > 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VisibleCellPositionsSingleton__m_move_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    jm_moveDXY_2__hII(jm_getSimpleTiledLayer_0(this), l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VisibleCellPositionsSingleton__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_2__hOA(VisibleCellPositionsSingleton__uget_paintSimpleTiledLayer(this), l_graphics, VisibleCellPositionsSingleton__uget_currentlyVisibleCellPositions(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VisibleCellPositionsSingleton__m_setSimpleTiledLayer_1__pO%(this%, p_simpleTiledLayer%)
    Local l_simpleTiledLayer%
    l_simpleTiledLayer = p_simpleTiledLayer
    VisibleCellPositionsSingleton__uset_simpleTiledLayer(this, l_simpleTiledLayer)
    Return 0
    Return 0
End Function
Function VisibleCellPositionsSingleton__m_getSimpleTiledLayer_0%(this%)
    Return VisibleCellPositionsSingleton__uget_simpleTiledLayer(this)
    Return 0
    Return 0
End Function

