; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass PathCacheFactory extends Object
; jfield PathCacheFactory basicArrayListUtil hashtable
Global PathCacheFactory__sinit% = 0
Global PathCacheFactory__sv_pathFactory% = 0
Function PathCacheFactory__sget_pathFactory%()
    PathCacheFactory__clinit()
    Return PathCacheFactory__sv_pathFactory
    Return 0
End Function
Function PathCacheFactory__sset_pathFactory%(v%)
    PathCacheFactory__clinit()
    PathCacheFactory__sv_pathFactory = v
    Return v
    Return 0
End Function
Function PathCacheFactory__clinit%()
    If (PathCacheFactory__sinit <> 0) Then
        Return 0
    EndIf
    PathCacheFactory__sinit = 1
    Object__clinit()
    PathCacheFactory__sv_pathFactory = PathCacheFactory__new_0()
    Return 0
    Return 0
End Function
Function PathCacheFactory__initFields%(this%)
    PathCacheFactory__uset_basicArrayListUtil(this, BasicArrayListUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathCacheFactory__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathCacheFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathCacheFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PathCacheFactory__new_0%()
    Local this%
    PathCacheFactory__clinit()
    this = jnew(jcid_PathCacheFactory, jsize_PathCacheFactory)
    PathCacheFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathCacheFactory__s_getInstance_0%()
    PathCacheFactory__clinit()
    Return PathCacheFactory__sget_pathFactory()
    Return 0
    Return 0
End Function
Function PathCacheFactory__m_getSize_0%(this%)
    Return jm_size_0(PathCacheFactory__uget_hashtable(this))
    Return 0
    Return 0
End Function
Function PathCacheFactory__m_add_2__pOO%(this%, p_pathId%, p_list%)
    Local l_pathId%, l_list%
    l_pathId = p_pathId
    l_list = p_list
    jm_put_2__hOO__xInteger_BasicArrayList(PathCacheFactory__uget_hashtable(this), l_pathId, l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathCacheFactory__m_remove_1__pO%(this%, p_pathId%)
    Local l_pathId%
    l_pathId = p_pathId
    jm_remove_1__hO__xInteger(PathCacheFactory__uget_hashtable(this), l_pathId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathCacheFactory__m_removeAll_0%(this%)
    jm_clear_0(PathCacheFactory__uget_hashtable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(PathCacheFactory__uget_hashtable(this)) > 0) Then
        jthrow(Exception__new_1(jr_str(jls_fce84e95ae9247cb)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function PathCacheFactory__m_getOrCreate_1__pO%(this%, p_pathIdInteger%)
    Local l_pathIdInteger%, l_listCanBeNull%
    l_pathIdInteger = p_pathIdInteger
    l_listCanBeNull = jm_get_1__hO__xInteger(PathCacheFactory__uget_hashtable(this), l_pathIdInteger)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_listCanBeNull = 0) Then
        l_listCanBeNull = jm_getImmutableInstance_0(PathCacheFactory__uget_basicArrayListUtil(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_listCanBeNull
    Return 0
    Return 0
End Function
; jstr jls_fce84e95ae9247cb "Did not clear"

