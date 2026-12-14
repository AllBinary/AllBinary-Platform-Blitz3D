; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass PathFindingInfo extends Object implements PathFindingInfoInterface
; jfield PathFindingInfo pathFinder startPathFindingNodeList endPathFindingNodeList pathFindingNodeCostInfoFactoryInterface
Global PathFindingInfo__sinit% = 0
Global PathFindingInfo__sv_NULL_PATH_FINDING_INFO% = 0
Function PathFindingInfo__sget_NULL_PATH_FINDING_INFO%()
    PathFindingInfo__clinit()
    Return PathFindingInfo__sv_NULL_PATH_FINDING_INFO
    Return 0
End Function
Function PathFindingInfo__sset_NULL_PATH_FINDING_INFO%(v%)
    PathFindingInfo__clinit()
    PathFindingInfo__sv_NULL_PATH_FINDING_INFO = v
    Return v
    Return 0
End Function
Function PathFindingInfo__clinit%()
    If (PathFindingInfo__sinit <> 0) Then
        Return 0
    EndIf
    PathFindingInfo__sinit = 1
    Object__clinit()
    PathFindingInfo__sv_NULL_PATH_FINDING_INFO = PathFindingInfo__new_3(PathFindingNodeCostInfoFactoryBase__sget_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE(), jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()), jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function PathFindingInfo__initFields%(this%)
    PathFindingInfo__uset_pathFinder(this, GeographicPathFinderBase__sget_NULL_GEOGRAPHIC_PATH_FINDER_BASE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingInfo__init_3%(this%, p_pathFindingNodeCostInfoFactoryInterface%, p_startPathFindingNodeList%, p_endPathFindingNodeList%)
    Local l_pathFindingNodeCostInfoFactoryInterface%, l_startPathFindingNodeList%, l_endPathFindingNodeList%
    l_pathFindingNodeCostInfoFactoryInterface = p_pathFindingNodeCostInfoFactoryInterface
    l_startPathFindingNodeList = p_startPathFindingNodeList
    l_endPathFindingNodeList = p_endPathFindingNodeList
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingInfo__initFields(this)
    PathFindingInfo__uset_pathFindingNodeCostInfoFactoryInterface(this, l_pathFindingNodeCostInfoFactoryInterface)
    PathFindingInfo__uset_startPathFindingNodeList(this, l_startPathFindingNodeList)
    PathFindingInfo__uset_endPathFindingNodeList(this, l_endPathFindingNodeList)
    Return 0
    Return 0
End Function
Function PathFindingInfo__new_3%(p_pathFindingNodeCostInfoFactoryInterface%, p_startPathFindingNodeList%, p_endPathFindingNodeList%)
    Local this%
    PathFindingInfo__clinit()
    this = jnew(jcid_PathFindingInfo, jsize_PathFindingInfo)
    PathFindingInfo__init_3(this, p_pathFindingNodeCostInfoFactoryInterface, p_startPathFindingNodeList, p_endPathFindingNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathFindingInfo__m_getStartPathFindingNodeList_0%(this%)
    Return PathFindingInfo__uget_startPathFindingNodeList(this)
    Return 0
    Return 0
End Function
Function PathFindingInfo__m_getEndPathFindingNodeList_0%(this%)
    Return PathFindingInfo__uget_endPathFindingNodeList(this)
    Return 0
    Return 0
End Function
Function PathFindingInfo__m_getPathFinder_0%(this%)
    Return PathFindingInfo__uget_pathFinder(this)
    Return 0
    Return 0
End Function
Function PathFindingInfo__m_addStartPathFindingNode_1__pO%(this%, p_startPathFindingNode%)
    Local l_startPathFindingNode%
    l_startPathFindingNode = p_startPathFindingNode
    jm_add_1__hO__xPathFindingNode(PathFindingInfo__uget_startPathFindingNodeList(this), l_startPathFindingNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingInfo__m_addEndPathFindingNode_1__pO%(this%, p_endPathFindingNode%)
    Local l_endPathFindingNode%
    l_endPathFindingNode = p_endPathFindingNode
    jm_add_1__hO__xPathFindingNode(PathFindingInfo__uget_endPathFindingNodeList(this), l_endPathFindingNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingInfo__m_setPathFinder_1__pO%(this%, p_pathFinder%)
    Local l_pathFinder%
    l_pathFinder = p_pathFinder
    PathFindingInfo__uset_pathFinder(this, l_pathFinder)
    Return 0
    Return 0
End Function
Function PathFindingInfo__m_getPathFindingNodeCostInfoFactoryInterface_0%(this%)
    Return PathFindingInfo__uget_pathFindingNodeCostInfoFactoryInterface(this)
    Return 0
    Return 0
End Function

