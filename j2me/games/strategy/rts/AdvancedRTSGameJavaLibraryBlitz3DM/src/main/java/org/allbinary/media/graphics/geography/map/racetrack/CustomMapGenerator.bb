; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass CustomMapGenerator extends CustomMapGeneratorBase
; jfield CustomMapGenerator customMapArray raceTrackGeographicMap geographicMapCellTypeFactory dropCellPositionHistory
Global CustomMapGenerator__sinit% = 0
Function CustomMapGenerator__clinit%()
    If (CustomMapGenerator__sinit <> 0) Then
        Return 0
    EndIf
    CustomMapGenerator__sinit = 1
    CustomMapGeneratorBase__clinit()
    Return 0
    Return 0
End Function
Function CustomMapGenerator__initFields%(this%)
    CustomMapGenerator__uset_dropCellPositionHistory(this, DropCellPositionHistory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomMapGenerator__init_1%(this%, p_raceTrackGeographicMap%)
    Local l_raceTrackGeographicMap%, l_mapArray%, l_size2%, jt_0%
    l_raceTrackGeographicMap = p_raceTrackGeographicMap
    CustomMapGeneratorBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomMapGenerator__initFields(this)
    CustomMapGenerator__uset_raceTrackGeographicMap(this, l_raceTrackGeographicMap)
    CustomMapGenerator__uset_geographicMapCellTypeFactory(this, jm_getGeographicMapCellTypeFactory_0(CustomMapGenerator__uget_raceTrackGeographicMap(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_mapArray = jm_getMapArray_0(jm_getRaceTrackData_0(l_raceTrackGeographicMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size2 = jr_alen(jr_aget(l_mapArray, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomMapGenerator__uset_customMapArray(this, jr_newArray2(jr_alen(l_mapArray), l_size2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jr_alen(l_mapArray) <> jr_alen(CustomMapGenerator__uget_customMapArray(this)))
    If Not jt_0 Then
        jt_0 = (jr_alen(jr_aget(l_mapArray, 0)) <> jr_alen(jr_aget(CustomMapGenerator__uget_customMapArray(this), 0)))
    EndIf
    If jt_0 Then
        jthrow(Exception__new_1(jr_str(jls_7d5180ce04f1dcd9)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CustomMapGenerator__new_1%(p_raceTrackGeographicMap%)
    Local this%
    CustomMapGenerator__clinit()
    this = jnew(jcid_CustomMapGenerator, jsize_CustomMapGenerator)
    CustomMapGenerator__init_1(this, p_raceTrackGeographicMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomMapGenerator__m_copyMapIntoCustomMap_0%(this%)
    Local l_mapArray%, l_startIndex2%, l_index%, jfirst_N77453%, l_index2%, jfirst_N77461%
    l_mapArray = jm_getMapArray_0(jm_getRaceTrackData_0(CustomMapGenerator__uget_raceTrackGeographicMap(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_startIndex2 = (jr_alen(jr_aget(l_mapArray, 0)) - 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(l_mapArray) - 1)
    jfirst_N77453 = 1
    Repeat
        If (Not jfirst_N77453) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N77453 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_index2 = l_startIndex2
        jfirst_N77461 = 1
        Repeat
            If (Not jfirst_N77461) Then
                l_index2 = (l_index2 - 1)
            EndIf
            jfirst_N77461 = 0
            If (Not (l_index2 >= 0)) Then
                Exit
            EndIf
            jr_aset(jr_aget(CustomMapGenerator__uget_customMapArray(this), l_index), l_index2, jm_getCustomType_3__hIIU(this, l_index2, l_index, jr_aget(jr_aget(l_mapArray, l_index), l_index2)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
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
Function CustomMapGenerator__m_getCustomType_3__pIII%(this%, p_column%, p_row%, p_currentType%)
    Local l_column%, l_row%, l_currentType%, l_emptyType%, l_geographicMapCellPositionFactory%
    Local l_cellPosition%, l_layer%, l_rtsLayer%
    l_column = p_column
    l_row = p_row
    l_currentType = p_currentType
    l_emptyType = jm_getEmptyType_0(CustomMapGenerator__uget_geographicMapCellTypeFactory(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(CustomMapGenerator__uget_raceTrackGeographicMap(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cellPosition = jm_getAt_2__hII(l_geographicMapCellPositionFactory, l_column, l_row)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isCellPositionWithDrop_1__hO__xCellPosition(CustomMapGenerator__uget_dropCellPositionHistory(this), l_cellPosition) <> 0) Then
        l_layer = jm_getLayerInterface_1__hO__xCellPosition(CustomMapGenerator__uget_dropCellPositionHistory(this), l_cellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_layer = AllBinaryLayer__sget_NULL_ALLBINARY_LAYER()) Then
            Return l_emptyType
        EndIf
        l_rtsLayer = l_layer
        If (((jm_getType_0(l_rtsLayer) = WaypointLayer__s_getStaticType_0())) = 0) Then
            Return l_emptyType
        EndIf
    EndIf
    Return l_currentType
    Return 0
    Return 0
End Function
Function CustomMapGenerator__m_getCustomMapArray_0%(this%)
    Return CustomMapGenerator__uget_customMapArray(this)
    Return 0
    Return 0
End Function
; jstr jls_7d5180ce04f1dcd9 "Array Incorrect"

