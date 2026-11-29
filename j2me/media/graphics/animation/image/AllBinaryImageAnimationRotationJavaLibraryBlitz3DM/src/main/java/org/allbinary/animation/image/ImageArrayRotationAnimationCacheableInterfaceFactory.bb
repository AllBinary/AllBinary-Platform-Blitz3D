; jpackage org.allbinary.animation.image
; jclass ImageArrayRotationAnimationCacheableInterfaceFactory extends Object implements CacheableInterfaceFactoryInterface
Global ImageArrayRotationAnimationCacheableInterfaceFactory__sinit% = 0
Function ImageArrayRotationAnimationCacheableInterfaceFactory__clinit%()
    If (ImageArrayRotationAnimationCacheableInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    ImageArrayRotationAnimationCacheableInterfaceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationCacheableInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationCacheableInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImageArrayRotationAnimationCacheableInterfaceFactory__initFields(this)
    Return 0
End Function
Function ImageArrayRotationAnimationCacheableInterfaceFactory__new_0%()
    Local this%
    ImageArrayRotationAnimationCacheableInterfaceFactory__clinit()
    this = jnew(jcid_ImageArrayRotationAnimationCacheableInterfaceFactory, jsize_ImageArrayRotationAnimationCacheableInterfaceFactory)
    ImageArrayRotationAnimationCacheableInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageArrayRotationAnimationCacheableInterfaceFactory__m_getInstance_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return ImageArrayRotationAnimationCacheable__new_2(l_key, AnimationBehavior__s_getInstance_0())
    Return 0
    Return 0
End Function

