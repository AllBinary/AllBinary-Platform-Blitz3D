; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass BasicGeographicMapExtractedPathsCacheFactory extends BaseBasicArrayListCache
; jfield BasicGeographicMapExtractedPathsCacheFactory maxConcurrentPaths maxPaths
Global BasicGeographicMapExtractedPathsCacheFactory__sinit% = 0
Global BasicGeographicMapExtractedPathsCacheFactory__sv_instance% = 0
Function BasicGeographicMapExtractedPathsCacheFactory__sget_instance%()
    BasicGeographicMapExtractedPathsCacheFactory__clinit()
    Return BasicGeographicMapExtractedPathsCacheFactory__sv_instance
    Return 0
End Function
Function BasicGeographicMapExtractedPathsCacheFactory__sset_instance%(v%)
    BasicGeographicMapExtractedPathsCacheFactory__clinit()
    BasicGeographicMapExtractedPathsCacheFactory__sv_instance = v
    Return v
    Return 0
End Function
Function BasicGeographicMapExtractedPathsCacheFactory__clinit%()
    If (BasicGeographicMapExtractedPathsCacheFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicGeographicMapExtractedPathsCacheFactory__sinit = 1
    BaseBasicArrayListCache__clinit()
    BasicGeographicMapExtractedPathsCacheFactory__sv_instance = BasicGeographicMapExtractedPathsCacheFactory__new_0()
    Return 0
    Return 0
End Function
Function BasicGeographicMapExtractedPathsCacheFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicGeographicMapExtractedPathsCacheFactory__s_getInstance_0%()
    BasicGeographicMapExtractedPathsCacheFactory__clinit()
    Return BasicGeographicMapExtractedPathsCacheFactory__sget_instance()
    Return 0
    Return 0
End Function
Function BasicGeographicMapExtractedPathsCacheFactory__init_0%(this%)
    BaseBasicArrayListCache__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGeographicMapExtractedPathsCacheFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BasicGeographicMapExtractedPathsCacheFactory__new_0%()
    Local this%
    BasicGeographicMapExtractedPathsCacheFactory__clinit()
    this = jnew(jcid_BasicGeographicMapExtractedPathsCacheFactory, jsize_BasicGeographicMapExtractedPathsCacheFactory)
    BasicGeographicMapExtractedPathsCacheFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGeographicMapExtractedPathsCacheFactory__m_init_2__pII%(this%, p_maxConcurrentPaths%, p_maxPaths%)
    Local l_maxConcurrentPaths%, l_maxPaths%, l_index%, jfirst_N66640%
    l_maxConcurrentPaths = p_maxConcurrentPaths
    l_maxPaths = p_maxPaths
    If (l_maxConcurrentPaths <> BasicGeographicMapExtractedPathsCacheFactory__uget_maxConcurrentPaths(this)) Then
        l_index = l_maxConcurrentPaths
        jfirst_N66640 = 1
        Repeat
            If (Not jfirst_N66640) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N66640 = 0
            If (Not (l_index >= BasicGeographicMapExtractedPathsCacheFactory__uget_maxConcurrentPaths(this))) Then
                Exit
            EndIf
            jm_add_1__hO__xBasicArrayListS(BasicGeographicMapExtractedPathsCacheFactory__uget_list(this), BasicArrayListS__new_1(l_maxPaths))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        BasicGeographicMapExtractedPathsCacheFactory__uset_maxConcurrentPaths(this, l_maxConcurrentPaths)
    EndIf
    BasicGeographicMapExtractedPathsCacheFactory__uset_maxPaths(this, l_maxPaths)
    Return 0
    Return 0
End Function
Function BasicGeographicMapExtractedPathsCacheFactory__m_getPaths_0%(this%)
    If (jm_size_0(BasicGeographicMapExtractedPathsCacheFactory__uget_list(this)) > 0) Then
        Return jm_removeAt_1__hI(BasicGeographicMapExtractedPathsCacheFactory__uget_list(this), 0)
    Else
        Return BasicArrayListS__new_1(BasicGeographicMapExtractedPathsCacheFactory__uget_maxPaths(this))
    EndIf
    Return 0
    Return 0
End Function
Function BasicGeographicMapExtractedPathsCacheFactory__m_release_1__pO%(this%, p_list%)
    Local l_list%, l_index%, jfirst_N67035%
    l_list = p_list
    l_index = (jm_size_0(l_list) - 1)
    jfirst_N67035 = 1
    Repeat
        If (Not jfirst_N67035) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67035 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_release_1__hO__xBasicArrayList(BasicGeographicMapExtractedPathCacheFactory__s_getInstance_0(), jm_get_1__hI(l_list, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xBasicArrayList(BasicGeographicMapExtractedPathsCacheFactory__uget_list(this), l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

