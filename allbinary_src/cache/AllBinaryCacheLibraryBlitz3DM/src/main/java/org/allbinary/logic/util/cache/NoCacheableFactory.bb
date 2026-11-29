; jpackage org.allbinary.logic.util.cache
; jclass NoCacheableFactory extends Object implements CacheableInterfaceFactoryInterface
Global NoCacheableFactory__sinit% = 0
Function NoCacheableFactory__clinit%()
    If (NoCacheableFactory__sinit <> 0) Then
        Return 0
    EndIf
    NoCacheableFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NoCacheableFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoCacheableFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoCacheableFactory__initFields(this)
    Return 0
    Return 0
End Function
Function NoCacheableFactory__new_0%()
    Local this%
    NoCacheableFactory__clinit()
    this = jnew(jcid_NoCacheableFactory, jsize_NoCacheableFactory)
    NoCacheableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoCacheableFactory__m_getInstance_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    jthrow(Exception__new_1(jr_str(jls_f08ae63c963216c7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_f08ae63c963216c7 "This Factory Does Not"

