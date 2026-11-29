; jpackage org.allbinary.media.graphics.geography.map
; jclass CachingGeographicMapCellPositionFactory extends BasicGeographicMapCellPositionFactory
Global CachingGeographicMapCellPositionFactory__sinit% = 0
Function CachingGeographicMapCellPositionFactory__clinit%()
    If (CachingGeographicMapCellPositionFactory__sinit <> 0) Then
        Return 0
    EndIf
    CachingGeographicMapCellPositionFactory__sinit = 1
    BasicGeographicMapCellPositionFactory__clinit()
    Return 0
    Return 0
End Function
Function CachingGeographicMapCellPositionFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CachingGeographicMapCellPositionFactory__init_1%(this%, p_geographicMapInterface%)
    Local l_geographicMapInterface%
    l_geographicMapInterface = p_geographicMapInterface
    BasicGeographicMapCellPositionFactory__init_1(this, l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CachingGeographicMapCellPositionFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CachingGeographicMapCellPositionFactory__new_1%(p_geographicMapInterface%)
    Local this%
    CachingGeographicMapCellPositionFactory__clinit()
    this = jnew(jcid_CachingGeographicMapCellPositionFactory, jsize_CachingGeographicMapCellPositionFactory)
    CachingGeographicMapCellPositionFactory__init_1(this, p_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CachingGeographicMapCellPositionFactory__m_createInstance_4__pIIII%(this%, p_i_column%, p_i_row%, p_width%, p_height%)
    Local l_i_column%, l_i_row%, l_width%, l_height%, l_hashtable%, l_cellPositionKey%, l_cellPositionCanBeNull%
    l_i_column = p_i_column
    l_i_row = p_i_row
    l_width = p_width
    l_height = p_height
    l_hashtable = GeographicMapCellPositionFactory__s_getHashtable_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cellPositionKey = CellPosition__s_toStringColRow_2__hII(l_i_column, l_i_row)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cellPositionCanBeNull = jm_get_1__hS(l_hashtable, l_cellPositionKey)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_cellPositionCanBeNull = 0) Then
        l_cellPositionCanBeNull = jm_getInstance_7__hUIIIIII(CachingGeographicMapCellPositionFactory__uget_geographicMapCellPositionFactoryInterface(this), CachingGeographicMapCellPositionFactory__uget_geographicMapInterface(this), l_i_column, l_i_row, jm_getColumns_0(this), jm_getRows_0(this), l_width, l_height)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(jr_aget(CachingGeographicMapCellPositionFactory__uget_geographicMapCellPositionArray(this), l_i_row), l_i_column, l_cellPositionCanBeNull)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSO(l_hashtable, l_cellPositionKey, l_cellPositionCanBeNull)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_cellPositionCanBeNull
    Return 0
    Return 0
End Function

