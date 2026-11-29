; jpackage org.allbinary.logic.util.cache
; jclass CacheInterfaceFactory extends Object
Global CacheInterfaceFactory__sinit% = 0
Function CacheInterfaceFactory__clinit%()
    If (CacheInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    CacheInterfaceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CacheInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CacheInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CacheInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CacheInterfaceFactory__new_0%()
    Local this%
    CacheInterfaceFactory__clinit()
    this = jnew(jcid_CacheInterfaceFactory, jsize_CacheInterfaceFactory)
    CacheInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CacheInterfaceFactory__s_getInstance_2__pOO%(p_cacheType%, p_cachePolicy%)
    Local l_cacheType%, l_cachePolicy%
    CacheInterfaceFactory__clinit()
    l_cacheType = p_cacheType
    l_cachePolicy = p_cachePolicy
    jthrow(Exception__new_1(jr_concat(jr_str(jls_93c028e4b1d2beb3), jm_toString_0(l_cacheType))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_93c028e4b1d2beb3 "No such "

