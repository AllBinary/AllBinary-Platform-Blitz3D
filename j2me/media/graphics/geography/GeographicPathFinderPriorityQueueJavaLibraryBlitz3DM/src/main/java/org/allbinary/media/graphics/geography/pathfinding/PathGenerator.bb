; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass PathGenerator extends Object implements PathGeneratorInterface
Global PathGenerator__sinit% = 0
Global PathGenerator__sv_SINGLETON% = 0
Function PathGenerator__sget_SINGLETON%()
    PathGenerator__clinit()
    Return PathGenerator__sv_SINGLETON
    Return 0
End Function
Function PathGenerator__sset_SINGLETON%(v%)
    PathGenerator__clinit()
    PathGenerator__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function PathGenerator__clinit%()
    If (PathGenerator__sinit <> 0) Then
        Return 0
    EndIf
    PathGenerator__sinit = 1
    Object__clinit()
    PathGenerator__sv_SINGLETON = PathGenerator__new_0()
    Return 0
    Return 0
End Function
Function PathGenerator__initFields%(this%)
    Return 0
    Return 0
End Function
Function PathGenerator__s_getInstance_0%()
    PathGenerator__clinit()
    Return PathGenerator__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function PathGenerator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathGenerator__initFields(this)
    Return 0
    Return 0
End Function
Function PathGenerator__new_0%()
    Local this%
    PathGenerator__clinit()
    this = jnew(jcid_PathGenerator, jsize_PathGenerator)
    PathGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathGenerator__m_init_2__pOI%(this%, p_geographicMapInterface%, p_totalPaths%)
    Local l_geographicMapInterface%, l_totalPaths%
    l_geographicMapInterface = p_geographicMapInterface
    l_totalPaths = p_totalPaths
    Return 0
    Return 0
End Function
Function PathGenerator__m_getInstanceNoCache_3__pOOI%(this%, p_geographicMapInterface%, p_pathFindingInfo%, p_totalPaths%)
    Local l_geographicMapInterface%, l_pathFindingInfo%, l_totalPaths%, l_geographicMapCellPositionBasicArrayList%
    l_geographicMapInterface = p_geographicMapInterface
    l_pathFindingInfo = p_pathFindingInfo
    l_totalPaths = p_totalPaths
    l_geographicMapCellPositionBasicArrayList = jm_create_3__hOOI__xBasicGeographicMap_PathFindingInfo_int(this, l_geographicMapInterface, l_pathFindingInfo, l_totalPaths)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_geographicMapCellPositionBasicArrayList
    Return 0
    Return 0
End Function
Function PathGenerator__m_createList_4__pOOOI%(this%, p_geographicMapInterface%, p_geographicMapCellHistory%, p_pathFindingInfo%, p_totalPaths%)
    Local l_geographicMapInterface%, l_geographicMapCellHistory%, l_pathFindingInfo%, l_totalPaths%
    l_geographicMapInterface = p_geographicMapInterface
    l_geographicMapCellHistory = p_geographicMapCellHistory
    l_pathFindingInfo = p_pathFindingInfo
    l_totalPaths = p_totalPaths
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathGenerator__m_create_3__pOOI%(this%, p_geographicMapInterface%, p_pathFindingInfo%, p_totalPaths%)
    Local l_geographicMapInterface%, l_pathFindingInfo%, l_totalPaths%, l_startPathFindingNodeList%
    Local l_endPathFindingNodeList%, l_geographicPathFinderInterface%, l_geographicMapCellPositionBasicArrayList%
    l_geographicMapInterface = p_geographicMapInterface
    l_pathFindingInfo = p_pathFindingInfo
    l_totalPaths = p_totalPaths
    l_startPathFindingNodeList = jm_getStartPathFindingNodeList_0(l_pathFindingInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_endPathFindingNodeList = jm_getEndPathFindingNodeList_0(l_pathFindingInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicPathFinderInterface = jm_getPathFinder_0(l_pathFindingInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPositionBasicArrayList = jm_searchTotalPath_3__hOOI__xBasicArrayList_BasicArrayList_int(l_geographicPathFinderInterface, l_startPathFindingNodeList, l_endPathFindingNodeList, l_totalPaths)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_geographicMapCellPositionBasicArrayList
    Return 0
    Return 0
End Function
Function PathGenerator__m_createN_4__pOOIO%(this%, p_geographicMapInterface%, p_pathFindingInfo%, p_totalPaths%, p_multipassState%)
    Local l_geographicMapInterface%, l_pathFindingInfo%, l_totalPaths%, l_multipassState%, l_startPathFindingNodeList%
    Local l_endPathFindingNodeList%, l_geographicPathFinderInterface%, l_geographicMapCellPositionBasicArrayList%
    l_geographicMapInterface = p_geographicMapInterface
    l_pathFindingInfo = p_pathFindingInfo
    l_totalPaths = p_totalPaths
    l_multipassState = p_multipassState
    l_startPathFindingNodeList = jm_getStartPathFindingNodeList_0(l_pathFindingInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_endPathFindingNodeList = jm_getEndPathFindingNodeList_0(l_pathFindingInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicPathFinderInterface = jm_getPathFinder_0(l_pathFindingInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCellPositionBasicArrayList = jm_searchTotalPathN_4__hOOIO__xBasicArrayList_BasicArrayList_int_MultipassState(l_geographicPathFinderInterface, l_startPathFindingNodeList, l_endPathFindingNodeList, l_totalPaths, l_multipassState)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_geographicMapCellPositionBasicArrayList
    Return 0
    Return 0
End Function
Function PathGenerator__m_isValid_2__pOO%(this%, p_pathList%, p_geographicMapCellHistory%)
    Local l_pathList%, l_geographicMapCellHistory%
    l_pathList = p_pathList
    l_geographicMapCellHistory = p_geographicMapCellHistory
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

