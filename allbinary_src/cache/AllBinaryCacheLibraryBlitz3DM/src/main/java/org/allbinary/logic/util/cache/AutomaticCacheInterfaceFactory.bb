; jpackage org.allbinary.logic.util.cache
; jclass AutomaticCacheInterfaceFactory extends Object
Global AutomaticCacheInterfaceFactory__sinit% = 0
Function AutomaticCacheInterfaceFactory__clinit%()
    If (AutomaticCacheInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    AutomaticCacheInterfaceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AutomaticCacheInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AutomaticCacheInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AutomaticCacheInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AutomaticCacheInterfaceFactory__new_0%()
    Local this%
    AutomaticCacheInterfaceFactory__clinit()
    this = jnew(jcid_AutomaticCacheInterfaceFactory, jsize_AutomaticCacheInterfaceFactory)
    AutomaticCacheInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AutomaticCacheInterfaceFactory__s_getInstance_3__pOOO%(p_cacheableInterfaceFactoryInterface%, p_cacheType%, p_cachePolicy%)
    Local l_cacheableInterfaceFactoryInterface%, l_cacheType%, l_cachePolicy%
    AutomaticCacheInterfaceFactory__clinit()
    l_cacheableInterfaceFactoryInterface = p_cacheableInterfaceFactoryInterface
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

