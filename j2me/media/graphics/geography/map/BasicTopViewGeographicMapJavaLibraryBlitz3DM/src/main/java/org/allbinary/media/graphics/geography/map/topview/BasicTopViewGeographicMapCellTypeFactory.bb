; jpackage org.allbinary.media.graphics.geography.map.topview
; jclass BasicTopViewGeographicMapCellTypeFactory extends GeographicMapCellTypeFactory
; jfield BasicTopViewGeographicMapCellTypeFactory BLOCK_CELL_TYPE OFF_MAP_CELL_TYPE FLOOR_CELL_TYPE DOOR_CELL_TYPE STAIRS_UP_CELL_TYPE STAIRS_DOWN_CELL_TYPE OTHER_CELL_TYPE maxTileId
Global BasicTopViewGeographicMapCellTypeFactory__sinit% = 0
Function BasicTopViewGeographicMapCellTypeFactory__clinit%()
    If (BasicTopViewGeographicMapCellTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicTopViewGeographicMapCellTypeFactory__sinit = 1
    GeographicMapCellTypeFactory__clinit()
    Return 0
    Return 0
End Function
Function BasicTopViewGeographicMapCellTypeFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicTopViewGeographicMapCellTypeFactory__init_2%(this%, p_tileTypeToTileIdsMap%, p_maxTileId%)
    Local l_tileTypeToTileIdsMap%, l_maxTileId%, l_commonStrings%, l_basicTopViewGeographicMapStrings%
    Local l_geographicMapCellTypeFactory%, l_geographicMapCellTypeArray%, l_type%, l_BLOCK_CELL_TYPE%
    Local l_OFF_MAP_CELL_TYPE%, l_FLOOR_CELL_TYPE%, l_DOOR_CELL_TYPE%, l_STAIRS_UP_CELL_TYPE%
    Local l_STAIRS_DOWN_CELL_TYPE%, l_OTHER_CELL_TYPE%, l_keyArray%, l_size%, l_idsWithTypeList%
    Local l_key%, l_basicPlatormGeographicMapCellType%, l_index%, jfirst_N69353%
    l_tileTypeToTileIdsMap = p_tileTypeToTileIdsMap
    l_maxTileId = p_maxTileId
    GeographicMapCellTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTopViewGeographicMapCellTypeFactory__initFields(this)
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(BasicTopViewGeographicMapCellTypeFactory__uget_logUtil(this), jgetf_START(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTopViewGeographicMapCellTypeFactory__uset_maxTileId(this, l_maxTileId)
    l_basicTopViewGeographicMapStrings = BasicTopViewGeographicMapStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellTypeFactory = GeographicMapCellTypeFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellTypeArray = jm_getGeographicMapCellTypeArray_0(l_geographicMapCellTypeFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_type = 0
    If (jr_aget(l_geographicMapCellTypeArray, l_type) = 0) Then
        RaceTrackGeographicMapCellType__new_4(jgetf_UNKNOWN(CommonStrings__s_getInstance_0()), l_type, 999, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
    EndIf
    l_BLOCK_CELL_TYPE = BasicTopViewGeographicMapCellType__s_createType_3__hSII(jgetf_DEFAULT(l_basicTopViewGeographicMapStrings), 1, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_OFF_MAP_CELL_TYPE = l_BLOCK_CELL_TYPE
    l_FLOOR_CELL_TYPE = l_BLOCK_CELL_TYPE
    l_DOOR_CELL_TYPE = l_BLOCK_CELL_TYPE
    l_STAIRS_UP_CELL_TYPE = l_BLOCK_CELL_TYPE
    l_STAIRS_DOWN_CELL_TYPE = l_BLOCK_CELL_TYPE
    l_OTHER_CELL_TYPE = l_BLOCK_CELL_TYPE
    l_keyArray = jm_getKeysAsArray_1__hO__xABHashtable(HashtableUtil__s_getInstance_0(), l_tileTypeToTileIdsMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_keyArray)
    l_idsWithTypeList = 0
    l_key = 0
    l_basicPlatormGeographicMapCellType = 0
    l_index = 0
    jfirst_N69353 = 1
    Repeat
        If (Not jfirst_N69353) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69353 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_key = jr_aget(l_keyArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_idsWithTypeList = jm_get_1__hS(l_tileTypeToTileIdsMap, l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_equals_1__hS(l_key, jgetf_WALL(l_basicTopViewGeographicMapStrings)) <> 0) Then
            l_basicPlatormGeographicMapCellType = BasicTopViewGeographicMapCellType__new_3(jgetf_WALL(l_basicTopViewGeographicMapStrings), l_idsWithTypeList, 1000)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_BLOCK_CELL_TYPE = l_basicPlatormGeographicMapCellType
        ElseIf (jm_equals_1__hS(l_key, jgetf_OFF_MAP(l_basicTopViewGeographicMapStrings)) <> 0) Then
            l_basicPlatormGeographicMapCellType = BasicTopViewGeographicMapCellType__new_3(jgetf_OFF_MAP(l_basicTopViewGeographicMapStrings), l_idsWithTypeList, 1001)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_OFF_MAP_CELL_TYPE = l_basicPlatormGeographicMapCellType
        ElseIf (jm_equals_1__hS(l_key, jgetf_FLOOR(l_basicTopViewGeographicMapStrings)) <> 0) Then
            l_basicPlatormGeographicMapCellType = BasicTopViewGeographicMapCellType__new_3(jgetf_FLOOR(l_basicTopViewGeographicMapStrings), l_idsWithTypeList, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_FLOOR_CELL_TYPE = l_basicPlatormGeographicMapCellType
        ElseIf (jm_equals_1__hS(l_key, jgetf_DOOR(l_basicTopViewGeographicMapStrings)) <> 0) Then
            l_basicPlatormGeographicMapCellType = BasicTopViewGeographicMapCellType__new_3(jgetf_DOOR(l_basicTopViewGeographicMapStrings), l_idsWithTypeList, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_DOOR_CELL_TYPE = l_basicPlatormGeographicMapCellType
        ElseIf (jm_equals_1__hS(l_key, jgetf_STAIRS_UP(l_basicTopViewGeographicMapStrings)) <> 0) Then
            l_basicPlatormGeographicMapCellType = BasicTopViewGeographicMapCellType__new_3(jgetf_STAIRS_UP(l_basicTopViewGeographicMapStrings), l_idsWithTypeList, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_STAIRS_UP_CELL_TYPE = l_basicPlatormGeographicMapCellType
        ElseIf (jm_equals_1__hS(l_key, jgetf_STAIRS_DOWN(l_basicTopViewGeographicMapStrings)) <> 0) Then
            l_basicPlatormGeographicMapCellType = BasicTopViewGeographicMapCellType__new_3(jgetf_STAIRS_DOWN(l_basicTopViewGeographicMapStrings), l_idsWithTypeList, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_STAIRS_DOWN_CELL_TYPE = l_basicPlatormGeographicMapCellType
        ElseIf (jm_equals_1__hS(l_key, jgetf_OTHER(l_basicTopViewGeographicMapStrings)) <> 0) Then
            l_basicPlatormGeographicMapCellType = BasicTopViewGeographicMapCellType__new_3(jgetf_OTHER(l_basicTopViewGeographicMapStrings), l_idsWithTypeList, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_OTHER_CELL_TYPE = l_basicPlatormGeographicMapCellType
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTopViewGeographicMapCellTypeFactory__uset_BLOCK_CELL_TYPE(this, l_BLOCK_CELL_TYPE)
    BasicTopViewGeographicMapCellTypeFactory__uset_OFF_MAP_CELL_TYPE(this, l_OFF_MAP_CELL_TYPE)
    BasicTopViewGeographicMapCellTypeFactory__uset_FLOOR_CELL_TYPE(this, l_FLOOR_CELL_TYPE)
    BasicTopViewGeographicMapCellTypeFactory__uset_DOOR_CELL_TYPE(this, l_DOOR_CELL_TYPE)
    BasicTopViewGeographicMapCellTypeFactory__uset_STAIRS_UP_CELL_TYPE(this, l_STAIRS_UP_CELL_TYPE)
    BasicTopViewGeographicMapCellTypeFactory__uset_STAIRS_DOWN_CELL_TYPE(this, l_STAIRS_DOWN_CELL_TYPE)
    BasicTopViewGeographicMapCellTypeFactory__uset_OTHER_CELL_TYPE(this, l_OTHER_CELL_TYPE)
    l_type = (BasicTopViewGeographicMapCellTypeFactory__uget_maxTileId(this) - 1)
    If (jr_aget(l_geographicMapCellTypeArray, l_type) = 0) Then
        RaceTrackGeographicMapCellType__new_4(jgetf_START(l_commonStrings), l_type, 1, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
    EndIf
    l_type = (BasicTopViewGeographicMapCellTypeFactory__uget_maxTileId(this) - 2)
    If (jr_aget(l_geographicMapCellTypeArray, l_type) = 0) Then
        RaceTrackGeographicMapCellType__new_4(jgetf_START(l_commonStrings), l_type, 1, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
    EndIf
    Return 0
    Return 0
End Function
Function BasicTopViewGeographicMapCellTypeFactory__new_2%(p_tileTypeToTileIdsMap%, p_maxTileId%)
    Local this%
    BasicTopViewGeographicMapCellTypeFactory__clinit()
    this = jnew(jcid_BasicTopViewGeographicMapCellTypeFactory, jsize_BasicTopViewGeographicMapCellTypeFactory)
    BasicTopViewGeographicMapCellTypeFactory__init_2(this, p_tileTypeToTileIdsMap, p_maxTileId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicTopViewGeographicMapCellTypeFactory__m_getStartType_0%(this%)
    Return (BasicTopViewGeographicMapCellTypeFactory__uget_maxTileId(this) - 1)
    Return 0
    Return 0
End Function
Function BasicTopViewGeographicMapCellTypeFactory__m_getEndType_0%(this%)
    Return (BasicTopViewGeographicMapCellTypeFactory__uget_maxTileId(this) - 2)
    Return 0
    Return 0
End Function
Function BasicTopViewGeographicMapCellTypeFactory__m_getEmptyType_0%(this%)
    Return jr_aget(jm_getTypes_0(BasicTopViewGeographicMapCellTypeFactory__uget_FLOOR_CELL_TYPE(this)), 0)
    Return 0
    Return 0
End Function
Function BasicTopViewGeographicMapCellTypeFactory__m_isPath_1__pO%(this%, p_cellType%)
    Local l_cellType%
    l_cellType = p_cellType
    If (jm_isType_1__hO__xGeographicMapCellType(BasicTopViewGeographicMapCellTypeFactory__uget_FLOOR_CELL_TYPE(this), l_cellType) <> 0) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function BasicTopViewGeographicMapCellTypeFactory__m_toString_0%(this%)
    Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_b4ab245981552ea1)), jm_toString_0(BasicTopViewGeographicMapCellTypeFactory__uget_BLOCK_CELL_TYPE(this))), jr_str(jls_44316848b25fd9eb)), jm_toString_0(BasicTopViewGeographicMapCellTypeFactory__uget_FLOOR_CELL_TYPE(this))), jr_str(jls_4be9b39b2c2b213e)), jm_toString_0(BasicTopViewGeographicMapCellTypeFactory__uget_OTHER_CELL_TYPE(this))), jr_str(jls_ab9acc2979841dee)), jm_toString_0(BasicTopViewGeographicMapCellTypeFactory__uget_OFF_MAP_CELL_TYPE(this))), jr_str(jls_1b07c2f8131163f0)), jm_toString_0(BasicTopViewGeographicMapCellTypeFactory__uget_DOOR_CELL_TYPE(this))), jr_str(jls_35537b12047818f0)), jm_toString_0(BasicTopViewGeographicMapCellTypeFactory__uget_STAIRS_DOWN_CELL_TYPE(this))), jr_str(jls_3c7a2e9e12bee0da)), jm_toString_0(BasicTopViewGeographicMapCellTypeFactory__uget_STAIRS_UP_CELL_TYPE(this))))
    Return 0
    Return 0
End Function
; jstr jls_1b07c2f8131163f0 "key: DOOR_CELL_TYPE: "
; jstr jls_35537b12047818f0 "key: STAIRS_DOWN_CELL_TYPE: "
; jstr jls_3c7a2e9e12bee0da "key: STAIRS_UP_CELL_TYPE: "
; jstr jls_44316848b25fd9eb "key: FLOOR_CELL_TYPE: "
; jstr jls_4be9b39b2c2b213e "key: OTHER_CELL_TYPE: "
; jstr jls_ab9acc2979841dee "key: OFF_MAP_CELL_TYPE: "
; jstr jls_b4ab245981552ea1 "key: WALL/BLOCK_CELL_TYPE: "

