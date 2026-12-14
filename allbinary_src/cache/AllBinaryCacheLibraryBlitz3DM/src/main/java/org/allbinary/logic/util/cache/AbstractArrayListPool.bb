; jpackage org.allbinary.logic.util.cache
; jclass AbstractArrayListPool extends Object implements PoolInterface
; jfield AbstractArrayListPool commonStrings buffers cacheableInterfaceFactoryInterface
Global AbstractArrayListPool__sinit% = 0
Function AbstractArrayListPool__clinit%()
    If (AbstractArrayListPool__sinit <> 0) Then
        Return 0
    EndIf
    AbstractArrayListPool__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbstractArrayListPool__initFields%(this%)
    AbstractArrayListPool__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbstractArrayListPool__uset_buffers(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbstractArrayListPool__init_1%(this%, p_cacheableInterfaceFactoryInterface%)
    Local l_cacheableInterfaceFactoryInterface%
    l_cacheableInterfaceFactoryInterface = p_cacheableInterfaceFactoryInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbstractArrayListPool__initFields(this)
    AbstractArrayListPool__uset_cacheableInterfaceFactoryInterface(this, l_cacheableInterfaceFactoryInterface)
    Return 0
    Return 0
End Function
Function AbstractArrayListPool__new_1%(p_cacheableInterfaceFactoryInterface%)
    Local this%
    AbstractArrayListPool__clinit()
    this = jnew(jcid_AbstractArrayListPool, jsize_AbstractArrayListPool)
    AbstractArrayListPool__init_1(this, p_cacheableInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbstractArrayListPool__m_clear_0%(this%)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(AbstractArrayListPool__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbstractArrayListPool__m_remove_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(AbstractArrayListPool__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbstractArrayListPool__m_add_1__pO%(this%, p_cacheableInterface%)
    Local l_cacheableInterface%
    l_cacheableInterface = p_cacheableInterface
    jm_add_1__hO__xCacheableInterface(AbstractArrayListPool__uget_buffers(this), l_cacheableInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbstractArrayListPool__m_addArray_1__pA%(this%, p_cacheableInterfaces%)
    Local l_cacheableInterfaces%, l_index%, jfirst_N67341%
    l_cacheableInterfaces = p_cacheableInterfaces
    l_index = 0
    jfirst_N67341 = 1
    Repeat
        If (Not jfirst_N67341) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67341 = 0
        If (Not (l_index < jr_alen(l_cacheableInterfaces))) Then
            Exit
        EndIf
        jm_add_1__hO(AbstractArrayListPool__uget_buffers(this), jr_aget(l_cacheableInterfaces, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

