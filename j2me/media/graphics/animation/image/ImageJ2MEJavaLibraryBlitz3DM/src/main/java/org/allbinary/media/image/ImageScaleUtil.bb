; jpackage org.allbinary.media.image
; jclass ImageScaleUtil extends Object
Global ImageScaleUtil__sinit% = 0
Global ImageScaleUtil__sv_instance% = 0
Function ImageScaleUtil__sget_instance%()
    ImageScaleUtil__clinit()
    Return ImageScaleUtil__sv_instance
    Return 0
End Function
Function ImageScaleUtil__sset_instance%(v%)
    ImageScaleUtil__clinit()
    ImageScaleUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageScaleUtil__clinit%()
    If (ImageScaleUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageScaleUtil__sinit = 1
    Object__clinit()
    ImageScaleUtil__sv_instance = ImageScaleUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageScaleUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageScaleUtil__s_getInstance_0%()
    ImageScaleUtil__clinit()
    Return ImageScaleUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageScaleUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageScaleUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ImageScaleUtil__new_0%()
    Local this%
    ImageScaleUtil__clinit()
    this = jnew(jcid_ImageScaleUtil, jsize_ImageScaleUtil)
    ImageScaleUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageScaleUtil__m_createImage2_7__pOODDDDZ%(this%, p_imageCache%, p_originalImage%, p_scaleNominatorX%, p_scaleDenominatorX%, p_scaleNominatorY%, p_scaleDenominatorY%, p_cached%)
    Local l_imageCache%, l_originalImage%, l_scaleNominatorX%, l_scaleDenominatorX%, l_scaleNominatorY%
    Local l_scaleDenominatorY%, l_cached%
    l_imageCache = p_imageCache
    l_originalImage = p_originalImage
    l_scaleNominatorX = p_scaleNominatorX
    l_scaleDenominatorX = p_scaleDenominatorX
    l_scaleNominatorY = p_scaleNominatorY
    l_scaleDenominatorY = p_scaleDenominatorY
    l_cached = p_cached
    Return jm_createImage3_8__hOODDDDZZ__xImageCache_Image_float_float_float_float_boolean_boolean(this, l_imageCache, l_originalImage, l_scaleNominatorX, l_scaleDenominatorX, l_scaleNominatorY, l_scaleDenominatorY, l_cached, 1)
    Return 0
    Return 0
End Function
Function ImageScaleUtil__m_createImage3_8__pOODDDDZZ%(this%, p_imageCache%, p_originalImage%, p_scaleNominatorX%, p_scaleDenominatorX%, p_scaleNominatorY%, p_scaleDenominatorY%, p_cached%, p_mutable%)
    Local l_imageCache%, l_originalImage%, l_scaleNominatorX%, l_scaleDenominatorX%, l_scaleNominatorY%
    Local l_scaleDenominatorY%, l_cached%, l_mutable%
    l_imageCache = p_imageCache
    l_originalImage = p_originalImage
    l_scaleNominatorX = p_scaleNominatorX
    l_scaleDenominatorX = p_scaleDenominatorX
    l_scaleNominatorY = p_scaleNominatorY
    l_scaleDenominatorY = p_scaleDenominatorY
    l_cached = p_cached
    l_mutable = p_mutable
    Return l_originalImage
    Return 0
    Return 0
End Function

