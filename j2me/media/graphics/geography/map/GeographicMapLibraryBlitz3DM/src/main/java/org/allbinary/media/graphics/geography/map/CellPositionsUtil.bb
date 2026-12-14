; jpackage org.allbinary.media.graphics.geography.map
; jclass CellPositionsUtil extends Object
; jfield CellPositionsUtil reusableSingleThreadedSurroundingList surroundArray
Global CellPositionsUtil__sinit% = 0
Global CellPositionsUtil__sv_instance% = 0
Function CellPositionsUtil__sget_instance%()
    CellPositionsUtil__clinit()
    Return CellPositionsUtil__sv_instance
    Return 0
End Function
Function CellPositionsUtil__sset_instance%(v%)
    CellPositionsUtil__clinit()
    CellPositionsUtil__sv_instance = v
    Return v
    Return 0
End Function
Function CellPositionsUtil__clinit%()
    If (CellPositionsUtil__sinit <> 0) Then
        Return 0
    EndIf
    CellPositionsUtil__sinit = 1
    Object__clinit()
    CellPositionsUtil__sv_instance = CellPositionsUtil__new_0()
    Return 0
    Return 0
End Function
Function CellPositionsUtil__initFields%(this%)
    Local jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%, jt_8%, jt_9%
    CellPositionsUtil__uset_reusableSingleThreadedSurroundingList(this, BasicArrayListS__new_1(8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_9 = this
    jt_8 = jr_newArray(8)
    jt_0 = jr_newArray(2)
    jr_aput(jt_0, 0, ($FFFFFFFF))
    jr_aput(jt_0, 1, ($FFFFFFFF))
    jr_aput(jt_8, 0, jt_0)
    jt_1 = jr_newArray(2)
    jr_aput(jt_1, 0, 0)
    jr_aput(jt_1, 1, ($FFFFFFFF))
    jr_aput(jt_8, 1, jt_1)
    jt_2 = jr_newArray(2)
    jr_aput(jt_2, 0, 1)
    jr_aput(jt_2, 1, ($FFFFFFFF))
    jr_aput(jt_8, 2, jt_2)
    jt_3 = jr_newArray(2)
    jr_aput(jt_3, 0, ($FFFFFFFF))
    jr_aput(jt_3, 1, 1)
    jr_aput(jt_8, 3, jt_3)
    jt_4 = jr_newArray(2)
    jr_aput(jt_4, 0, 0)
    jr_aput(jt_4, 1, 1)
    jr_aput(jt_8, 4, jt_4)
    jt_5 = jr_newArray(2)
    jr_aput(jt_5, 0, 1)
    jr_aput(jt_5, 1, 1)
    jr_aput(jt_8, 5, jt_5)
    jt_6 = jr_newArray(2)
    jr_aput(jt_6, 0, 1)
    jr_aput(jt_6, 1, 0)
    jr_aput(jt_8, 6, jt_6)
    jt_7 = jr_newArray(2)
    jr_aput(jt_7, 0, ($FFFFFFFF))
    jr_aput(jt_7, 1, 0)
    jr_aput(jt_8, 7, jt_7)
    CellPositionsUtil__uset_surroundArray(jt_9, jt_8)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CellPositionsUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CellPositionsUtil__initFields(this)
    Return 0
End Function
Function CellPositionsUtil__new_0%()
    Local this%
    CellPositionsUtil__clinit()
    this = jnew(jcid_CellPositionsUtil, jsize_CellPositionsUtil)
    CellPositionsUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CellPositionsUtil__s_getInstance_0%()
    CellPositionsUtil__clinit()
    Return CellPositionsUtil__sget_instance()
    Return 0
    Return 0
End Function
Function CellPositionsUtil__m_getAll_5__pOOIIO%(this%, p_geographicMapInterface%, p_topRightGeographicMapCellPosition%, p_columns%, p_rows%, p_reusableList%)
    Local l_geographicMapInterface%, l_topRightGeographicMapCellPosition%, l_columns%, l_rows%
    Local l_reusableList%, l_geographicMapCellPositionFactory%, l_lastColumn%, l_lastRow%, jt_0%
    Local jt_1%, jt_2%, l_rowIndex%, jfirst_N69417%, l_columnIndex%, jfirst_N69425%, l_geographicMapCellPosition%
    l_geographicMapInterface = p_geographicMapInterface
    l_topRightGeographicMapCellPosition = p_topRightGeographicMapCellPosition
    l_columns = p_columns
    l_rows = p_rows
    l_reusableList = p_reusableList
    jm_clear_0(l_reusableList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_lastColumn = (jm_getColumn_0(l_topRightGeographicMapCellPosition) + l_columns)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_lastRow = (jm_getRow_0(l_topRightGeographicMapCellPosition) + l_rows)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_columns > 1)
    If jt_0 Then
        jt_0 = (l_lastColumn > jm_getColumns_0(jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)))
    EndIf
    jt_2 = (jt_0)
    If Not jt_2 Then
        jt_1 = (l_rows > 1)
        If jt_1 Then
            jt_1 = (l_lastRow > jm_getRows_0(jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)))
        EndIf
        jt_2 = (jt_1)
    EndIf
    If jt_2 Then
        Return l_reusableList
    EndIf
    l_rowIndex = 0
    jfirst_N69417 = 1
    Repeat
        If (Not jfirst_N69417) Then
            l_rowIndex = (l_rowIndex + 1)
        EndIf
        jfirst_N69417 = 0
        If (Not (l_rowIndex < l_rows)) Then
            Exit
        EndIf
        l_columnIndex = 0
        jfirst_N69425 = 1
        Repeat
            If (Not jfirst_N69425) Then
                l_columnIndex = (l_columnIndex + 1)
            EndIf
            jfirst_N69425 = 0
            If (Not (l_columnIndex < l_columns)) Then
                Exit
            EndIf
            l_geographicMapCellPosition = jm_getAt_2__hII(l_geographicMapCellPositionFactory, (jm_getColumn_0(l_topRightGeographicMapCellPosition) + l_columnIndex), (jm_getRow_0(l_topRightGeographicMapCellPosition) + l_rowIndex))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO__xGeographicMapCellPosition(l_reusableList, l_geographicMapCellPosition)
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
    Return l_reusableList
    Return 0
    Return 0
