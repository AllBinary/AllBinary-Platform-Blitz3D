; jpackage org.allbinary.media.graphics.geography.map.racetrack.drop
; jclass RaceTrackDropCellPositionGenerator extends BaseDropCellPositionGenerator
; jfield RaceTrackDropCellPositionGenerator list timeDelayHelper STRAIGHTAWAY raceTrackGeographicMap raceTrackGeographicMapCellTypeFactory basicArrayListUtil
Global RaceTrackDropCellPositionGenerator__sinit% = 0
Function RaceTrackDropCellPositionGenerator__clinit%()
    If (RaceTrackDropCellPositionGenerator__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackDropCellPositionGenerator__sinit = 1
    BaseDropCellPositionGenerator__clinit()
    Return 0
    Return 0
End Function
Function RaceTrackDropCellPositionGenerator__initFields%(this%)
    RaceTrackDropCellPositionGenerator__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackDropCellPositionGenerator__uset_STRAIGHTAWAY(this, 4)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackDropCellPositionGenerator__uset_raceTrackGeographicMap(this, NullRaceTrackGeographicMap__sget_NULL_RACE_TRACK_GEOGRAPHIC_MAP())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackDropCellPositionGenerator__uset_raceTrackGeographicMapCellTypeFactory(this, GeographicMapCellTypeFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackDropCellPositionGenerator__uset_basicArrayListUtil(this, BasicArrayListUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackDropCellPositionGenerator__init_0%(this%)
    BaseDropCellPositionGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackDropCellPositionGenerator__initFields(this)
    RaceTrackDropCellPositionGenerator__uset_timeDelayHelper(this, TimeDelayHelper__new_1(10000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackDropCellPositionGenerator__new_0%()
    Local this%
    RaceTrackDropCellPositionGenerator__clinit()
    this = jnew(jcid_RaceTrackDropCellPositionGenerator, jsize_RaceTrackDropCellPositionGenerator)
    RaceTrackDropCellPositionGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTrackDropCellPositionGenerator__m_init_0%(this%)
    jm_clear_0(RaceTrackDropCellPositionGenerator__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackDropCellPositionGenerator__m_isDropAllowedAt_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%, l_raceTrackGeographicMapCellType%, l_raceTrackGeographicMapCellTypeFactory%
    Local jt_0%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_raceTrackGeographicMapCellType = jm_getCellTypeAt_1__hO__xGeographicMapCellPosition(RaceTrackDropCellPositionGenerator__uget_raceTrackGeographicMap(this), l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_raceTrackGeographicMapCellTypeFactory = RaceTrackDropCellPositionGenerator__uget_raceTrackGeographicMapCellTypeFactory(this)
    jt_0 = (l_raceTrackGeographicMapCellType = jgetf_HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE(l_raceTrackGeographicMapCellTypeFactory))
    If Not jt_0 Then
        jt_0 = (l_raceTrackGeographicMapCellType = jgetf_VERTICAL_STRAIGHT_ROAD_CELL_TYPE(l_raceTrackGeographicMapCellTypeFactory))
    EndIf
    If jt_0 Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function RaceTrackDropCellPositionGenerator__m_update_2__pOO%(this%, p_allBinaryGameLayerManager%, p_geographicMapInterface%)
    Local l_allBinaryGameLayerManager%, l_geographicMapInterface%, l_baseRaceTrackGeographicMap%
    Local l_roadGeographicMapCellHistory%, l_trackedList%, l_geographicMapCellPosition%, l_lastIndex%
    Local l_total%, l_ahead%, l_index%, jfirst_N72918%, l_size%, jfirst_N73353%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    l_geographicMapInterface = p_geographicMapInterface
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_baseRaceTrackGeographicMap = l_geographicMapInterface
    RaceTrackDropCellPositionGenerator__uset_raceTrackGeographicMap(this, l_baseRaceTrackGeographicMap)
    RaceTrackDropCellPositionGenerator__uset_raceTrackGeographicMapCellTypeFactory(this, jm_getGeographicMapCellTypeFactory_0(l_baseRaceTrackGeographicMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_roadGeographicMapCellHistory = RaceTrackRoadsGeographicMapCellHistoryFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_trackedList = jm_getTracked_0(l_roadGeographicMapCellHistory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPosition = 0
    l_lastIndex = (jm_size_0(l_trackedList) - 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_total = 0
    l_ahead = 0
    l_index = l_lastIndex
    jfirst_N72918 = 1
    Repeat
        If (Not jfirst_N72918) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N72918 = 0
        If (Not (l_index > 0)) Then
            Exit
        EndIf
        l_geographicMapCellPosition = jm_get_1__hI(l_trackedList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_total = 0
        l_ahead = l_index
        While (jm_isDropAllowedAt_1__hO__xGeographicMapCellPosition(this, jm_get_1__hI(l_trackedList, l_ahead)) <> 0)
            l_total = (l_total + 1)
            If (l_total > RaceTrackDropCellPositionGenerator__uget_STRAIGHTAWAY(this)) Then
                jm_add_1__hO__xGeographicMapCellPosition(RaceTrackDropCellPositionGenerator__uget_list(this), l_geographicMapCellPosition)
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            EndIf
            l_ahead = (l_ahead + 1)
            If (l_ahead > l_lastIndex) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(RaceTrackDropCellPositionGenerator__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (l_size - 1)
    jfirst_N73353 = 1
    Repeat
        If (Not jfirst_N73353) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N73353 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_drop_2__hOI__xAllBinaryGameLayerManager_int(this, l_allBinaryGameLayerManager, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackDropCellPositionGenerator__m_processTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, l_index%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    If (jm_isTime_1__hL(RaceTrackDropCellPositionGenerator__uget_timeDelayHelper(this), jgetf_startTime(GameTickTimeDelayHelperFactory__s_getInstance_0())) <> 0) Then
        l_index = jm_getRandomIndex_1__hO(RaceTrackDropCellPositionGenerator__uget_basicArrayListUtil(this), RaceTrackDropCellPositionGenerator__uget_list(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_drop_2__hOI__xAllBinaryLayerManager_int(this, l_allBinaryLayerManager, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackDropCellPositionGenerator__m_drop_2__pOI%(this%, p_allBinaryLayerManager%, p_index%)
    Local l_allBinaryLayerManager%, l_index%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_index = p_index
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(CommonStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

