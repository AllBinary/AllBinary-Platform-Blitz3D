; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass PathFindingNodeCostInfo extends Object implements Comparable
; jfield PathFindingNodeCostInfo pathFindingNodeCostInfoData costFromStartP costToEndP totalCostP
Global PathFindingNodeCostInfo__sinit% = 0
Function PathFindingNodeCostInfo__clinit%()
    If (PathFindingNodeCostInfo__sinit <> 0) Then
        Return 0
    EndIf
    PathFindingNodeCostInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfo__initFields%(this%)
    PathFindingNodeCostInfo__uset_pathFindingNodeCostInfoData(this, PathFindingNodeCostInfoData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfo__init_2%(this%, p_costFromStart%, p_costToGoal%)
    Local l_costFromStart%, l_costToGoal%
    l_costFromStart = p_costFromStart
    l_costToGoal = p_costToGoal
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingNodeCostInfo__initFields(this)
    PathFindingNodeCostInfo__uset_costFromStartP(this, l_costFromStart)
    PathFindingNodeCostInfo__uset_costToEndP(this, l_costToGoal)
    jm_setCalculatedTotalCost_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfo__new_2%(p_costFromStart%, p_costToGoal%)
    Local this%
    PathFindingNodeCostInfo__clinit()
    this = jnew(jcid_PathFindingNodeCostInfo, jsize_PathFindingNodeCostInfo)
    PathFindingNodeCostInfo__init_2(this, p_costFromStart, p_costToGoal)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathFindingNodeCostInfo__m_setCostToEnd_1__pL%(this%, p_costToEnd%)
    Local l_costToEnd%
    l_costToEnd = p_costToEnd
    PathFindingNodeCostInfo__uset_costToEndP(this, l_costToEnd)
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfo__m_setTotalCost_1__pL%(this%, p_totalCost%)
    Local l_totalCost%
    l_totalCost = p_totalCost
    PathFindingNodeCostInfo__uset_totalCostP(this, l_totalCost)
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfo__m_setCalculatedTotalCost_0%(this%)
    PathFindingNodeCostInfo__uset_totalCostP(this, (PathFindingNodeCostInfo__uget_costFromStartP(this) + PathFindingNodeCostInfo__uget_costToEndP(this)))
    If (PathFindingNodeCostInfo__uget_totalCostP(this) > jgetf_MAX_NODE_COST(PathFindingNodeCostInfo__uget_pathFindingNodeCostInfoData(this))) Then
        jthrow(Exception__new_1(jr_str(jls_8b1e101d71f735a2)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfo__m_setCostFromStart_1__pL%(this%, p_cost%)
    Local l_cost%
    l_cost = p_cost
    PathFindingNodeCostInfo__uset_costFromStartP(this, l_cost)
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfo__m_addCostFromStart_1__pL%(this%, p_cost%)
    Local l_cost%
    l_cost = p_cost
    PathFindingNodeCostInfo__uset_costFromStartP(this, (PathFindingNodeCostInfo__uget_costFromStartP(this) + l_cost))
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfo__m_compareTo_1__pO%(this%, p_pathFindingNodeCostInfo%)
    Local l_pathFindingNodeCostInfo%
    l_pathFindingNodeCostInfo = p_pathFindingNodeCostInfo
    If (PathFindingNodeCostInfo__uget_totalCostP(this) < jgetf_totalCostP(l_pathFindingNodeCostInfo)) Then
        Return ($FFFFFFFF)
    ElseIf (PathFindingNodeCostInfo__uget_totalCostP(this) > jgetf_totalCostP(l_pathFindingNodeCostInfo)) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfo__m_toString_0%(this%)
    Local l_stringBuffer%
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
    jm_append_1__hS(l_stringBuffer, jr_str(jls_d784bdafcdb51726))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hL(l_stringBuffer, PathFindingNodeCostInfo__uget_costFromStartP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_06c80becc4daf90c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hL(l_stringBuffer, PathFindingNodeCostInfo__uget_costToEndP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_c2346b759d0ffd07))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hL(l_stringBuffer, PathFindingNodeCostInfo__uget_totalCostP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_06c80becc4daf90c " CostToEnd: "
; jstr jls_8b1e101d71f735a2 "Max Cost Exceeded"
; jstr jls_c2346b759d0ffd07 " TotalCost: "
; jstr jls_d784bdafcdb51726 "CostFromStart: "

