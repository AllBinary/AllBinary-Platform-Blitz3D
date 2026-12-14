; jpackage org.allbinary.game.behavior.topview
; jclass NonPlayerTopViewCharacterBehavior extends TopViewCharacterBehavior
; jfield NonPlayerTopViewCharacterBehavior geographicMapBehavior CLIFF
Global NonPlayerTopViewCharacterBehavior__sinit% = 0
Function NonPlayerTopViewCharacterBehavior__clinit%()
    If (NonPlayerTopViewCharacterBehavior__sinit <> 0) Then
        Return 0
    EndIf
    NonPlayerTopViewCharacterBehavior__sinit = 1
    TopViewCharacterBehavior__clinit()
    Return 0
    Return 0
End Function
Function NonPlayerTopViewCharacterBehavior__initFields%(this%)
    NonPlayerTopViewCharacterBehavior__uset_geographicMapBehavior(this, MultiGeographicMapBehavior__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    NonPlayerTopViewCharacterBehavior__uset_CLIFF(this, BasicTerrainInfo__new_1(jgetf_DOWN(AngleFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NonPlayerTopViewCharacterBehavior__init_0%(this%)
    TopViewCharacterBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NonPlayerTopViewCharacterBehavior__initFields(this)
    Return 0
End Function
Function NonPlayerTopViewCharacterBehavior__new_0%()
    Local this%
    NonPlayerTopViewCharacterBehavior__clinit()
    this = jnew(jcid_NonPlayerTopViewCharacterBehavior, jsize_NonPlayerTopViewCharacterBehavior)
    NonPlayerTopViewCharacterBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NonPlayerTopViewCharacterBehavior__m_terrainEvent_7__pOOIIAAO%(this%, p_layer%, p_direction%, p_x%, p_y%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_geographicMapCellPosition%)
    Local l_layer%, l_direction%, l_x%, l_y%, l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%
    Local l_geographicMapCellPosition%, l_maxColumns%, jt_0%, l_nextTerrainGeographicMapCellPosition%
    Local l_geographicMapCellPositionFactory%, l_hasSolidBlock%, l_terrainEvent%
    l_layer = p_layer
    l_direction = p_direction
    l_x = p_x
    l_y = p_y
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_maxColumns = jm_getColumns_0(jm_getAllBinaryTiledLayer_0(jr_aget(l_geographicMapInterfaceArray, 0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_getColumn_0(l_geographicMapCellPosition) > 0)
    If jt_0 Then
        jt_0 = (jm_getColumn_0(l_geographicMapCellPosition) < l_maxColumns)
    EndIf
    If jt_0 Then
        l_nextTerrainGeographicMapCellPosition = SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
        l_geographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(jr_aget(l_geographicMapInterfaceArray, 0))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_direction = jgetf_LEFT(DirectionFactory__s_getInstance_0())) Then
            l_nextTerrainGeographicMapCellPosition = jm_getAt_2__hII(l_geographicMapCellPositionFactory, (jm_getColumn_0(l_geographicMapCellPosition) - 1), jm_getRow_0(l_geographicMapCellPosition))
            If (jexc <> 0) Then
                Return 0
            EndIf
        ElseIf (l_direction = jgetf_RIGHT(DirectionFactory__s_getInstance_0())) Then
            l_nextTerrainGeographicMapCellPosition = jm_getAt_2__hII(l_geographicMapCellPositionFactory, (jm_getColumn_0(l_geographicMapCellPosition) + 1), jm_getRow_0(l_geographicMapCellPosition))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_getCellTypeAt_3__hAAO(NonPlayerTopViewCharacterBehavior__uget_geographicMapBehavior(this), l_geographicMapInterfaceArray, l_geographicMapCellTypeArray, l_nextTerrainGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_hasSolidBlock = jm_hasSolidBlock_2__hAA(this, l_geographicMapInterfaceArray, l_geographicMapCellTypeArray)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_hasSolidBlock = 0) Then
            l_terrainEvent = jm_getNext_1__hO(TerrainEventCircularStaticPool__s_getInstance_0(), NonPlayerTopViewCharacterBehavior__uget_CLIFF(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_fireEvent_1__hO__xTerrainEvent(TerrainEventHandler__s_getInstance_1__hO__xAllBinaryLayer(l_layer), l_terrainEvent)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function NonPlayerTopViewCharacterBehavior__m_terrainMove_4__pOAII%(this%, p_layer%, p_geographicMapInterfaceArray%, p_x%, p_y%)
    Local l_layer%, l_geographicMapInterfaceArray%, l_x%, l_y%
    l_layer = p_layer
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_x = p_x
    l_y = p_y
    jm_moveDXY_2__hII(l_layer, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

