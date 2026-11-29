; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass RaceTrackData extends Object
; jfield RaceTrackData tileSetImage miniTileSetImage cellWidth cellHeight miniCellWidth miniCellHeight mapArray cellTypeIdToGeographicMapCellTypeArray NO_OVER_PASSES_ARRAY overPassGeographicMapCellPositionArray id
Global RaceTrackData__sinit% = 0
Function RaceTrackData__clinit%()
    If (RaceTrackData__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackData__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RaceTrackData__initFields%(this%)
    RaceTrackData__uset_tileSetImage(this, NullImage__sget_NULL_IMAGE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackData__uset_miniTileSetImage(this, NullImage__sget_NULL_IMAGE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackData__uset_cellWidth(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackData__uset_cellHeight(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackData__uset_miniCellWidth(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackData__uset_miniCellHeight(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackData__uset_mapArray(this, jgetf_NULL_INT_ARRAY_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackData__uset_cellTypeIdToGeographicMapCellTypeArray(this, jgetf_NULL_INT_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackData__uset_NO_OVER_PASSES_ARRAY(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackData__uset_overPassGeographicMapCellPositionArray(this, RaceTrackData__uget_NO_OVER_PASSES_ARRAY(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackData__init_7%(this%, p_id%, p_cellWidth%, p_cellHeight%, p_miniCellWidth%, p_miniCellHeight%, p_cellTypeIdToGeographicMapCellTypeArray%, p_mapArray%)
    Local l_id%, l_cellWidth%, l_cellHeight%, l_miniCellWidth%, l_miniCellHeight%, l_cellTypeIdToGeographicMapCellTypeArray%
    Local l_mapArray%
    l_id = p_id
    l_cellWidth = p_cellWidth
    l_cellHeight = p_cellHeight
    l_miniCellWidth = p_miniCellWidth
    l_miniCellHeight = p_miniCellHeight
    l_cellTypeIdToGeographicMapCellTypeArray = p_cellTypeIdToGeographicMapCellTypeArray
    l_mapArray = p_mapArray
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackData__initFields(this)
    RaceTrackData__uset_id(this, l_id)
    RaceTrackData__uset_cellWidth(this, l_cellWidth)
    RaceTrackData__uset_cellHeight(this, l_cellHeight)
    RaceTrackData__uset_miniCellWidth(this, l_miniCellWidth)
    RaceTrackData__uset_miniCellHeight(this, l_miniCellHeight)
    RaceTrackData__uset_mapArray(this, l_mapArray)
    RaceTrackData__uset_cellTypeIdToGeographicMapCellTypeArray(this, l_cellTypeIdToGeographicMapCellTypeArray)
    Return 0
    Return 0
End Function
Function RaceTrackData__new_7%(p_id%, p_cellWidth%, p_cellHeight%, p_miniCellWidth%, p_miniCellHeight%, p_cellTypeIdToGeographicMapCellTypeArray%, p_mapArray%)
    Local this%
    RaceTrackData__clinit()
    this = jnew(jcid_RaceTrackData, jsize_RaceTrackData)
    RaceTrackData__init_7(this, p_id, p_cellWidth, p_cellHeight, p_miniCellWidth, p_miniCellHeight, p_cellTypeIdToGeographicMapCellTypeArray, p_mapArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTrackData__m_setMapArray_1__pA%(this%, p_mapArray%)
    Local l_mapArray%
    l_mapArray = p_mapArray
    RaceTrackData__uset_mapArray(this, l_mapArray)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_getMapArray_0%(this%)
    Return RaceTrackData__uget_mapArray(this)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_setCellTypeIdToGeographicMapCellTypeArray_1__pA%(this%, p_cellTypeIdToGeographicMapCellTypeArray%)
    Local l_cellTypeIdToGeographicMapCellTypeArray%
    l_cellTypeIdToGeographicMapCellTypeArray = p_cellTypeIdToGeographicMapCellTypeArray
    RaceTrackData__uset_cellTypeIdToGeographicMapCellTypeArray(this, l_cellTypeIdToGeographicMapCellTypeArray)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_getCellTypeIdToGeographicMapCellTypeArray_0%(this%)
    Return RaceTrackData__uget_cellTypeIdToGeographicMapCellTypeArray(this)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_setCellWidth_1__pI%(this%, p_cellWidth%)
    Local l_cellWidth%
    l_cellWidth = p_cellWidth
    RaceTrackData__uset_cellWidth(this, l_cellWidth)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_getCellWidth_0%(this%)
    Return RaceTrackData__uget_cellWidth(this)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_setCellHeight_1__pI%(this%, p_cellHeight%)
    Local l_cellHeight%
    l_cellHeight = p_cellHeight
    RaceTrackData__uset_cellHeight(this, l_cellHeight)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_getCellHeight_0%(this%)
    Return RaceTrackData__uget_cellHeight(this)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_getOverPassGeographicMapCellPositionArray_0%(this%)
    Return RaceTrackData__uget_overPassGeographicMapCellPositionArray(this)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_setOverPassGeographicMapCellPositionArray_1__pA%(this%, p_overPassGeographicMapCellPositionArray%)
    Local l_overPassGeographicMapCellPositionArray%
    l_overPassGeographicMapCellPositionArray = p_overPassGeographicMapCellPositionArray
    RaceTrackData__uset_overPassGeographicMapCellPositionArray(this, l_overPassGeographicMapCellPositionArray)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_getTileSetImage_0%(this%)
    Return RaceTrackData__uget_tileSetImage(this)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_setTileSetImage_1__pO%(this%, p_tileSetImage%)
    Local l_tileSetImage%
    l_tileSetImage = p_tileSetImage
    RaceTrackData__uset_tileSetImage(this, l_tileSetImage)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_getMiniTileSetImage_0%(this%)
    Return RaceTrackData__uget_miniTileSetImage(this)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_setMiniTileSetImage_1__pO%(this%, p_miniTileSetImage%)
    Local l_miniTileSetImage%
    l_miniTileSetImage = p_miniTileSetImage
    RaceTrackData__uset_miniTileSetImage(this, l_miniTileSetImage)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_getMiniCellWidth_0%(this%)
    Return RaceTrackData__uget_miniCellWidth(this)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_setMiniCellWidth_1__pI%(this%, p_miniCellWidth%)
    Local l_miniCellWidth%
    l_miniCellWidth = p_miniCellWidth
    RaceTrackData__uset_miniCellWidth(this, l_miniCellWidth)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_getMiniCellHeight_0%(this%)
    Return RaceTrackData__uget_miniCellHeight(this)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_setMiniCellHeight_1__pI%(this%, p_miniCellHeight%)
    Local l_miniCellHeight%
    l_miniCellHeight = p_miniCellHeight
    RaceTrackData__uset_miniCellHeight(this, l_miniCellHeight)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_setId_1__pO%(this%, p_id%)
    Local l_id%
    l_id = p_id
    RaceTrackData__uset_id(this, l_id)
    Return 0
    Return 0
End Function
Function RaceTrackData__m_getId_0%(this%)
    Return RaceTrackData__uget_id(this)
    Return 0
    Return 0
End Function

