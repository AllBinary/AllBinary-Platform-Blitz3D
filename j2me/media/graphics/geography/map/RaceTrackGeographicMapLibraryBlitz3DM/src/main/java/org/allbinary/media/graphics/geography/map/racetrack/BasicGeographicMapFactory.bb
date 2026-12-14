; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass BasicGeographicMapFactory extends Object
Global BasicGeographicMapFactory__sinit% = 0
Function BasicGeographicMapFactory__clinit%()
    If (BasicGeographicMapFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicGeographicMapFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicGeographicMapFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicGeographicMapFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicGeographicMapFactory__initFields(this)
    Return 0
End Function
Function BasicGeographicMapFactory__new_0%()
    Local this%
    BasicGeographicMapFactory__clinit()
    this = jnew(jcid_BasicGeographicMapFactory, jsize_BasicGeographicMapFactory)
    BasicGeographicMapFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGeographicMapFactory__m_getInstance_5__pOOOOO%(this%, p_raceTrackInfo%, p_raceTrackData%, p_tiledLayerFactoryInterface%, p_geographicMapCellPositionFactoryInterface%, p_geographicMapCellTypeFactory%)
    Local l_raceTrackInfo%, l_raceTrackData%, l_tiledLayerFactoryInterface%, l_geographicMapCellPositionFactoryInterface%
    Local l_geographicMapCellTypeFactory%
    l_raceTrackInfo = p_raceTrackInfo
    l_raceTrackData = p_raceTrackData
    l_tiledLayerFactoryInterface = p_tiledLayerFactoryInterface
    l_geographicMapCellPositionFactoryInterface = p_geographicMapCellPositionFactoryInterface
    l_geographicMapCellTypeFactory = p_geographicMapCellTypeFactory
    Return BasicGeographicMap__new_9(jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), ((jm_intValue_0(jm_getId_0(l_raceTrackInfo)) + 100) + 1)), jm_getName_0(l_raceTrackInfo), jm_getCellTypeIdToGeographicMapCellTypeArray_0(l_raceTrackData), jm_getMiniInstance_1__hO__xRaceTrackData(l_tiledLayerFactoryInterface, l_raceTrackData), jgetf_CLEAR_COLOR(BasicColorFactory__s_getInstance_0()), jgetf_CLEAR_COLOR(BasicColorFactory__s_getInstance_0()), l_geographicMapCellPositionFactoryInterface, GeographicMapCellPositionBaseFactory__new_0(), l_geographicMapCellTypeFactory)
    Return 0
    Return 0
End Function

