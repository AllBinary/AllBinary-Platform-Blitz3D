; jpackage org.allbinary.logic.util.cache
; jclass IndexedBasicArrayListCache extends BaseBasicArrayListCache implements CacheInterface
; jfield IndexedBasicArrayListCache commonStrings size index
Global IndexedBasicArrayListCache__sinit% = 0
Function IndexedBasicArrayListCache__clinit%()
    If (IndexedBasicArrayListCache__sinit <> 0) Then
        Return 0
    EndIf
    IndexedBasicArrayListCache__sinit = 1
    BaseBasicArrayListCache__clinit()
    Return 0
    Return 0
End Function
Function IndexedBasicArrayListCache__initFields%(this%)
    IndexedBasicArrayListCache__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    IndexedBasicArrayListCache__uset_size(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    IndexedBasicArrayListCache__uset_index(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IndexedBasicArrayListCache__s_createCache_1__pI%(p_size%)
    Local l_size%, l_indexedBasicArrayListCache%
    IndexedBasicArrayListCache__clinit()
    l_size = p_size
    l_indexedBasicArrayListCache = IndexedBasicArrayListCache__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_1__hI(l_indexedBasicArrayListCache, l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_indexedBasicArrayListCache
    Return 0
    Return 0
End Function
Function IndexedBasicArrayListCache__init_0%(this%)
    BaseBasicArrayListCache__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    IndexedBasicArrayListCache__initFields(this)
    Return 0
    Return 0
End Function
Function IndexedBasicArrayListCache__new_0%()
    Local this%
    IndexedBasicArrayListCache__clinit()
    this = jnew(jcid_IndexedBasicArrayListCache, jsize_IndexedBasicArrayListCache)
    IndexedBasicArrayListCache__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IndexedBasicArrayListCache__m_init_1__pI%(this%, p_size%)
    Local l_size%, l_index%, jfirst_N67157%
    l_size = p_size
    If (IndexedBasicArrayListCache__uget_size(this) < l_size) Then
        jm_ensureCapacity_1__hI(IndexedBasicArrayListCache__uget_list(this), l_size)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = (l_size - 1)
        jfirst_N67157 = 1
        Repeat
            If (Not jfirst_N67157) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N67157 = 0
            If (Not (l_index >= IndexedBasicArrayListCache__uget_size(this))) Then
                Exit
            EndIf
            jm_addDefault_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        IndexedBasicArrayListCache__uset_size(this, l_size)
    EndIf
    Return 0
    Return 0
End Function
Function IndexedBasicArrayListCache__m_getAt_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jr_aget(jgetf_objectArray(IndexedBasicArrayListCache__uget_list(this)), l_index)
    Return 0
    Return 0
End Function
Function IndexedBasicArrayListCache__m_addDefault_0%(this%)
    Return 0
    Return 0
End Function
Function IndexedBasicArrayListCache__m_addObject_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    jm_add_1__hO__xAny(IndexedBasicArrayListCache__uget_list(this), l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IndexedBasicArrayListCache__m_add_1__pO%(this%, p_cacheableInterface%)
    Local l_cacheableInterface%
    l_cacheableInterface = p_cacheableInterface
    jm_add_1__hO__xCacheableInterface(IndexedBasicArrayListCache__uget_list(this), l_cacheableInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IndexedBasicArrayListCache__m_addArray_1__pA%(this%, p_cacheableInterfaces%)
    Local l_cacheableInterfaces%
    l_cacheableInterfaces = p_cacheableInterfaces
    jthrow(Exception__new_1(jr_str(jls_c754f32910217750)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IndexedBasicArrayListCache__m_clear_0%(this%)
    IndexedBasicArrayListCache__uset_index(this, 0)
    Return 0
    Return 0
End Function
; jstr jls_c754f32910217750 "No Imple"

