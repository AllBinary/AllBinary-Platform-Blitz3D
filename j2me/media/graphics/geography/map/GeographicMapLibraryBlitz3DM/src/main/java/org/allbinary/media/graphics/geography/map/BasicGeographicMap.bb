; jpackage org.allbinary.media.graphics.geography.map
; jclass BasicGeographicMap extends SimpleGeographicMap implements GeographicMapInterface
; jfield BasicGeographicMap mathUtil geographicMapCellPositionFactory geographicMapCellPositionFactoryInterface geographicMapCellTypeFactory
Global BasicGeographicMap__sinit% = 0
Global BasicGeographicMap__sv_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY% = 0
Function BasicGeographicMap__sget_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY%()
    BasicGeographicMap__clinit()
    Return BasicGeographicMap__sv_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY
    Return 0
End Function
Function BasicGeographicMap__sset_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY%(v%)
    BasicGeographicMap__clinit()
    BasicGeographicMap__sv_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY = v
    Return v
    Return 0
End Function
Function BasicGeographicMap__clinit%()
    If (BasicGeographicMap__sinit <> 0) Then
        Return 0
    EndIf
    BasicGeographicMap__sinit = 1
    SimpleGeographicMap__clinit()
    BasicGeographicMap__sv_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY = jr_newArray(0)
    Return 0
    Return 0
