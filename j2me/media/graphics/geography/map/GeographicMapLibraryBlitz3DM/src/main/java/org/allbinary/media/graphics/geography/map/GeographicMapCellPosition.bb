; jpackage org.allbinary.media.graphics.geography.map
; jclass GeographicMapCellPosition extends CellPosition
; jfield GeographicMapCellPosition point midPoint
Global GeographicMapCellPosition__sinit% = 0
Function GeographicMapCellPosition__clinit%()
    If (GeographicMapCellPosition__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPosition__sinit = 1
    CellPosition__clinit()
    Return 0
    Return 0
End Function
Function GeographicMapCellPosition__initFields%(this%)
    Return 0
    Return 0
End Function
Function GeographicMapCellPosition__init_6%(this%, p_column%, p_row%, p_columns%, p_rows%, p_width%, p_height%)
    Local l_column%, l_row%, l_columns%, l_rows%, l_width%, l_height%, l_x%, l_y%, l_pointFactory%
    l_column = p_column
    l_row = p_row
    l_columns = p_columns
    l_rows = p_rows
    l_width = p_width
    l_height = p_height
    CellPosition__init_4(this, l_column, l_row, l_columns, l_rows)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPosition__initFields(this)
    l_x = (jm_getColumn_0(this) * l_width)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = (jm_getRow_0(this) * l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pointFactory = PointFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPosition__uset_point(this, jm_createXY_2__hII(l_pointFactory, l_x, l_y))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPosition__uset_midPoint(this, jm_createXY_2__hII(l_pointFactory, (l_x + (jishr(l_width, 1))), (l_y + (jishr(l_height, 1)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPosition__new_6%(p_column%, p_row%, p_columns%, p_rows%, p_width%, p_height%)
    Local this%
    GeographicMapCellPosition__clinit()
    this = jnew(jcid_GeographicMapCellPosition, jsize_GeographicMapCellPosition)
    GeographicMapCellPosition__init_6(this, p_column, p_row, p_columns, p_rows, p_width, p_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapCellPosition__m_getPoint_0%(this%)
    Return GeographicMapCellPosition__uget_point(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellPosition__m_getMidPoint_0%(this%)
    Return GeographicMapCellPosition__uget_midPoint(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellPosition__m_setMidPoint_1__pO%(this%, p_midPoint%)
    Local l_midPoint%
    l_midPoint = p_midPoint
    GeographicMapCellPosition__uset_midPoint(this, l_midPoint)
    Return 0
    Return 0
End Function

