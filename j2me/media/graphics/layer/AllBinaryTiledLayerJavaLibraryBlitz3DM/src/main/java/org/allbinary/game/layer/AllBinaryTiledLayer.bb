; jpackage org.allbinary.game.layer
; jclass AllBinaryTiledLayer extends Layer implements NamedInterface PaintableInterface
; jfield AllBinaryTiledLayer cellWidth cellHeight halfWidth halfHeight halfCellWidth halfCellHeight dataId
Global AllBinaryTiledLayer__sinit% = 0
Function AllBinaryTiledLayer__clinit%()
    If (AllBinaryTiledLayer__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryTiledLayer__sinit = 1
    Layer__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__init_5%(this%, p_dataId%, p_width%, p_height%, p_cellWidth%, p_cellHeight%)
    Local l_dataId%, l_width%, l_height%, l_cellWidth%, l_cellHeight%
    l_dataId = p_dataId
    l_width = p_width
    l_height = p_height
    l_cellWidth = p_cellWidth
    l_cellHeight = p_cellHeight
    Layer__init_2(this, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryTiledLayer__initFields(this)
    AllBinaryTiledLayer__uset_dataId(this, l_dataId)
    jm_setLayerWidth_1__hI(this, l_width)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayerHeight_1__hI(this, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Layer__m_setPosition_3__hIII(this, 0, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryTiledLayer__uset_cellWidth(this, l_cellWidth)
    AllBinaryTiledLayer__uset_cellHeight(this, l_cellHeight)
    AllBinaryTiledLayer__uset_halfWidth(this, (jishr(jm_getWidth_0(this), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryTiledLayer__uset_halfHeight(this, (jishr(jm_getHeight_0(this), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryTiledLayer__uset_halfCellWidth(this, (jishr(l_cellWidth, 1)))
    AllBinaryTiledLayer__uset_halfCellHeight(this, (jishr(l_cellHeight, 1)))
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__new_5%(p_dataId%, p_width%, p_height%, p_cellWidth%, p_cellHeight%)
    Local this%
    AllBinaryTiledLayer__clinit()
    this = jnew(jcid_AllBinaryTiledLayer, jsize_AllBinaryTiledLayer)
    AllBinaryTiledLayer__init_5(this, p_dataId, p_width, p_height, p_cellWidth, p_cellHeight)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryTiledLayer__m_setCells_1__pA%(this%, p_mapTwoDArray%)
    Local l_mapTwoDArray%, l_stringBuffer%, l_rows%, l_columns%, l_col%, jfirst_N70274%, l_row%
    Local jfirst_N70282%
    l_mapTwoDArray = p_mapTwoDArray
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_72ab2f3c875e7cbd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jr_alen(l_mapTwoDArray))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_355a33398c12a929))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jr_alen(jr_aget(l_mapTwoDArray, 0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f15faeeaf2da39f0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getRows_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_53994e6154247cf4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getColumns_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(AllBinaryTiledLayer__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_785b02c5a1902d74))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rows = jm_getRows_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_columns = jm_getColumns_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_col = 0
    jfirst_N70274 = 1
    Repeat
        If (Not jfirst_N70274) Then
            l_col = (l_col + 1)
        EndIf
        jfirst_N70274 = 0
        If (Not (l_col < l_columns)) Then
            Exit
        EndIf
        l_row = 0
        jfirst_N70282 = 1
        Repeat
            If (Not jfirst_N70282) Then
                l_row = (l_row + 1)
            EndIf
            jfirst_N70282 = 0
            If (Not (l_row < l_rows)) Then
                Exit
            EndIf
            jm_setCell_3__hIIU(this, l_col, l_row, jr_aget(jr_aget(l_mapTwoDArray, l_row), l_col))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_updateCells_3__pAII%(this%, p_mapTwoDArray%, p_fromTileId%, p_toTileId%)
    Local l_mapTwoDArray%, l_fromTileId%, l_toTileId%, l_rows%, l_columns%, l_col%, jfirst_N70632%
    Local l_row%, jfirst_N70640%
    l_mapTwoDArray = p_mapTwoDArray
    l_fromTileId = p_fromTileId
    l_toTileId = p_toTileId
    l_rows = jm_getRows_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_columns = jm_getColumns_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_col = 0
    jfirst_N70632 = 1
    Repeat
        If (Not jfirst_N70632) Then
            l_col = (l_col + 1)
        EndIf
        jfirst_N70632 = 0
        If (Not (l_col < l_columns)) Then
            Exit
        EndIf
        l_row = 0
        jfirst_N70640 = 1
        Repeat
            If (Not jfirst_N70640) Then
                l_row = (l_row + 1)
            EndIf
            jfirst_N70640 = 0
            If (Not (l_row < l_rows)) Then
                Exit
            EndIf
            If (l_fromTileId = jr_aget(jr_aget(l_mapTwoDArray, l_row), l_col)) Then
                jr_aset(jr_aget(l_mapTwoDArray, l_row), l_col, l_toTileId)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setCell_3__hIIU(this, l_col, l_row, jr_aget(jr_aget(l_mapTwoDArray, l_row), l_col))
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
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_getName_0%(this%)
    Return jr_classNameOf(this)
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_getX2_0%(this%)
    Return (AllBinaryTiledLayer__uget_x(this) + jm_getWidth_0(this))
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_getY2_0%(this%)
    Return (AllBinaryTiledLayer__uget_y(this) + jm_getHeight_0(this))
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_getZ2_0%(this%)
    Return ((AllBinaryTiledLayer__uget_z(this) + jm_getDepth_0(this)))
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_getCellWidth_0%(this%)
    Return AllBinaryTiledLayer__uget_cellWidth(this)
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_getCellHeight_0%(this%)
    Return AllBinaryTiledLayer__uget_cellHeight(this)
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_getCell_2__pII%(this%, p_col%, p_row%)
    Local l_col%, l_row%
    l_col = p_col
    l_row = p_row
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_getColumns_0%(this%)
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_getRows_0%(this%)
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_setCell_3__pIII%(this%, p_col%, p_row%, p_tileIndex%)
    Local l_col%, l_row%, l_tileIndex%
    l_col = p_col
    l_row = p_row
    l_tileIndex = p_tileIndex
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_getHalfWidth_0%(this%)
    Return AllBinaryTiledLayer__uget_halfWidth(this)
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_getHalfHeight_0%(this%)
    Return AllBinaryTiledLayer__uget_halfHeight(this)
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_getDataId_0%(this%)
    Return AllBinaryTiledLayer__uget_dataId(this)
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_getHalfCellWidth_0%(this%)
    Return AllBinaryTiledLayer__uget_halfCellWidth(this)
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_getHalfCellHeight_0%(this%)
    Return AllBinaryTiledLayer__uget_halfCellHeight(this)
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_isOnTileLayer_2__pII%(this%, p_column%, p_row%)
    Local l_column%, l_row%, jt_0%
    l_column = p_column
    l_row = p_row
    jt_0 = (jm_getColumns_0(this) > l_column)
    If jt_0 Then
        jt_0 = (jm_getRows_0(this) > l_row)
    EndIf
    If ((jt_0 And (l_row >= 0)) And (l_column >= 0)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryTiledLayer__m_getAnimatedTile_1__pI%(this%, p_animationTileIndex%)
    Local l_animationTileIndex%
    l_animationTileIndex = p_animationTileIndex
    Return l_animationTileIndex
    Return 0
    Return 0
End Function
; jstr jls_355a33398c12a929 " c: "
; jstr jls_53994e6154247cf4 " columns: "
; jstr jls_72ab2f3c875e7cbd "Start: r: "
; jstr jls_785b02c5a1902d74 "setCells"
; jstr jls_f15faeeaf2da39f0 " rows: "

