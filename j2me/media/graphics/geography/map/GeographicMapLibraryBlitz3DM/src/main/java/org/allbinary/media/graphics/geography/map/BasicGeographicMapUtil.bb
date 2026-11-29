; jpackage org.allbinary.media.graphics.geography.map
; jclass BasicGeographicMapUtil extends Object
; jfield BasicGeographicMapUtil logUtil
Global BasicGeographicMapUtil__sinit% = 0
Global BasicGeographicMapUtil__sv_instance% = 0
Function BasicGeographicMapUtil__sget_instance%()
    BasicGeographicMapUtil__clinit()
    Return BasicGeographicMapUtil__sv_instance
    Return 0
End Function
Function BasicGeographicMapUtil__sset_instance%(v%)
    BasicGeographicMapUtil__clinit()
    BasicGeographicMapUtil__sv_instance = v
    Return v
    Return 0
End Function
Function BasicGeographicMapUtil__clinit%()
    If (BasicGeographicMapUtil__sinit <> 0) Then
        Return 0
    EndIf
    BasicGeographicMapUtil__sinit = 1
    Object__clinit()
    BasicGeographicMapUtil__sv_instance = BasicGeographicMapUtil__new_0()
    Return 0
    Return 0
End Function
Function BasicGeographicMapUtil__initFields%(this%)
    BasicGeographicMapUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGeographicMapUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicGeographicMapUtil__initFields(this)
    Return 0
End Function
Function BasicGeographicMapUtil__new_0%()
    Local this%
    BasicGeographicMapUtil__clinit()
    this = jnew(jcid_BasicGeographicMapUtil, jsize_BasicGeographicMapUtil)
    BasicGeographicMapUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGeographicMapUtil__s_getInstance_0%()
    BasicGeographicMapUtil__clinit()
    Return BasicGeographicMapUtil__sget_instance()
    Return 0
    Return 0
