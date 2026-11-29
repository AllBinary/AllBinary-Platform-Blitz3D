; jpackage org.allbinary.image
; jclass GameFeatureImageCacheFactory extends Object
Global GameFeatureImageCacheFactory__sinit% = 0
Function GameFeatureImageCacheFactory__clinit%()
    If (GameFeatureImageCacheFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameFeatureImageCacheFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameFeatureImageCacheFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameFeatureImageCacheFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameFeatureImageCacheFactory__initFields(this)
    Return 0
End Function
Function GameFeatureImageCacheFactory__new_0%()
    Local this%
    GameFeatureImageCacheFactory__clinit()
    this = jnew(jcid_GameFeatureImageCacheFactory, jsize_GameFeatureImageCacheFactory)
    GameFeatureImageCacheFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameFeatureImageCacheFactory__s_getInstance_0%()
    GameFeatureImageCacheFactory__clinit()
    Return ImageCacheFactory__s_getInstance_0()
    Return 0
    Return 0
End Function
Function GameFeatureImageCacheFactory__s_init_0%()
    GameFeatureImageCacheFactory__clinit()
    ImageCacheFactory__s_init_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameFeatureImageCacheFactory__s_releaseAll_0%()
    GameFeatureImageCacheFactory__clinit()
    jm_releaseAll_0(ImageCacheFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

