; jpackage org.allbinary.animation.image
; jclass ImageArrayRotationAnimationPool extends BasicArrayListResetablePool
Global ImageArrayRotationAnimationPool__sinit% = 0
Global ImageArrayRotationAnimationPool__sv_IMAGE_ROTATION_ANIMATION_POOL% = 0
Function ImageArrayRotationAnimationPool__sget_IMAGE_ROTATION_ANIMATION_POOL%()
    ImageArrayRotationAnimationPool__clinit()
    Return ImageArrayRotationAnimationPool__sv_IMAGE_ROTATION_ANIMATION_POOL
    Return 0
End Function
Function ImageArrayRotationAnimationPool__sset_IMAGE_ROTATION_ANIMATION_POOL%(v%)
    ImageArrayRotationAnimationPool__clinit()
    ImageArrayRotationAnimationPool__sv_IMAGE_ROTATION_ANIMATION_POOL = v
    Return v
    Return 0
End Function
Function ImageArrayRotationAnimationPool__clinit%()
    If (ImageArrayRotationAnimationPool__sinit <> 0) Then
        Return 0
    EndIf
    ImageArrayRotationAnimationPool__sinit = 1
    BasicArrayListResetablePool__clinit()
    ImageArrayRotationAnimationPool__sv_IMAGE_ROTATION_ANIMATION_POOL = ImageArrayRotationAnimationPool__new_1(ImageArrayRotationAnimationCacheableInterfaceFactory__new_0())
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationPool__init_1%(this%, p_cacheableInterfaceFactoryInterface%)
    Local l_cacheableInterfaceFactoryInterface%
    l_cacheableInterfaceFactoryInterface = p_cacheableInterfaceFactoryInterface
    BasicArrayListResetablePool__init_1(this, l_cacheableInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayRotationAnimationPool__initFields(this)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationPool__new_1%(p_cacheableInterfaceFactoryInterface%)
    Local this%
    ImageArrayRotationAnimationPool__clinit()
    this = jnew(jcid_ImageArrayRotationAnimationPool, jsize_ImageArrayRotationAnimationPool)
    ImageArrayRotationAnimationPool__init_1(this, p_cacheableInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageArrayRotationAnimationPool__s_getInstance_0%()
    ImageArrayRotationAnimationPool__clinit()
    Return ImageArrayRotationAnimationPool__sget_IMAGE_ROTATION_ANIMATION_POOL()
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimationPool__m_remove_1__pO%(this%, p_key%)
    Local l_key%, l_cacheableInterface%, l_allBinaryImageRotationAnimationInfo%, l_imageArrayRotationAnimationCacheable%
    l_key = p_key
    l_cacheableInterface = BasicArrayListResetablePool__m_remove_1__hO__xAny(this, l_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allBinaryImageRotationAnimationInfo = l_key
    l_imageArrayRotationAnimationCacheable = (l_cacheableInterface)
    jm_setImageArray_1__hU(l_imageArrayRotationAnimationCacheable, jm_getImageArray_0(l_allBinaryImageRotationAnimationInfo))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_cacheableInterface
    Return 0
    Return 0
End Function

