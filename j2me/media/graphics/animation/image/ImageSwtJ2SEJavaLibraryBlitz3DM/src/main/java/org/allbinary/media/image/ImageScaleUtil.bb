; jpackage org.allbinary.media.image
; jclass ImageScaleUtil extends Object
; jfield ImageScaleUtil logUtil commonStrings imageCopyUtil gameFeatureFactory features NO_COPY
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
    ImageScaleUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageScaleUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageScaleUtil__uset_imageCopyUtil(this, ImageCopyUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageScaleUtil__uset_gameFeatureFactory(this, GameFeatureFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageScaleUtil__uset_features(this, Features__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageScaleUtil__uset_NO_COPY(this, jr_str(jls_a41b5608ca335377))
    If (jexc <> 0) Then
        Return 0
    EndIf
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
    Local l_scaleDenominatorY%, l_cached%, l_mutable%, l_width%, l_height%, l_scaleX%, l_scaleY%
    Local l_scaledImage%
    l_imageCache = p_imageCache
    l_originalImage = p_originalImage
    l_scaleNominatorX = p_scaleNominatorX
    l_scaleDenominatorX = p_scaleDenominatorX
    l_scaleNominatorY = p_scaleNominatorY
    l_scaleDenominatorY = p_scaleDenominatorY
    l_cached = p_cached
    l_mutable = p_mutable
    If (jm_isFeature_1__hU(ImageScaleUtil__uget_features(this), jgetf_POST_IMAGE_LOADING_MODIFICATION(ImageScaleUtil__uget_gameFeatureFactory(this))) = 0) Then
        jm_putF_3__hSOS(ImageScaleUtil__uget_logUtil(this), ImageScaleUtil__uget_NO_COPY(this), this, jgetf_CONSTRUCTOR(ImageScaleUtil__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_originalImage
    EndIf
    l_width = jm_getWidth_0(l_originalImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getHeight_0(l_originalImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scaleX = jd((jf(l_scaleNominatorX) / jf(l_scaleDenominatorX)))
    l_scaleY = jd((jf(l_scaleNominatorY) / jf(l_scaleDenominatorY)))
    l_scaledImage = jm_createImageWH_4__hOIIZ__xImage_int_int_boolean(ImageScaleUtil__uget_imageCopyUtil(this), l_originalImage, jr_d2i((jd((jf(l_scaleX) * jf(jl2d(l_width)))))), jr_d2i((jd((jf(l_scaleY) * jf(jl2d(l_height)))))), l_mutable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_scaledImage
    Return 0
    Return 0
End Function
Function ImageScaleUtil__m_scale2_8__pOAAIDDDD%(this%, p_originalImage%, p_originalImageArray%, p_ximageToShowArray%, p_unused%, p_scaleX%, p_scaleY%, p_maxScaleX%, p_maxScaleY%)
    Local l_originalImage%, l_originalImageArray%, l_ximageToShowArray%, l_unused%, l_scaleX%
    Local l_scaleY%, l_maxScaleX%, l_maxScaleY%
    l_originalImage = p_originalImage
    l_originalImageArray = p_originalImageArray
    l_ximageToShowArray = p_ximageToShowArray
    l_unused = p_unused
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    l_maxScaleX = p_maxScaleX
    l_maxScaleY = p_maxScaleY
    jm_scale_9__hOAAIDDDDZ(this, l_originalImage, l_originalImageArray, l_ximageToShowArray, l_unused, l_scaleX, l_scaleY, l_maxScaleX, l_maxScaleY, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageScaleUtil__m_scale_9__pOAAIDDDDZ%(this%, p_originalImage%, p_originalImageArray%, p_ximageToShowArray%, p_unused%, p_scaleX%, p_scaleY%, p_maxScaleX%, p_maxScaleY%, p_mutable%)
    Local l_originalImage%, l_originalImageArray%, l_ximageToShowArray%, l_unused%, l_scaleX%
    Local l_scaleY%, l_maxScaleX%, l_maxScaleY%, l_mutable%, l_width%, l_height%, l_scaledImage%
    l_originalImage = p_originalImage
    l_originalImageArray = p_originalImageArray
    l_ximageToShowArray = p_ximageToShowArray
    l_unused = p_unused
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    l_maxScaleX = p_maxScaleX
    l_maxScaleY = p_maxScaleY
    l_mutable = p_mutable
    l_width = jm_getWidth_0(l_originalImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_getHeight_0(l_originalImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scaledImage = jm_createImageWH_4__hOIIZ__xImage_int_int_boolean(ImageScaleUtil__uget_imageCopyUtil(this), l_originalImage, jr_d2i((jd((jf(l_scaleX) * jf(jl2d(l_width)))))), jr_d2i((jd((jf(l_scaleY) * jf(jl2d(l_height)))))), l_mutable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_originalImageArray, 0, l_scaledImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_a41b5608ca335377 "SWT should not copy images after initial loading as the alpha is not honored"

