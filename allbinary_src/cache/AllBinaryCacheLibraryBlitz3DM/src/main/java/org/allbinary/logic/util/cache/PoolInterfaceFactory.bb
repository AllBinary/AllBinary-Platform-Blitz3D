; jpackage org.allbinary.logic.util.cache
; jclass PoolInterfaceFactory extends Object
Global PoolInterfaceFactory__sinit% = 0
Function PoolInterfaceFactory__clinit%()
    If (PoolInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    PoolInterfaceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PoolInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PoolInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PoolInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PoolInterfaceFactory__new_0%()
    Local this%
    PoolInterfaceFactory__clinit()
    this = jnew(jcid_PoolInterfaceFactory, jsize_PoolInterfaceFactory)
    PoolInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PoolInterfaceFactory__s_getInstance_3__pOOO%(p_cacheableInterfaceFactoryInterface%, p_poolType%, p_cachePolicy%)
    Local l_cacheableInterfaceFactoryInterface%, l_poolType%, l_cachePolicy%
    PoolInterfaceFactory__clinit()
    l_cacheableInterfaceFactoryInterface = p_cacheableInterfaceFactoryInterface
    l_poolType = p_poolType
    l_cachePolicy = p_cachePolicy
    jthrow(Exception__new_1(jr_concat(jr_str(jls_3553750b384e7539), jm_toString_0(l_poolType))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_3553750b384e7539 "No Such PoolType: "

