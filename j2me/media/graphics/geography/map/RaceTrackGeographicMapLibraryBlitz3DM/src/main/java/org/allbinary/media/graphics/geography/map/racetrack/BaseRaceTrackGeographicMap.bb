; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass BaseRaceTrackGeographicMap extends BasicGeographicMap implements RaceTrackGeographicMapInterface
; jfield BaseRaceTrackGeographicMap logUtil raceTrackInfo raceTrackData miniGeographicMap
Global BaseRaceTrackGeographicMap__sinit% = 0
Function BaseRaceTrackGeographicMap__clinit%()
    If (BaseRaceTrackGeographicMap__sinit <> 0) Then
        Return 0
    EndIf
    BaseRaceTrackGeographicMap__sinit = 1
    BasicGeographicMap__clinit()
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__initFields%(this%)
    BaseRaceTrackGeographicMap__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__init_7%(this%, p_raceTrackInfo%, p_raceTrackData%, p_tiledLayer%, p_miniGeographicMap%, p_geographicMapCellPositionFactoryInterface%, p_geographicMapCellPositionBaseFactory%, p_geographicMapCellTypeFactory%)
    Local l_raceTrackInfo%, l_raceTrackData%, l_tiledLayer%, l_miniGeographicMap%, l_geographicMapCellPositionFactoryInterface%
    Local l_geographicMapCellPositionBaseFactory%, l_geographicMapCellTypeFactory%, l_miniTiledLayer%
    Local l_error%, l_commonStrings%
    l_raceTrackInfo = p_raceTrackInfo
    l_raceTrackData = p_raceTrackData
    l_tiledLayer = p_tiledLayer
    l_miniGeographicMap = p_miniGeographicMap
    l_geographicMapCellPositionFactoryInterface = p_geographicMapCellPositionFactoryInterface
    l_geographicMapCellPositionBaseFactory = p_geographicMapCellPositionBaseFactory
    l_geographicMapCellTypeFactory = p_geographicMapCellTypeFactory
    BasicGeographicMap__init_9(this, jm_getId_0(l_raceTrackInfo), jm_getName_0(l_raceTrackInfo), jm_getCellTypeIdToGeographicMapCellTypeArray_0(l_raceTrackData), l_tiledLayer, jm_getForegroundBasicColor_0(l_raceTrackInfo), jm_getBackgroundBasicColor_0(l_raceTrackInfo), l_geographicMapCellPositionFactoryInterface, l_geographicMapCellPositionBaseFactory, l_geographicMapCellTypeFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseRaceTrackGeographicMap__initFields(this)
    BaseRaceTrackGeographicMap__uset_raceTrackInfo(this, l_raceTrackInfo)
    BaseRaceTrackGeographicMap__uset_raceTrackData(this, l_raceTrackData)
    BaseRaceTrackGeographicMap__uset_miniGeographicMap(this, l_miniGeographicMap)
    l_miniTiledLayer = jm_getAllBinaryTiledLayer_0(BaseRaceTrackGeographicMap__uget_miniGeographicMap(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getColumns_0(l_miniTiledLayer) <> jm_getColumns_0(jm_getGeographicMapCellPositionFactory_0(this))) Then
        l_error = jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_bad209955106b727)), jm_getColumns_0(l_miniTiledLayer)), jr_str(jls_464ed3cb60b60c23)), jm_getColumns_0(jm_getGeographicMapCellPositionFactory_0(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(BaseRaceTrackGeographicMap__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(Exception__new_1(l_error))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getRows_0(l_miniTiledLayer) <> jm_getRows_0(jm_getGeographicMapCellPositionFactory_0(this))) Then
        l_error = jr_str(jls_953cf62d12276f32)
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(BaseRaceTrackGeographicMap__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(Exception__new_1(l_error))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__new_7%(p_raceTrackInfo%, p_raceTrackData%, p_tiledLayer%, p_miniGeographicMap%, p_geographicMapCellPositionFactoryInterface%, p_geographicMapCellPositionBaseFactory%, p_geographicMapCellTypeFactory%)
    Local this%
    BaseRaceTrackGeographicMap__clinit()
    this = jnew(jcid_BaseRaceTrackGeographicMap, jsize_BaseRaceTrackGeographicMap)
    BaseRaceTrackGeographicMap__init_7(this, p_raceTrackInfo, p_raceTrackData, p_tiledLayer, p_miniGeographicMap, p_geographicMapCellPositionFactoryInterface, p_geographicMapCellPositionBaseFactory, p_geographicMapCellTypeFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseRaceTrackGeographicMap__m_getRaceTrackInfo_0%(this%)
    Return BaseRaceTrackGeographicMap__uget_raceTrackInfo(this)
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__m_setRaceTrackInfo_1__pO%(this%, p_aRaceTrackInfo%)
    Local l_aRaceTrackInfo%
    l_aRaceTrackInfo = p_aRaceTrackInfo
    BaseRaceTrackGeographicMap__uset_raceTrackInfo(this, l_aRaceTrackInfo)
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__m_setMiniBasicGeographicMap_1__pO%(this%, p_miniBasicGeographicMap%)
    Local l_miniBasicGeographicMap%
    l_miniBasicGeographicMap = p_miniBasicGeographicMap
    BaseRaceTrackGeographicMap__uset_miniGeographicMap(this, l_miniBasicGeographicMap)
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__m_getMiniBasicGeographicMap_0%(this%)
    Return BaseRaceTrackGeographicMap__uget_miniGeographicMap(this)
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__m_getRaceTrackData_0%(this%)
    Return BaseRaceTrackGeographicMap__uget_raceTrackData(this)
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__m_setRaceTrackData_1__pO%(this%, p_raceTrackData%)
    Local l_raceTrackData%
    l_raceTrackData = p_raceTrackData
    BaseRaceTrackGeographicMap__uset_raceTrackData(this, l_raceTrackData)
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__m_getId_0%(this%)
    Return BasicGeographicMap__m_getId_0(this)
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__m_getName_0%(this%)
    Return BasicGeographicMap__m_getName_0(this)
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__m_reset_0%(this%)
    BasicGeographicMap__m_reset_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__m_getAllBinaryTiledLayer_0%(this%)
    Return BasicGeographicMap__m_getAllBinaryTiledLayer_0(this)
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__m_getCellTypeFromMapCellTypeInt_1__pI%(this%, p_cellTypeId%)
    Local l_cellTypeId%
    l_cellTypeId = p_cellTypeId
    Return BasicGeographicMap__m_getCellTypeFromMapCellTypeInt_1__hI(this, l_cellTypeId)
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__m_getCellTypeAt_1__pO%(this%, p_cellPosition%)
    Local l_cellPosition%
    l_cellPosition = p_cellPosition
    Return BasicGeographicMap__m_getCellTypeAt_1__hO__xGeographicMapCellPosition(this, l_cellPosition)
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__m_getForegroundBasicColor_0%(this%)
    Return BasicGeographicMap__m_getForegroundBasicColor_0(this)
    Return 0
    Return 0
End Function
Function BaseRaceTrackGeographicMap__m_getBackgroundBasicColor_0%(this%)
    Return BasicGeographicMap__m_getBackgroundBasicColor_0(this)
    Return 0
    Return 0
End Function
; jstr jls_464ed3cb60b60c23 " != "
; jstr jls_953cf62d12276f32 "RaceTrackMap has incorrect Mini Map rows"
; jstr jls_bad209955106b727 "RaceTrackMap has incorrect Mini Map columns: "

