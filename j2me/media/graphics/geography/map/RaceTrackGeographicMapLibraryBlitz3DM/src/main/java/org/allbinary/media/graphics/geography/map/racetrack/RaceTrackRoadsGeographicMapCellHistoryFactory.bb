; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass RaceTrackRoadsGeographicMapCellHistoryFactory extends Object
Global RaceTrackRoadsGeographicMapCellHistoryFactory__sinit% = 0
Global RaceTrackRoadsGeographicMapCellHistoryFactory__sv_geographicMapCellHistory% = 0
Function RaceTrackRoadsGeographicMapCellHistoryFactory__sget_geographicMapCellHistory%()
    RaceTrackRoadsGeographicMapCellHistoryFactory__clinit()
    Return RaceTrackRoadsGeographicMapCellHistoryFactory__sv_geographicMapCellHistory
    Return 0
End Function
Function RaceTrackRoadsGeographicMapCellHistoryFactory__sset_geographicMapCellHistory%(v%)
    RaceTrackRoadsGeographicMapCellHistoryFactory__clinit()
    RaceTrackRoadsGeographicMapCellHistoryFactory__sv_geographicMapCellHistory = v
    Return v
    Return 0
End Function
Function RaceTrackRoadsGeographicMapCellHistoryFactory__clinit%()
    If (RaceTrackRoadsGeographicMapCellHistoryFactory__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackRoadsGeographicMapCellHistoryFactory__sinit = 1
    Object__clinit()
    RaceTrackRoadsGeographicMapCellHistoryFactory__sv_geographicMapCellHistory = GeographicMapCellHistory__new_0()
    Return 0
    Return 0
End Function
Function RaceTrackRoadsGeographicMapCellHistoryFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function RaceTrackRoadsGeographicMapCellHistoryFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackRoadsGeographicMapCellHistoryFactory__initFields(this)
    Return 0
    Return 0
End Function
Function RaceTrackRoadsGeographicMapCellHistoryFactory__new_0%()
    Local this%
    RaceTrackRoadsGeographicMapCellHistoryFactory__clinit()
    this = jnew(jcid_RaceTrackRoadsGeographicMapCellHistoryFactory, jsize_RaceTrackRoadsGeographicMapCellHistoryFactory)
    RaceTrackRoadsGeographicMapCellHistoryFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTrackRoadsGeographicMapCellHistoryFactory__s_getInstance_0%()
    RaceTrackRoadsGeographicMapCellHistoryFactory__clinit()
    Return RaceTrackRoadsGeographicMapCellHistoryFactory__sget_geographicMapCellHistory()
    Return 0
    Return 0
End Function

