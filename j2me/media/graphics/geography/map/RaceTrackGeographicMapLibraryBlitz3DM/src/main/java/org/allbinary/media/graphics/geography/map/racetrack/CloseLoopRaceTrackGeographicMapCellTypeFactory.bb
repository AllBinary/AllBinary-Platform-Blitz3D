; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass CloseLoopRaceTrackGeographicMapCellTypeFactory extends RaceTrackGeographicMapCellTypeFactory
Global CloseLoopRaceTrackGeographicMapCellTypeFactory__sinit% = 0
Global CloseLoopRaceTrackGeographicMapCellTypeFactory__sv_instanceC% = 0
Function CloseLoopRaceTrackGeographicMapCellTypeFactory__sget_instanceC%()
    CloseLoopRaceTrackGeographicMapCellTypeFactory__clinit()
    Return CloseLoopRaceTrackGeographicMapCellTypeFactory__sv_instanceC
    Return 0
End Function
Function CloseLoopRaceTrackGeographicMapCellTypeFactory__sset_instanceC%(v%)
    CloseLoopRaceTrackGeographicMapCellTypeFactory__clinit()
    CloseLoopRaceTrackGeographicMapCellTypeFactory__sv_instanceC = v
    Return v
    Return 0
End Function
Function CloseLoopRaceTrackGeographicMapCellTypeFactory__clinit%()
    If (CloseLoopRaceTrackGeographicMapCellTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    CloseLoopRaceTrackGeographicMapCellTypeFactory__sinit = 1
    RaceTrackGeographicMapCellTypeFactory__clinit()
    CloseLoopRaceTrackGeographicMapCellTypeFactory__sv_instanceC = CloseLoopRaceTrackGeographicMapCellTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function CloseLoopRaceTrackGeographicMapCellTypeFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CloseLoopRaceTrackGeographicMapCellTypeFactory__s_getInstance_0%()
    CloseLoopRaceTrackGeographicMapCellTypeFactory__clinit()
    Return CloseLoopRaceTrackGeographicMapCellTypeFactory__sget_instanceC()
    Return 0
    Return 0
End Function
Function CloseLoopRaceTrackGeographicMapCellTypeFactory__init_0%(this%)
    RaceTrackGeographicMapCellTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CloseLoopRaceTrackGeographicMapCellTypeFactory__initFields(this)
    CloseLoopRaceTrackGeographicMapCellTypeFactory__uset_EMPTY_CELL_TYPE(this, jgetf_EMPTY_CELL_TYPE(EmptyRaceRaceTrackGeographicMapCellTypeFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CloseLoopRaceTrackGeographicMapCellTypeFactory__uset_EASY_CELL_TYPE(this, CloseLoopRaceTrackGeographicMapCellTypeFactory__uget_EMPTY_CELL_TYPE(this))
    CloseLoopRaceTrackGeographicMapCellTypeFactory__uset_FINISH_LINE_ROAD_CELL_TYPE(this, CloseLoopRaceTrackGeographicMapCellTypeFactory__uget_START_LINE_ROAD_CELL_TYPE(this))
    Return 0
    Return 0
End Function
Function CloseLoopRaceTrackGeographicMapCellTypeFactory__new_0%()
    Local this%
    CloseLoopRaceTrackGeographicMapCellTypeFactory__clinit()
    this = jnew(jcid_CloseLoopRaceTrackGeographicMapCellTypeFactory, jsize_CloseLoopRaceTrackGeographicMapCellTypeFactory)
    CloseLoopRaceTrackGeographicMapCellTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

