; jpackage org.allbinary.image
; jclass ImageCacheFactory extends Object
Global ImageCacheFactory__sinit% = 0
Global ImageCacheFactory__sv_IMAGE_CACHE% = 0
Function ImageCacheFactory__sget_IMAGE_CACHE%()
    ImageCacheFactory__clinit()
    Return ImageCacheFactory__sv_IMAGE_CACHE
    Return 0
End Function
Function ImageCacheFactory__sset_IMAGE_CACHE%(v%)
    ImageCacheFactory__clinit()
    ImageCacheFactory__sv_IMAGE_CACHE = v
    Return v
    Return 0
End Function
Function ImageCacheFactory__clinit%()
    If (ImageCacheFactory__sinit <> 0) Then
        Return 0
    EndIf
    ImageCacheFactory__sinit = 1
    Object__clinit()
    ImageCacheFactory__sv_IMAGE_CACHE = ImageCache__new_0()
    Return 0
    Return 0
End Function
Function ImageCacheFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageCacheFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImageCacheFactory__initFields(this)
    Return 0
End Function
Function ImageCacheFactory__new_0%()
    Local this%
    ImageCacheFactory__clinit()
    this = jnew(jcid_ImageCacheFactory, jsize_ImageCacheFactory)
    ImageCacheFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageCacheFactory__s_getInstance_0%()
    ImageCacheFactory__clinit()
    Return ImageCacheFactory__sget_IMAGE_CACHE()
    Return 0
    Return 0
End Function
Function ImageCacheFactory__s_init_0%()
    ImageCacheFactory__clinit()
    Return 0
    Return 0
End Function

