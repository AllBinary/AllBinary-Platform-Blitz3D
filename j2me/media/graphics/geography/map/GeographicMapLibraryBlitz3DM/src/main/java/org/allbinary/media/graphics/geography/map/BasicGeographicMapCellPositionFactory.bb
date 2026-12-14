; jpackage org.allbinary.media.graphics.geography.map
; jclass BasicGeographicMapCellPositionFactory extends Object
; jfield BasicGeographicMapCellPositionFactory logUtil geographicMapCellPositionArray geographicMapInterface geographicMapCellPositionFactoryInterface columns rows tiledLayer
Global BasicGeographicMapCellPositionFactory__sinit% = 0
Function BasicGeographicMapCellPositionFactory__clinit%()
    If (BasicGeographicMapCellPositionFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicGeographicMapCellPositionFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicGeographicMapCellPositionFactory__initFields%(this%)
    BasicGeographicMapCellPositionFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGeographicMapCellPositionFactory__init_1%(this%, p_geographicMapInterface%)
    Local l_geographicMapInterface%
    l_geographicMapInterface = p_geographicMapInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGeographicMapCellPositionFactory__initFields(this)
    BasicGeographicMapCellPositionFactory__uset_geographicMapInterface(this, l_geographicMapInterface)
    BasicGeographicMapCellPositionFactory__uset_geographicMapCellPositionFactoryInterface(this, jm_getGeographicMapCellPositionFactoryInterface_0(BasicGeographicMapCellPositionFactory__uget_geographicMapInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGeographicMapCellPositionFactory__uset_tiledLayer(this, jm_getAllBinaryTiledLayer_0(BasicGeographicMapCellPositionFactory__uget_geographicMapInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGeographicMapCellPositionFactory__uset_columns(this, jm_getColumns_0(BasicGeographicMapCellPositionFactory__uget_tiledLayer(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGeographicMapCellPositionFactory__uset_rows(this, jm_getRows_0(BasicGeographicMapCellPositionFactory__uget_tiledLayer(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGeographicMapCellPositionFactory__uset_geographicMapCellPositionArray(this, jr_newArray2(BasicGeographicMapCellPositionFactory__uget_rows(this), BasicGeographicMapCellPositionFactory__uget_columns(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGeographicMapCellPositionFactory__new_1%(p_geographicMapInterface%)
    Local this%
    BasicGeographicMapCellPositionFactory__clinit()
    this = jnew(jcid_BasicGeographicMapCellPositionFactory, jsize_BasicGeographicMapCellPositionFactory)
    BasicGeographicMapCellPositionFactory__init_1(this, p_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGeographicMapCellPositionFactory__m_init_0%(this%)
    Local l_tiledLayer%, l_columns%, l_rows%, l_width%, l_height%, l_column%, jfirst_N70566%
    Local l_row%, jfirst_N70574%
    l_tiledLayer = BasicGeographicMapCellPositionFactory__uget_tiledLayer(this)
    l_columns = jm_getColumns_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rows = jm_getRows_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = jm_getCellWidth_0(l_tiledLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getCellHeight_0(l_tiledLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_column = 0
    jfirst_N70566 = 1
    Repeat
        If (Not jfirst_N70566) Then
            l_column = (l_column + 1)
        EndIf
        jfirst_N70566 = 0
        If (Not (l_column < l_columns)) Then
            Exit
        EndIf
        l_row = 0
        jfirst_N70574 = 1
        Repeat
            If (Not jfirst_N70574) Then
                l_row = (l_row + 1)
            EndIf
            jfirst_N70574 = 0
            If (Not (l_row < l_rows)) Then
                Exit
            EndIf
            jm_createInstance_4__hIIII(this, l_column, l_row, l_width, l_height)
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
Function BasicGeographicMapCellPositionFactory__m_visit_1__pO%(this%, p_geographicMapCelPositionFactoryInitVisitorInterface%)
    Local l_geographicMapCelPositionFactoryInitVisitorInterface%, l_tiledLayer%, l_columns%
    Local l_rows%, l_cellPosition%, l_column%, jfirst_N70970%, l_row%, jfirst_N70978%, jt_0%
    Local l_e%, l_commonSeps%
    l_geographicMapCelPositionFactoryInitVisitorInterface = p_geographicMapCelPositionFactoryInitVisitorInterface
    l_tiledLayer = BasicGeographicMapCellPositionFactory__uget_tiledLayer(this)
    l_columns = jm_getColumns_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rows = jm_getRows_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_cellPosition = 0
        l_column = 0
        jfirst_N70970 = 1
        Repeat
            If (Not jfirst_N70970) Then
                l_column = (l_column + 1)
            EndIf
            jfirst_N70970 = 0
            If (Not (l_column < l_columns)) Then
                Exit
            EndIf
            l_row = 0
            jfirst_N70978 = 1
            Repeat
                If (Not jfirst_N70978) Then
                    l_row = (l_row + 1)
                EndIf
                jfirst_N70978 = 0
                If (Not (l_row < l_rows)) Then
                    Exit
                EndIf
                l_cellPosition = jm_getAt_2__hII(this, l_column, l_row)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_visit_2__hOO__xAllBinaryTiledLayer_GeographicMapCellPosition(l_geographicMapCelPositionFactoryInitVisitorInterface, l_tiledLayer, l_cellPosition)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonSeps = CommonSeps__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(BasicGeographicMapCellPositionFactory__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_BRACKET_OPEN(l_commonSeps)), l_rows), jgetf_BRACKET_CLOSE(l_commonSeps)), jgetf_BRACKET_OPEN(l_commonSeps)), l_columns), jgetf_BRACKET_CLOSE(l_commonSeps))), this, jr_str(jls_9de70f6546b2452f), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGeographicMapCellPositionFactory__m_getAt_2__pII%(this%, p_i_column%, p_i_row%)
    Local l_i_column%, l_i_row%
    l_i_column = p_i_column
    l_i_row = p_i_row
    Return jr_aget(jr_aget(BasicGeographicMapCellPositionFactory__uget_geographicMapCellPositionArray(this), l_i_row), l_i_column)
    Return 0
    Return 0
End Function
Function BasicGeographicMapCellPositionFactory__m_getInstance_1__pO%(this%, p_anotherMapGeographicMapCellPosition%)
    Local l_anotherMapGeographicMapCellPosition%
    l_anotherMapGeographicMapCellPosition = p_anotherMapGeographicMapCellPosition
    Return jm_getAt_2__hII(this, jm_getColumn_0(l_anotherMapGeographicMapCellPosition), jm_getRow_0(l_anotherMapGeographicMapCellPosition))
    Return 0
    Return 0
End Function
Function BasicGeographicMapCellPositionFactory__m_createInstance_4__pIIII%(this%, p_i_column%, p_i_row%, p_width%, p_height%)
    Local l_i_column%, l_i_row%, l_width%, l_height%, l_cellPositionCanBeNull%
    l_i_column = p_i_column
    l_i_row = p_i_row
    l_width = p_width
    l_height = p_height
    l_cellPositionCanBeNull = jr_aget(jr_aget(BasicGeographicMapCellPositionFactory__uget_geographicMapCellPositionArray(this), l_i_row), l_i_column)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_cellPositionCanBeNull = 0) Then
        l_cellPositionCanBeNull = jm_getInstance_7__hOIIIIII(BasicGeographicMapCellPositionFactory__uget_geographicMapCellPositionFactoryInterface(this), BasicGeographicMapCellPositionFactory__uget_geographicMapInterface(this), l_i_column, l_i_row, BasicGeographicMapCellPositionFactory__uget_columns(this), BasicGeographicMapCellPositionFactory__uget_rows(this), l_width, l_height)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(jr_aget(BasicGeographicMapCellPositionFactory__uget_geographicMapCellPositionArray(this), l_i_row), l_i_column, l_cellPositionCanBeNull)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_cellPositionCanBeNull
    Return 0
    Return 0
End Function
Function BasicGeographicMapCellPositionFactory__m_getColumns_0%(this%)
    Return BasicGeographicMapCellPositionFactory__uget_columns(this)
    Return 0
    Return 0
End Function
Function BasicGeographicMapCellPositionFactory__m_getRows_0%(this%)
    Return BasicGeographicMapCellPositionFactory__uget_rows(this)
    Return 0
    Return 0
End Function
; jstr jls_9de70f6546b2452f "visit"