End Function
Function BasicGeographicMapUtil__m_getBorderingRow_2__pIO%(this%, p_direction%, p_oldGeographicMapCellPosition%)
    Local l_direction%, l_oldGeographicMapCellPosition%, l_LOCATION_CHANGE%, jcont_N69721%, jswitch_N69721%
    l_direction = p_direction
    l_oldGeographicMapCellPosition = p_oldGeographicMapCellPosition
    l_LOCATION_CHANGE = 1
    jcont_N69721 = 0
    Repeat
        jswitch_N69721 = l_direction
        If (jswitch_N69721 = 0) Then
            Return jm_getRow_0(l_oldGeographicMapCellPosition)
        ElseIf (jswitch_N69721 = 1) Then
            Return jm_getRow_0(l_oldGeographicMapCellPosition)
        ElseIf (jswitch_N69721 = 2) Then
            Return (jm_getRow_0(l_oldGeographicMapCellPosition) + l_LOCATION_CHANGE)
        ElseIf (jswitch_N69721 = 3) Then
            Return (jm_getRow_0(l_oldGeographicMapCellPosition) - l_LOCATION_CHANGE)
        Else
            jthrow(Exception__new_1(jr_str(jls_b83ace21dccb5ad1)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGeographicMapUtil__m_getBorderingColumn_2__pIO%(this%, p_direction%, p_oldGeographicMapCellPosition%)
    Local l_direction%, l_oldGeographicMapCellPosition%, l_LOCATION_CHANGE%, jcont_N70056%, jswitch_N70056%
    l_direction = p_direction
    l_oldGeographicMapCellPosition = p_oldGeographicMapCellPosition
    l_LOCATION_CHANGE = 1
    jcont_N70056 = 0
    Repeat
        jswitch_N70056 = l_direction
        If (jswitch_N70056 = 0) Then
            Return (jm_getColumn_0(l_oldGeographicMapCellPosition) - l_LOCATION_CHANGE)
        ElseIf (jswitch_N70056 = 1) Then
            Return (jm_getColumn_0(l_oldGeographicMapCellPosition) + l_LOCATION_CHANGE)
        ElseIf (jswitch_N70056 = 2) Then
            Return jm_getColumn_0(l_oldGeographicMapCellPosition)
        ElseIf (jswitch_N70056 = 3) Then
            Return jm_getColumn_0(l_oldGeographicMapCellPosition)
        Else
            jthrow(Exception__new_1(jr_str(jls_b83ace21dccb5ad1)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGeographicMapUtil__m_isSameCellPosition_2__pOO%(this%, p_fromGeographicMapCellPosition%, p_toGeographicMapCellPosition%)
    Local l_fromGeographicMapCellPosition%, l_toGeographicMapCellPosition%, l_fromColumn%, l_fromRow%
    Local l_goColumn%, l_goRow%
    l_fromGeographicMapCellPosition = p_fromGeographicMapCellPosition
    l_toGeographicMapCellPosition = p_toGeographicMapCellPosition
    l_fromColumn = jm_getColumn_0(l_fromGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fromRow = jm_getRow_0(l_fromGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_goColumn = jm_getColumn_0(l_toGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_goRow = jm_getRow_0(l_toGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((l_fromColumn = l_goColumn) And (l_fromRow = l_goRow)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGeographicMapUtil__m_createAllBinaryTiledLayerArray_1__pA%(this%, p_geographicMapInterfaceArray%)
    Local l_geographicMapInterfaceArray%, l_tiledLayerArray%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_tiledLayerArray = jr_newArray(jr_alen(l_geographicMapInterfaceArray))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getAllBinaryTiledLayerArray_3__hAAI(this, l_geographicMapInterfaceArray, l_tiledLayerArray, 0)
    Return 0
    Return 0
End Function
Function BasicGeographicMapUtil__m_getAllBinaryTiledLayerArray_3__pAAI%(this%, p_geographicMapInterfaceArray%, p_tiledLayerArray%, p_startIndex%)
    Local l_geographicMapInterfaceArray%, l_tiledLayerArray%, l_startIndex%, l_geographicMapInterface%
    Local l_size%, l_count%, l_index%, jfirst_N70989%, jt_0%, jt_1%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_tiledLayerArray = p_tiledLayerArray
    l_startIndex = p_startIndex
    l_geographicMapInterface = 0
    l_size = jr_alen(l_geographicMapInterfaceArray)
    l_count = 0
    l_index = (l_size + l_startIndex)
    jfirst_N70989 = 1
    Repeat
        jfirst_N70989 = 0
        l_index = l_index - 1
        If (Not (l_index >= l_startIndex)) Then
            Exit
        EndIf
        l_geographicMapInterface = jr_aget(l_geographicMapInterfaceArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_1 = l_tiledLayerArray
        jt_0 = l_count
        l_count = l_count + 1
        jr_aset(jt_1, jt_0, jm_getAllBinaryTiledLayer_0(l_geographicMapInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_tiledLayerArray
    Return 0
    Return 0
End Function
Function BasicGeographicMapUtil__m_move_3__pAII%(this%, p_geographicMapInterfaceArray%, p_dx%, p_dy%)
    Local l_geographicMapInterfaceArray%, l_dx%, l_dy%, l_geographicMapInterface%, l_size%, l_index%
    Local jfirst_N71357%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_dx = p_dx
    l_dy = p_dy
    l_geographicMapInterface = 0
    l_size = jr_alen(l_geographicMapInterfaceArray)
    l_index = l_size
    jfirst_N71357 = 1
    Repeat
        jfirst_N71357 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_geographicMapInterface = jr_aget(l_geographicMapInterfaceArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_moveDXY_2__hII(jm_getAllBinaryTiledLayer_0(l_geographicMapInterface), l_dx, l_dy)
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
Function BasicGeographicMapUtil__m_setPosition_3__pAII%(this%, p_geographicMapInterfaceArray%, p_x%, p_y%)
    Local l_geographicMapInterfaceArray%, l_x%, l_y%, l_geographicMapInterface%, l_size%, l_index%
    Local jfirst_N71678%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_x = p_x
    l_y = p_y
    l_geographicMapInterface = 0
    l_size = jr_alen(l_geographicMapInterfaceArray)
    l_index = l_size
    jfirst_N71678 = 1
    Repeat
        jfirst_N71678 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_geographicMapInterface = jr_aget(l_geographicMapInterfaceArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setPosition_3__hIII(jm_getAllBinaryTiledLayer_0(l_geographicMapInterface), l_x, l_y, jm_getZP_0(jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)))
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
; jstr jls_b83ace21dccb5ad1 "Only Four Directions"

