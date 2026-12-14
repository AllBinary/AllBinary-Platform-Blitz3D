; jpackage org.allbinary.logic.util.cache
; jclass BasicArrayListPool extends AbstractArrayListPool
Global BasicArrayListPool__sinit% = 0
Function BasicArrayListPool__clinit%()
    If (BasicArrayListPool__sinit <> 0) Then
        Return 0
    EndIf
    BasicArrayListPool__sinit = 1
    AbstractArrayListPool__clinit()
    Return 0
    Return 0
End Function
Function BasicArrayListPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicArrayListPool__init_1%(this%, p_cacheableInterfaceFactoryInterface%)
    Local l_cacheableInterfaceFactoryInterface%
    l_cacheableInterfaceFactoryInterface = p_cacheableInterfaceFactoryInterface
    AbstractArrayListPool__init_1(this, l_cacheableInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicArrayListPool__initFields(this)
    Return 0
    Return 0
End Function
Function BasicArrayListPool__new_1%(p_cacheableInterfaceFactoryInterface%)
    Local this%
    BasicArrayListPool__clinit()
    this = jnew(jcid_BasicArrayListPool, jsize_BasicArrayListPool)
    BasicArrayListPool__init_1(this, p_cacheableInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicArrayListPool__m_clear_0%(this%)
    jm_clear_0(BasicArrayListPool__uget_buffers(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicArrayListPool__m_remove_1__pO%(this%, p_key%)
    Local l_key%, l_size%
    l_key = p_key
    l_size = jm_size_0(BasicArrayListPool__uget_buffers(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size > 0) Then
        Return jm_removeAt_1__hI(BasicArrayListPool__uget_buffers(this), (l_size - 1))
    Else
        Return jm_getInstance_1__hO__xAny(BasicArrayListPool__uget_cacheableInterfaceFactoryInterface(this), l_key)
    EndIf
    Return 0
    Return 0
End Function
Function BasicArrayListPool__m_addAll_1__pO%(this%, p_usedList%)
    Local l_usedList%, l_index%, jfirst_N67181%, l_anyType%
    l_usedList = p_usedList
    l_index = jm_size_0(l_usedList)
    jfirst_N67181 = 1
    Repeat
        jfirst_N67181 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_anyType = jr_aget(jgetf_objectArray(l_usedList), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO__xCacheableInterface(this, l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(l_usedList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicArrayListPool__m_releaseUsedBackToPool_1__pO%(this%, p_usedList%)
    Local l_usedList%, l_index%, jfirst_N67421%, l_list%
    l_usedList = p_usedList
    l_index = jm_size_0(l_usedList)
    jfirst_N67421 = 1
    Repeat
        jfirst_N67421 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_list = jr_aget(jgetf_objectArray(l_usedList), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_size_0(l_list) = 0) Then
            jm_removeAt_1__hI(l_usedList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO__xBasicArrayListCacheable(this, l_list)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

