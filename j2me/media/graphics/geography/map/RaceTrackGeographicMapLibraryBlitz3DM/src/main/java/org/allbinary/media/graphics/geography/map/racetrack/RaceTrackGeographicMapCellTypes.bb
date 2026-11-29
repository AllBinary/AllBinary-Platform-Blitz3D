; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass RaceTrackGeographicMapCellTypes extends Object
; jfield RaceTrackGeographicMapCellTypes BOTTOM_LEFT_TURN_ROAD_CELL_TYPE BOTTOM_RIGHT_TURN_ROAD_CELL_TYPE TOP_LEFT_TURN_ROAD_CELL_TYPE TOP_RIGHT_TURN_ROAD_CELL_TYPE HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE VERTICAL_STRAIGHT_ROAD_CELL_TYPE START_LINE_ROAD_CELL_TYPE DEFAULT_FINISH_LINE_ROAD_CELL_TYPE
Global RaceTrackGeographicMapCellTypes__sinit% = 0
Global RaceTrackGeographicMapCellTypes__sv_instance% = 0
Function RaceTrackGeographicMapCellTypes__sget_instance%()
    RaceTrackGeographicMapCellTypes__clinit()
    Return RaceTrackGeographicMapCellTypes__sv_instance
    Return 0
End Function
Function RaceTrackGeographicMapCellTypes__sset_instance%(v%)
    RaceTrackGeographicMapCellTypes__clinit()
    RaceTrackGeographicMapCellTypes__sv_instance = v
    Return v
    Return 0
End Function
Function RaceTrackGeographicMapCellTypes__clinit%()
    If (RaceTrackGeographicMapCellTypes__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellTypes__sinit = 1
    Object__clinit()
    RaceTrackGeographicMapCellTypes__sv_instance = RaceTrackGeographicMapCellTypes__new_0()
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellTypes__initFields%(this%)
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellTypes__s_getInstance_0%()
    RaceTrackGeographicMapCellTypes__clinit()
    Return RaceTrackGeographicMapCellTypes__sget_instance()
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellTypes__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellTypes__initFields(this)
    RaceTrackGeographicMapCellTypes__uset_BOTTOM_LEFT_TURN_ROAD_CELL_TYPE(this, RaceTrackGeographicMapCellType__new_4(jr_str(jls_d1137a3a5e2d5a2d), 1, 1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellTypes__uset_BOTTOM_RIGHT_TURN_ROAD_CELL_TYPE(this, RaceTrackGeographicMapCellType__new_4(jr_str(jls_d3f069cd2770be6d), 2, 1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellTypes__uset_TOP_LEFT_TURN_ROAD_CELL_TYPE(this, RaceTrackGeographicMapCellType__new_4(jr_str(jls_75c4f5bccfc52294), 3, 1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellTypes__uset_TOP_RIGHT_TURN_ROAD_CELL_TYPE(this, RaceTrackGeographicMapCellType__new_4(jr_str(jls_8e9ed5c42aa8f4d9), 4, 1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellTypes__uset_HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE(this, RaceTrackGeographicMapCellType__new_4(jr_str(jls_fa8b50bf4cc7c72c), 5, 1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellTypes__uset_VERTICAL_STRAIGHT_ROAD_CELL_TYPE(this, RaceTrackGeographicMapCellType__new_4(jr_str(jls_b1ce98d95bfd9c9b), 6, 1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellTypes__uset_START_LINE_ROAD_CELL_TYPE(this, RaceTrackGeographicMapCellType__new_4(jr_str(jls_232be51b9f31cbb7), 7, 1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellTypes__uset_DEFAULT_FINISH_LINE_ROAD_CELL_TYPE(this, RaceTrackGeographicMapCellType__new_4(jr_str(jls_26415a45e02c6a77), 8, 1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellTypes__new_0%()
    Local this%
    RaceTrackGeographicMapCellTypes__clinit()
    this = jnew(jcid_RaceTrackGeographicMapCellTypes, jsize_RaceTrackGeographicMapCellTypes)
    RaceTrackGeographicMapCellTypes__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_232be51b9f31cbb7 "Start Line"
; jstr jls_26415a45e02c6a77 "Finish Line"
; jstr jls_75c4f5bccfc52294 "Top Left Turn"
; jstr jls_8e9ed5c42aa8f4d9 "Top Right Turne"
; jstr jls_b1ce98d95bfd9c9b "Vertical Straight"
; jstr jls_d1137a3a5e2d5a2d "Bottom Left Turn"
; jstr jls_d3f069cd2770be6d "Bottom Right Turn"
; jstr jls_fa8b50bf4cc7c72c "Horizontal Straight"

