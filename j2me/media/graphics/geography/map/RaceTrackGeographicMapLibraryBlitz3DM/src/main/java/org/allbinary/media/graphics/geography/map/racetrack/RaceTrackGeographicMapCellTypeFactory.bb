; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass RaceTrackGeographicMapCellTypeFactory extends GeographicMapCellTypeFactory
; jfield RaceTrackGeographicMapCellTypeFactory EMPTY_CELL_TYPE EASY_CELL_TYPE BOTTOM_LEFT_TURN_ROAD_CELL_TYPE BOTTOM_RIGHT_TURN_ROAD_CELL_TYPE TOP_LEFT_TURN_ROAD_CELL_TYPE TOP_RIGHT_TURN_ROAD_CELL_TYPE HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE VERTICAL_STRAIGHT_ROAD_CELL_TYPE START_LINE_ROAD_CELL_TYPE DEFAULT_FINISH_LINE_ROAD_CELL_TYPE FINISH_LINE_ROAD_CELL_TYPE
Global RaceTrackGeographicMapCellTypeFactory__sinit% = 0
Global RaceTrackGeographicMapCellTypeFactory__sv_instanceC% = 0
Function RaceTrackGeographicMapCellTypeFactory__sget_instanceC%()
    RaceTrackGeographicMapCellTypeFactory__clinit()
    Return RaceTrackGeographicMapCellTypeFactory__sv_instanceC
    Return 0
End Function
Function RaceTrackGeographicMapCellTypeFactory__sset_instanceC%(v%)
    RaceTrackGeographicMapCellTypeFactory__clinit()
    RaceTrackGeographicMapCellTypeFactory__sv_instanceC = v
    Return v
    Return 0
End Function
Function RaceTrackGeographicMapCellTypeFactory__clinit%()
    If (RaceTrackGeographicMapCellTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellTypeFactory__sinit = 1
    GeographicMapCellTypeFactory__clinit()
    RaceTrackGeographicMapCellTypeFactory__sv_instanceC = RaceTrackGeographicMapCellTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellTypeFactory__initFields%(this%)
    RaceTrackGeographicMapCellTypeFactory__uset_EMPTY_CELL_TYPE(this, GeographicMapCellType__new_2(0, ($FFFFFFFF)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellTypeFactory__uset_EASY_CELL_TYPE(this, RaceTrackGeographicMapCellTypeFactory__uget_EMPTY_CELL_TYPE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellTypeFactory__uset_FINISH_LINE_ROAD_CELL_TYPE(this, GeographicMapCellType__sget_NULL_GEOGRAPHIC_MAP_CELL_TYPE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellTypeFactory__s_getInstance_0%()
    RaceTrackGeographicMapCellTypeFactory__clinit()
    Return RaceTrackGeographicMapCellTypeFactory__sget_instanceC()
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellTypeFactory__init_0%(this%)
    Local l_raceTrackGeographicMapCellTypes%
    GeographicMapCellTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellTypeFactory__initFields(this)
    l_raceTrackGeographicMapCellTypes = RaceTrackGeographicMapCellTypes__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellTypeFactory__uset_BOTTOM_LEFT_TURN_ROAD_CELL_TYPE(this, jgetf_BOTTOM_LEFT_TURN_ROAD_CELL_TYPE(l_raceTrackGeographicMapCellTypes))
    RaceTrackGeographicMapCellTypeFactory__uset_BOTTOM_RIGHT_TURN_ROAD_CELL_TYPE(this, jgetf_BOTTOM_RIGHT_TURN_ROAD_CELL_TYPE(l_raceTrackGeographicMapCellTypes))
    RaceTrackGeographicMapCellTypeFactory__uset_TOP_LEFT_TURN_ROAD_CELL_TYPE(this, jgetf_TOP_LEFT_TURN_ROAD_CELL_TYPE(l_raceTrackGeographicMapCellTypes))
    RaceTrackGeographicMapCellTypeFactory__uset_TOP_RIGHT_TURN_ROAD_CELL_TYPE(this, jgetf_TOP_RIGHT_TURN_ROAD_CELL_TYPE(l_raceTrackGeographicMapCellTypes))
    RaceTrackGeographicMapCellTypeFactory__uset_HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE(this, jgetf_HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE(l_raceTrackGeographicMapCellTypes))
    RaceTrackGeographicMapCellTypeFactory__uset_VERTICAL_STRAIGHT_ROAD_CELL_TYPE(this, jgetf_VERTICAL_STRAIGHT_ROAD_CELL_TYPE(l_raceTrackGeographicMapCellTypes))
    RaceTrackGeographicMapCellTypeFactory__uset_START_LINE_ROAD_CELL_TYPE(this, jgetf_START_LINE_ROAD_CELL_TYPE(l_raceTrackGeographicMapCellTypes))
    RaceTrackGeographicMapCellTypeFactory__uset_DEFAULT_FINISH_LINE_ROAD_CELL_TYPE(this, jgetf_DEFAULT_FINISH_LINE_ROAD_CELL_TYPE(l_raceTrackGeographicMapCellTypes))
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellTypeFactory__new_0%()
    Local this%
    RaceTrackGeographicMapCellTypeFactory__clinit()
    this = jnew(jcid_RaceTrackGeographicMapCellTypeFactory, jsize_RaceTrackGeographicMapCellTypeFactory)
    RaceTrackGeographicMapCellTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTrackGeographicMapCellTypeFactory__m_getStartType_0%(this%)
    Return jm_getType_0(RaceTrackGeographicMapCellTypeFactory__uget_START_LINE_ROAD_CELL_TYPE(this))
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellTypeFactory__m_getEndType_0%(this%)
    Return jm_getType_0(RaceTrackGeographicMapCellTypeFactory__uget_FINISH_LINE_ROAD_CELL_TYPE(this))
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellTypeFactory__m_getEmptyType_0%(this%)
    Return jm_getType_0(RaceTrackGeographicMapCellTypeFactory__uget_EMPTY_CELL_TYPE(this))
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellTypeFactory__m_isPath_1__pO%(this%, p_cellType%)
    Local l_cellType%, jt_0%
    l_cellType = p_cellType
    jt_0 = (l_cellType <> RaceTrackGeographicMapCellTypeFactory__uget_EMPTY_CELL_TYPE(this))
    If jt_0 Then
        jt_0 = (l_cellType <> RaceTrackGeographicMapCellTypeFactory__uget_EASY_CELL_TYPE(this))
    EndIf
    If jt_0 Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function

