; jpackage org.allbinary.media.graphics.geography.map.racetrack.drop
; jclass RaceTrackAdjacentDropCellPositionGenerator extends RaceTrackDropCellPositionGenerator
; jfield RaceTrackAdjacentDropCellPositionGenerator layerCoveringCellPositionsUtil groupCommonFactory surroundingCellPositions hashtable geographicMapDirectionUtil
Global RaceTrackAdjacentDropCellPositionGenerator__sinit% = 0
Global RaceTrackAdjacentDropCellPositionGenerator__sv_SINGLETON% = 0
Function RaceTrackAdjacentDropCellPositionGenerator__sget_SINGLETON%()
    RaceTrackAdjacentDropCellPositionGenerator__clinit()
    Return RaceTrackAdjacentDropCellPositionGenerator__sv_SINGLETON
    Return 0
End Function
Function RaceTrackAdjacentDropCellPositionGenerator__sset_SINGLETON%(v%)
    RaceTrackAdjacentDropCellPositionGenerator__clinit()
    RaceTrackAdjacentDropCellPositionGenerator__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function RaceTrackAdjacentDropCellPositionGenerator__clinit%()
    If (RaceTrackAdjacentDropCellPositionGenerator__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackAdjacentDropCellPositionGenerator__sinit = 1
    RaceTrackDropCellPositionGenerator__clinit()
    RaceTrackAdjacentDropCellPositionGenerator__sv_SINGLETON = RaceTrackAdjacentDropCellPositionGenerator__new_0()
    Return 0
    Return 0
End Function
Function RaceTrackAdjacentDropCellPositionGenerator__initFields%(this%)
    RaceTrackAdjacentDropCellPositionGenerator__uset_layerCoveringCellPositionsUtil(this, LayerCoveringCellPositionsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackAdjacentDropCellPositionGenerator__uset_groupCommonFactory(this, GroupCommonFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackAdjacentDropCellPositionGenerator__uset_surroundingCellPositions(this, jr_newArray(4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackAdjacentDropCellPositionGenerator__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackAdjacentDropCellPositionGenerator__uset_geographicMapDirectionUtil(this, GeographicMapDirectionUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackAdjacentDropCellPositionGenerator__s_getInstance_0%()
    RaceTrackAdjacentDropCellPositionGenerator__clinit()
    Return RaceTrackAdjacentDropCellPositionGenerator__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function RaceTrackAdjacentDropCellPositionGenerator__init_0%(this%)
    RaceTrackDropCellPositionGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackAdjacentDropCellPositionGenerator__initFields(this)
    Return 0
    Return 0
End Function
Function RaceTrackAdjacentDropCellPositionGenerator__new_0%()
    Local this%
    RaceTrackAdjacentDropCellPositionGenerator__clinit()
    this = jnew(jcid_RaceTrackAdjacentDropCellPositionGenerator, jsize_RaceTrackAdjacentDropCellPositionGenerator)
    RaceTrackAdjacentDropCellPositionGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTrackAdjacentDropCellPositionGenerator__m_getFirstNonRoadAdjacentCellPosition_2__pII%(this%, p_column%, p_row%)
    Local l_column%, l_row%, l_nonRoadGeographicMapCellPosition%, l_geographicMapCellPositionFactory%
    Local l_baseRaceTrackGeographicMap%, l_raceTrackGeographicMapCellTypeFactory%, l_geographicMapCellPosition%
    Local l_raceTrackGeographicMapCellType%, l_index%, jfirst_N75528%
    l_column = p_column
    l_row = p_row
    l_nonRoadGeographicMapCellPosition = SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
    l_geographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(RaceTrackAdjacentDropCellPositionGenerator__uget_raceTrackGeographicMap(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(RaceTrackAdjacentDropCellPositionGenerator__uget_surroundingCellPositions(this), 0, jm_getAt_2__hII(l_geographicMapCellPositionFactory, l_column, (l_row - 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(RaceTrackAdjacentDropCellPositionGenerator__uget_surroundingCellPositions(this), 1, jm_getAt_2__hII(l_geographicMapCellPositionFactory, l_column, (l_row + 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(RaceTrackAdjacentDropCellPositionGenerator__uget_surroundingCellPositions(this), 2, jm_getAt_2__hII(l_geographicMapCellPositionFactory, (l_column - 1), l_row))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(RaceTrackAdjacentDropCellPositionGenerator__uget_surroundingCellPositions(this), 3, jm_getAt_2__hII(l_geographicMapCellPositionFactory, (l_column + 1), l_row))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_baseRaceTrackGeographicMap = RaceTrackAdjacentDropCellPositionGenerator__uget_raceTrackGeographicMap(this)
    l_raceTrackGeographicMapCellTypeFactory = jm_getGeographicMapCellTypeFactory_0(l_baseRaceTrackGeographicMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPosition = 0
    l_raceTrackGeographicMapCellType = 0
    l_index = jr_alen(RaceTrackAdjacentDropCellPositionGenerator__uget_surroundingCellPositions(this))
    jfirst_N75528 = 1
    Repeat
        jfirst_N75528 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_geographicMapCellPosition = jr_aget(RaceTrackAdjacentDropCellPositionGenerator__uget_surroundingCellPositions(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_raceTrackGeographicMapCellType = jm_getCellTypeAt_1__hO__xGeographicMapCellPosition(RaceTrackAdjacentDropCellPositionGenerator__uget_raceTrackGeographicMap(this), l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isPath_1__hO__xRaceTrackGeographicMapCellType(l_raceTrackGeographicMapCellTypeFactory, l_raceTrackGeographicMapCellType) = 0) Then
            l_nonRoadGeographicMapCellPosition = l_geographicMapCellPosition
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_nonRoadGeographicMapCellPosition
    Return 0
    Return 0
End Function
Function RaceTrackAdjacentDropCellPositionGenerator__m_update_2__pOO%(this%, p_allBinaryGameLayerManager%, p_geographicMapInterface%)
    Local l_allBinaryGameLayerManager%, l_geographicMapInterface%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    l_geographicMapInterface = p_geographicMapInterface
    jm_put_2__hUO(RaceTrackAdjacentDropCellPositionGenerator__uget_hashtable(this), AllBinaryGameLayerManager__sget_ID(), l_allBinaryGameLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackDropCellPositionGenerator__m_update_2__hOO__xAllBinaryGameLayerManager_BasicGeographicMap(this, l_allBinaryGameLayerManager, l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackAdjacentDropCellPositionGenerator__m_drop_2__pOI%(this%, p_allBinaryLayerManager%, p_index%)
    Local l_allBinaryLayerManager%, l_index%, l_geographicMapCellPosition%, l_randomGeographicMapCellPosition%
    Local l_dropCellPositionHistory%, l_direction%, l_objectCanBeNull%, l_point%, l_x%, l_y%
    Local l_z%, l_layerInterface%, l_baseRaceTrackGeographicMap%, l_list%, l_geographicMapCellType%
    Local l_index2%, jfirst_N77284%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_index = p_index
    l_geographicMapCellPosition = jm_get_1__hI(RaceTrackAdjacentDropCellPositionGenerator__uget_list(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_randomGeographicMapCellPosition = jm_getFirstNonRoadAdjacentCellPosition_2__hII(this, jm_getColumn_0(l_geographicMapCellPosition), jm_getRow_0(l_geographicMapCellPosition))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_randomGeographicMapCellPosition = 0) Then
        Return 0
    EndIf
    l_dropCellPositionHistory = DropCellPositionHistory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isCellPositionWithDrop_1__hO__xGeographicMapCellPosition(l_dropCellPositionHistory, l_geographicMapCellPosition) = 0) Then
        l_direction = jm_getDirectionFromCellPositionToAdjacentCellPosition_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition(RaceTrackAdjacentDropCellPositionGenerator__uget_geographicMapDirectionUtil(this), l_randomGeographicMapCellPosition, l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_objectCanBeNull = jm_get_1__hU(RaceTrackAdjacentDropCellPositionGenerator__uget_hashtable(this), jgetf_ID(RaceTrackAdjacentDropCellPositionGenerator__uget_groupCommonFactory(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_objectCanBeNull <> 0) Then
        Else
            jm_put_2__hUU(RaceTrackAdjacentDropCellPositionGenerator__uget_hashtable(this), jgetf_ID(RaceTrackAdjacentDropCellPositionGenerator__uget_groupCommonFactory(this)), jgetf_NONE_ARRAY(BasicGroupFactory__s_getInstance_0()))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_put_2__hSO__xString_Direction(RaceTrackAdjacentDropCellPositionGenerator__uget_hashtable(this), jgetf_NAME(DirectionFactory__s_getInstance_0()), l_direction)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_point = jm_getPoint_0(l_randomGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_x = jm_getX_0(l_point)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_y = jm_getY_0(l_point)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_z = jm_getZ_0(l_point)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_layerInterface = jm_getNextInstance_4__hOIII__xABHashtable_int_int_int(jm_getRandomInstance_0(RaceTrackAdjacentDropLayerFactory__s_getInstance_0()), RaceTrackAdjacentDropCellPositionGenerator__uget_hashtable(this), l_x, l_y, l_z)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_baseRaceTrackGeographicMap = RaceTrackAdjacentDropCellPositionGenerator__uget_raceTrackGeographicMap(this)
        l_list = jm_getAll_4__hOOOO__xBaseRaceTrackGeographicMap_GeographicMapCellPosition_AllBinaryLayer_BasicArrayListD(RaceTrackAdjacentDropCellPositionGenerator__uget_layerCoveringCellPositionsUtil(this), l_baseRaceTrackGeographicMap, l_randomGeographicMapCellPosition, l_layerInterface, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList(l_dropCellPositionHistory, l_list) <> 0) Then
            Return 0
        EndIf
        l_geographicMapCellType = 0
        l_index2 = jm_size_0(l_list)
        jfirst_N77284 = 1
        Repeat
            jfirst_N77284 = 0
            l_index2 = l_index2 - 1
            If (Not (l_index2 >= 0)) Then
                Exit
            EndIf
            l_geographicMapCellType = jm_getCellTypeAt_1__hO__xGeographicMapCellPosition(RaceTrackAdjacentDropCellPositionGenerator__uget_raceTrackGeographicMap(this), jm_get_1__hI(l_list, l_index2))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isPath_1__hO__xGeographicMapCellType(RaceTrackAdjacentDropCellPositionGenerator__uget_raceTrackGeographicMapCellTypeFactory(this), l_geographicMapCellType) <> 0) Then
                Return 0
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addAll_2__hOO__xBasicArrayList_AllBinaryLayer(l_dropCellPositionHistory, l_list, l_layerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1(l_allBinaryLayerManager, jr_strOf(l_layerInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

