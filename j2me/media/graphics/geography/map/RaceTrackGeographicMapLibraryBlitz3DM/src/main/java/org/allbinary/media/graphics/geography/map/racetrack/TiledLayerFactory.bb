; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass TiledLayerFactory extends Object
Global TiledLayerFactory__sinit% = 0
Function TiledLayerFactory__clinit%()
    If (TiledLayerFactory__sinit <> 0) Then
        Return 0
    EndIf
    TiledLayerFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TiledLayerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TiledLayerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TiledLayerFactory__initFields(this)
    Return 0
End Function
Function TiledLayerFactory__new_0%()
    Local this%
    TiledLayerFactory__clinit()
    this = jnew(jcid_TiledLayerFactory, jsize_TiledLayerFactory)
    TiledLayerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TiledLayerFactory__m_getInstance_1__pO%(this%, p_raceTrackData%)
    Local l_raceTrackData%, l_mapArray%
    l_raceTrackData = p_raceTrackData
    l_mapArray = jm_getMapArray_0(l_raceTrackData)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TiledLayer__new_5(jr_alen(jr_aget(l_mapArray, 0)), jr_alen(l_mapArray), jm_getTileSetImage_0(l_raceTrackData), jm_getCellWidth_0(l_raceTrackData), jm_getCellHeight_0(l_raceTrackData))
    Return 0
    Return 0
End Function
Function TiledLayerFactory__m_getMiniInstance_1__pO%(this%, p_raceTrackData%)
    Local l_raceTrackData%, l_mapArray%
    l_raceTrackData = p_raceTrackData
    l_mapArray = jm_getMapArray_0(l_raceTrackData)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TiledLayer__new_5(jr_alen(jr_aget(l_mapArray, 0)), jr_alen(l_mapArray), jm_getMiniTileSetImage_0(l_raceTrackData), jm_getMiniCellWidth_0(l_raceTrackData), jm_getMiniCellHeight_0(l_raceTrackData))
    Return 0
    Return 0
End Function

