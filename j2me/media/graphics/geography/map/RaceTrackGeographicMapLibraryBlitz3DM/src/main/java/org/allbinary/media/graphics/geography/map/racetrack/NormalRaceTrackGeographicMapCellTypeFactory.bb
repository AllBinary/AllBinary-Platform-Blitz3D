; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass NormalRaceTrackGeographicMapCellTypeFactory extends RaceTrackGeographicMapCellTypeFactory
Global NormalRaceTrackGeographicMapCellTypeFactory__sinit% = 0
Global NormalRaceTrackGeographicMapCellTypeFactory__sv_instanceC% = 0
Function NormalRaceTrackGeographicMapCellTypeFactory__sget_instanceC%()
    NormalRaceTrackGeographicMapCellTypeFactory__clinit()
    Return NormalRaceTrackGeographicMapCellTypeFactory__sv_instanceC
    Return 0
End Function
Function NormalRaceTrackGeographicMapCellTypeFactory__sset_instanceC%(v%)
    NormalRaceTrackGeographicMapCellTypeFactory__clinit()
    NormalRaceTrackGeographicMapCellTypeFactory__sv_instanceC = v
    Return v
    Return 0
End Function
Function NormalRaceTrackGeographicMapCellTypeFactory__clinit%()
    If (NormalRaceTrackGeographicMapCellTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    NormalRaceTrackGeographicMapCellTypeFactory__sinit = 1
    RaceTrackGeographicMapCellTypeFactory__clinit()
    NormalRaceTrackGeographicMapCellTypeFactory__sv_instanceC = NormalRaceTrackGeographicMapCellTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function NormalRaceTrackGeographicMapCellTypeFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function NormalRaceTrackGeographicMapCellTypeFactory__s_getInstance_0%()
    NormalRaceTrackGeographicMapCellTypeFactory__clinit()
    Return NormalRaceTrackGeographicMapCellTypeFactory__sget_instanceC()
    Return 0
    Return 0
End Function
Function NormalRaceTrackGeographicMapCellTypeFactory__init_0%(this%)
    RaceTrackGeographicMapCellTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NormalRaceTrackGeographicMapCellTypeFactory__initFields(this)
    NormalRaceTrackGeographicMapCellTypeFactory__uset_EMPTY_CELL_TYPE(this, jgetf_EMPTY_CELL_TYPE(EmptyRaceRaceTrackGeographicMapCellTypeFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NormalRaceTrackGeographicMapCellTypeFactory__uset_EASY_CELL_TYPE(this, NormalRaceTrackGeographicMapCellTypeFactory__uget_EMPTY_CELL_TYPE(this))
    NormalRaceTrackGeographicMapCellTypeFactory__uset_FINISH_LINE_ROAD_CELL_TYPE(this, NormalRaceTrackGeographicMapCellTypeFactory__uget_DEFAULT_FINISH_LINE_ROAD_CELL_TYPE(this))
    Return 0
    Return 0
End Function
Function NormalRaceTrackGeographicMapCellTypeFactory__new_0%()
    Local this%
    NormalRaceTrackGeographicMapCellTypeFactory__clinit()
    this = jnew(jcid_NormalRaceTrackGeographicMapCellTypeFactory, jsize_NormalRaceTrackGeographicMapCellTypeFactory)
    NormalRaceTrackGeographicMapCellTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

