; jpackage org.allbinary.game.layer
; jclass GeographicMapCellPositionAreaBase extends Object implements GeographicMapCellPositionAreaInterface
Global GeographicMapCellPositionAreaBase__sinit% = 0
Global GeographicMapCellPositionAreaBase__sv_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE% = 0
Function GeographicMapCellPositionAreaBase__sget_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE%()
    GeographicMapCellPositionAreaBase__clinit()
    Return GeographicMapCellPositionAreaBase__sv_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE
    Return 0
End Function
Function GeographicMapCellPositionAreaBase__sset_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE%(v%)
    GeographicMapCellPositionAreaBase__clinit()
    GeographicMapCellPositionAreaBase__sv_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE = v
    Return v
    Return 0
End Function
Function GeographicMapCellPositionAreaBase__clinit%()
    If (GeographicMapCellPositionAreaBase__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionAreaBase__sinit = 1
    Object__clinit()
    GeographicMapCellPositionAreaBase__sv_NULL_GEOGRPAHIC_MAP_POSITION_AREA_BASE = GeographicMapCellPositionAreaBase__new_0()
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionAreaBase__initFields%(this%)
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionAreaBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GeographicMapCellPositionAreaBase__initFields(this)
    Return 0
End Function
Function GeographicMapCellPositionAreaBase__new_0%()
    Local this%
    GeographicMapCellPositionAreaBase__clinit()
    this = jnew(jcid_GeographicMapCellPositionAreaBase, jsize_GeographicMapCellPositionAreaBase)
    GeographicMapCellPositionAreaBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapCellPositionAreaBase__m_getNextSurroundingGeographicMapCellPosition_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionAreaBase__m_getOccupyingGeographicMapCellPositionList_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionAreaBase__m_getSurroundingGeographicMapCellPositionList_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionAreaBase__m_update_1__pO%(this%, p_geographicMapInterface%)
    Local l_geographicMapInterface%
    l_geographicMapInterface = p_geographicMapInterface
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