End Function
Function CellPositionsUtil__m_getAllSurrounding_3__pOOO%(this%, p_geographicMapInterface%, p_occupyList%, p_reusableList%)
    Local l_geographicMapInterface%, l_occupyList%, l_reusableList%, l_index%, jfirst_N69957%
    Local l_layerGeographicMapCellPosition%, l_surroundingGeographicMapCellPositionList%, l_index2%
    Local jfirst_N70113%, l_geographicMapCellPosition%, jt_0%
    l_geographicMapInterface = p_geographicMapInterface
    l_occupyList = p_occupyList
    l_reusableList = p_reusableList
    jm_clear_0(l_reusableList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jm_size_0(l_occupyList) - 1)
    jfirst_N69957 = 1
    Repeat
        If (Not jfirst_N69957) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N69957 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_layerGeographicMapCellPosition = jm_get_1__hI(l_occupyList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_surroundingGeographicMapCellPositionList = jm_getAllSurroundingAt_3__hOOO(this, l_geographicMapInterface, l_layerGeographicMapCellPosition, CellPositionsUtil__uget_reusableSingleThreadedSurroundingList(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index2 = (jm_size_0(l_surroundingGeographicMapCellPositionList) - 1)
        jfirst_N70113 = 1
        Repeat
            If (Not jfirst_N70113) Then
                l_index2 = (l_index2 - 1)
            EndIf
            jfirst_N70113 = 0
            If (Not (l_index2 >= 0)) Then
                Exit
            EndIf
            l_geographicMapCellPosition = jm_get_1__hI(l_surroundingGeographicMapCellPositionList, l_index2)
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_0 = (jm_contains_1__hO__xGeographicMapCellPosition(l_reusableList, l_geographicMapCellPosition) = 0)
            If jt_0 Then
                jt_0 = (jm_contains_1__hO__xGeographicMapCellPosition(l_occupyList, l_geographicMapCellPosition) = 0)
            EndIf
            If jt_0 Then
                jm_add_1__hO__xGeographicMapCellPosition(l_reusableList, l_geographicMapCellPosition)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_reusableList
    Return 0
    Return 0
End Function
Function CellPositionsUtil__m_getAllSurroundingAt_3__pOOO%(this%, p_geographicMapInterface%, p_layerGeographicMapCellPosition%, p_reusableSurroundingList%)
    Local l_geographicMapInterface%, l_layerGeographicMapCellPosition%, l_reusableSurroundingList%
    Local l_geographicMapCellPositionFactory%, l_tiledLayer%, l_row%, l_column%, l_index%, jfirst_N70967%
    Local l_geographicMapCellPosition%
    l_geographicMapInterface = p_geographicMapInterface
    l_layerGeographicMapCellPosition = p_layerGeographicMapCellPosition
    l_reusableSurroundingList = p_reusableSurroundingList
    jm_clear_0(l_reusableSurroundingList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_row = 0
    l_column = 0
    l_index = 0
    jfirst_N70967 = 1
    Repeat
        If (Not jfirst_N70967) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70967 = 0
        If (Not (l_index < 8)) Then
            Exit
        EndIf
        l_column = (jm_getColumn_0(l_layerGeographicMapCellPosition) + jr_aget(jr_aget(CellPositionsUtil__uget_surroundArray(this), l_index), 0))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_row = (jm_getRow_0(l_layerGeographicMapCellPosition) + jr_aget(jr_aget(CellPositionsUtil__uget_surroundArray(this), l_index), 1))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isOnTileLayer_2__hII(l_tiledLayer, l_column, l_row) <> 0) Then
            l_geographicMapCellPosition = jm_getAt_2__hII(l_geographicMapCellPositionFactory, l_column, l_row)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO__xGeographicMapCellPosition(l_reusableSurroundingList, l_geographicMapCellPosition)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_reusableSurroundingList
    Return 0
    Return 0
End Function

