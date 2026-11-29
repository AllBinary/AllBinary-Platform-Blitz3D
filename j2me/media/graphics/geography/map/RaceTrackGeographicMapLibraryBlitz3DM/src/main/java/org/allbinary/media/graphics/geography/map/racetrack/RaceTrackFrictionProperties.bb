; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass RaceTrackFrictionProperties extends Object
; jfield RaceTrackFrictionProperties ROAD_FRICTION_NOMINATOR GROUND_FRICTION_NOMINATOR
Global RaceTrackFrictionProperties__sinit% = 0
Function RaceTrackFrictionProperties__clinit%()
    If (RaceTrackFrictionProperties__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackFrictionProperties__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RaceTrackFrictionProperties__initFields%(this%)
    Return 0
    Return 0
End Function
Function RaceTrackFrictionProperties__init_2%(this%, p_roadFriction%, p_groundFriction%)
    Local l_roadFriction%, l_groundFriction%
    l_roadFriction = p_roadFriction
    l_groundFriction = p_groundFriction
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackFrictionProperties__initFields(this)
    RaceTrackFrictionProperties__uset_ROAD_FRICTION_NOMINATOR(this, (FrictionData__s_getFrictionDenominator_0() - l_roadFriction))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackFrictionProperties__uset_GROUND_FRICTION_NOMINATOR(this, (FrictionData__s_getFrictionDenominator_0() - l_groundFriction))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackFrictionProperties__new_2%(p_roadFriction%, p_groundFriction%)
    Local this%
    RaceTrackFrictionProperties__clinit()
    this = jnew(jcid_RaceTrackFrictionProperties, jsize_RaceTrackFrictionProperties)
    RaceTrackFrictionProperties__init_2(this, p_roadFriction, p_groundFriction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTrackFrictionProperties__m_getRoadFrictionNominator_0%(this%)
    Return RaceTrackFrictionProperties__uget_ROAD_FRICTION_NOMINATOR(this)
    Return 0
    Return 0
End Function
Function RaceTrackFrictionProperties__m_getGroundFrictionNominator_0%(this%)
    Return RaceTrackFrictionProperties__uget_GROUND_FRICTION_NOMINATOR(this)
    Return 0
    Return 0
End Function

