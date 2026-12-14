; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass RaceTrackGeographicMap extends BaseRaceTrackGeographicMap
; jfield RaceTrackGeographicMap customMapGenerator
Global RaceTrackGeographicMap__sinit% = 0
Function RaceTrackGeographicMap__clinit%()
    If (RaceTrackGeographicMap__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMap__sinit = 1
    BaseRaceTrackGeographicMap__clinit()
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMap__initFields%(this%)
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMap__init_7%(this%, p_raceTrackInfo%, p_raceTrackData%, p_tiledLayerFactoryInterface%, p_geographicMapCellPositionFactoryInterface%, p_geographicMapCellPositionBaseFactory%, p_geographicMapCellTypeFactory%, p_customMapGeneratorBaseFactory%)
    Local l_raceTrackInfo%, l_raceTrackData%, l_tiledLayerFactoryInterface%, l_geographicMapCellPositionFactoryInterface%
    Local l_geographicMapCellPositionBaseFactory%, l_geographicMapCellTypeFactory%, l_customMapGeneratorBaseFactory%
    l_raceTrackInfo = p_raceTrackInfo
    l_raceTrackData = p_raceTrackData
    l_tiledLayerFactoryInterface = p_tiledLayerFactoryInterface
    l_geographicMapCellPositionFactoryInterface = p_geographicMapCellPositionFactoryInterface
    l_geographicMapCellPositionBaseFactory = p_geographicMapCellPositionBaseFactory
    l_geographicMapCellTypeFactory = p_geographicMapCellTypeFactory
    l_customMapGeneratorBaseFactory = p_customMapGeneratorBaseFactory
    BaseRaceTrackGeographicMap__init_7(this, l_raceTrackInfo, l_raceTrackData, jm_getInstance_2__hOO__xRaceTrackInfo_RaceTrackData(l_tiledLayerFactoryInterface, l_raceTrackInfo, l_raceTrackData), jm_getInstance_5__hOOOOO__xRaceTrackInfo_RaceTrackData_AllBinaryTiledLayerFactoryInterface_GeographicMapCellPositionFactoryInterface_GeographicMapCellTypeFactory(BasicGeographicMapFactory__new_0(), l_raceTrackInfo, l_raceTrackData, l_tiledLayerFactoryInterface, l_geographicMapCellPositionFactoryInterface, l_geographicMapCellTypeFactory), l_geographicMapCellPositionFactoryInterface, l_geographicMapCellPositionBaseFactory, l_geographicMapCellTypeFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGeographicMap__initFields(this)
    RaceTrackGeographicMap__uset_customMapGenerator(this, jm_create_1__hO(l_customMapGeneratorBaseFactory, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMap__new_7%(p_raceTrackInfo%, p_raceTrackData%, p_tiledLayerFactoryInterface%, p_geographicMapCellPositionFactoryInterface%, p_geographicMapCellPositionBaseFactory%, p_geographicMapCellTypeFactory%, p_customMapGeneratorBaseFactory%)
    Local this%
    RaceTrackGeographicMap__clinit()
    this = jnew(jcid_RaceTrackGeographicMap, jsize_RaceTrackGeographicMap)
    RaceTrackGeographicMap__init_7(this, p_raceTrackInfo, p_raceTrackData, p_tiledLayerFactoryInterface, p_geographicMapCellPositionFactoryInterface, p_geographicMapCellPositionBaseFactory, p_geographicMapCellTypeFactory, p_customMapGeneratorBaseFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RaceTrackGeographicMap__m_getCustomMapGenerator_0%(this%)
    Return RaceTrackGeographicMap__uget_customMapGenerator(this)
    Return 0
    Return 0
End Function
Function RaceTrackGeographicMap__m_isValid_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%, l_customMapArray%, l_stringBuffer%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_customMapArray = jm_getCustomMapArray_0(RaceTrackGeographicMap__uget_customMapGenerator(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getColumn_0(l_geographicMapCellPosition) >= jr_alen(jr_aget(l_customMapArray, 0))) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_7432e165ed9b4f47))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jm_getColumn_0(l_geographicMapCellPosition))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_68fd2e9db9f91598))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jr_alen(jr_aget(l_customMapArray, 0)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(RaceTrackGeographicMap__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_IS_VALID(RaceTrackGeographicMap__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_getColumn_0(l_geographicMapCellPosition) = jr_alen(jr_aget(l_customMapArray, 0))) Then
            Return 1
        Else
            Return 0
        EndIf
    ElseIf (jm_getRow_0(l_geographicMapCellPosition) > jr_alen(l_customMapArray)) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_68a251d446790831))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jm_getRow_0(l_geographicMapCellPosition))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_68fd2e9db9f91598))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jr_alen(l_customMapArray))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(RaceTrackGeographicMap__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_IS_VALID(RaceTrackGeographicMap__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_getRow_0(l_geographicMapCellPosition) = jr_alen(l_customMapArray)) Then
            Return 1
        Else
            Return 0
        EndIf
    EndIf
    Return 1
    Return 0
    Return 0
End Function
; jstr jls_68a251d446790831 "Row: "
; jstr jls_68fd2e9db9f91598 " not in: "
; jstr jls_7432e165ed9b4f47 "Column: "

