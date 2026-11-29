; jpackage org.allbinary.image.opengles
; jclass OpenGLImageCacheFactory extends Object
Global OpenGLImageCacheFactory__sinit% = 0
Global OpenGLImageCacheFactory__sv_IMAGE_CACHE% = 0
Function OpenGLImageCacheFactory__sget_IMAGE_CACHE%()
    OpenGLImageCacheFactory__clinit()
    Return OpenGLImageCacheFactory__sv_IMAGE_CACHE
    Return 0
End Function
Function OpenGLImageCacheFactory__sset_IMAGE_CACHE%(v%)
    OpenGLImageCacheFactory__clinit()
    OpenGLImageCacheFactory__sv_IMAGE_CACHE = v
    Return v
    Return 0
End Function
Function OpenGLImageCacheFactory__clinit%()
    If (OpenGLImageCacheFactory__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLImageCacheFactory__sinit = 1
    Object__clinit()
    OpenGLImageCacheFactory__sv_IMAGE_CACHE = ImageCache__sget_NULL_IMAGE_CACHE()
    Return 0
    Return 0
End Function
Function OpenGLImageCacheFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLImageCacheFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLImageCacheFactory__initFields(this)
    Return 0
End Function
Function OpenGLImageCacheFactory__new_0%()
    Local this%
    OpenGLImageCacheFactory__clinit()
    this = jnew(jcid_OpenGLImageCacheFactory, jsize_OpenGLImageCacheFactory)
    OpenGLImageCacheFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLImageCacheFactory__s_getInstance_0%()
    OpenGLImageCacheFactory__clinit()
    Return OpenGLImageCacheFactory__sget_IMAGE_CACHE()
    Return 0
    Return 0
End Function
Function OpenGLImageCacheFactory__s_init_0%()
    OpenGLImageCacheFactory__clinit()
    If (OpenGLImageCacheFactory__sget_IMAGE_CACHE() = 0) Then
    EndIf
    Return 0
    Return 0
End Function

