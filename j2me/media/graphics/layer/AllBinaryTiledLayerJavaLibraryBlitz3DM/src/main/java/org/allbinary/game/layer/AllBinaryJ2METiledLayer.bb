; jpackage org.allbinary.game.layer
; jclass AllBinaryJ2METiledLayer extends AllBinaryTiledLayer
; jfield AllBinaryJ2METiledLayer tiledLayerP debugColor font2
Global AllBinaryJ2METiledLayer__sinit% = 0
Function AllBinaryJ2METiledLayer__clinit%()
    If (AllBinaryJ2METiledLayer__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2METiledLayer__sinit = 1
    AllBinaryTiledLayer__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryJ2METiledLayer__initFields%(this%)
    AllBinaryJ2METiledLayer__uset_font2(this, Font__s_getFont_3__hIII(Font__sget_FACE_SYSTEM(), Font__sget_STYLE_PLAIN(), 4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2METiledLayer__init_4%(this%, p_dataId%, p_tiledLayer%, p_mapTwoDArray%, p_debugColor%)
    Local l_dataId%, l_tiledLayer%, l_mapTwoDArray%, l_debugColor%
    l_dataId = p_dataId
    l_tiledLayer = p_tiledLayer
    l_mapTwoDArray = p_mapTwoDArray
    l_debugColor = p_debugColor
    AllBinaryTiledLayer__init_5(this, l_dataId, jm_getWidth_0(l_tiledLayer), jm_getHeight_0(l_tiledLayer), jm_getCellWidth_0(l_tiledLayer), jm_getCellHeight_0(l_tiledLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2METiledLayer__initFields(this)
    AllBinaryJ2METiledLayer__uset_tiledLayerP(this, l_tiledLayer)
    AllBinaryJ2METiledLayer__uset_debugColor(this, l_debugColor)
    jm_setCells_1__hA(this, l_mapTwoDArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2METiledLayer__new_4%(p_dataId%, p_tiledLayer%, p_mapTwoDArray%, p_debugColor%)
    Local this%
    AllBinaryJ2METiledLayer__clinit()
    this = jnew(jcid_AllBinaryJ2METiledLayer, jsize_AllBinaryJ2METiledLayer)
    AllBinaryJ2METiledLayer__init_4(this, p_dataId, p_tiledLayer, p_mapTwoDArray, p_debugColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryJ2METiledLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(AllBinaryJ2METiledLayer__uget_tiledLayerP(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2METiledLayer__m_paintDebug_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%, l_x%, l_y%, l_firstColumn%, l_firstRow%, l_totalColumns%, l_totalRows%
    Local l_x0%, l_tile%, l_tileHeight%, l_tileWidth%, l_commonSeps%, l_stringMaker%, l_rowIndex%
    Local jfirst_N70553%, l_columnIndex%, jfirst_N70586%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFont_1__hO(l_graphics, AllBinaryJ2METiledLayer__uget_font2(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hI(l_graphics, AllBinaryJ2METiledLayer__uget_debugColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_x = jm_getX_0(AllBinaryJ2METiledLayer__uget_tiledLayerP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jm_getY_0(AllBinaryJ2METiledLayer__uget_tiledLayerP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_firstColumn = 0
    l_firstRow = 0
    l_totalColumns = jm_getColumns_0(AllBinaryJ2METiledLayer__uget_tiledLayerP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalRows = jm_getRows_0(AllBinaryJ2METiledLayer__uget_tiledLayerP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_x0 = l_x
    l_tile = 0
    l_tileHeight = jm_getCellHeight_0(AllBinaryJ2METiledLayer__uget_tiledLayerP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tileWidth = jm_getCellWidth_0(AllBinaryJ2METiledLayer__uget_tiledLayerP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rowIndex = l_firstRow
    jfirst_N70553 = 1
    Repeat
        If (Not jfirst_N70553) Then
            l_rowIndex = (l_rowIndex + 1)
            l_y = (l_y + l_tileHeight)
        EndIf
        jfirst_N70553 = 0
        If (Not (l_rowIndex < l_totalRows)) Then
            Exit
        EndIf
        l_x = l_x0
        l_columnIndex = l_firstColumn
        jfirst_N70586 = 1
        Repeat
            If (Not jfirst_N70586) Then
                l_columnIndex = (l_columnIndex + 1)
                l_x = (l_x + l_tileWidth)
            EndIf
            jfirst_N70586 = 0
            If (Not (l_columnIndex < l_totalColumns)) Then
                Exit
            EndIf
            l_tile = jm_getCell_2__hII(AllBinaryJ2METiledLayer__uget_tiledLayerP(this), l_columnIndex, l_rowIndex)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_tile < 0) Then
                l_tile = jm_getAnimatedTile_1__hI(AllBinaryJ2METiledLayer__uget_tiledLayerP(this), l_tile)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (l_tile = 0) Then
                Goto jlbl_0
            EndIf
            l_tile = (l_tile - 1)
            jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_drawString_4__hSIII(l_graphics, jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(l_stringMaker, l_columnIndex), jgetf_COMMA(l_commonSeps)), l_rowIndex), jgetf_COLON(l_commonSeps)), l_tile)), (l_x + 5), (l_y + 10), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            .jlbl_0
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFont_1__hO__xFont(l_graphics, l_font)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2METiledLayer__m_moveDXY_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    jm_move_2__hII(AllBinaryJ2METiledLayer__uget_tiledLayerP(this), l_dx, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryTiledLayer__m_moveDXY_2__hII(this, (0 - l_dx), (0 - l_dy))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2METiledLayer__m_setPosition_3__pIII%(this%, p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%
    l_x = p_x
    l_y = p_y
    l_z = p_z
    jm_setPosition_2__hII(AllBinaryJ2METiledLayer__uget_tiledLayerP(this), l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryTiledLayer__m_setPosition_3__hIII(this, (0 - l_x), (0 - l_y), l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2METiledLayer__m_getTiledLayer_0%(this%)
    Return AllBinaryJ2METiledLayer__uget_tiledLayerP(this)
    Return 0
    Return 0
End Function
Function AllBinaryJ2METiledLayer__m_getCellWidth_0%(this%)
    Return jm_getCellWidth_0(AllBinaryJ2METiledLayer__uget_tiledLayerP(this))
    Return 0
    Return 0
End Function
Function AllBinaryJ2METiledLayer__m_getCellHeight_0%(this%)
    Return jm_getCellHeight_0(AllBinaryJ2METiledLayer__uget_tiledLayerP(this))
    Return 0
    Return 0
End Function
Function AllBinaryJ2METiledLayer__m_getCell_2__pII%(this%, p_col%, p_row%)
    Local l_col%, l_row%
    l_col = p_col
    l_row = p_row
    Return jm_getCell_2__hII(AllBinaryJ2METiledLayer__uget_tiledLayerP(this), l_col, l_row)
    Return 0
    Return 0
End Function
Function AllBinaryJ2METiledLayer__m_getColumns_0%(this%)
    Return jm_getColumns_0(AllBinaryJ2METiledLayer__uget_tiledLayerP(this))
    Return 0
    Return 0
End Function
Function AllBinaryJ2METiledLayer__m_getRows_0%(this%)
    Return jm_getRows_0(AllBinaryJ2METiledLayer__uget_tiledLayerP(this))
    Return 0
    Return 0
End Function
Function AllBinaryJ2METiledLayer__m_setCell_3__pIII%(this%, p_col%, p_row%, p_index%)
    Local l_col%, l_row%, l_index%
    l_col = p_col
    l_row = p_row
    l_index = p_index
    jm_setCell_3__hIII(AllBinaryJ2METiledLayer__uget_tiledLayerP(this), l_col, l_row, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2METiledLayer__m_getAnimatedTile_1__pI%(this%, p_animationTileIndex%)
    Local l_animationTileIndex%
    l_animationTileIndex = p_animationTileIndex
    Return jm_getAnimatedTile_1__hI(AllBinaryJ2METiledLayer__uget_tiledLayerP(this), l_animationTileIndex)
    Return 0
    Return 0
End Function

