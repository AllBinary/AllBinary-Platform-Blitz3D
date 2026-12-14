; jpackage org.allbinary.media.graphics.geography.map.platform
; jclass BasicPlatormGeographicMapCellTypeFactory extends GeographicMapCellTypeFactory
; jfield BasicPlatormGeographicMapCellTypeFactory enumerationUtil BLOCK_CELL_TYPE JUMP_THRU_CELL_TYPE LADDER_CELL_TYPE maxTileId
Global BasicPlatormGeographicMapCellTypeFactory__sinit% = 0
Function BasicPlatormGeographicMapCellTypeFactory__clinit%()
    If (BasicPlatormGeographicMapCellTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicPlatormGeographicMapCellTypeFactory__sinit = 1
    GeographicMapCellTypeFactory__clinit()
    Return 0
    Return 0
End Function
Function BasicPlatormGeographicMapCellTypeFactory__initFields%(this%)
    BasicPlatormGeographicMapCellTypeFactory__uset_enumerationUtil(this, EnumerationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPlatormGeographicMapCellTypeFactory__init_2%(this%, p_tileTypeToTileIdsMap%, p_maxTileId%)
    Local l_tileTypeToTileIdsMap%, l_maxTileId%, l_commonStrings%, l_BLOCK_CELL_TYPE%, l_JUMP_THRU_CELL_TYPE%
    Local l_LADDER_CELL_TYPE%, l_PLATFORM%, l_JUMP_TRHU%, l_LADDER%, l_enumeration%, l_idsWithTypeList%
    Local l_key%, l_basicPlatormGeographicMapCellType%
    l_tileTypeToTileIdsMap = p_tileTypeToTileIdsMap
    l_maxTileId = p_maxTileId
    GeographicMapCellTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPlatormGeographicMapCellTypeFactory__initFields(this)
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(BasicPlatormGeographicMapCellTypeFactory__uget_logUtil(this), jgetf_START(l_commonStrings), this, jgetf_INIT(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPlatormGeographicMapCellTypeFactory__uset_maxTileId(this, l_maxTileId)
    GeographicMapCellType__new_2(0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_BLOCK_CELL_TYPE = BasicPlatormGeographicMapCellType__s_createType_1__hI(1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_JUMP_THRU_CELL_TYPE = l_BLOCK_CELL_TYPE
    l_LADDER_CELL_TYPE = l_BLOCK_CELL_TYPE
    l_PLATFORM = jr_str(jls_419f3742e6de8e0e)
    l_JUMP_TRHU = jr_str(jls_62343038bf23a8a3)
    l_LADDER = jr_str(jls_a9e50715f7fd9677)
    l_enumeration = jm_keys_0(l_tileTypeToTileIdsMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_idsWithTypeList = 0
    l_key = 0
    l_basicPlatormGeographicMapCellType = 0
    While (jm_hasMoreElements_1__hO__xEnumeration(BasicPlatormGeographicMapCellTypeFactory__uget_enumerationUtil(this), l_enumeration) <> 0)
        l_key = jm_nextElement_1__hO__xEnumeration(BasicPlatormGeographicMapCellTypeFactory__uget_enumerationUtil(this), l_enumeration)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(BasicPlatormGeographicMapCellTypeFactory__uget_logUtil(this), l_key, this, jgetf_INIT(l_commonStrings))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_idsWithTypeList = jm_get_1__hS(l_tileTypeToTileIdsMap, l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basicPlatormGeographicMapCellType = BasicPlatormGeographicMapCellType__new_1(l_idsWithTypeList)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_equals_1__hS(l_key, l_PLATFORM) <> 0) Then
            l_BLOCK_CELL_TYPE = l_basicPlatormGeographicMapCellType
        EndIf
        If (jm_equals_1__hS(l_key, l_JUMP_TRHU) <> 0) Then
            l_JUMP_THRU_CELL_TYPE = l_basicPlatormGeographicMapCellType
        EndIf
        If (jm_equals_1__hS(l_key, l_LADDER) <> 0) Then
            l_LADDER_CELL_TYPE = l_basicPlatormGeographicMapCellType
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPlatormGeographicMapCellTypeFactory__uset_BLOCK_CELL_TYPE(this, l_BLOCK_CELL_TYPE)
    BasicPlatormGeographicMapCellTypeFactory__uset_JUMP_THRU_CELL_TYPE(this, l_JUMP_THRU_CELL_TYPE)
    BasicPlatormGeographicMapCellTypeFactory__uset_LADDER_CELL_TYPE(this, l_LADDER_CELL_TYPE)
    GeographicMapCellType__new_2((BasicPlatormGeographicMapCellTypeFactory__uget_maxTileId(this) - 1), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellType__new_2((BasicPlatormGeographicMapCellTypeFactory__uget_maxTileId(this) - 2), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPlatormGeographicMapCellTypeFactory__new_2%(p_tileTypeToTileIdsMap%, p_maxTileId%)
    Local this%
    BasicPlatormGeographicMapCellTypeFactory__clinit()
    this = jnew(jcid_BasicPlatormGeographicMapCellTypeFactory, jsize_BasicPlatormGeographicMapCellTypeFactory)
    BasicPlatormGeographicMapCellTypeFactory__init_2(this, p_tileTypeToTileIdsMap, p_maxTileId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicPlatormGeographicMapCellTypeFactory__m_getStartType_0%(this%)
    Return (BasicPlatormGeographicMapCellTypeFactory__uget_maxTileId(this) - 1)
    Return 0
    Return 0
End Function
Function BasicPlatormGeographicMapCellTypeFactory__m_getEndType_0%(this%)
    Return (BasicPlatormGeographicMapCellTypeFactory__uget_maxTileId(this) - 2)
    Return 0
    Return 0
End Function
Function BasicPlatormGeographicMapCellTypeFactory__m_getEmptyType_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function BasicPlatormGeographicMapCellTypeFactory__m_isPath_1__pO%(this%, p_cellType%)
    Local l_cellType%
    l_cellType = p_cellType
    If (jm_getType_0(l_cellType) = 0) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_419f3742e6de8e0e "Platform"
; jstr jls_62343038bf23a8a3 "JumpThru"
; jstr jls_a9e50715f7fd9677 "Ladder"

