; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass PathFindingNodeCostInfoData extends Object
; jfield PathFindingNodeCostInfoData MAX_TOTAL_COST MAX_NODE_COST
Global PathFindingNodeCostInfoData__sinit% = 0
Global PathFindingNodeCostInfoData__sv_instance% = 0
Function PathFindingNodeCostInfoData__sget_instance%()
    PathFindingNodeCostInfoData__clinit()
    Return PathFindingNodeCostInfoData__sv_instance
    Return 0
End Function
Function PathFindingNodeCostInfoData__sset_instance%(v%)
    PathFindingNodeCostInfoData__clinit()
    PathFindingNodeCostInfoData__sv_instance = v
    Return v
    Return 0
End Function
Function PathFindingNodeCostInfoData__clinit%()
    If (PathFindingNodeCostInfoData__sinit <> 0) Then
        Return 0
    EndIf
    PathFindingNodeCostInfoData__sinit = 1
    Object__clinit()
    PathFindingNodeCostInfoData__sv_instance = PathFindingNodeCostInfoData__new_0()
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfoData__initFields%(this%)
    PathFindingNodeCostInfoData__uset_MAX_TOTAL_COST(this, Integer__sget_MAX_VALUE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingNodeCostInfoData__uset_MAX_NODE_COST(this, jidiv(Integer__sget_MAX_VALUE(), 10000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfoData__s_getInstance_0%()
    PathFindingNodeCostInfoData__clinit()
    Return PathFindingNodeCostInfoData__sget_instance()
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfoData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingNodeCostInfoData__initFields(this)
    Return 0
    Return 0
End Function
Function PathFindingNodeCostInfoData__new_0%()
    Local this%
    PathFindingNodeCostInfoData__clinit()
    this = jnew(jcid_PathFindingNodeCostInfoData, jsize_PathFindingNodeCostInfoData)
    PathFindingNodeCostInfoData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

