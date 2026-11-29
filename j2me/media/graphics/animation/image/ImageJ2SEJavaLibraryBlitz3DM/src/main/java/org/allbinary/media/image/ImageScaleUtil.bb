; jpackage org.allbinary.media.image
; jclass ImageScaleUtil extends Object
; jfield ImageScaleUtil imageUtil imageJ2SEUtil imageCreationUtil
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
    ImageScaleUtil__uset_imageUtil(this, ImageUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageScaleUtil__uset_imageJ2SEUtil(this, ImageJ2SEUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageScaleUtil__uset_imageCreationUtil(this, ImageCreationUtil__s_getInstance_0())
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
    Return jm_createImage3_8__hOODDDDZZ(this, l_imageCache, l_originalImage, l_scaleNominatorX, l_scaleDenominatorX, l_scaleNominatorY, l_scaleDenominatorY, l_cached, 1)
    Return 0
    Return 0
End Function
Function ImageScaleUtil__m_createImage3_8__pOODDDDZZ%(this%, p_imageCache%, p_originalImage%, p_scaleNominatorX%, p_scaleDenominatorX%, p_scaleNominatorY%, p_scaleDenominatorY%, p_cached%, p_mutable%)
    Local l_imageCache%, l_originalImage%, l_scaleNominatorX%, l_scaleDenominatorX%, l_scaleNominatorY%
    Local l_scaleDenominatorY%, l_cached%, l_mutable%, l_width%, l_height%, l_scaleX%, l_scaleY%
    Local l_image%
    l_imageCache = p_imageCache
    l_originalImage = p_originalImage
    l_scaleNominatorX = p_scaleNominatorX
    l_scaleDenominatorX = p_scaleDenominatorX
    l_scaleNominatorY = p_scaleNominatorY
    l_scaleDenominatorY = p_scaleDenominatorY
    l_cached = p_cached
    l_mutable = p_mutable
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
    l_image = 0
    If (l_cached <> 0) Then
        l_image = jm_get_3__hSII(l_imageCache, jr_classNameOf(this), jr_d2i((jd((jf(jl2d(l_width)) * jf(l_scaleX))))), jr_d2i((jd((jf(jl2d(l_height)) * jf(l_scaleY))))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_image = jm_get_3__hSII(l_imageCache, jr_str(jls_b9eb1b4185d1c330), jr_d2i((jd((jf(jl2d(l_width)) * jf(l_scaleX))))), jr_d2i((jd((jf(jl2d(l_height)) * jf(l_scaleY))))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_scale_5__hOODDZ(this, l_originalImage, l_image, l_scaleX, l_scaleY, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_image
    Return 0
    Return 0
End Function
Function ImageScaleUtil__m_scale2_8__pOAAIDDDD%(this%, p_originalImage%, p_originalImageArray%, p_ximageToShowArray%, p_unused%, p_scaleX%, p_scaleY%, p_maxScaleX%, p_maxScaleY%)
    Local l_originalImage%, l_originalImageArray%, l_ximageToShowArray%, l_unused%, l_scaleX%
    Local l_scaleY%, l_maxScaleX%, l_maxScaleY%, jt_0%
    l_originalImage = p_originalImage
    l_originalImageArray = p_originalImageArray
    l_ximageToShowArray = p_ximageToShowArray
    l_unused = p_unused
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    l_maxScaleX = p_maxScaleX
    l_maxScaleY = p_maxScaleY
    jt_0 = (jf(jd((jf(l_maxScaleX) * jf(jl2d(jm_getWidth_0(l_originalImage)))))) > jf(jl2d(jm_getWidth_0(jr_aget(l_originalImageArray, 0)))))
    If Not jt_0 Then
        jt_0 = (jf(jd((jf(l_maxScaleY) * jf(jl2d(jm_getHeight_0(l_originalImage)))))) > jf(jl2d(jm_getHeight_0(jr_aget(l_originalImageArray, 0)))))
    EndIf
    If jt_0 Then
        jr_aset(l_originalImageArray, 0, jm_createImage_4__hIIDD(ImageScaleUtil__uget_imageCreationUtil(this), jm_getWidth_0(l_originalImage), jm_getHeight_0(l_originalImage), l_maxScaleX, l_maxScaleY))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_scale_5__hOODDZ(this, l_originalImage, jr_aget(l_originalImageArray, 0), l_scaleX, l_scaleY, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageScaleUtil__m_scale_5__pOODDZ%(this%, p_originalImage%, p_newMaxSizeImage%, p_scaleX%, p_scaleY%, p_clear%)
    Local l_originalImage%, l_newMaxSizeImage%, l_scaleX%, l_scaleY%, l_clear%, l_bufferedImage%
    Local l_newBufferedImage%, l_at%, l_g%
    l_originalImage = p_originalImage
    l_newMaxSizeImage = p_newMaxSizeImage
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    l_clear = p_clear
    l_bufferedImage = jm_getBufferedImage_1__hO(ImageScaleUtil__uget_imageUtil(this), l_originalImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newBufferedImage = jm_getBufferedImage_1__hO(ImageScaleUtil__uget_imageUtil(this), l_newMaxSizeImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_at = AffineTransform__s_getScaleInstance_2__hDD(l_scaleX, l_scaleY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_g = jm_createGraphics_0(l_newBufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_clear <> 0) Then
        jm_setBackground_1__hU(l_g, jgetf_TRANSPARENT_COLOR(ImageScaleUtil__uget_imageJ2SEUtil(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_clearRect_4__hIIII(l_g, 0, 0, jm_getWidth_0(l_newBufferedImage), jm_getHeight_0(l_newBufferedImage))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_drawRenderedImage_2__hOO(l_g, l_bufferedImage, l_at)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_dispose_0(l_g)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_b9eb1b4185d1c330 "createImage"

