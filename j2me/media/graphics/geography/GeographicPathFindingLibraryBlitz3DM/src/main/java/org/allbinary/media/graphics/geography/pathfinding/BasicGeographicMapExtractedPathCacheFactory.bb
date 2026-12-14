; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass BasicGeographicMapExtractedPathCacheFactory extends BaseBasicArrayListCache
; jfield BasicGeographicMapExtractedPathCacheFactory maxConcurrentPaths maxPaths
Global BasicGeographicMapExtractedPathCacheFactory__sinit% = 0
Global BasicGeographicMapExtractedPathCacheFactory__sv_instance% = 0
Function BasicGeographicMapExtractedPathCacheFactory__sget_instance%()
    BasicGeographicMapExtractedPathCacheFactory__clinit()
    Return BasicGeographicMapExtractedPathCacheFactory__sv_instance
    Return 0
End Function
Function BasicGeographicMapExtractedPathCacheFactory__sset_instance%(v%)
    BasicGeographicMapExtractedPathCacheFactory__clinit()
    BasicGeographicMapExtractedPathCacheFactory__sv_instance = v
    Return v
    Return 0
End Function
Function BasicGeographicMapExtractedPathCacheFactory__clinit%()
    If (BasicGeographicMapExtractedPathCacheFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicGeographicMapExtractedPathCacheFactory__sinit = 1
    BaseBasicArrayListCache__clinit()
    BasicGeographicMapExtractedPathCacheFactory__sv_instance = BasicGeographicMapExtractedPathCacheFactory__new_0()
    Return 0
    Return 0
End Function
Function BasicGeographicMapExtractedPathCacheFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicGeographicMapExtractedPathCacheFactory__s_getInstance_0%()
    BasicGeographicMapExtractedPathCacheFactory__clinit()
    Return BasicGeographicMapExtractedPathCacheFactory__sget_instance()
    Return 0
    Return 0
End Function
Function BasicGeographicMapExtractedPathCacheFactory__init_0%(this%)
    BaseBasicArrayListCache__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGeographicMapExtractedPathCacheFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BasicGeographicMapExtractedPathCacheFactory__new_0%()
    Local this%
    BasicGeographicMapExtractedPathCacheFactory__clinit()
    this = jnew(jcid_BasicGeographicMapExtractedPathCacheFactory, jsize_BasicGeographicMapExtractedPathCacheFactory)
    BasicGeographicMapExtractedPathCacheFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGeographicMapExtractedPathCacheFactory__m_init_2__pII%(this%, p_maxConcurrentPaths%, p_maxPaths%)
    Local l_maxConcurrentPaths%, l_maxPaths%, l_index%, jfirst_N66590%
    l_maxConcurrentPaths = p_maxConcurrentPaths
    l_maxPaths = p_maxPaths
    If (l_maxConcurrentPaths <> BasicGeographicMapExtractedPathCacheFactory__uget_maxConcurrentPaths(this)) Then
        l_index = l_maxConcurrentPaths
        jfirst_N66590 = 1
        Repeat
            If (Not jfirst_N66590) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N66590 = 0
            If (Not (l_index >= BasicGeographicMapExtractedPathCacheFactory__uget_maxConcurrentPaths(this))) Then
                Exit
            EndIf
            jm_add_1__hO__xBasicArrayListS(BasicGeographicMapExtractedPathCacheFactory__uget_list(this), BasicArrayListS__new_1(l_maxPaths))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        BasicGeographicMapExtractedPathCacheFactory__uset_maxConcurrentPaths(this, l_maxConcurrentPaths)
    EndIf
    BasicGeographicMapExtractedPathCacheFactory__uset_maxPaths(this, l_maxPaths)
    Return 0
    Return 0
End Function
Function BasicGeographicMapExtractedPathCacheFactory__m_getPath_0%(this%)
    If (jm_size_0(BasicGeographicMapExtractedPathCacheFactory__uget_list(this)) > 0) Then
        Return jm_removeAt_1__hI(BasicGeographicMapExtractedPathCacheFactory__uget_list(this), 0)
    Else
        Return BasicArrayListS__new_1(BasicGeographicMapExtractedPathCacheFactory__uget_maxPaths(this))
    EndIf
    Return 0
    Return 0
End Function
Function BasicGeographicMapExtractedPathCacheFactory__m_release_1__pO%(this%, p_list%)
    Local l_list%
    l_list = p_list
    jm_clear_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xBasicArrayList(BasicGeographicMapExtractedPathCacheFactory__uget_list(this), l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

