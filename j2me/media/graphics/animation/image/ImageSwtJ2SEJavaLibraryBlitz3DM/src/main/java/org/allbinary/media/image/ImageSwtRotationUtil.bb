; jpackage org.allbinary.media.image
; jclass ImageSwtRotationUtil extends Object
; jfield ImageSwtRotationUtil logUtil commonStrings imageUtil gameFeatureFactory features NO_COPY
Global ImageSwtRotationUtil__sinit% = 0
Global ImageSwtRotationUtil__sv_instance% = 0
Function ImageSwtRotationUtil__sget_instance%()
    ImageSwtRotationUtil__clinit()
    Return ImageSwtRotationUtil__sv_instance
    Return 0
End Function
Function ImageSwtRotationUtil__sset_instance%(v%)
    ImageSwtRotationUtil__clinit()
    ImageSwtRotationUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageSwtRotationUtil__clinit%()
    If (ImageSwtRotationUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageSwtRotationUtil__sinit = 1
    Object__clinit()
    ImageSwtRotationUtil__sv_instance = ImageSwtRotationUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageSwtRotationUtil__initFields%(this%)
    ImageSwtRotationUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageSwtRotationUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageSwtRotationUtil__uset_imageUtil(this, ImageUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageSwtRotationUtil__uset_gameFeatureFactory(this, GameFeatureFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageSwtRotationUtil__uset_features(this, Features__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageSwtRotationUtil__uset_NO_COPY(this, jr_str(jls_a41b5608ca335377))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageSwtRotationUtil__s_getInstance_0%()
    ImageSwtRotationUtil__clinit()
    Return ImageSwtRotationUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageSwtRotationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageSwtRotationUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ImageSwtRotationUtil__new_0%()
    Local this%
    ImageSwtRotationUtil__clinit()
    this = jnew(jcid_ImageSwtRotationUtil, jsize_ImageSwtRotationUtil)
    ImageSwtRotationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageSwtRotationUtil__m_getRotatedImage_2__pOI%(this%, p_bufferedImage%, p_totalAngle%)
    Local l_bufferedImage%, l_totalAngle%
    l_bufferedImage = p_bufferedImage
    l_totalAngle = p_totalAngle
    If (jm_isFeature_1__hU(ImageSwtRotationUtil__uget_features(this), jgetf_POST_IMAGE_LOADING_MODIFICATION(ImageSwtRotationUtil__uget_gameFeatureFactory(this))) = 0) Then
        jm_putF_3__hSOS(ImageSwtRotationUtil__uget_logUtil(this), ImageSwtRotationUtil__uget_NO_COPY(this), this, jgetf_CONSTRUCTOR(ImageSwtRotationUtil__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_bufferedImage
    EndIf
    Return l_bufferedImage
    Return 0
    Return 0
End Function
Function ImageSwtRotationUtil__m_getRotatedImage2_4__pOOOD%(this%, p_bufferedImage%, p_newBufferedImage%, p_gc%, p_angle%)
    Local l_bufferedImage%, l_newBufferedImage%, l_gc%, l_angle%
    l_bufferedImage = p_bufferedImage
    l_newBufferedImage = p_newBufferedImage
    l_gc = p_gc
    l_angle = p_angle
    If (jm_isFeature_1__hU(ImageSwtRotationUtil__uget_features(this), jgetf_POST_IMAGE_LOADING_MODIFICATION(ImageSwtRotationUtil__uget_gameFeatureFactory(this))) = 0) Then
        jm_putF_3__hSOS(ImageSwtRotationUtil__uget_logUtil(this), ImageSwtRotationUtil__uget_NO_COPY(this), this, jgetf_CONSTRUCTOR(ImageSwtRotationUtil__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_bufferedImage
    EndIf
    Return l_bufferedImage
    Return 0
    Return 0
End Function
Function ImageSwtRotationUtil__m_rotateImage_4__pOOOI%(this%, p_originalSwtImage%, p_newSwtImage%, p_gc%, p_totalAngle%)
    Local l_originalSwtImage%, l_newSwtImage%, l_gc%, l_totalAngle%
    l_originalSwtImage = p_originalSwtImage
    l_newSwtImage = p_newSwtImage
    l_gc = p_gc
    l_totalAngle = p_totalAngle
    Return jm_getRotatedImage2_4__hOOOI__xSwtGraphicsImage_SwtGraphicsImage_GC_int(this, l_originalSwtImage, l_newSwtImage, l_gc, l_totalAngle)
    Return 0
    Return 0
End Function
Function ImageSwtRotationUtil__m_getRotatedImageSWT_4__pOOOI%(this%, p_bufferedImage%, p_newSwtImage%, p_gc%, p_totalAngle%)
    Local l_bufferedImage%, l_newSwtImage%, l_gc%, l_totalAngle%
    l_bufferedImage = p_bufferedImage
    l_newSwtImage = p_newSwtImage
    l_gc = p_gc
    l_totalAngle = p_totalAngle
    Return jm_getRotatedImage2_4__hOOOI__xSwtGraphicsImage_SwtGraphicsImage_GC_int(this, l_bufferedImage, l_newSwtImage, l_gc, l_totalAngle)
    Return 0
    Return 0
End Function
Function ImageSwtRotationUtil__m_getRotatedImages_3__pOII%(this%, p_bufferedImage%, p_numberOfFrames%, p_totalAngle%)
    Local l_bufferedImage%, l_numberOfFrames%, l_totalAngle%, l_bufferedImageArray%, l_angle%
    Local l_size%, l_index%, jfirst_N76648%
    l_bufferedImage = p_bufferedImage
    l_numberOfFrames = p_numberOfFrames
    l_totalAngle = p_totalAngle
    l_bufferedImageArray = jr_newArray(l_numberOfFrames)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_angle = 0
    l_size = jr_alen(l_bufferedImageArray)
    l_index = 0
    jfirst_N76648 = 1
    Repeat
        If (Not jfirst_N76648) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N76648 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_angle = ((jidiv(l_totalAngle, l_size)) * l_index)
        jr_aset(l_bufferedImageArray, l_index, jm_getRotatedImage_2__hOI__xSwtGraphicsImage_int(this, l_bufferedImage, l_angle))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_bufferedImageArray
    Return 0
    Return 0
End Function
Function ImageSwtRotationUtil__m_createSpriteImage_1__pA%(this%, p_bufferedImageArray%)
    Local l_bufferedImageArray%, l_columns%, l_rows%, l_size%, l_firstBufferedImage%, l_imageData%
    Local l_bufferedImage%, l_gc%, l_columnIndex%, l_rowIndex%, l_nextBufferedImage%, l_index%
    Local jfirst_N77638%, jt_0%
    l_bufferedImageArray = p_bufferedImageArray
    l_columns = 9
    l_rows = 0
    l_size = jr_alen(l_bufferedImageArray)
    If (l_size < l_columns) Then
        l_columns = l_size
    EndIf
    l_rows = (jidiv(l_size, l_columns))
    If (jirem(l_size, l_columns) <> 0) Then
        l_rows = (l_rows + 1)
    EndIf
    l_firstBufferedImage = jr_aget(l_bufferedImageArray, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageData = jm_getImageData_0(l_firstBufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImage = jm_create_2__hII(ImageSwtRotationUtil__uget_imageUtil(this), (jgetf_width(l_imageData) * l_columns), (jgetf_height(l_imageData) * l_rows))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gc = GC__new_1(l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAntialias_1__hI(l_gc, SWT__sget_ON())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setInterpolation_1__hI(l_gc, SWT__sget_HIGH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_columnIndex = 0
    l_rowIndex = 0
    l_nextBufferedImage = 0
    l_index = 0
    jfirst_N77638 = 1
    Repeat
        If (Not jfirst_N77638) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N77638 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jt_0 = (jidiv(l_index, 9) <> 0)
        If jt_0 Then
            jt_0 = (jirem(l_index, 9) = 0)
        EndIf
        If jt_0 Then
            l_rowIndex = (l_rowIndex + 1)
            l_columnIndex = 0
        EndIf
        l_nextBufferedImage = jr_aget(l_bufferedImageArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_imageData = jm_getImageData_0(l_nextBufferedImage)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_drawImage_9__hOIIUIIIII(l_gc, l_bufferedImage, 0, 0, jgetf_width(jm_getBounds_0(l_bufferedImage)), jgetf_height(jm_getBounds_0(l_bufferedImage)), (jgetf_width(l_imageData) * l_columnIndex), (jgetf_height(l_imageData) * l_rowIndex), jgetf_width(l_imageData), jgetf_height(l_imageData))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_columnIndex = (l_columnIndex + 1)
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_dispose_0(l_gc)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_bufferedImage
    Return 0
    Return 0
End Function
; jstr jls_a41b5608ca335377 "SWT should not copy images after initial loading as the alpha is not honored"

