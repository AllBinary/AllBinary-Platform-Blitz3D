; jpackage org.allbinary.game.behavior.topview
; jclass GeographicMapTopViewLayerBehavior extends TopViewGameLayerBehavior
Global GeographicMapTopViewLayerBehavior__sinit% = 0
Function GeographicMapTopViewLayerBehavior__clinit%()
    If (GeographicMapTopViewLayerBehavior__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapTopViewLayerBehavior__sinit = 1
    TopViewGameLayerBehavior__clinit()
    Return 0
    Return 0
End Function
Function GeographicMapTopViewLayerBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function GeographicMapTopViewLayerBehavior__init_1%(this%, p_maxGravityActionIndex%)
    Local l_maxGravityActionIndex%
    l_maxGravityActionIndex = p_maxGravityActionIndex
    TopViewGameLayerBehavior__init_1(this, l_maxGravityActionIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapTopViewLayerBehavior__initFields(this)
    Return 0
    Return 0
End Function
Function GeographicMapTopViewLayerBehavior__new_1%(p_maxGravityActionIndex%)
    Local this%
    GeographicMapTopViewLayerBehavior__clinit()
    this = jnew(jcid_GeographicMapTopViewLayerBehavior, jsize_GeographicMapTopViewLayerBehavior)
    GeographicMapTopViewLayerBehavior__init_1(this, p_maxGravityActionIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapTopViewLayerBehavior__m_getGeographicMapCellPositionIfNotSolidBlockOrOffMapLocation_6__pAAOOII%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_velocityProperties%, p_layer%, p_x%, p_y%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_velocityProperties%
    Local l_layer%, l_x%, l_y%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_velocityProperties = p_velocityProperties
    l_layer = p_layer
    l_x = p_x
    l_y = p_y
    Return SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
    Return 0
    Return 0
End Function
Function GeographicMapTopViewLayerBehavior__m_getGeographicMapCellPositionIfNotSolidBlockOrOffMap_5__pAAOOO%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_geographicMapCellPosition%, p_velocityProperties%, p_layer%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_geographicMapCellPosition%
    Local l_velocityProperties%, l_layer%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_velocityProperties = p_velocityProperties
    l_layer = p_layer
    Return SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
    Return 0
    Return 0
End Function
Function GeographicMapTopViewLayerBehavior__m_getGeographicMapCellPositionFromListIfNotSolidBlockOrOffMap_5__pAAOOO%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_geographicMapCellPositionList%, p_velocityProperties%, p_layer%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_geographicMapCellPositionList%
    Local l_velocityProperties%, l_layer%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_geographicMapCellPositionList = p_geographicMapCellPositionList
    l_velocityProperties = p_velocityProperties
    l_layer = p_layer
    Return SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
    Return 0
    Return 0
End Function
Function GeographicMapTopViewLayerBehavior__m_gravity_4__pOAAO%(this%, p_velocityProperties%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_geographicMapCellPosition%)
    Local l_velocityProperties%, l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%
    Local l_geographicMapCellPosition%
    l_velocityProperties = p_velocityProperties
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_geographicMapCellPosition = p_geographicMapCellPosition
    Return 0
    Return 0
End Function
Function GeographicMapTopViewLayerBehavior__m_left_4__pAAOO%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_velocityProperties%, p_layer%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_velocityProperties%
    Local l_layer%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_velocityProperties = p_velocityProperties
    l_layer = p_layer
    Return 0
    Return 0
End Function
Function GeographicMapTopViewLayerBehavior__m_move_6__pAAOOII%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_velocityProperties%, p_layer%, p_x%, p_y%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_velocityProperties%
    Local l_layer%, l_x%, l_y%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_velocityProperties = p_velocityProperties
    l_layer = p_layer
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
    Return 0
End Function
Function GeographicMapTopViewLayerBehavior__m_moveAndLand_7__pAAOOOII%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_geographicMapCellPosition%, p_velocityProperties%, p_layer%, p_x%, p_y%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_geographicMapCellPosition%
    Local l_velocityProperties%, l_layer%, l_x%, l_y%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_velocityProperties = p_velocityProperties
    l_layer = p_layer
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function
Function GeographicMapTopViewLayerBehavior__m_right_4__pAAOO%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_velocityProperties%, p_layer%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_velocityProperties%
    Local l_layer%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_velocityProperties = p_velocityProperties
    l_layer = p_layer
    Return 0
    Return 0
End Function
Function GeographicMapTopViewLayerBehavior__m_hasSolidBlock_2__pAA%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_size%, l_basicTopViewGeographicMapCellTypeFactory%
    Local l_index%, jfirst_N72557%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_size = jr_alen(l_geographicMapInterfaceArray)
    l_basicTopViewGeographicMapCellTypeFactory = 0
    l_index = 0
    jfirst_N72557 = 1
    Repeat
        If (Not jfirst_N72557) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72557 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_basicTopViewGeographicMapCellTypeFactory = jm_getGeographicMapCellTypeFactory_0(jr_aget(l_geographicMapInterfaceArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isType_1__hO(jgetf_BLOCK_CELL_TYPE(l_basicTopViewGeographicMapCellTypeFactory), jr_aget(l_geographicMapCellTypeArray, l_index)) <> 0) Then
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function GeographicMapTopViewLayerBehavior__m_isOffMap_2__pAA%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_size%, l_basicTopViewGeographicMapCellTypeFactory%
    Local l_index%, jfirst_N72922%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_size = jr_alen(l_geographicMapInterfaceArray)
    l_basicTopViewGeographicMapCellTypeFactory = 0
    l_index = 0
    jfirst_N72922 = 1
    Repeat
        If (Not jfirst_N72922) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72922 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_basicTopViewGeographicMapCellTypeFactory = jm_getGeographicMapCellTypeFactory_0(jr_aget(l_geographicMapInterfaceArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isType_1__hO(jgetf_OFF_MAP_CELL_TYPE(l_basicTopViewGeographicMapCellTypeFactory), jr_aget(l_geographicMapCellTypeArray, l_index)) <> 0) Then
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function