End Function
Function BasicGeographicMap__initFields%(this%)
    BasicGeographicMap__uset_mathUtil(this, MathUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGeographicMap__init_9%(this%, p_id%, p_name%, p_cellTypeIdToGeographicMapCellType%, p_tiledLayer%, p_foregroundBasicColor%, p_backgroundBasicColor%, p_geographicMapCellPositionFactoryInterface%, p_geographicMapCellPositionBaseFactory%, p_geographicMapCellTypeFactory%)
    Local l_id%, l_name%, l_cellTypeIdToGeographicMapCellType%, l_tiledLayer%, l_foregroundBasicColor%
    Local l_backgroundBasicColor%, l_geographicMapCellPositionFactoryInterface%, l_geographicMapCellPositionBaseFactory%
    Local l_geographicMapCellTypeFactory%
    l_id = p_id
    l_name = p_name
    l_cellTypeIdToGeographicMapCellType = p_cellTypeIdToGeographicMapCellType
    l_tiledLayer = p_tiledLayer
    l_foregroundBasicColor = p_foregroundBasicColor
    l_backgroundBasicColor = p_backgroundBasicColor
    l_geographicMapCellPositionFactoryInterface = p_geographicMapCellPositionFactoryInterface
    l_geographicMapCellPositionBaseFactory = p_geographicMapCellPositionBaseFactory
    l_geographicMapCellTypeFactory = p_geographicMapCellTypeFactory
    SimpleGeographicMap__init_6(this, l_id, l_name, l_cellTypeIdToGeographicMapCellType, l_tiledLayer, l_foregroundBasicColor, l_backgroundBasicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGeographicMap__initFields(this)
    BasicGeographicMap__uset_geographicMapCellPositionFactoryInterface(this, l_geographicMapCellPositionFactoryInterface)
    BasicGeographicMap__uset_geographicMapCellPositionFactory(this, jm_getInstance_1__hO(l_geographicMapCellPositionBaseFactory, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGeographicMap__uset_geographicMapCellTypeFactory(this, l_geographicMapCellTypeFactory)
    Return 0
    Return 0
End Function
Function BasicGeographicMap__new_9%(p_id%, p_name%, p_cellTypeIdToGeographicMapCellType%, p_tiledLayer%, p_foregroundBasicColor%, p_backgroundBasicColor%, p_geographicMapCellPositionFactoryInterface%, p_geographicMapCellPositionBaseFactory%, p_geographicMapCellTypeFactory%)
    Local this%
    BasicGeographicMap__clinit()
    this = jnew(jcid_BasicGeographicMap, jsize_BasicGeographicMap)
    BasicGeographicMap__init_9(this, p_id, p_name, p_cellTypeIdToGeographicMapCellType, p_tiledLayer, p_foregroundBasicColor, p_backgroundBasicColor, p_geographicMapCellPositionFactoryInterface, p_geographicMapCellPositionBaseFactory, p_geographicMapCellTypeFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGeographicMap__m_getCellPosition_2__pIO%(this%, p_direction%, p_oldGeographicMapCellPosition%)
    Local l_direction%, l_oldGeographicMapCellPosition%, jcont_N69613%, jswitch_N69613%
    l_direction = p_direction
    l_oldGeographicMapCellPosition = p_oldGeographicMapCellPosition
    jcont_N69613 = 0
    Repeat
        jswitch_N69613 = l_direction
        If (jswitch_N69613 = 0) Then
            Return jm_getAt_2__hII(BasicGeographicMap__uget_geographicMapCellPositionFactory(this), (jm_getColumn_0(l_oldGeographicMapCellPosition) - 1), jm_getRow_0(l_oldGeographicMapCellPosition))
        ElseIf (jswitch_N69613 = 1) Then
            Return jm_getAt_2__hII(BasicGeographicMap__uget_geographicMapCellPositionFactory(this), (jm_getColumn_0(l_oldGeographicMapCellPosition) + 1), jm_getRow_0(l_oldGeographicMapCellPosition))
        ElseIf (jswitch_N69613 = 2) Then
            Return jm_getAt_2__hII(BasicGeographicMap__uget_geographicMapCellPositionFactory(this), jm_getColumn_0(l_oldGeographicMapCellPosition), (jm_getRow_0(l_oldGeographicMapCellPosition) - 1))
        ElseIf (jswitch_N69613 = 3) Then
            Return jm_getAt_2__hII(BasicGeographicMap__uget_geographicMapCellPositionFactory(this), jm_getColumn_0(l_oldGeographicMapCellPosition), (jm_getRow_0(l_oldGeographicMapCellPosition) + 1))
        Else
            jthrow(Exception__new_1(jr_str(jls_b83ace21dccb5ad1)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_getCellPositionNoThrow_2__pIO%(this%, p_direction%, p_oldGeographicMapCellPosition%)
    Local l_direction%, l_oldGeographicMapCellPosition%, jcont_N70084%, jswitch_N70084%
    l_direction = p_direction
    l_oldGeographicMapCellPosition = p_oldGeographicMapCellPosition
    jcont_N70084 = 0
    Repeat
        jswitch_N70084 = l_direction
        If (jswitch_N70084 = 0) Then
            If ((jm_getColumn_0(l_oldGeographicMapCellPosition) - 1) >= 0) Then
                Return jm_getAt_2__hII(BasicGeographicMap__uget_geographicMapCellPositionFactory(this), (jm_getColumn_0(l_oldGeographicMapCellPosition) - 1), jm_getRow_0(l_oldGeographicMapCellPosition))
            Else
                Return SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
            EndIf
        ElseIf (jswitch_N70084 = 1) Then
            If ((jm_getColumn_0(l_oldGeographicMapCellPosition) + 1) < jm_getColumns_0(jm_getAllBinaryTiledLayer_0(this))) Then
                Return jm_getAt_2__hII(BasicGeographicMap__uget_geographicMapCellPositionFactory(this), (jm_getColumn_0(l_oldGeographicMapCellPosition) + 1), jm_getRow_0(l_oldGeographicMapCellPosition))
            Else
                Return SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
            EndIf
        ElseIf (jswitch_N70084 = 2) Then
            If ((jm_getRow_0(l_oldGeographicMapCellPosition) - 1) >= 0) Then
                Return jm_getAt_2__hII(BasicGeographicMap__uget_geographicMapCellPositionFactory(this), jm_getColumn_0(l_oldGeographicMapCellPosition), (jm_getRow_0(l_oldGeographicMapCellPosition) - 1))
            Else
                Return SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
            EndIf
        ElseIf (jswitch_N70084 = 3) Then
            If ((jm_getRow_0(l_oldGeographicMapCellPosition) + 1) < jm_getRows_0(jm_getAllBinaryTiledLayer_0(this))) Then
                Return jm_getAt_2__hII(BasicGeographicMap__uget_geographicMapCellPositionFactory(this), jm_getColumn_0(l_oldGeographicMapCellPosition), (jm_getRow_0(l_oldGeographicMapCellPosition) + 1))
            Else
                Return SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
            EndIf
        Else
            Return SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
        EndIf
        Exit
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_isOfFourDirections_2__pOO%(this%, p_oldGeographicMapCellPosition%, p_newGeographicMapCellPosition%)
    Local l_oldGeographicMapCellPosition%, l_newGeographicMapCellPosition%, l_index%, jfirst_N70866%
    l_oldGeographicMapCellPosition = p_oldGeographicMapCellPosition
    l_newGeographicMapCellPosition = p_newGeographicMapCellPosition
    l_index = 0
    jfirst_N70866 = 1
    Repeat
        If (Not jfirst_N70866) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70866 = 0
        If (Not (l_index < 4)) Then
            Exit
        EndIf
        If (l_newGeographicMapCellPosition = jm_getCellPositionNoThrow_2__hIO__xint_GeographicMapCellPosition(this, l_index, l_oldGeographicMapCellPosition)) Then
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
Function BasicGeographicMap__m_getCellPositionAtXY_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%, l_allBinaryTiledLayer%, l_i_column%, l_i_row%
    l_x = p_x
    l_y = p_y
    l_allBinaryTiledLayer = jm_getAllBinaryTiledLayer_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i_column = jm_abs_1__hI(BasicGeographicMap__uget_mathUtil(this), jidiv(l_x, jm_getCellHeight_0(l_allBinaryTiledLayer)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i_row = jm_abs_1__hI(BasicGeographicMap__uget_mathUtil(this), jidiv(l_y, jm_getCellWidth_0(l_allBinaryTiledLayer)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getAt_2__hII(BasicGeographicMap__uget_geographicMapCellPositionFactory(this), l_i_column, l_i_row)
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_getCellPositionAtXYNoThrow_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%, l_allBinaryTiledLayer%, l_i_column%, l_i_row%, jt_0%, jt_1%, l_e%
    l_x = p_x
    l_y = p_y
    l_allBinaryTiledLayer = jm_getAllBinaryTiledLayer_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i_column = jm_abs_1__hI(BasicGeographicMap__uget_mathUtil(this), jidiv(l_x, jm_getCellHeight_0(l_allBinaryTiledLayer)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i_row = jm_abs_1__hI(BasicGeographicMap__uget_mathUtil(this), jidiv(l_y, jm_getCellWidth_0(l_allBinaryTiledLayer)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_getColumns_0(l_allBinaryTiledLayer) > l_i_column)
    If jt_0 Then
        jt_0 = (jm_getRows_0(l_allBinaryTiledLayer) > l_i_row)
    EndIf
    If jt_0 Then
        Repeat
            Return jm_getAt_2__hII(BasicGeographicMap__uget_geographicMapCellPositionFactory(this), l_i_column, l_i_row)
            Exit
        Forever
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            Return SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
        EndIf
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        Return SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()
    EndIf
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_isOnMap_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%, l_allBinaryTiledLayer%, l_i_column%, l_i_row%, jt_0%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_allBinaryTiledLayer = jm_getAllBinaryTiledLayer_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i_column = jm_getColumn_0(l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i_row = jm_getRow_0(l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_getColumns_0(l_allBinaryTiledLayer) > l_i_column)
    If jt_0 Then
        jt_0 = (jm_getRows_0(l_allBinaryTiledLayer) > l_i_row)
    EndIf
    If jt_0 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_getCellPositionAtNoThrow_5__pIIIIO%(this%, p_x%, p_y%, p_x2%, p_y2%, p_geographicMapCellPositionList%)
    Local l_x%, l_y%, l_x2%, l_y2%, l_geographicMapCellPositionList%, l_allBinaryTiledLayer%
    Local l_i_columnMin%, l_i_rowMin%, l_i_columnMax%, l_i_rowMax%, l_columnIndex%, jfirst_N72639%
    Local l_rowIndex%, jfirst_N72647%, jt_0%
    l_x = p_x
    l_y = p_y
    l_x2 = p_x2
    l_y2 = p_y2
    l_geographicMapCellPositionList = p_geographicMapCellPositionList
    jm_clear_0(l_geographicMapCellPositionList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allBinaryTiledLayer = jm_getAllBinaryTiledLayer_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i_columnMin = jm_abs_1__hI(BasicGeographicMap__uget_mathUtil(this), jidiv(l_x, jm_getCellHeight_0(l_allBinaryTiledLayer)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i_rowMin = jm_abs_1__hI(BasicGeographicMap__uget_mathUtil(this), jidiv(l_y, jm_getCellWidth_0(l_allBinaryTiledLayer)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i_columnMax = (jm_abs_1__hI(BasicGeographicMap__uget_mathUtil(this), jidiv(l_x2, jm_getCellHeight_0(l_allBinaryTiledLayer))) + 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i_rowMax = (jm_abs_1__hI(BasicGeographicMap__uget_mathUtil(this), jidiv(l_y2, jm_getCellWidth_0(l_allBinaryTiledLayer))) + 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_columnIndex = l_i_columnMin
    jfirst_N72639 = 1
    Repeat
        If (Not jfirst_N72639) Then
            l_columnIndex = (l_columnIndex + 1)
        EndIf
        jfirst_N72639 = 0
        If (Not (l_columnIndex < l_i_columnMax)) Then
            Exit
        EndIf
        l_rowIndex = l_i_rowMin
        jfirst_N72647 = 1
        Repeat
            If (Not jfirst_N72647) Then
                l_rowIndex = (l_rowIndex + 1)
            EndIf
            jfirst_N72647 = 0
            If (Not (l_rowIndex < l_i_rowMax)) Then
                Exit
            EndIf
            jt_0 = (jm_getColumns_0(l_allBinaryTiledLayer) > l_columnIndex)
            If jt_0 Then
                jt_0 = (jm_getRows_0(l_allBinaryTiledLayer) > l_rowIndex)
            EndIf
            If jt_0 Then
                jm_add_1__hU(l_geographicMapCellPositionList, jm_getAt_2__hII(BasicGeographicMap__uget_geographicMapCellPositionFactory(this), l_columnIndex, l_rowIndex))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_geographicMapCellPositionList
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_getCellPositionsAt_3__pOAA%(this%, p_layer%, p_currentCellPositionArray%, p_cellPositionArray%)
    Local l_layer%, l_currentCellPositionArray%, l_cellPositionArray%, l_hasChanged%, l_size%
    Local l_size2%, l_xPortion%, l_yPortion%, l_index%, jfirst_N73361%, l_index2%, jfirst_N73369%
    Local l_x%, l_y%
    l_layer = p_layer
    l_currentCellPositionArray = p_currentCellPositionArray
    l_cellPositionArray = p_cellPositionArray
    l_hasChanged = 0
    l_size = jr_alen(l_cellPositionArray)
    l_size2 = jr_alen(jr_aget(l_cellPositionArray, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xPortion = jidiv(jm_getXP_0(l_layer), ((l_size - 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yPortion = jidiv(jm_getYP_0(l_layer), ((l_size - 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N73361 = 1
    Repeat
        If (Not jfirst_N73361) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73361 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N73369 = 1
        Repeat
            If (Not jfirst_N73369) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N73369 = 0
            If (Not (l_index2 < l_size2)) Then
                Exit
            EndIf
            l_x = (l_xPortion * l_index)
            l_y = (l_yPortion * l_index)
            jr_aset(jr_aget(l_cellPositionArray, l_index), l_index2, jm_getCellPositionAtXY_2__hII(this, l_x, l_y))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jr_aget(jr_aget(l_currentCellPositionArray, l_index), l_index2) <> jr_aget(jr_aget(l_cellPositionArray, l_index), l_index2)) Then
                l_hasChanged = 1
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hasChanged
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_getCellTypeAtXY_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%, l_cellPosition%
    l_x = p_x
    l_y = p_y
    l_cellPosition = jm_getCellPositionAtXY_2__hII(this, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getCellTypeAt_1__hO__xGeographicMapCellPosition(this, l_cellPosition)
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_getGeographicMapCellPositionFactory_0%(this%)
    Return BasicGeographicMap__uget_geographicMapCellPositionFactory(this)
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_getGeographicMapCellPositionFactoryInterface_0%(this%)
    Return BasicGeographicMap__uget_geographicMapCellPositionFactoryInterface(this)
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_getGeographicMapCellTypeFactory_0%(this%)
    Return BasicGeographicMap__uget_geographicMapCellTypeFactory(this)
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_getId_0%(this%)
    Return SimpleGeographicMap__m_getId_0(this)
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_getName_0%(this%)
    Return SimpleGeographicMap__m_getName_0(this)
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_reset_0%(this%)
    SimpleGeographicMap__m_reset_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_getAllBinaryTiledLayer_0%(this%)
    Return SimpleGeographicMap__m_getAllBinaryTiledLayer_0(this)
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_getCellTypeFromMapCellTypeInt_1__pI%(this%, p_cellTypeId%)
    Local l_cellTypeId%
    l_cellTypeId = p_cellTypeId
    Return SimpleGeographicMap__m_getCellTypeFromMapCellTypeInt_1__hI(this, l_cellTypeId)
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_getCellTypeAt_1__pO%(this%, p_cellPosition%)
    Local l_cellPosition%
    l_cellPosition = p_cellPosition
    Return SimpleGeographicMap__m_getCellTypeAt_1__hO__xGeographicMapCellPosition(this, l_cellPosition)
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_getForegroundBasicColor_0%(this%)
    Return SimpleGeographicMap__m_getForegroundBasicColor_0(this)
    Return 0
    Return 0
End Function
Function BasicGeographicMap__m_getBackgroundBasicColor_0%(this%)
    Return SimpleGeographicMap__m_getBackgroundBasicColor_0(this)
    Return 0
    Return 0
End Function
; jstr jls_b83ace21dccb5ad1 "Only Four Directions"

