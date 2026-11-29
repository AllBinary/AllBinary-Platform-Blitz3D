; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass EmptyRaceRaceTrackGeographicMapCellTypeFactory extends RaceTrackGeographicMapCellTypeFactory
Global EmptyRaceRaceTrackGeographicMapCellTypeFactory__sinit% = 0
Global EmptyRaceRaceTrackGeographicMapCellTypeFactory__sv_instanceC% = 0
Function EmptyRaceRaceTrackGeographicMapCellTypeFactory__sget_instanceC%()
    EmptyRaceRaceTrackGeographicMapCellTypeFactory__clinit()
    Return EmptyRaceRaceTrackGeographicMapCellTypeFactory__sv_instanceC
    Return 0
End Function
Function EmptyRaceRaceTrackGeographicMapCellTypeFactory__sset_instanceC%(v%)
    EmptyRaceRaceTrackGeographicMapCellTypeFactory__clinit()
    EmptyRaceRaceTrackGeographicMapCellTypeFactory__sv_instanceC = v
    Return v
    Return 0
End Function
Function EmptyRaceRaceTrackGeographicMapCellTypeFactory__clinit%()
    If (EmptyRaceRaceTrackGeographicMapCellTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    EmptyRaceRaceTrackGeographicMapCellTypeFactory__sinit = 1
    RaceTrackGeographicMapCellTypeFactory__clinit()
    EmptyRaceRaceTrackGeographicMapCellTypeFactory__sv_instanceC = EmptyRaceRaceTrackGeographicMapCellTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function EmptyRaceRaceTrackGeographicMapCellTypeFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function EmptyRaceRaceTrackGeographicMapCellTypeFactory__s_getInstance_0%()
    EmptyRaceRaceTrackGeographicMapCellTypeFactory__clinit()
    Return EmptyRaceRaceTrackGeographicMapCellTypeFactory__sget_instanceC()
    Return 0
    Return 0
End Function
Function EmptyRaceRaceTrackGeographicMapCellTypeFactory__init_0%(this%)
    Local l_commonStrings%
    RaceTrackGeographicMapCellTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmptyRaceRaceTrackGeographicMapCellTypeFactory__initFields(this)
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmptyRaceRaceTrackGeographicMapCellTypeFactory__uset_EMPTY_CELL_TYPE(this, RaceTrackGeographicMapCellType__new_4(jgetf_EMPTY(l_commonStrings), 0, jgetf_MAX_NODE_COST(PathFindingNodeCostInfoData__s_getInstance_0()), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmptyRaceRaceTrackGeographicMapCellTypeFactory__uset_EASY_CELL_TYPE(this, RaceTrackGeographicMapCellType__new_4(jr_str(jls_7f943921724d63dc), 19, 1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmptyRaceRaceTrackGeographicMapCellTypeFactory__uset_FINISH_LINE_ROAD_CELL_TYPE(this, EmptyRaceRaceTrackGeographicMapCellTypeFactory__uget_DEFAULT_FINISH_LINE_ROAD_CELL_TYPE(this))
    Return 0
    Return 0
End Function
Function EmptyRaceRaceTrackGeographicMapCellTypeFactory__new_0%()
    Local this%
    EmptyRaceRaceTrackGeographicMapCellTypeFactory__clinit()
    this = jnew(jcid_EmptyRaceRaceTrackGeographicMapCellTypeFactory, jsize_EmptyRaceRaceTrackGeographicMapCellTypeFactory)
    EmptyRaceRaceTrackGeographicMapCellTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_7f943921724d63dc "Easy"

