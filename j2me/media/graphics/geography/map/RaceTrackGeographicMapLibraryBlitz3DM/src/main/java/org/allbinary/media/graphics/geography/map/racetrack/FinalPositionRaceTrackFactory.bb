; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass FinalPositionRaceTrackFactory extends Object
Global FinalPositionRaceTrackFactory__sinit% = 0
Global FinalPositionRaceTrackFactory__sv_FIRST_POSITION% = 0
Function FinalPositionRaceTrackFactory__sget_FIRST_POSITION%()
    FinalPositionRaceTrackFactory__clinit()
    Return FinalPositionRaceTrackFactory__sv_FIRST_POSITION
    Return 0
End Function
Function FinalPositionRaceTrackFactory__sset_FIRST_POSITION%(v%)
    FinalPositionRaceTrackFactory__clinit()
    FinalPositionRaceTrackFactory__sv_FIRST_POSITION = v
    Return v
    Return 0
End Function
Global FinalPositionRaceTrackFactory__sv_index% = 0
Function FinalPositionRaceTrackFactory__sget_index%()
    FinalPositionRaceTrackFactory__clinit()
    Return FinalPositionRaceTrackFactory__sv_index
    Return 0
End Function
Function FinalPositionRaceTrackFactory__sset_index%(v%)
    FinalPositionRaceTrackFactory__clinit()
    FinalPositionRaceTrackFactory__sv_index = v
    Return v
    Return 0
End Function
Function FinalPositionRaceTrackFactory__clinit%()
    If (FinalPositionRaceTrackFactory__sinit <> 0) Then
        Return 0
    EndIf
    FinalPositionRaceTrackFactory__sinit = 1
    Object__clinit()
    FinalPositionRaceTrackFactory__sv_FIRST_POSITION = 1
    FinalPositionRaceTrackFactory__sv_index = FinalPositionRaceTrackFactory__sget_FIRST_POSITION()
    Return 0
    Return 0
End Function
Function FinalPositionRaceTrackFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function FinalPositionRaceTrackFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FinalPositionRaceTrackFactory__initFields(this)
    Return 0
    Return 0
End Function
Function FinalPositionRaceTrackFactory__new_0%()
    Local this%
    FinalPositionRaceTrackFactory__clinit()
    this = jnew(jcid_FinalPositionRaceTrackFactory, jsize_FinalPositionRaceTrackFactory)
    FinalPositionRaceTrackFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FinalPositionRaceTrackFactory__s_getInstance_0%()
    FinalPositionRaceTrackFactory__clinit()
    Return (FinalPositionRaceTrackFactory__sset_index((FinalPositionRaceTrackFactory__sget_index() + 1)) - 1)
    Return 0
    Return 0
End Function
Function FinalPositionRaceTrackFactory__s_reset_0%()
    FinalPositionRaceTrackFactory__clinit()
    FinalPositionRaceTrackFactory__sset_index(FinalPositionRaceTrackFactory__sget_FIRST_POSITION())
    Return 0
    Return 0
End Function

