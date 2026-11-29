; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass RaceTrackInfo extends Object
; jfield RaceTrackInfo id name raceTrackFrictionProperties foregroundBasicColor backgroundBasicColor qualifyTime worstContinuePosition totalLaps
Global RaceTrackInfo__sinit% = 0
Function RaceTrackInfo__clinit%()
    If (RaceTrackInfo__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RaceTrackInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__init_8%(this%, p_id%, p_name%, p_raceTrackFrictionProperties%, p_foregroundBasicColor%, p_backgroundBasicColor%, p_qualifyTime%, p_worstContinuePosition%, p_totalLaps%)
    Local l_id%, l_name%, l_raceTrackFrictionProperties%, l_foregroundBasicColor%, l_backgroundBasicColor%
    Local l_qualifyTime%, l_worstContinuePosition%, l_totalLaps%
    l_id = p_id
    l_name = p_name
    l_raceTrackFrictionProperties = p_raceTrackFrictionProperties
    l_foregroundBasicColor = p_foregroundBasicColor
    l_backgroundBasicColor = p_backgroundBasicColor
    l_qualifyTime = p_qualifyTime
    l_worstContinuePosition = p_worstContinuePosition
    l_totalLaps = p_totalLaps
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackInfo__initFields(this)
    RaceTrackInfo__uset_id(this, l_id)
    RaceTrackInfo__uset_name(this, l_name)
    RaceTrackInfo__uset_raceTrackFrictionProperties(this, l_raceTrackFrictionProperties)
    RaceTrackInfo__uset_backgroundBasicColor(this, l_backgroundBasicColor)
    RaceTrackInfo__uset_foregroundBasicColor(this, l_foregroundBasicColor)
    RaceTrackInfo__uset_qualifyTime(this, l_qualifyTime)
    RaceTrackInfo__uset_worstContinuePosition(this, l_worstContinuePosition)
    RaceTrackInfo__uset_totalLaps(this, l_totalLaps)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__new_8%(p_id%, p_name%, p_raceTrackFrictionProperties%, p_foregroundBasicColor%, p_backgroundBasicColor%, p_qualifyTime%, p_worstContinuePosition%, p_totalLaps%)
    Local this%
    RaceTrackInfo__clinit()
    this = jnew(jcid_RaceTrackInfo, jsize_RaceTrackInfo)
    RaceTrackInfo__init_8(this, p_id, p_name, p_raceTrackFrictionProperties, p_foregroundBasicColor, p_backgroundBasicColor, p_qualifyTime, p_worstContinuePosition, p_totalLaps)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTrackInfo__m_getId_0%(this%)
    Return RaceTrackInfo__uget_id(this)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__m_setId_1__pO%(this%, p_id%)
    Local l_id%
    l_id = p_id
    RaceTrackInfo__uset_id(this, l_id)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__m_getName_0%(this%)
    Return RaceTrackInfo__uget_name(this)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    RaceTrackInfo__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__m_getQualifyTime_0%(this%)
    Return RaceTrackInfo__uget_qualifyTime(this)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__m_setQualifyTime_1__pI%(this%, p_qualifyTime%)
    Local l_qualifyTime%
    l_qualifyTime = p_qualifyTime
    RaceTrackInfo__uset_qualifyTime(this, l_qualifyTime)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__m_getWorstContinuePosition_0%(this%)
    Return RaceTrackInfo__uget_worstContinuePosition(this)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__m_setWorstContinuePosition_1__pI%(this%, p_worstContinuePosition%)
    Local l_worstContinuePosition%
    l_worstContinuePosition = p_worstContinuePosition
    RaceTrackInfo__uset_worstContinuePosition(this, l_worstContinuePosition)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__m_getTotalLaps_0%(this%)
    Return RaceTrackInfo__uget_totalLaps(this)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__m_setTotalLaps_1__pI%(this%, p_totalLaps%)
    Local l_totalLaps%
    l_totalLaps = p_totalLaps
    RaceTrackInfo__uset_totalLaps(this, l_totalLaps)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__m_getForegroundBasicColor_0%(this%)
    Return RaceTrackInfo__uget_foregroundBasicColor(this)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__m_setForegroundBasicColor_1__pO%(this%, p_foregroundBasicColor%)
    Local l_foregroundBasicColor%
    l_foregroundBasicColor = p_foregroundBasicColor
    RaceTrackInfo__uset_foregroundBasicColor(this, l_foregroundBasicColor)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__m_getBackgroundBasicColor_0%(this%)
    Return RaceTrackInfo__uget_backgroundBasicColor(this)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__m_setBackgroundBasicColor_1__pO%(this%, p_backgroundBasicColor%)
    Local l_backgroundBasicColor%
    l_backgroundBasicColor = p_backgroundBasicColor
    RaceTrackInfo__uset_backgroundBasicColor(this, l_backgroundBasicColor)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__m_getRaceTrackFrictionProperties_0%(this%)
    Return RaceTrackInfo__uget_raceTrackFrictionProperties(this)
    Return 0
    Return 0
End Function
Function RaceTrackInfo__m_setRaceTrackFrictionProperties_1__pO%(this%, p_raceTrackFrictionProperties%)
    Local l_raceTrackFrictionProperties%
    l_raceTrackFrictionProperties = p_raceTrackFrictionProperties
    RaceTrackInfo__uset_raceTrackFrictionProperties(this, l_raceTrackFrictionProperties)
    Return 0
    Return 0
End Function

