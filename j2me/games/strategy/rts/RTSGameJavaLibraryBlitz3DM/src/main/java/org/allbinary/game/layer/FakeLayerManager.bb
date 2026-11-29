; jpackage org.allbinary.game.layer
; jclass FakeLayerManager extends AllBinaryGameLayerManager implements GeographicMapCompositeInterface
; jfield FakeLayerManager geographicMapInterfaceArray cachedGeographicMapCellTypes
Global FakeLayerManager__sinit% = 0
Function FakeLayerManager__clinit%()
    If (FakeLayerManager__sinit <> 0) Then
        Return 0
    EndIf
    FakeLayerManager__sinit = 1
    AllBinaryGameLayerManager__clinit()
    Return 0
    Return 0
End Function
Function FakeLayerManager__initFields%(this%)
    FakeLayerManager__uset_geographicMapInterfaceArray(this, BasicGeographicMap__sget_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FakeLayerManager__uset_cachedGeographicMapCellTypes(this, GeographicMapCellType__sget_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FakeLayerManager__init_1%(this%, p_gameInfo%)
    Local l_gameInfo%
    l_gameInfo = p_gameInfo
    AllBinaryGameLayerManager__init_3(this, jgetf_BLACK(BasicColorFactory__s_getInstance_0()), jgetf_WHITE(BasicColorFactory__s_getInstance_0()), l_gameInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FakeLayerManager__initFields(this)
    Return 0
    Return 0
End Function
Function FakeLayerManager__new_1%(p_gameInfo%)
    Local this%
    FakeLayerManager__clinit()
    this = jnew(jcid_FakeLayerManager, jsize_FakeLayerManager)
    FakeLayerManager__init_1(this, p_gameInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FakeLayerManager__m_getGeographicMapInterface_0%(this%)
    Return FakeLayerManager__uget_geographicMapInterfaceArray(this)
    Return 0
    Return 0
End Function
Function FakeLayerManager__m_setGeographicMapInterface_1__pA%(this%, p_geographicMapInterfaceArray%)
    Local l_geographicMapInterfaceArray%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    FakeLayerManager__uset_geographicMapInterfaceArray(this, l_geographicMapInterfaceArray)
    FakeLayerManager__uset_cachedGeographicMapCellTypes(this, jr_newArray(jr_alen(FakeLayerManager__uget_geographicMapInterfaceArray(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FakeLayerManager__m_geographicMapCellTypeArray_0%(this%)
    Return FakeLayerManager__uget_cachedGeographicMapCellTypes(this)
    Return 0
    Return 0
End Function

