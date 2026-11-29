; jpackage org.allbinary.graphics
; jclass CellPosition extends V
; jfield CellPosition id column row
Global CellPosition__sinit% = 0
Function CellPosition__clinit%()
    If (CellPosition__sinit <> 0) Then
        Return 0
    EndIf
    CellPosition__sinit = 1
    V__clinit()
    Return 0
    Return 0
End Function
Function CellPosition__initFields%(this%)
    Return 0
    Return 0
End Function
Function CellPosition__init_4%(this%, p_column%, p_row%, p_columns%, p_rows%)
    Local l_column%, l_row%, l_columns%, l_rows%
    l_column = p_column
    l_row = p_row
    l_columns = p_columns
    l_rows = p_rows
    V__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CellPosition__initFields(this)
    CellPosition__uset_column(this, l_column)
    CellPosition__uset_row(this, l_row)
    CellPosition__uset_id(this, (((l_row * l_columns)) + l_column))
    Return 0
    Return 0
End Function
Function CellPosition__new_4%(p_column%, p_row%, p_columns%, p_rows%)
    Local this%
    CellPosition__clinit()
    this = jnew(jcid_CellPosition, jsize_CellPosition)
    CellPosition__init_4(this, p_column, p_row, p_columns, p_rows)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CellPosition__m_getColumn_0%(this%)
    Return CellPosition__uget_column(this)
    Return 0
    Return 0
End Function
Function CellPosition__m_getRow_0%(this%)
    Return CellPosition__uget_row(this)
    Return 0
    Return 0
End Function
Function CellPosition__m_toString_0%(this%)
    Return CellPosition__s_toStringColRow_2__hII(jm_getColumn_0(this), jm_getRow_0(this))
    Return 0
    Return 0
End Function
Function CellPosition__s_toStringCellPosition_1__pO%(p_basicGeographicMapCellPosition%)
    Local l_basicGeographicMapCellPosition%
    CellPosition__clinit()
    l_basicGeographicMapCellPosition = p_basicGeographicMapCellPosition
    Return CellPosition__s_toStringColRow_2__hII(jm_getColumn_0(l_basicGeographicMapCellPosition), jm_getRow_0(l_basicGeographicMapCellPosition))
    Return 0
    Return 0
End Function
Function CellPosition__s_toStringColRow_2__pII%(p_i_column%, p_i_row%)
    Local l_i_column%, l_i_row%, l_stringBuffer%, l_commonSeps%
    CellPosition__clinit()
    l_i_column = p_i_column
    l_i_row = p_i_row
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_PARENTHESIS_OPEN(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_i_column)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COMMA(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_i_row)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_PARENTHESIS_CLOSE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function CellPosition__m_getId_0%(this%)
    Return CellPosition__uget_id(this)
    Return 0
    Return 0
End Function

