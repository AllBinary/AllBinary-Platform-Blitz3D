; jpackage org.allbinary.media.image.cache
; jclass BufferedImageCacheableFactory extends Object implements CacheableInterfaceFactoryInterface
Global BufferedImageCacheableFactory__sinit% = 0
Function BufferedImageCacheableFactory__clinit%()
    If (BufferedImageCacheableFactory__sinit <> 0) Then
        Return 0
    EndIf
    BufferedImageCacheableFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BufferedImageCacheableFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BufferedImageCacheableFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedImageCacheableFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BufferedImageCacheableFactory__new_0%()
    Local this%
    BufferedImageCacheableFactory__clinit()
    this = jnew(jcid_BufferedImageCacheableFactory, jsize_BufferedImageCacheableFactory)
    BufferedImageCacheableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BufferedImageCacheableFactory__m_getInstance_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return BufferedImageCacheable__new_1(l_key)
    Return 0
    Return 0
End Function

