; jpackage org.allbinary.animation.image
; jclass ImageArrayRotationAnimationCacheable extends AdjustedImageArrayRotationAnimation implements CacheableInterface
Global ImageArrayRotationAnimationCacheable__sinit% = 0
Function ImageArrayRotationAnimationCacheable__clinit%()
    If (ImageArrayRotationAnimationCacheable__sinit <> 0) Then
        Return 0
    EndIf
    ImageArrayRotationAnimationCacheable__sinit = 1
    AdjustedImageArrayRotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationCacheable__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationCacheable__init_2%(this%, p_anyType%, p_animationBehavior%)
    Local l_anyType%, l_animationBehavior%
    l_anyType = p_anyType
    l_animationBehavior = p_animationBehavior
    AdjustedImageArrayRotationAnimation__init_6(this, jm_getImageArray_0((l_anyType)), jm_getAngleInfoP_0((l_anyType)), jm_getTotalAngle_0((l_anyType)), jm_getDx_0((l_anyType)), jm_getDy_0((l_anyType)), l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayRotationAnimationCacheable__initFields(this)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationCacheable__new_2%(p_anyType%, p_animationBehavior%)
    Local this%
    ImageArrayRotationAnimationCacheable__clinit()
    this = jnew(jcid_ImageArrayRotationAnimationCacheable, jsize_ImageArrayRotationAnimationCacheable)
    ImageArrayRotationAnimationCacheable__init_2(this, p_anyType, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageArrayRotationAnimationCacheable__m_getKey_0%(this%)
    Return jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationCacheable__m_toString_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

