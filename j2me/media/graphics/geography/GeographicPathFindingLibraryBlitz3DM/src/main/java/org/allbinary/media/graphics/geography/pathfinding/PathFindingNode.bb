; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass PathFindingNode extends Object
; jfield PathFindingNode parent geographicMapCellPosition
Global PathFindingNode__sinit% = 0
Function PathFindingNode__clinit%()
    If (PathFindingNode__sinit <> 0) Then
        Return 0
    EndIf
    PathFindingNode__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PathFindingNode__initFields%(this%)
    PathFindingNode__uset_parent(this, jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingNode__uset_geographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingNode__init_2%(this%, p_parent%, p_geographicMapCellPosition%)
    Local l_parent%, l_geographicMapCellPosition%
    l_parent = p_parent
    l_geographicMapCellPosition = p_geographicMapCellPosition
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingNode__initFields(this)
    PathFindingNode__uset_parent(this, l_parent)
    jm_setGeographicMapCellPositionP_1__hO__xGeographicMapCellPosition(this, l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PathFindingNode__uget_geographicMapCellPosition(this) = SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        jthrow(Exception__new_1(jr_str(jls_a204dc986b60b31e)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingNode__new_2%(p_parent%, p_geographicMapCellPosition%)
    Local this%
    PathFindingNode__clinit()
    this = jnew(jcid_PathFindingNode, jsize_PathFindingNode)
    PathFindingNode__init_2(this, p_parent, p_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathFindingNode__m_getParentP_0%(this%)
    Return PathFindingNode__uget_parent(this)
    Return 0
    Return 0
End Function
Function PathFindingNode__m_setGeographicMapCellPositionP_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    PathFindingNode__uset_geographicMapCellPosition(this, l_geographicMapCellPosition)
    Return 0
    Return 0
End Function
Function PathFindingNode__m_toString_0%(this%)
    Local l_stringBuffer%, l_pathFindingNode%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_classNameOf(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_COLON_SEP(CommonLabels__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_c8c74a0ab87a3cb2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PathFindingNode__uget_geographicMapCellPosition(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathFindingNode = jm_getParentP_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (l_pathFindingNode <> 0)
        jm_append_1__hS(l_stringBuffer, jm_toString_0(jgetf_geographicMapCellPosition(l_pathFindingNode)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pathFindingNode = jm_getParentP_0(l_pathFindingNode)
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_a204dc986b60b31e "No GeographicMapCellPosition"
; jstr jls_c8c74a0ab87a3cb2 " Path: "

