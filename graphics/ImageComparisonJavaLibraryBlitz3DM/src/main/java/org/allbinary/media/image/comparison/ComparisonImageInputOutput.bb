; jpackage org.allbinary.media.image.comparison
; jclass ComparisonImageInputOutput extends Object implements ImageIOInterface
; jfield ComparisonImageInputOutput logUtil
Global ComparisonImageInputOutput__sinit% = 0
Global ComparisonImageInputOutput__sv_ROOT_NAME% = 0
Function ComparisonImageInputOutput__sget_ROOT_NAME%()
    ComparisonImageInputOutput__clinit()
    Return ComparisonImageInputOutput__sv_ROOT_NAME
    Return 0
End Function
Function ComparisonImageInputOutput__sset_ROOT_NAME%(v%)
    ComparisonImageInputOutput__clinit()
    ComparisonImageInputOutput__sv_ROOT_NAME = v
    Return v
    Return 0
End Function
Function ComparisonImageInputOutput__clinit%()
    If (ComparisonImageInputOutput__sinit <> 0) Then
        Return 0
    EndIf
    ComparisonImageInputOutput__sinit = 1
    Object__clinit()
    ComparisonImageInputOutput__sv_ROOT_NAME = jr_str(jls_c6a0437bceafe5c4)
    Return 0
    Return 0
End Function
Function ComparisonImageInputOutput__initFields%(this%)
    ComparisonImageInputOutput__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ComparisonImageInputOutput__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ComparisonImageInputOutput__initFields(this)
    Return 0
    Return 0
End Function
Function ComparisonImageInputOutput__new_0%()
    Local this%
    ComparisonImageInputOutput__clinit()
    this = jnew(jcid_ComparisonImageInputOutput, jsize_ComparisonImageInputOutput)
    ComparisonImageInputOutput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ComparisonImageInputOutput__m_save_1__pO%(this%, p_frame%)
    Local l_frame%, l_commonStrings%, l_imageComparisonResultFrameCacheable%, l_imageComparisonResult%
    l_frame = p_frame
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_frame > 0) Then
        l_imageComparisonResultFrameCacheable = jm_get_1__hO((ImageComparisonResultCacheSingleton__s_getInstance_0()), l_frame)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_imageComparisonResultFrameCacheable <> 0) Then
            l_imageComparisonResult = jm_getImageComparisonResult_0(l_imageComparisonResultFrameCacheable)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_save_2__hOU(this, l_imageComparisonResult, jm_getFrame_0(l_imageComparisonResultFrameCacheable))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_putF_3__hSOS(ComparisonImageInputOutput__uget_logUtil(this), jr_concat(jr_str(jls_7818210772e9f02f), jr_strOf(l_frame)), this, jgetf_SAVE(l_commonStrings))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jm_putF_3__hSOS(ComparisonImageInputOutput__uget_logUtil(this), jr_concat(jr_str(jls_a7a6b3a1d92cf0a2), jr_strOf(l_frame)), this, jgetf_SAVE(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ComparisonImageInputOutput__m_save_2__pOO%(this%, p_imageComparisonResult%, p_frame%)
    Local l_imageComparisonResult%, l_frame%, l_commonStrings%, l_filePathStringBuffer%, l_filePathStringBuffer1%
    Local l_filePath1%, l_filePathStringBuffer2%, l_filePath2%, l_bufferedImageCacheables%, l_bufferedImageArray%
    Local l_imagePersistanceUtil%
    l_imageComparisonResult = p_imageComparisonResult
    l_frame = p_frame
    l_commonStrings = CommonStrings__s_getInstance_0()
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
    jm_append_1__hS(l_filePathStringBuffer, ComparisonImageInputOutput__sget_ROOT_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_filePathStringBuffer1 = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_filePathStringBuffer1, jm_toString_0(l_filePathStringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_filePathStringBuffer1, jr_str(jls_5d98ec0427152056))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_filePathStringBuffer1, jm_getExtension_0(jgetf_JPG(MediaDataFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_filePath1 = jm_toString_0(l_filePathStringBuffer1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_filePathStringBuffer2 = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_filePathStringBuffer2, jm_toString_0(l_filePathStringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_filePathStringBuffer2, jr_str(jls_26e3d8bac39f9313))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_filePathStringBuffer2, jm_getExtension_0(jgetf_JPG(MediaDataFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_filePath2 = jm_toString_0(l_filePathStringBuffer2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImageCacheables = ChangedPixelsUtil__s_generateBufferedImageChacheables_1__hO(l_imageComparisonResult)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ComparisonImageInputOutput__uget_logUtil(this), jr_concat(jr_str(jls_33aee54be4fa0340), l_filePath1), this, jgetf_SAVE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ComparisonImageInputOutput__uget_logUtil(this), jr_concat(jr_str(jls_f8b9f78fe5097a48), l_filePath2), this, jgetf_SAVE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImageArray = jr_newArray(2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_bufferedImageArray, 0, jm_getBufferedImage_0(jr_aget(l_bufferedImageCacheables, 0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_bufferedImageArray, 1, jm_getBufferedImage_0(jr_aget(l_bufferedImageCacheables, 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imagePersistanceUtil = ImagePersistanceUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_saveWithImageIO_2__hSO(l_imagePersistanceUtil, l_filePath1, jr_aget(l_bufferedImageArray, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_saveWithImageIO_2__hSO(l_imagePersistanceUtil, l_filePath2, jr_aget(l_bufferedImageArray, 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_26e3d8bac39f9313 "_2"
; jstr jls_33aee54be4fa0340 "Comparison Image File Path 1: "
; jstr jls_5d98ec0427152056 "_1"
; jstr jls_7818210772e9f02f "Comparison Results Not Available for Output: "
; jstr jls_a7a6b3a1d92cf0a2 "No Comparison Results: for first frame: "
; jstr jls_c6a0437bceafe5c4 "_Changed_"
; jstr jls_f8b9f78fe5097a48 "Comparison Image File Path 2: "

