; jpackage org.allbinary.media.graphics.geography.map
; jclass GeographicMapDirectionUtil extends Object
; jfield GeographicMapDirectionUtil MESSAGE ERROR EQUAL
Global GeographicMapDirectionUtil__sinit% = 0
Global GeographicMapDirectionUtil__sv_instance% = 0
Function GeographicMapDirectionUtil__sget_instance%()
    GeographicMapDirectionUtil__clinit()
    Return GeographicMapDirectionUtil__sv_instance
    Return 0
End Function
Function GeographicMapDirectionUtil__sset_instance%(v%)
    GeographicMapDirectionUtil__clinit()
    GeographicMapDirectionUtil__sv_instance = v
    Return v
    Return 0
End Function
Function GeographicMapDirectionUtil__clinit%()
    If (GeographicMapDirectionUtil__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapDirectionUtil__sinit = 1
    Object__clinit()
    GeographicMapDirectionUtil__sv_instance = GeographicMapDirectionUtil__new_0()
    Return 0
    Return 0
End Function
Function GeographicMapDirectionUtil__initFields%(this%)
    GeographicMapDirectionUtil__uset_MESSAGE(this, jr_str(jls_2d230d59ac52af87))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapDirectionUtil__uset_ERROR(this, jr_str(jls_f97d2eb0a6698789))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapDirectionUtil__uset_EQUAL(this, jr_str(jls_00a00d4ea91014b6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapDirectionUtil__s_getInstance_0%()
    GeographicMapDirectionUtil__clinit()
    Return GeographicMapDirectionUtil__sget_instance()
    Return 0
    Return 0
End Function
Function GeographicMapDirectionUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapDirectionUtil__initFields(this)
    Return 0
    Return 0
End Function
Function GeographicMapDirectionUtil__new_0%()
    Local this%
    GeographicMapDirectionUtil__clinit()
    this = jnew(jcid_GeographicMapDirectionUtil, jsize_GeographicMapDirectionUtil)
    GeographicMapDirectionUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapDirectionUtil__m_getDirectionFromCellPositionToAdjacentCellPosition_2__pOO%(this%, p_fromGeographicMapCellPosition%, p_toGeographicMapCellPosition%)
    Local l_fromGeographicMapCellPosition%, l_toGeographicMapCellPosition%, l_fromColumn%, l_fromRow%
    Local l_goColumn%, l_goRow%, l_directionFactory%
    l_fromGeographicMapCellPosition = p_fromGeographicMapCellPosition
    l_toGeographicMapCellPosition = p_toGeographicMapCellPosition
    l_fromColumn = jm_getColumn_0(l_fromGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fromRow = jm_getRow_0(l_fromGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_goColumn = jm_getColumn_0(l_toGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_goRow = jm_getRow_0(l_toGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_directionFactory = DirectionFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((l_fromColumn - 1) = l_goColumn) Then
        Return jgetf_LEFT(l_directionFactory)
    ElseIf ((l_fromColumn + 1) = l_goColumn) Then
        Return jgetf_RIGHT(l_directionFactory)
    ElseIf ((l_fromRow - 1) = l_goRow) Then
        Return jgetf_UP(l_directionFactory)
    ElseIf ((l_fromRow + 1) = l_goRow) Then
        Return jgetf_DOWN(l_directionFactory)
    ElseIf (l_fromGeographicMapCellPosition = l_toGeographicMapCellPosition) Then
        Return jgetf_NO_DIRECTION(l_directionFactory)
    ElseIf ((l_fromRow = l_goRow) And (l_fromColumn = l_goColumn)) Then
        jthrow(Exception__new_1(GeographicMapDirectionUtil__uget_MESSAGE(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jgetf_NOT_BORDERED_WITH(l_directionFactory)
    Return 0
    Return 0
End Function
Function GeographicMapDirectionUtil__m_getEightDirectionFromCellPositionToAdjacentCellPosition_2__pOO%(this%, p_fromGeographicMapCellPosition%, p_toGeographicMapCellPosition%)
    Local l_fromGeographicMapCellPosition%, l_toGeographicMapCellPosition%, l_fromColumn%, l_fromRow%
    Local l_goColumn%, l_goRow%, l_directionFactory%
    l_fromGeographicMapCellPosition = p_fromGeographicMapCellPosition
    l_toGeographicMapCellPosition = p_toGeographicMapCellPosition
    l_fromColumn = jm_getColumn_0(l_fromGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fromRow = jm_getRow_0(l_fromGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_goColumn = jm_getColumn_0(l_toGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_goRow = jm_getRow_0(l_toGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_directionFactory = DirectionFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_fromRow = l_goRow) Then
        If ((l_fromColumn - 1) = l_goColumn) Then
            Return jgetf_LEFT(l_directionFactory)
        ElseIf ((l_fromColumn + 1) = l_goColumn) Then
            Return jgetf_RIGHT(l_directionFactory)
        EndIf
    ElseIf ((l_fromRow - 1) = l_goRow) Then
        If (l_fromColumn = l_goColumn) Then
            Return jgetf_UP(l_directionFactory)
        EndIf
        If ((l_fromColumn - 1) = l_goColumn) Then
            Return jgetf_UP_LEFT(l_directionFactory)
        ElseIf ((l_fromColumn + 1) = l_goColumn) Then
            Return jgetf_UP_RIGHT(l_directionFactory)
        EndIf
    ElseIf ((l_fromRow + 1) = l_goRow) Then
        If (l_fromColumn = l_goColumn) Then
            Return jgetf_DOWN(l_directionFactory)
        EndIf
        If ((l_fromColumn - 1) = l_goColumn) Then
            Return jgetf_DOWN_LEFT(l_directionFactory)
        ElseIf ((l_fromColumn + 1) = l_goColumn) Then
            Return jgetf_DOWN_RIGHT(l_directionFactory)
        EndIf
    ElseIf (l_fromGeographicMapCellPosition = l_toGeographicMapCellPosition) Then
        Return jgetf_NO_DIRECTION(l_directionFactory)
    ElseIf ((l_fromRow = l_goRow) And (l_fromColumn = l_goColumn)) Then
        jthrow(Exception__new_1(GeographicMapDirectionUtil__uget_MESSAGE(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jgetf_NOT_BORDERED_WITH(l_directionFactory)
    Return 0
    Return 0
End Function
Function GeographicMapDirectionUtil__m_getDirectionFromCellPositionToCellPosition_2__pOO%(this%, p_fromGeographicMapCellPosition%, p_toGeographicMapCellPosition%)
    Local l_fromGeographicMapCellPosition%, l_toGeographicMapCellPosition%, l_fromColumn%, l_fromRow%
    Local l_goColumn%, l_goRow%, l_directionFactory%, l_stringMaker%, l_string%
    l_fromGeographicMapCellPosition = p_fromGeographicMapCellPosition
    l_toGeographicMapCellPosition = p_toGeographicMapCellPosition
    l_fromColumn = jm_getColumn_0(l_fromGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fromRow = jm_getRow_0(l_fromGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_goColumn = jm_getColumn_0(l_toGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_goRow = jm_getRow_0(l_toGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_directionFactory = DirectionFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_fromColumn > l_goColumn) Then
        Return jgetf_LEFT(l_directionFactory)
    ElseIf (l_fromColumn < l_goColumn) Then
        Return jgetf_RIGHT(l_directionFactory)
    ElseIf (l_fromRow > l_goRow) Then
        Return jgetf_UP(l_directionFactory)
    ElseIf (l_fromRow < l_goRow) Then
        Return jgetf_DOWN(l_directionFactory)
    EndIf
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_string = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringMaker, CellPosition__s_toStringCellPosition_1__hO__xGeographicMapCellPosition(l_fromGeographicMapCellPosition)), jr_str(jls_00a00d4ea91014b6)), CellPosition__s_toStringCellPosition_1__hO__xGeographicMapCellPosition(l_toGeographicMapCellPosition)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(Exception__new_1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jr_str(jls_f97d2eb0a6698789)), l_string))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapDirectionUtil__m_getEightDirectionFromCellPositionToCellPosition_2__pOO%(this%, p_fromGeographicMapCellPosition%, p_toGeographicMapCellPosition%)
    Local l_fromGeographicMapCellPosition%, l_toGeographicMapCellPosition%, l_fromColumn%, l_fromRow%
    Local l_goColumn%, l_goRow%, l_directionFactory%, l_stringBuffer%
    l_fromGeographicMapCellPosition = p_fromGeographicMapCellPosition
    l_toGeographicMapCellPosition = p_toGeographicMapCellPosition
    l_fromColumn = jm_getColumn_0(l_fromGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fromRow = jm_getRow_0(l_fromGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_goColumn = jm_getColumn_0(l_toGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_goRow = jm_getRow_0(l_toGeographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_directionFactory = DirectionFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_fromGeographicMapCellPosition = l_toGeographicMapCellPosition) Then
        Return jgetf_NO_DIRECTION(l_directionFactory)
    ElseIf (l_fromRow = l_goRow) Then
        If (l_fromColumn > l_goColumn) Then
            Return jgetf_LEFT(l_directionFactory)
        ElseIf (l_fromColumn < l_goColumn) Then
            Return jgetf_RIGHT(l_directionFactory)
        EndIf
    ElseIf (l_fromRow > l_goRow) Then
        If (l_fromColumn > l_goColumn) Then
            Return jgetf_UP_LEFT(l_directionFactory)
        ElseIf (l_fromColumn < l_goColumn) Then
            Return jgetf_UP_RIGHT(l_directionFactory)
        ElseIf (l_fromColumn = l_goColumn) Then
            Return jgetf_UP(l_directionFactory)
        EndIf
    ElseIf (l_fromRow < l_goRow) Then
        If (l_fromColumn > l_goColumn) Then
            Return jgetf_DOWN_LEFT(l_directionFactory)
        ElseIf (l_fromColumn < l_goColumn) Then
            Return jgetf_DOWN_RIGHT(l_directionFactory)
        ElseIf (l_fromColumn = l_goColumn) Then
            Return jgetf_DOWN(l_directionFactory)
        EndIf
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, GeographicMapDirectionUtil__uget_ERROR(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, CellPosition__s_toStringCellPosition_1__hO__xGeographicMapCellPosition(l_fromGeographicMapCellPosition))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, GeographicMapDirectionUtil__uget_EQUAL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, CellPosition__s_toStringCellPosition_1__hO__xGeographicMapCellPosition(l_toGeographicMapCellPosition))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(Exception__new_1(jm_toString_0(l_stringBuffer)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_00a00d4ea91014b6 " == "
; jstr jls_2d230d59ac52af87 "Cell Position should have been cached!!!"
; jstr jls_f97d2eb0a6698789 "Error: "

