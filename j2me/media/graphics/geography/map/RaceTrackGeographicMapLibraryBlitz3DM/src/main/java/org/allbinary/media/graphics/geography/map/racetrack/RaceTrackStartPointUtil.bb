; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass RaceTrackStartPointUtil extends Object
Global RaceTrackStartPointUtil__sinit% = 0
Function RaceTrackStartPointUtil__clinit%()
    If (RaceTrackStartPointUtil__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackStartPointUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RaceTrackStartPointUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function RaceTrackStartPointUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RaceTrackStartPointUtil__initFields(this)
    Return 0
End Function
Function RaceTrackStartPointUtil__new_0%()
    Local this%
    RaceTrackStartPointUtil__clinit()
    this = jnew(jcid_RaceTrackStartPointUtil, jsize_RaceTrackStartPointUtil)
    RaceTrackStartPointUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTrackStartPointUtil__s_get_3__pOOI%(p_geographicMapInterface%, p_pathFindingInfo%, p_index%)
    Local l_geographicMapInterface%, l_pathFindingInfo%, l_index%, l_list%, l_startPathFindingNode%
    Local l_geographicMapCellPosition%, l_point%
    RaceTrackStartPointUtil__clinit()
    l_geographicMapInterface = p_geographicMapInterface
    l_pathFindingInfo = p_pathFindingInfo
    l_index = p_index
    l_list = jm_getStartPathFindingNodeList_0(l_pathFindingInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_startPathFindingNode = jm_get_1__hI(l_list, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPosition = jgetf_geographicMapCellPosition(l_startPathFindingNode)
    l_point = jm_getPoint_0(l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_createXY_2__hII(PointFactory__s_getInstance_0(), jm_getX_0(l_point), (jm_getY_0(l_point) + jm_getHalfCellHeight_0(jm_getAllBinaryTiledLayer_0(l_geographicMapInterface))))
    Return 0
    Return 0
End Function

