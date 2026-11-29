; jpackage org.allbinary.media.graphics.geography.map
; jclass SimpleGeographicMapCellPositionFactory extends Object implements GeographicMapCellPositionFactoryInterface
Global SimpleGeographicMapCellPositionFactory__sinit% = 0
Global SimpleGeographicMapCellPositionFactory__sv_NULL_GEOGRAPHIC_MAP_CELL_POSITION% = 0
Function SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION%()
    SimpleGeographicMapCellPositionFactory__clinit()
    Return SimpleGeographicMapCellPositionFactory__sv_NULL_GEOGRAPHIC_MAP_CELL_POSITION
    Return 0
End Function
Function SimpleGeographicMapCellPositionFactory__sset_NULL_GEOGRAPHIC_MAP_CELL_POSITION%(v%)
    SimpleGeographicMapCellPositionFactory__clinit()
    SimpleGeographicMapCellPositionFactory__sv_NULL_GEOGRAPHIC_MAP_CELL_POSITION = v
    Return v
    Return 0
End Function
Function SimpleGeographicMapCellPositionFactory__clinit%()
    If (SimpleGeographicMapCellPositionFactory__sinit <> 0) Then
        Return 0
    EndIf
    SimpleGeographicMapCellPositionFactory__sinit = 1
    Object__clinit()
    SimpleGeographicMapCellPositionFactory__sv_NULL_GEOGRAPHIC_MAP_CELL_POSITION = GeographicMapCellPosition__new_6(($FFFFFFFF), ($FFFFFFFF), ($FFFFFFFF), ($FFFFFFFF), ($FFFFFFFF), ($FFFFFFFF))
    Return 0
    Return 0
End Function
Function SimpleGeographicMapCellPositionFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SimpleGeographicMapCellPositionFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SimpleGeographicMapCellPositionFactory__initFields(this)
    Return 0
End Function
Function SimpleGeographicMapCellPositionFactory__new_0%()
    Local this%
    SimpleGeographicMapCellPositionFactory__clinit()
    this = jnew(jcid_SimpleGeographicMapCellPositionFactory, jsize_SimpleGeographicMapCellPositionFactory)
    SimpleGeographicMapCellPositionFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimpleGeographicMapCellPositionFactory__m_getInstance_7__pOIIIIII%(this%, p_geographicMapInterface%, p_i_column%, p_i_row%, p_columns%, p_rows%, p_width%, p_height%)
    Local l_geographicMapInterface%, l_i_column%, l_i_row%, l_columns%, l_rows%, l_width%, l_height%
    l_geographicMapInterface = p_geographicMapInterface
    l_i_column = p_i_column
    l_i_row = p_i_row
    l_columns = p_columns
    l_rows = p_rows
    l_width = p_width
    l_height = p_height
    Return GeographicMapCellPosition__new_6(l_i_column, l_i_row, l_columns, l_rows, l_width, l_height)
    Return 0
    Return 0
End Function

