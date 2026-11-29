; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass PathFindingNodeCost extends PathFindingNode implements Comparable
; jfield PathFindingNodeCost commonSeps pathFindingNodeCostInfoP
Global PathFindingNodeCost__sinit% = 0
Global PathFindingNodeCost__sv_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY% = 0
Function PathFindingNodeCost__sget_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY%()
    PathFindingNodeCost__clinit()
    Return PathFindingNodeCost__sv_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY
    Return 0
End Function
Function PathFindingNodeCost__sset_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY%(v%)
    PathFindingNodeCost__clinit()
    PathFindingNodeCost__sv_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY = v
    Return v
    Return 0
End Function
Function PathFindingNodeCost__clinit%()
    If (PathFindingNodeCost__sinit <> 0) Then
        Return 0
    EndIf
    PathFindingNodeCost__sinit = 1
    PathFindingNode__clinit()
    PathFindingNodeCost__sv_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY = jr_newArray2(0, 0)
    Return 0
    Return 0
End Function
Function PathFindingNodeCost__initFields%(this%)
    PathFindingNodeCost__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingNodeCost__init_3%(this%, p_parent%, p_geographicMapCellPosition%, p_pathFindingNodeCostInfo%)
    Local l_parent%, l_geographicMapCellPosition%, l_pathFindingNodeCostInfo%
    l_parent = p_parent
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_pathFindingNodeCostInfo = p_pathFindingNodeCostInfo
    PathFindingNode__init_2(this, l_parent, l_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingNodeCost__initFields(this)
    PathFindingNodeCost__uset_pathFindingNodeCostInfoP(this, l_pathFindingNodeCostInfo)
    If (PathFindingNodeCost__uget_geographicMapCellPosition(this) = 0) Then
        jthrow(Exception__new_1(jr_str(jls_a204dc986b60b31e)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getPathFindingNodeCostInfo_0(this) = 0) Then
        jthrow(Exception__new_1(jr_str(jls_b9ac8232846e70b1)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingNodeCost__new_3%(p_parent%, p_geographicMapCellPosition%, p_pathFindingNodeCostInfo%)
    Local this%
    PathFindingNodeCost__clinit()
    this = jnew(jcid_PathFindingNodeCost, jsize_PathFindingNodeCost)
    PathFindingNodeCost__init_3(this, p_parent, p_geographicMapCellPosition, p_pathFindingNodeCostInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathFindingNodeCost__m_getPathFindingNodeCostInfo_0%(this%)
    Return PathFindingNodeCost__uget_pathFindingNodeCostInfoP(this)
    Return 0
    Return 0
End Function
Function PathFindingNodeCost__m_setPathFindingNodeCostInfo_1__pO%(this%, p_pathFindingNodeCostInfo%)
    Local l_pathFindingNodeCostInfo%
    l_pathFindingNodeCostInfo = p_pathFindingNodeCostInfo
    PathFindingNodeCost__uset_pathFindingNodeCostInfoP(this, l_pathFindingNodeCostInfo)
    Return 0
    Return 0
End Function
Function PathFindingNodeCost__m_compareTo_1__pO%(this%, p_pathFindingNodeCost%)
    Local l_pathFindingNodeCost%
    l_pathFindingNodeCost = p_pathFindingNodeCost
    Return jm_compareTo_1__hU(PathFindingNodeCost__uget_pathFindingNodeCostInfoP(this), jgetf_pathFindingNodeCostInfoP(l_pathFindingNodeCost))
    Return 0
    Return 0
End Function
Function PathFindingNodeCost__m_toString_0%(this%)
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
    jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getPathFindingNodeCostInfo_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_c8c74a0ab87a3cb2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PathFindingNodeCost__uget_geographicMapCellPosition(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathFindingNode = PathFindingNodeCost__uget_parent(this)
    While (l_pathFindingNode <> 0)
        jm_append_1__hS(l_stringBuffer, jm_toString_0(jgetf_geographicMapCellPosition(l_pathFindingNode)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_SPACE(PathFindingNodeCost__uget_commonSeps(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pathFindingNode = jgetf_parent(l_pathFindingNode)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_a204dc986b60b31e "No GeographicMapCellPosition"
; jstr jls_b9ac8232846e70b1 "No PathFindingNodeCostInfo"
; jstr jls_c8c74a0ab87a3cb2 " Path: "

