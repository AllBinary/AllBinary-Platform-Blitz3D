; jpackage org.allbinary.media.graphics.geography.map.racetrack.drop
; jclass RaceTrackRandomDropCellPositionGenerator extends RaceTrackDropCellPositionGenerator
; jfield RaceTrackRandomDropCellPositionGenerator myRandomFactory cellsPerRowOrColumn totalCells rowArray columnArray cellWidth cellHeight
Global RaceTrackRandomDropCellPositionGenerator__sinit% = 0
Global RaceTrackRandomDropCellPositionGenerator__sv_SINGLETON% = 0
Function RaceTrackRandomDropCellPositionGenerator__sget_SINGLETON%()
    RaceTrackRandomDropCellPositionGenerator__clinit()
    Return RaceTrackRandomDropCellPositionGenerator__sv_SINGLETON
    Return 0
End Function
Function RaceTrackRandomDropCellPositionGenerator__sset_SINGLETON%(v%)
    RaceTrackRandomDropCellPositionGenerator__clinit()
    RaceTrackRandomDropCellPositionGenerator__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function RaceTrackRandomDropCellPositionGenerator__clinit%()
    If (RaceTrackRandomDropCellPositionGenerator__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackRandomDropCellPositionGenerator__sinit = 1
    RaceTrackDropCellPositionGenerator__clinit()
    RaceTrackRandomDropCellPositionGenerator__sv_SINGLETON = RaceTrackRandomDropCellPositionGenerator__new_0()
    Return 0
    Return 0
End Function
Function RaceTrackRandomDropCellPositionGenerator__initFields%(this%)
    Local jt_0%, jt_1%, jt_2%, jt_3%
    RaceTrackRandomDropCellPositionGenerator__uset_myRandomFactory(this, MyRandomFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackRandomDropCellPositionGenerator__uset_cellsPerRowOrColumn(this, 3)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackRandomDropCellPositionGenerator__uset_totalCells(this, (RaceTrackRandomDropCellPositionGenerator__uget_cellsPerRowOrColumn(this) * RaceTrackRandomDropCellPositionGenerator__uget_cellsPerRowOrColumn(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(9)
    jr_aput(jt_0, 0, 0)
    jr_aput(jt_0, 1, 1)
    jr_aput(jt_0, 2, 2)
    jr_aput(jt_0, 3, 0)
    jr_aput(jt_0, 4, 1)
    jr_aput(jt_0, 5, 2)
    jr_aput(jt_0, 6, 0)
    jr_aput(jt_0, 7, 1)
    jr_aput(jt_0, 8, 2)
    RaceTrackRandomDropCellPositionGenerator__uset_rowArray(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_3 = this
    jt_2 = jr_newArray(9)
    jr_aput(jt_2, 0, 0)
    jr_aput(jt_2, 1, 0)
    jr_aput(jt_2, 2, 0)
    jr_aput(jt_2, 3, 1)
    jr_aput(jt_2, 4, 1)
    jr_aput(jt_2, 5, 1)
    jr_aput(jt_2, 6, 2)
    jr_aput(jt_2, 7, 2)
    jr_aput(jt_2, 8, 2)
    RaceTrackRandomDropCellPositionGenerator__uset_columnArray(jt_3, jt_2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackRandomDropCellPositionGenerator__s_getInstance_0%()
    RaceTrackRandomDropCellPositionGenerator__clinit()
    Return RaceTrackRandomDropCellPositionGenerator__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function RaceTrackRandomDropCellPositionGenerator__init_0%(this%)
    RaceTrackDropCellPositionGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackRandomDropCellPositionGenerator__initFields(this)
    Return 0
    Return 0
End Function
Function RaceTrackRandomDropCellPositionGenerator__new_0%()
    Local this%
    RaceTrackRandomDropCellPositionGenerator__clinit()
    this = jnew(jcid_RaceTrackRandomDropCellPositionGenerator, jsize_RaceTrackRandomDropCellPositionGenerator)
    RaceTrackRandomDropCellPositionGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTrackRandomDropCellPositionGenerator__m_update_2__pOO%(this%, p_allBinaryGameLayerManager%, p_geographicMapInterface%)
    Local l_allBinaryGameLayerManager%, l_geographicMapInterface%, l_tiledLayer%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    l_geographicMapInterface = p_geographicMapInterface
    RaceTrackDropCellPositionGenerator__m_update_2__hOO__xAllBinaryGameLayerManager_BasicGeographicMap(this, l_allBinaryGameLayerManager, l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackRandomDropCellPositionGenerator__uset_cellWidth(this, jidiv(jm_getCellWidth_0(l_tiledLayer), RaceTrackRandomDropCellPositionGenerator__uget_cellsPerRowOrColumn(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackRandomDropCellPositionGenerator__uset_cellHeight(this, jidiv(jm_getCellHeight_0(l_tiledLayer), RaceTrackRandomDropCellPositionGenerator__uget_cellsPerRowOrColumn(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackRandomDropCellPositionGenerator__m_drop_2__pOI%(this%, p_allBinaryLayerManager%, p_index%)
    Local l_allBinaryLayerManager%, l_index%, l_geographicMapCellPosition%, l_point%, l_randomCell%
    Local l_row%, l_column%, l_x%, l_y%, l_pickedUpLayerInterfaceFactory%, l_tiledLayer%, l_pickupLayer%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    l_index = p_index
    l_geographicMapCellPosition = jm_get_1__hI(RaceTrackRandomDropCellPositionGenerator__uget_list(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_point = jm_getPoint_0(l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_randomCell = jm_getAbsoluteNextInt_1__hI(RaceTrackRandomDropCellPositionGenerator__uget_myRandomFactory(this), RaceTrackRandomDropCellPositionGenerator__uget_totalCells(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_row = jr_aget(RaceTrackRandomDropCellPositionGenerator__uget_rowArray(this), l_randomCell)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_column = jr_aget(RaceTrackRandomDropCellPositionGenerator__uget_columnArray(this), l_randomCell)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_x = (jm_getX_0(l_point) + ((l_row * RaceTrackRandomDropCellPositionGenerator__uget_cellWidth(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = (jm_getY_0(l_point) + ((l_column * RaceTrackRandomDropCellPositionGenerator__uget_cellHeight(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pickedUpLayerInterfaceFactory = jm_getRandomInstance_0(DropLayerFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tiledLayer = jm_getAllBinaryTiledLayer_0(RaceTrackRandomDropCellPositionGenerator__uget_raceTrackGeographicMap(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pickupLayer = jm_getInstanceXYZ_4__hOIII__xPickedUpLayerInterfaceFactoryInterface_int_int_int(PickupLayerCircularStaticPool__s_getInstance_0(), l_pickedUpLayerInterfaceFactory, l_x, l_y, (jm_getZP_0(l_tiledLayer) + 3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTiledLayer_1__hO__xAllBinaryTiledLayer(l_pickupLayer, l_tiledLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_allBinaryLayerManager, jr_strOf(l_pickupLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

