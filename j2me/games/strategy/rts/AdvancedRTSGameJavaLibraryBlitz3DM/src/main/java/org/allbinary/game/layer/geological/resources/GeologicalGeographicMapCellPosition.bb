; jpackage org.allbinary.game.layer.geological.resources
; jclass GeologicalGeographicMapCellPosition extends GeographicMapCellPosition
; jfield GeologicalGeographicMapCellPosition geologicalResource
Global GeologicalGeographicMapCellPosition__sinit% = 0
Function GeologicalGeographicMapCellPosition__clinit%()
    If (GeologicalGeographicMapCellPosition__sinit <> 0) Then
        Return 0
    EndIf
    GeologicalGeographicMapCellPosition__sinit = 1
    GeographicMapCellPosition__clinit()
    Return 0
    Return 0
End Function
Function GeologicalGeographicMapCellPosition__initFields%(this%)
    Return 0
    Return 0
End Function
Function GeologicalGeographicMapCellPosition__init_7%(this%, p_column%, p_row%, p_columns%, p_rows%, p_width%, p_height%, p_geologicalResource%)
    Local l_column%, l_row%, l_columns%, l_rows%, l_width%, l_height%, l_geologicalResource%
    l_column = p_column
    l_row = p_row
    l_columns = p_columns
    l_rows = p_rows
    l_width = p_width
    l_height = p_height
    l_geologicalResource = p_geologicalResource
    GeographicMapCellPosition__init_6(this, l_column, l_row, l_columns, l_rows, l_width, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeologicalGeographicMapCellPosition__initFields(this)
    GeologicalGeographicMapCellPosition__uset_geologicalResource(this, l_geologicalResource)
    Return 0
    Return 0
End Function
Function GeologicalGeographicMapCellPosition__new_7%(p_column%, p_row%, p_columns%, p_rows%, p_width%, p_height%, p_geologicalResource%)
    Local this%
    GeologicalGeographicMapCellPosition__clinit()
    this = jnew(jcid_GeologicalGeographicMapCellPosition, jsize_GeologicalGeographicMapCellPosition)
    GeologicalGeographicMapCellPosition__init_7(this, p_column, p_row, p_columns, p_rows, p_width, p_height, p_geologicalResource)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeologicalGeographicMapCellPosition__m_getGeologicalResource_0%(this%)
    Return GeologicalGeographicMapCellPosition__uget_geologicalResource(this)
    Return 0
    Return 0
End Function

