; jpackage org.allbinary.graphics.color
; jclass ColorCacheableFactory extends Object implements CacheableInterfaceFactoryInterface
Global ColorCacheableFactory__sinit% = 0
Function ColorCacheableFactory__clinit%()
    If (ColorCacheableFactory__sinit <> 0) Then
        Return 0
    EndIf
    ColorCacheableFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ColorCacheableFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorCacheableFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorCacheableFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ColorCacheableFactory__new_0%()
    Local this%
    ColorCacheableFactory__clinit()
    this = jnew(jcid_ColorCacheableFactory, jsize_ColorCacheableFactory)
    ColorCacheableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorCacheableFactory__m_getInstance_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return ColorCacheable__new_1(l_key)
    Return 0
    Return 0
End Function

