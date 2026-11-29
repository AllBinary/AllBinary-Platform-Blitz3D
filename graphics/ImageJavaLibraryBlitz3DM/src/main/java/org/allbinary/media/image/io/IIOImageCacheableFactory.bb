; jpackage org.allbinary.media.image.io
; jclass IIOImageCacheableFactory extends Object implements CacheableInterfaceFactoryInterface
Global IIOImageCacheableFactory__sinit% = 0
Function IIOImageCacheableFactory__clinit%()
    If (IIOImageCacheableFactory__sinit <> 0) Then
        Return 0
    EndIf
    IIOImageCacheableFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function IIOImageCacheableFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function IIOImageCacheableFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    IIOImageCacheableFactory__initFields(this)
    Return 0
    Return 0
End Function
Function IIOImageCacheableFactory__new_0%()
    Local this%
    IIOImageCacheableFactory__clinit()
    this = jnew(jcid_IIOImageCacheableFactory, jsize_IIOImageCacheableFactory)
    IIOImageCacheableFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IIOImageCacheableFactory__m_getInstance_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return IIOImageCacheable__new_1(l_key)
    Return 0
    Return 0
End Function

