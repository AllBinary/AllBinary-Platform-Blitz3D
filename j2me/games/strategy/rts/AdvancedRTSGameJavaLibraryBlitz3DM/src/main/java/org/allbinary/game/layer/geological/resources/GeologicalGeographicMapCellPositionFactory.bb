; jpackage org.allbinary.game.layer.geological.resources
; jclass GeologicalGeographicMapCellPositionFactory extends Object implements GeographicMapCellPositionFactoryInterface
; jfield GeologicalGeographicMapCellPositionFactory resourcePerMapCellType
Global GeologicalGeographicMapCellPositionFactory__sinit% = 0
Function GeologicalGeographicMapCellPositionFactory__clinit%()
    If (GeologicalGeographicMapCellPositionFactory__sinit <> 0) Then
        Return 0
    EndIf
    GeologicalGeographicMapCellPositionFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GeologicalGeographicMapCellPositionFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function GeologicalGeographicMapCellPositionFactory__init_1%(this%, p_resourcePerMapCellType%)
    Local l_resourcePerMapCellType%
    l_resourcePerMapCellType = p_resourcePerMapCellType
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeologicalGeographicMapCellPositionFactory__initFields(this)
    GeologicalGeographicMapCellPositionFactory__uset_resourcePerMapCellType(this, l_resourcePerMapCellType)
    Return 0
    Return 0
End Function
Function GeologicalGeographicMapCellPositionFactory__new_1%(p_resourcePerMapCellType%)
    Local this%
    GeologicalGeographicMapCellPositionFactory__clinit()
    this = jnew(jcid_GeologicalGeographicMapCellPositionFactory, jsize_GeologicalGeographicMapCellPositionFactory)
    GeologicalGeographicMapCellPositionFactory__init_1(this, p_resourcePerMapCellType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeologicalGeographicMapCellPositionFactory__m_getInstance_7__pOIIIIII%(this%, p_geographicMapInterface%, p_i_column%, p_i_row%, p_columns%, p_rows%, p_width%, p_height%)
    Local l_geographicMapInterface%, l_i_column%, l_i_row%, l_columns%, l_rows%, l_width%, l_height%
    Local l_tiledLayer%, l_resources%
    l_geographicMapInterface = p_geographicMapInterface
    l_i_column = p_i_column
    l_i_row = p_i_row
    l_columns = p_columns
    l_rows = p_rows
    l_width = p_width
    l_height = p_height
    l_tiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_resources = (jr_aget(GeologicalGeographicMapCellPositionFactory__uget_resourcePerMapCellType(this), jm_getCell_2__hII(l_tiledLayer, l_i_column, l_i_row)) + jm_getAbsoluteNextInt_1__hI(MyRandomFactory__s_getInstance_0(), 1000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GeologicalGeographicMapCellPosition__new_7(l_i_column, l_i_row, l_columns, l_rows, l_width, l_height, GeologicalResource__new_1(l_resources))
    Return 0
    Return 0
End Function

