; jpackage org.allbinary.media.image
; jclass ImageScaleUtil extends Object
; jfield ImageScaleUtil logUtil commonStrings anchor imageBasicArrayList scaledImageBasicArrayList scaleXBasicArrayList scaleYBasicArrayList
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
    ImageScaleUtil__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageScaleUtil__uset_imageBasicArrayList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageScaleUtil__uset_scaledImageBasicArrayList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageScaleUtil__uset_scaleXBasicArrayList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageScaleUtil__uset_scaleYBasicArrayList(this, BasicArrayListD__new_0())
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
    Local l_imageCache%, l_originalImage%, l_scaleX%, l_scaleY%, l_cached%, l_originalAndroidImage%
    Local l_originalBitmap%, l_width%, l_height%, l_index%, l_alreadyAvailable%, l_scaleX2Float%
    Local l_scaleX2%, l_scaleY2Float%, l_scaleY2%, l_scaledImage%
    l_imageCache = p_imageCache
    l_originalImage = p_originalImage
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    l_cached = p_cached
    l_originalAndroidImage = l_originalImage
    l_originalBitmap = jm_getBitmap_0(l_originalAndroidImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = jr_d2i((jd((jf(jl2d(jm_getWidth_0(l_originalBitmap))) * jf(l_scaleX)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jr_d2i((jd((jf(jl2d(jm_getHeight_0(l_originalBitmap))) * jf(l_scaleY)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jm_indexOf_1__hO(ImageScaleUtil__uget_imageBasicArrayList(this), l_originalImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_alreadyAvailable = 0
    If (l_index >= 0) Then
        l_scaleX2Float = jm_get_1__hI(ImageScaleUtil__uget_scaleXBasicArrayList(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_scaleX2 = jm_floatValue_0(l_scaleX2Float)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_scaleY2Float = jm_get_1__hI(ImageScaleUtil__uget_scaleYBasicArrayList(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_scaleY2 = jm_floatValue_0(l_scaleY2Float)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If ((jf(l_scaleX2) = jf(l_scaleX)) And (jf(l_scaleY2) = jf(l_scaleY))) Then
            l_alreadyAvailable = 1
        EndIf
    EndIf
    If (l_alreadyAvailable <> 0) Then
        Return jm_get_1__hI(ImageScaleUtil__uget_scaledImageBasicArrayList(this), l_index)
    Else
        l_scaledImage = jm_getScaledImage_7__hOODDIIZ(this, l_imageCache, l_originalImage, l_scaleX, l_scaleY, l_width, l_height, l_cached)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(ImageScaleUtil__uget_imageBasicArrayList(this), l_originalImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(ImageScaleUtil__uget_scaledImageBasicArrayList(this), l_scaledImage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hD(ImageScaleUtil__uget_scaleXBasicArrayList(this), l_scaleX)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hD(ImageScaleUtil__uget_scaleYBasicArrayList(this), l_scaleY)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_scaledImage
    EndIf
    Return 0
    Return 0
End Function
Function ImageScaleUtil__m_getScaledImage_7__pOODDIIZ%(this%, p_imageCache%, p_originalImage%, p_scaleX%, p_scaleY%, p_width%, p_height%, p_cached%)
    Local l_imageCache%, l_originalImage%, l_scaleX%, l_scaleY%, l_width%, l_height%, l_cached%
    Local l_image%, l_matrix%
    l_imageCache = p_imageCache
    l_originalImage = p_originalImage
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    l_width = p_width
    l_height = p_height
    l_cached = p_cached
    l_image = NullImage__sget_NULL_IMAGE()
    If (l_cached <> 0) Then
        l_image = jm_get_3__hSII(l_imageCache, jr_classNameOf(this), l_width, l_height)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_image = jm_get_3__hSII(l_imageCache, jgetf_CREATE_IMAGE(ImageScaleUtil__uget_commonStrings(this)), l_width, l_height)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isMutable_0(l_image) <> 0) Then
        l_matrix = Matrix__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_scale_4__hOODD(this, l_image, l_matrix, l_scaleX, l_scaleY)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_drawImage_4__hOIII(jm_getGraphics_0(l_image), l_originalImage, 0, 0, ImageScaleUtil__uget_anchor(this))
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
Function ImageScaleUtil__m_scale_4__pOODD%(this%, p_image%, p_matrix%, p_scaleX%, p_scaleY%)
    Local l_image%, l_matrix%, l_scaleX%, l_scaleY%, l_canvas%
    l_image = p_image
    l_matrix = p_matrix
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    jm_setScale_2__hDD(l_matrix, l_scaleX, l_scaleY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_canvas = jm_getCanvas_0((l_image))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_concat_1__hO(l_canvas, l_matrix)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_5254bde1f0a29e13 "Not Mutable"

