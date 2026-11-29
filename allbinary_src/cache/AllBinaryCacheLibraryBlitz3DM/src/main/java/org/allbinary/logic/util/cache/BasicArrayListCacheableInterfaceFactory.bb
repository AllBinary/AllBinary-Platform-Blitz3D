; jpackage org.allbinary.logic.util.cache
; jclass BasicArrayListCacheableInterfaceFactory extends Object implements CacheableInterfaceFactoryInterface
Global BasicArrayListCacheableInterfaceFactory__sinit% = 0
Function BasicArrayListCacheableInterfaceFactory__clinit%()
    If (BasicArrayListCacheableInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicArrayListCacheableInterfaceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicArrayListCacheableInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicArrayListCacheableInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicArrayListCacheableInterfaceFactory__initFields(this)
    Return 0
End Function
Function BasicArrayListCacheableInterfaceFactory__new_0%()
    Local this%
    BasicArrayListCacheableInterfaceFactory__clinit()
    this = jnew(jcid_BasicArrayListCacheableInterfaceFactory, jsize_BasicArrayListCacheableInterfaceFactory)
    BasicArrayListCacheableInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicArrayListCacheableInterfaceFactory__m_getInstance_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return BasicArrayListCacheable__new_0()
    Return 0
    Return 0
End Function

