; jpackage org.allbinary.game.behavior.topview
; jclass GeographicMapTopViewGameLayerBehavior2 extends GeographicMapTopViewLayerBehavior
; jfield GeographicMapTopViewGameLayerBehavior2 gravityUtil geographicMapBehavior autoStepBlocks offsetY previousGeographicMapCellPosition
Global GeographicMapTopViewGameLayerBehavior2__sinit% = 0
Function GeographicMapTopViewGameLayerBehavior2__clinit%()
    If (GeographicMapTopViewGameLayerBehavior2__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapTopViewGameLayerBehavior2__sinit = 1
    GeographicMapTopViewLayerBehavior__clinit()
    Return 0
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__initFields%(this%)
    GeographicMapTopViewGameLayerBehavior2__uset_gravityUtil(this, GravityUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapTopViewGameLayerBehavior2__uset_geographicMapBehavior(this, MultiGeographicMapBehavior__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapTopViewGameLayerBehavior2__uset_previousGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__init_3%(this%, p_maxGravityActionIndex%, p_autoStepBlocks%, p_offsetY%)
    Local l_maxGravityActionIndex%, l_autoStepBlocks%, l_offsetY%
    l_maxGravityActionIndex = p_maxGravityActionIndex
    l_autoStepBlocks = p_autoStepBlocks
    l_offsetY = p_offsetY
    GeographicMapTopViewLayerBehavior__init_1(this, l_maxGravityActionIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapTopViewGameLayerBehavior2__initFields(this)
    GeographicMapTopViewGameLayerBehavior2__uset_autoStepBlocks(this, l_autoStepBlocks)
    GeographicMapTopViewGameLayerBehavior2__uset_offsetY(this, l_offsetY)
    Return 0
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__new_3%(p_maxGravityActionIndex%, p_autoStepBlocks%, p_offsetY%)
    Local this%
    GeographicMapTopViewGameLayerBehavior2__clinit()
    this = jnew(jcid_GeographicMapTopViewGameLayerBehavior2, jsize_GeographicMapTopViewGameLayerBehavior2)
    GeographicMapTopViewGameLayerBehavior2__init_3(this, p_maxGravityActionIndex, p_autoStepBlocks, p_offsetY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__m_gravity_4__pOAAO%(this%, p_velocityProperties%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_geographicMapCellPosition%)
    Local l_velocityProperties%, l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%
    Local l_geographicMapCellPosition%, l_hasSolidBlock%
    l_velocityProperties = p_velocityProperties
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_geographicMapCellPosition = p_geographicMapCellPosition
    If (l_geographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        jm_getCellTypeAt_3__hAAO(GeographicMapTopViewGameLayerBehavior2__uget_geographicMapBehavior(this), l_geographicMapInterfaceArray, l_geographicMapCellTypeArray, l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_hasSolidBlock = jm_hasSolidBlock_2__hAA(this, l_geographicMapInterfaceArray, l_geographicMapCellTypeArray)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_hasSolidBlock = 0) Then
            jm_process_2__hOI__xVelocityProperties_int(GeographicMapTopViewGameLayerBehavior2__uget_gravityUtil(this), l_velocityProperties, jgetf_GAME_GRAVITY_VELOCITY(GeographicMapTopViewGameLayerBehavior2__uget_gravityUtil(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_limitXYToForwardAndReverseMaxVelocity_0(l_velocityProperties)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_gravity_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__m_getPositionTopLeft_4__pAOII%(this%, p_geographicMapInterfaceArray%, p_layer%, p_x%, p_y%)
    Local l_geographicMapInterfaceArray%, l_layer%, l_x%, l_y%, l_xCellPosition%, l_yCellPosition%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_layer = p_layer
    l_x = p_x
    l_y = p_y
    l_xCellPosition = (jm_getXP_0(l_layer) + (0 - l_x))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yCellPosition = (jm_getYP_0(l_layer) + (0 - l_y))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getCellPositionAtXYNoThrow_2__hII(jr_aget(l_geographicMapInterfaceArray, 0), l_xCellPosition, l_yCellPosition)
    Return 0
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__m_getPositionTopRight_4__pAOII%(this%, p_geographicMapInterfaceArray%, p_layer%, p_x%, p_y%)
    Local l_geographicMapInterfaceArray%, l_layer%, l_x%, l_y%, l_xCellPosition%, l_yCellPosition%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_layer = p_layer
    l_x = p_x
    l_y = p_y
    l_xCellPosition = ((jm_getXP_0(l_layer) + (0 - l_x)) + jm_getWidth_0(l_layer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yCellPosition = (jm_getYP_0(l_layer) + (0 - l_y))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getCellPositionAtXYNoThrow_2__hII(jr_aget(l_geographicMapInterfaceArray, 0), l_xCellPosition, l_yCellPosition)
    Return 0
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__m_getPositionBottomLeft_4__pAOII%(this%, p_geographicMapInterfaceArray%, p_layer%, p_x%, p_y%)
    Local l_geographicMapInterfaceArray%, l_layer%, l_x%, l_y%, l_xCellPosition%, l_yCellPosition%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_layer = p_layer
    l_x = p_x
    l_y = p_y
    l_xCellPosition = (jm_getXP_0(l_layer) + (0 - l_x))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yCellPosition = ((jm_getYP_0(l_layer) + (0 - l_y)) + jm_getHeight_0(l_layer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getCellPositionAtXYNoThrow_2__hII(jr_aget(l_geographicMapInterfaceArray, 0), l_xCellPosition, l_yCellPosition)
    Return 0
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__m_getPositionBottomRight_4__pAOII%(this%, p_geographicMapInterfaceArray%, p_layer%, p_x%, p_y%)
    Local l_geographicMapInterfaceArray%, l_layer%, l_x%, l_y%, l_xCellPosition%, l_yCellPosition%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_layer = p_layer
    l_x = p_x
    l_y = p_y
    l_xCellPosition = ((jm_getXP_0(l_layer) + (0 - l_x)) + jm_getWidth_0(l_layer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yCellPosition = ((jm_getYP_0(l_layer) + (0 - l_y)) + jm_getHeight_0(l_layer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getCellPositionAtXYNoThrow_2__hII(jr_aget(l_geographicMapInterfaceArray, 0), l_xCellPosition, l_yCellPosition)
    Return 0
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__m_getLeftPosition_2__pAO%(this%, p_geographicMapInterfaceArray%, p_layer%)
    Local l_geographicMapInterfaceArray%, l_layer%, l_xCellPosition%, l_yCellPosition%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_layer = p_layer
    l_xCellPosition = jm_getXP_0(l_layer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yCellPosition = (jm_getYP_0(l_layer) + jm_getHeight_0(l_layer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getCellPositionAtXYNoThrow_2__hII(jr_aget(l_geographicMapInterfaceArray, 0), l_xCellPosition, l_yCellPosition)
    Return 0
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__m_getRightPosition_2__pAO%(this%, p_geographicMapInterfaceArray%, p_layer%)
    Local l_geographicMapInterfaceArray%, l_layer%, l_xCellPosition%, l_yCellPosition%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_layer = p_layer
    l_xCellPosition = (jm_getXP_0(l_layer) + jm_getWidth_0(l_layer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yCellPosition = (jm_getYP_0(l_layer) + jm_getHeight_0(l_layer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getCellPositionAtXYNoThrow_2__hII(jr_aget(l_geographicMapInterfaceArray, 0), l_xCellPosition, l_yCellPosition)
    Return 0
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__m_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6__pAAOOII%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_velocityProperties%, p_layer%, p_x%, p_y%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_velocityProperties%
    Local l_layer%, l_x%, l_y%, l_geographicMapCellPosition%, l_topLeftGeographicMapCellPosition%
    Local l_topRightGeographicMapCellPosition%, l_bottomLeftGeographicMapCellPosition%, l_bottomRightGeographicMapCellPosition%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_velocityProperties = p_velocityProperties
    l_layer = p_layer
    l_x = p_x
    l_y = p_y
    l_geographicMapCellPosition = SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
    l_topLeftGeographicMapCellPosition = jm_getPositionTopLeft_4__hAOII(this, l_geographicMapInterfaceArray, l_layer, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPosition = jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5__hAAOOO(this, l_geographicMapInterfaceArray, l_geographicMapCellTypeArray, l_topLeftGeographicMapCellPosition, l_velocityProperties, l_layer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_geographicMapCellPosition = SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        Return SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
    EndIf
    l_topRightGeographicMapCellPosition = jm_getPositionTopRight_4__hAOII(this, l_geographicMapInterfaceArray, l_layer, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPosition = jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5__hAAOOO(this, l_geographicMapInterfaceArray, l_geographicMapCellTypeArray, l_topRightGeographicMapCellPosition, l_velocityProperties, l_layer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_geographicMapCellPosition = SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        Return SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
    EndIf
    l_bottomLeftGeographicMapCellPosition = jm_getPositionBottomLeft_4__hAOII(this, l_geographicMapInterfaceArray, l_layer, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPosition = jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5__hAAOOO(this, l_geographicMapInterfaceArray, l_geographicMapCellTypeArray, l_bottomLeftGeographicMapCellPosition, l_velocityProperties, l_layer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_geographicMapCellPosition = SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        Return SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
    EndIf
    l_bottomRightGeographicMapCellPosition = jm_getPositionBottomRight_4__hAOII(this, l_geographicMapInterfaceArray, l_layer, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPosition = jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5__hAAOOO(this, l_geographicMapInterfaceArray, l_geographicMapCellTypeArray, l_bottomRightGeographicMapCellPosition, l_velocityProperties, l_layer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_geographicMapCellPosition = SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
    Else
    EndIf
    Return l_geographicMapCellPosition
    Return 0
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__m_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5__pAAOOO%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_geographicMapCellPosition%, p_velocityProperties%, p_layer%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_geographicMapCellPosition%
    Local l_velocityProperties%, l_layer%, l_possibleStepGeographicMapCellPosition%, l_tiledLayer%
    Local jt_0%, jt_1%, jt_2%, l_hasSolidBlock%, l_hasOffMap%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_velocityProperties = p_velocityProperties
    l_layer = p_layer
    If (l_geographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        l_possibleStepGeographicMapCellPosition = l_geographicMapCellPosition
        l_tiledLayer = jm_getAllBinaryTiledLayer_0(jr_aget(l_geographicMapInterfaceArray, 0))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jt_0 = (jm_getColumn_0(l_possibleStepGeographicMapCellPosition) > 0)
        If jt_0 Then
            jt_0 = (jm_getRow_0(l_possibleStepGeographicMapCellPosition) > 0)
        EndIf
        jt_1 = jt_0
        If jt_1 Then
            jt_1 = (jm_getColumn_0(l_possibleStepGeographicMapCellPosition) < jm_getColumns_0(l_tiledLayer))
        EndIf
        jt_2 = jt_1
        If jt_2 Then
            jt_2 = (jm_getRow_0(l_possibleStepGeographicMapCellPosition) < jm_getRows_0(l_tiledLayer))
        EndIf
        If jt_2 Then
            jm_getCellTypeAt_3__hAAO(GeographicMapTopViewGameLayerBehavior2__uget_geographicMapBehavior(this), l_geographicMapInterfaceArray, l_geographicMapCellTypeArray, l_possibleStepGeographicMapCellPosition)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_hasSolidBlock = jm_hasSolidBlock_2__hAA(this, l_geographicMapInterfaceArray, l_geographicMapCellTypeArray)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_hasOffMap = jm_isOffMap_2__hAA(this, l_geographicMapInterfaceArray, l_geographicMapCellTypeArray)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If ((l_hasSolidBlock <> 0) Or (l_hasOffMap <> 0)) Then
                GeographicMapTopViewGameLayerBehavior2__uset_previousGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
                Return SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
            Else
                GeographicMapTopViewGameLayerBehavior2__uset_previousGeographicMapCellPosition(this, l_possibleStepGeographicMapCellPosition)
                Return l_possibleStepGeographicMapCellPosition
            EndIf
        EndIf
    Else
    EndIf
    GeographicMapTopViewGameLayerBehavior2__uset_previousGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    Return SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
    Return 0
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__m_moveAndLand_7__pAAOOOII%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_geographicMapCellPosition%, p_velocityProperties%, p_layer%, p_x%, p_y%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_geographicMapCellPosition%
    Local l_velocityProperties%, l_layer%, l_x%, l_y%, l_topViewCharacterInterface%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_velocityProperties = p_velocityProperties
    l_layer = p_layer
    l_x = p_x
    l_y = p_y
    If (l_geographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        l_topViewCharacterInterface = (l_layer)
        jm_terrainMove_4__hAAII(l_topViewCharacterInterface, l_geographicMapInterfaceArray, l_geographicMapCellTypeArray, l_x, l_y)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__m_move_6__pAAOOII%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_velocityProperties%, p_layer%, p_x%, p_y%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_velocityProperties%
    Local l_layer%, l_x%, l_y%, l_geographicMapCellPosition%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_velocityProperties = p_velocityProperties
    l_layer = p_layer
    l_x = p_x
    l_y = p_y
    l_geographicMapCellPosition = jm_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6__hAAOOII(this, l_geographicMapInterfaceArray, l_geographicMapCellTypeArray, l_velocityProperties, l_layer, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_moveAndLand_7__hAAOOOII(this, l_geographicMapInterfaceArray, l_geographicMapCellTypeArray, l_geographicMapCellPosition, l_velocityProperties, l_layer, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_geographicMapCellPosition = SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__m_left_4__pAAOO%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_velocityProperties%, p_layer%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_velocityProperties%
    Local l_layer%, l_geographicMapCellPosition%, l_possibleStepGeographicMapCellPosition%, l_hasSolidBlock%
    Local l_topViewCharacterInterface%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_velocityProperties = p_velocityProperties
    l_layer = p_layer
    l_geographicMapCellPosition = jm_getLeftPosition_2__hAO(this, l_geographicMapInterfaceArray, l_layer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_geographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        l_possibleStepGeographicMapCellPosition = jm_getAt_2__hII(jm_getGeographicMapCellPositionFactory_0(jr_aget(l_geographicMapInterfaceArray, 0)), jm_getColumn_0(l_geographicMapCellPosition), (jm_getRow_0(l_geographicMapCellPosition) - 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_getCellTypeAt_3__hAAO(GeographicMapTopViewGameLayerBehavior2__uget_geographicMapBehavior(this), l_geographicMapInterfaceArray, l_geographicMapCellTypeArray, l_possibleStepGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_hasSolidBlock = jm_hasSolidBlock_2__hAA(this, l_geographicMapInterfaceArray, l_geographicMapCellTypeArray)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_hasSolidBlock <> 0) Then
            If (GeographicMapTopViewGameLayerBehavior2__uget_autoStepBlocks(this) <> 0) Then
                l_topViewCharacterInterface = (l_layer)
                jm_leftp_0(l_topViewCharacterInterface)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                jm_setint_1__hI(jm_getVelocityXBasicDecimalP_0(l_velocityProperties), 0)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            l_topViewCharacterInterface = (l_layer)
            jm_leftp_0(l_topViewCharacterInterface)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapTopViewGameLayerBehavior2__m_right_4__pAAOO%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_velocityProperties%, p_layer%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_velocityProperties%
    Local l_layer%, l_geographicMapCellPosition%, l_possibleStepGeographicMapCellPosition%, l_hasSolidBlock%
    Local l_topViewCharacterInterface%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_velocityProperties = p_velocityProperties
    l_layer = p_layer
    l_geographicMapCellPosition = jm_getRightPosition_2__hAO(this, l_geographicMapInterfaceArray, l_layer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_geographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        l_possibleStepGeographicMapCellPosition = jm_getAt_2__hII(jm_getGeographicMapCellPositionFactory_0(jr_aget(l_geographicMapInterfaceArray, 0)), jm_getColumn_0(l_geographicMapCellPosition), (jm_getRow_0(l_geographicMapCellPosition) - 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_getCellTypeAt_3__hAAO(GeographicMapTopViewGameLayerBehavior2__uget_geographicMapBehavior(this), l_geographicMapInterfaceArray, l_geographicMapCellTypeArray, l_possibleStepGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_hasSolidBlock = jm_hasSolidBlock_2__hAA(this, l_geographicMapInterfaceArray, l_geographicMapCellTypeArray)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_hasSolidBlock <> 0) Then
            If (GeographicMapTopViewGameLayerBehavior2__uget_autoStepBlocks(this) <> 0) Then
                l_topViewCharacterInterface = (l_layer)
                jm_rightp_0(l_topViewCharacterInterface)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                jm_setint_1__hI(jm_getVelocityXBasicDecimalP_0(l_velocityProperties), 0)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            l_topViewCharacterInterface = (l_layer)
            jm_rightp_0(l_topViewCharacterInterface)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function

