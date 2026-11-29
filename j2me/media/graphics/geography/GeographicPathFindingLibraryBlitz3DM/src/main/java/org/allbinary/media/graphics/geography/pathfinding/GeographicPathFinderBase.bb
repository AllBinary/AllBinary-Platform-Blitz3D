; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass GeographicPathFinderBase extends Object
; jfield GeographicPathFinderBase commonStrings
Global GeographicPathFinderBase__sinit% = 0
Global GeographicPathFinderBase__sv_NULL_GEOGRAPHIC_PATH_FINDER_BASE% = 0
Function GeographicPathFinderBase__sget_NULL_GEOGRAPHIC_PATH_FINDER_BASE%()
    GeographicPathFinderBase__clinit()
    Return GeographicPathFinderBase__sv_NULL_GEOGRAPHIC_PATH_FINDER_BASE
    Return 0
End Function
Function GeographicPathFinderBase__sset_NULL_GEOGRAPHIC_PATH_FINDER_BASE%(v%)
    GeographicPathFinderBase__clinit()
    GeographicPathFinderBase__sv_NULL_GEOGRAPHIC_PATH_FINDER_BASE = v
    Return v
    Return 0
End Function
Function GeographicPathFinderBase__clinit%()
    If (GeographicPathFinderBase__sinit <> 0) Then
        Return 0
    EndIf
    GeographicPathFinderBase__sinit = 1
    Object__clinit()
    GeographicPathFinderBase__sv_NULL_GEOGRAPHIC_PATH_FINDER_BASE = GeographicPathFinderBase__new_0()
    Return 0
    Return 0
End Function
Function GeographicPathFinderBase__initFields%(this%)
    GeographicPathFinderBase__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicPathFinderBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GeographicPathFinderBase__initFields(this)
    Return 0
End Function
Function GeographicPathFinderBase__new_0%()
    Local this%
    GeographicPathFinderBase__clinit()
    this = jnew(jcid_GeographicPathFinderBase, jsize_GeographicPathFinderBase)
    GeographicPathFinderBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicPathFinderBase__m_searchTotalPath_3__pOOI%(this%, p_startPathFindingNodeList%, p_endPathFindingNodeList%, p_totalPaths%)
    Local l_startPathFindingNodeList%, l_endPathFindingNodeList%, l_totalPaths%
    l_startPathFindingNodeList = p_startPathFindingNodeList
    l_endPathFindingNodeList = p_endPathFindingNodeList
    l_totalPaths = p_totalPaths
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicPathFinderBase__m_searchTotalPathN_4__pOOIO%(this%, p_startPathFindingNodeList%, p_endPathFindingNodeList%, p_totalPaths%, p_multipassState%)
    Local l_startPathFindingNodeList%, l_endPathFindingNodeList%, l_totalPaths%, l_multipassState%
    l_startPathFindingNodeList = p_startPathFindingNodeList
    l_endPathFindingNodeList = p_endPathFindingNodeList
    l_totalPaths = p_totalPaths
    l_multipassState = p_multipassState
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

