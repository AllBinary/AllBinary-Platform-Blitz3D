; jpackage org.allbinary.logic.util.cache
; jclass BasicArrayListCacheable extends BasicArrayListD implements CacheableInterface
Global BasicArrayListCacheable__sinit% = 0
Function BasicArrayListCacheable__clinit%()
    If (BasicArrayListCacheable__sinit <> 0) Then
        Return 0
    EndIf
    BasicArrayListCacheable__sinit = 1
    BasicArrayListD__clinit()
    Return 0
    Return 0
End Function
Function BasicArrayListCacheable__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicArrayListCacheable__init_0%(this%)
    BasicArrayListD__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicArrayListCacheable__initFields(this)
    Return 0
End Function
Function BasicArrayListCacheable__new_0%()
    Local this%
    BasicArrayListCacheable__clinit()
    this = jnew(jcid_BasicArrayListCacheable, jsize_BasicArrayListCacheable)
    BasicArrayListCacheable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicArrayListCacheable__m_getKey_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

