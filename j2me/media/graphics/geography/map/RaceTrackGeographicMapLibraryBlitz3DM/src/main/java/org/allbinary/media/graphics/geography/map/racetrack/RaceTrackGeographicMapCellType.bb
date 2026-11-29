; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass RaceTrackGeographicMapCellType extends GeographicMapCellType
; jfield RaceTrackGeographicMapCellType name travelCost
Global RaceTrackGeographicMapCellType__sinit% = 0
Function RaceTrackGeographicMapCellType__clinit%()
    If (RaceTrackGeographicMapCellType__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellType__sinit = 1
    GeographicMapCellType__clinit()
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellType__initFields%(this%)
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellType__init_4%(this%, p_name%, p_type%, p_travelCost%, p_reset%)
    Local l_name%, l_type%, l_travelCost%, l_reset%
    l_name = p_name
    l_type = p_type
    l_travelCost = p_travelCost
    l_reset = p_reset
    GeographicMapCellType__init_2(this, l_type, l_reset)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMapCellType__initFields(this)
    RaceTrackGeographicMapCellType__uset_name(this, l_name)
    RaceTrackGeographicMapCellType__uset_travelCost(this, l_travelCost)
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMapCellType__new_4%(p_name%, p_type%, p_travelCost%, p_reset%)
    Local this%
    RaceTrackGeographicMapCellType__clinit()
    this = jnew(jcid_RaceTrackGeographicMapCellType, jsize_RaceTrackGeographicMapCellType)
    RaceTrackGeographicMapCellType__init_4(this, p_name, p_type, p_travelCost, p_reset)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTrackGeographicMapCellType__m_getTravelCost_0%(this%)
    Return RaceTrackGeographicMapCellType__uget_travelCost(this)
    Return 0
    Return 0
End Function

