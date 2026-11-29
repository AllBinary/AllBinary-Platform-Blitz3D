; jpackage org.allbinary.input.media.image.capture
; jclass CapturedImageInputOutput extends Object implements ImageIOInterface
; jfield CapturedImageInputOutput logUtil
Global CapturedImageInputOutput__sinit% = 0
Function CapturedImageInputOutput__clinit%()
    If (CapturedImageInputOutput__sinit <> 0) Then
        Return 0
    EndIf
    CapturedImageInputOutput__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CapturedImageInputOutput__initFields%(this%)
    CapturedImageInputOutput__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CapturedImageInputOutput__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CapturedImageInputOutput__initFields(this)
    Return 0
End Function
Function CapturedImageInputOutput__new_0%()
    Local this%
    CapturedImageInputOutput__clinit()
    this = jnew(jcid_CapturedImageInputOutput, jsize_CapturedImageInputOutput)
    CapturedImageInputOutput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CapturedImageInputOutput__m_save_1__pO%(this%, p_frame%)
    Local l_frame%, l_commonStrings%, l_capturedBufferedImageCacheable%
    l_frame = p_frame
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_capturedBufferedImageCacheable = (jm_get_1__hO((CapturedBufferedImagesCacheSingleton__s_getInstance_0()), l_frame))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(CapturedImageInputOutput__uget_logUtil(this), (jr_concat(jr_str(jls_d352e8ff2d7b9764), jm_toString_0(l_capturedBufferedImageCacheable))), this, jgetf_SAVE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_save_2__hUO(this, jm_getBufferedImage_0(l_capturedBufferedImageCacheable), l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CapturedImageInputOutput__m_save_2__pOO%(this%, p_bufferedImage%, p_frame%)
    Local l_bufferedImage%, l_frame%, l_commonStrings%, l_imageUtil%, l_filePathStringBuffer%
    Local l_filePath%, l_imagePersistanceUtil%
    l_bufferedImage = p_bufferedImage
    l_frame = p_frame
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageUtil = ImageUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_filePathStringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_filePathStringBuffer, ImageOutputData__sget_SAVE_PATH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_filePathStringBuffer, LongUtil__s_fillIn_1__hS(jm_toString_0(l_frame)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_filePathStringBuffer, jm_getExtension_0(jgetf_JPG(MediaDataFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_filePath = jm_toString_0(l_filePathStringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(CapturedImageInputOutput__uget_logUtil(this), (jr_concat(jr_concat(jr_str(jls_8ffc14745d1c6980), l_filePath), jm_toString_1__hO(l_imageUtil, l_bufferedImage))), this, jgetf_SAVE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imagePersistanceUtil = ImagePersistanceUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_saveWithImageIO_2__hSO(l_imagePersistanceUtil, l_filePath, l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_8ffc14745d1c6980 "Image File Path: "
; jstr jls_d352e8ff2d7b9764 "Saving: "

