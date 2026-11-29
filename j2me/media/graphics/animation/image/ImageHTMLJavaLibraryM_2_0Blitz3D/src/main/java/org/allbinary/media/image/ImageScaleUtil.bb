; jpackage org.allbinary.media.image
; jclass ImageScaleUtil extends Object
; jfield ImageScaleUtil playnUtil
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
    ImageScaleUtil__uset_playnUtil(this, HTMLPlaynUtil__s_getInstance_0())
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
    Local l_scaleDenominatorY%, l_cached%, l_mutable%, l_scaleX%, l_scaleY%
    l_imageCache = p_imageCache
    l_originalImage = p_originalImage
    l_scaleNominatorX = p_scaleNominatorX
    l_scaleDenominatorX = p_scaleDenominatorX
    l_scaleNominatorY = p_scaleNominatorY
    l_scaleDenominatorY = p_scaleDenominatorY
    l_cached = p_cached
    l_mutable = p_mutable
    l_scaleX = jd((jf(l_scaleNominatorX) / jf(l_scaleDenominatorX)))
    l_scaleY = jd((jf(l_scaleNominatorY) / jf(l_scaleDenominatorY)))
    Return jm_createImage_5__hOODDZ(this, l_imageCache, l_originalImage, l_scaleX, l_scaleY, l_cached)
    Return 0
    Return 0
End Function
Function ImageScaleUtil__m_createImage_5__pOODDZ%(this%, p_imageCache%, p_originalImage%, p_scaleX%, p_scaleY%, p_cached%)
    Local l_imageCache%, l_originalImage%, l_scaleX%, l_scaleY%, l_cached%
    l_imageCache = p_imageCache
    l_originalImage = p_originalImage
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    l_cached = p_cached
    Return jm_createImageInternal_3__hODD(this, l_originalImage, l_scaleX, l_scaleY)
    Return 0
    Return 0
End Function
Function ImageScaleUtil__m_createImageInternal_3__pODD%(this%, p_originalImage%, p_scaleX%, p_scaleY%)
    Local l_originalImage%, l_scaleX%, l_scaleY%, l_image%, l_originalPlayNImage%, l_originalHTMLImage%
    Local l_htmlImage%, l_canvasImage%, l_canvas%
    l_originalImage = p_originalImage
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    l_image = jm_createImageWH_2__hII(ImageCreationUtil__s_getInstance_0(), jr_d2i((jd((jf(jl2d(jm_getWidth_0(l_originalImage))) * jf(l_scaleX))))), jr_d2i((jd((jf(jl2d(jm_getHeight_0(l_originalImage))) * jf(l_scaleY))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isMutable_0(l_image) <> 0) Then
        l_originalPlayNImage = 0
        If (jm_isMutable_0(l_originalImage) <> 0) Then
            l_originalHTMLImage = l_originalImage
            l_originalPlayNImage = jm_getImage_0(l_originalHTMLImage)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_originalHTMLImage = l_originalImage
            l_originalPlayNImage = jm_getImage_0(l_originalHTMLImage)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_htmlImage = l_image
        l_canvasImage = jm_getImage_0(l_htmlImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_canvas = jm_getCanvas_1__hO(ImageScaleUtil__uget_playnUtil(this), l_canvasImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_drawScale_9__hOIIIIIIII(l_canvas, l_originalPlayNImage, 0, 0, jm_getWidth_0(l_image), jm_getHeight_0(l_image), 0, 0, jm_getWidth_0(l_originalImage), jm_getHeight_0(l_originalImage))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_image
    Else
        jthrow(Exception__new_1(jr_str(jls_5254bde1f0a29e13)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_5254bde1f0a29e13 "Not Mutable"

