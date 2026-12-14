; jpackage org.allbinary.media.graphics.geography.map
; jclass SimpleGeographicMap extends Object
; jfield SimpleGeographicMap commonStrings id name cellTypeIdToGeographicMapCellType tiledLayer foregroundBasicColor backgroundBasicColor geographicMapCellTypeFactory
Global SimpleGeographicMap__sinit% = 0
Function SimpleGeographicMap__clinit%()
    If (SimpleGeographicMap__sinit <> 0) Then
        Return 0
    EndIf
    SimpleGeographicMap__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SimpleGeographicMap__initFields%(this%)
    SimpleGeographicMap__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleGeographicMap__uset_foregroundBasicColor(this, jgetf_NULL_COLOR(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleGeographicMap__uset_backgroundBasicColor(this, jgetf_NULL_COLOR(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleGeographicMap__uset_geographicMapCellTypeFactory(this, GeographicMapCellTypeFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SimpleGeographicMap__init_6%(this%, p_id%, p_name%, p_cellTypeIdToGeographicMapCellType%, p_tiledLayer%, p_foregroundBasicColor%, p_backgroundBasicColor%)
    Local l_id%, l_name%, l_cellTypeIdToGeographicMapCellType%, l_tiledLayer%, l_foregroundBasicColor%
    Local l_backgroundBasicColor%
    l_id = p_id
    l_name = p_name
    l_cellTypeIdToGeographicMapCellType = p_cellTypeIdToGeographicMapCellType
    l_tiledLayer = p_tiledLayer
    l_foregroundBasicColor = p_foregroundBasicColor
    l_backgroundBasicColor = p_backgroundBasicColor
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleGeographicMap__initFields(this)
    SimpleGeographicMap__uset_id(this, l_id)
    SimpleGeographicMap__uset_name(this, l_name)
    SimpleGeographicMap__uset_cellTypeIdToGeographicMapCellType(this, l_cellTypeIdToGeographicMapCellType)
    SimpleGeographicMap__uset_tiledLayer(this, l_tiledLayer)
    jm_setBackgroundBasicColor_1__hO__xBasicColor(this, l_backgroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setForegroundBasicColor_1__hO__xBasicColor(this, l_foregroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SimpleGeographicMap__new_6%(p_id%, p_name%, p_cellTypeIdToGeographicMapCellType%, p_tiledLayer%, p_foregroundBasicColor%, p_backgroundBasicColor%)
    Local this%
    SimpleGeographicMap__clinit()
    this = jnew(jcid_SimpleGeographicMap, jsize_SimpleGeographicMap)
    SimpleGeographicMap__init_6(this, p_id, p_name, p_cellTypeIdToGeographicMapCellType, p_tiledLayer, p_foregroundBasicColor, p_backgroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimpleGeographicMap__m_getId_0%(this%)
    Return SimpleGeographicMap__uget_id(this)
    Return 0
    Return 0
End Function
Function SimpleGeographicMap__m_getName_0%(this%)
    Return SimpleGeographicMap__uget_name(this)
    Return 0
    Return 0
End Function
Function SimpleGeographicMap__m_reset_0%(this%)
    Return 0
    Return 0
End Function
Function SimpleGeographicMap__m_getAllBinaryTiledLayer_0%(this%)
    Return SimpleGeographicMap__uget_tiledLayer(this)
    Return 0
    Return 0
End Function
Function SimpleGeographicMap__m_getCellTypeAt_1__pO%(this%, p_cellPosition%)
    Local l_cellPosition%, l_i_column%, l_i_row%, l_cellTypeId%
    l_cellPosition = p_cellPosition
    l_i_column = jm_getColumn_0(l_cellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i_row = jm_getRow_0(l_cellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cellTypeId = jm_getCell_2__hII(SimpleGeographicMap__uget_tiledLayer(this), l_i_column, l_i_row)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_cellTypeId < 0) Then
        l_cellTypeId = jm_getAnimatedTile_1__hI(SimpleGeographicMap__uget_tiledLayer(this), l_cellTypeId)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_get_1__hI(SimpleGeographicMap__uget_geographicMapCellTypeFactory(this), jr_aget(SimpleGeographicMap__uget_cellTypeIdToGeographicMapCellType(this), l_cellTypeId))
    Return 0
    Return 0
End Function
Function SimpleGeographicMap__m_getCellTypeFromMapCellTypeInt_1__pI%(this%, p_cellTypeId%)
    Local l_cellTypeId%
    l_cellTypeId = p_cellTypeId
    Return jr_aget(SimpleGeographicMap__uget_cellTypeIdToGeographicMapCellType(this), l_cellTypeId)
    Return 0
    Return 0
End Function
Function SimpleGeographicMap__m_getForegroundBasicColor_0%(this%)
    Return SimpleGeographicMap__uget_foregroundBasicColor(this)
    Return 0
    Return 0
End Function
Function SimpleGeographicMap__m_setForegroundBasicColor_1__pO%(this%, p_foregroundBasicColor%)
    Local l_foregroundBasicColor%
    l_foregroundBasicColor = p_foregroundBasicColor
    SimpleGeographicMap__uset_foregroundBasicColor(this, l_foregroundBasicColor)
    Return 0
    Return 0
End Function
Function SimpleGeographicMap__m_getBackgroundBasicColor_0%(this%)
    Return SimpleGeographicMap__uget_backgroundBasicColor(this)
    Return 0
    Return 0
End Function
Function SimpleGeographicMap__m_setBackgroundBasicColor_1__pO%(this%, p_backgroundBasicColor%)
    Local l_backgroundBasicColor%
    l_backgroundBasicColor = p_backgroundBasicColor
    SimpleGeographicMap__uset_backgroundBasicColor(this, l_backgroundBasicColor)
    Return 0
    Return 0
End Function

