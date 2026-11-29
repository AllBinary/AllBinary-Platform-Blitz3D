; jpackage org.allbinary.media.image.comparison.motion
; jclass MotionRectanglesImageInputOutput extends Object implements ImageIOInterface
; jfield MotionRectanglesImageInputOutput logUtil NUMBER_OF_IMAGES
Global MotionRectanglesImageInputOutput__sinit% = 0
Function MotionRectanglesImageInputOutput__clinit%()
    If (MotionRectanglesImageInputOutput__sinit <> 0) Then
        Return 0
    EndIf
    MotionRectanglesImageInputOutput__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MotionRectanglesImageInputOutput__initFields%(this%)
    MotionRectanglesImageInputOutput__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionRectanglesImageInputOutput__uset_NUMBER_OF_IMAGES(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionRectanglesImageInputOutput__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionRectanglesImageInputOutput__initFields(this)
    Return 0
    Return 0
End Function
Function MotionRectanglesImageInputOutput__new_0%()
    Local this%
    MotionRectanglesImageInputOutput__clinit()
    this = jnew(jcid_MotionRectanglesImageInputOutput, jsize_MotionRectanglesImageInputOutput)
    MotionRectanglesImageInputOutput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionRectanglesImageInputOutput__m_save_1__pO%(this%, p_frame%)
    Local l_frame%, l_commonStrings%, l_motionRectanglesResultsFrameCacheable%, l_motionRectangles%
    l_frame = p_frame
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_motionRectanglesResultsFrameCacheable = jm_get_1__hO((AllMotionRectanglesResultsCacheSingleton__s_getInstance_0()), l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_motionRectanglesResultsFrameCacheable <> 0) Then
        l_motionRectangles = jm_getMotionRectangles_0(l_motionRectanglesResultsFrameCacheable)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_save_2__hOO(this, l_motionRectangles, l_frame)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_motionRectanglesResultsFrameCacheable = jm_get_1__hO((ConsolidatedMotionRectanglesResultsCacheSingleton__s_getInstance_0()), l_frame)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_motionRectangles = jm_getMotionRectangles_0(l_motionRectanglesResultsFrameCacheable)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_save_2__hOO(this, l_motionRectangles, l_frame)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_motionRectanglesResultsFrameCacheable = jm_get_1__hO((ConstrainedMotionRectanglesResultsCacheSingleton__s_getInstance_0()), l_frame)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_motionRectangles = jm_getMotionRectangles_0(l_motionRectanglesResultsFrameCacheable)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_save_2__hOO(this, l_motionRectangles, l_frame)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(MotionRectanglesImageInputOutput__uget_logUtil(this), jr_concat(jr_str(jls_5a1f5f3ef5c4a84e), jr_strOf(l_frame)), this, jgetf_SAVE(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function MotionRectanglesImageInputOutput__m_save_2__pOO%(this%, p_motionRectangles%, p_frame%)
    Local l_motionRectangles%, l_frame%, l_commonStrings%, l_filePathStringBuffer%, l_filePathStringBuffer1%
    Local l_filePathStringBuffer2%, l_filePathStringBuffer3%, l_bufferedImageCacheables%, l_imageComparisonInfo%
    Local l_originalBufferedImage%, l_bufferedImageInfo%, l_poolInterface%, l_index%, jfirst_N72815%
    Local l_bufferedImageGraphicsArray%, jfirst_N73216%, l_rectangelList%, l_size%, l_index2%
    Local jfirst_N73454%, l_motionRectangle%, l_rectangle%, jfirst_N73571%, l_imagePersistanceUtil%
    l_motionRectangles = p_motionRectangles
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
    jm_append_1__hS(l_filePathStringBuffer, jr_str(jls_b14a7b8059d9c055))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_filePathStringBuffer, jm_getName_0(l_motionRectangles))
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
    l_filePathStringBuffer3 = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_filePathStringBuffer3, jm_toString_0(l_filePathStringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_filePathStringBuffer3, jm_getExtension_0(jgetf_JPG(MediaDataFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(MotionRectanglesImageInputOutput__uget_logUtil(this), jr_concat(jr_str(jls_9f6a7f7312fbb1b8), jm_toString_0(l_filePathStringBuffer1)), this, jgetf_SAVE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(MotionRectanglesImageInputOutput__uget_logUtil(this), jr_concat(jr_str(jls_83f1357240925fa0), jm_toString_0(l_filePathStringBuffer2)), this, jgetf_SAVE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(MotionRectanglesImageInputOutput__uget_logUtil(this), jr_concat(jr_str(jls_83f1357240925fa0), jm_toString_0(l_filePathStringBuffer3)), this, jgetf_SAVE(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImageCacheables = jr_newArray(MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageComparisonInfo = jm_getImageComparisonResult_0(l_motionRectangles)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_originalBufferedImage = jr_aget(jm_getBufferedImages_0(l_imageComparisonInfo), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImageInfo = BufferedImageInfoFactory__s_getInstance_3__hIIU(jgetf_imageWidth(l_imageComparisonInfo), jgetf_imageHeight(l_imageComparisonInfo), jm_getType_0(l_originalBufferedImage))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_poolInterface = BufferedImagePoolSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N72815 = 1
    Repeat
        If (Not jfirst_N72815) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72815 = 0
        If (Not (l_index < MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES(this))) Then
            Exit
        EndIf
        jr_aset(l_bufferedImageCacheables, l_index, jm_remove_1__hO(l_poolInterface, l_bufferedImageInfo))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setData_1__hU(jm_getBufferedImage_0(jr_aget(l_bufferedImageCacheables, 0)), jm_getData_0(jr_aget(jm_getBufferedImages_0(l_imageComparisonInfo), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES(this) > 1) Then
        jm_setData_1__hU(jm_getBufferedImage_0(jr_aget(l_bufferedImageCacheables, 1)), jm_getData_0(jr_aget(jm_getBufferedImages_0(l_imageComparisonInfo), 1)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_bufferedImageGraphicsArray = 0
    l_bufferedImageGraphicsArray = jr_newArray(MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N73216 = 1
    Repeat
        If (Not jfirst_N73216) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73216 = 0
        If (Not (l_index < MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES(this))) Then
            Exit
        EndIf
        jr_aset(l_bufferedImageGraphicsArray, l_index, jm_getGraphics_0(jm_getBufferedImage_0(jr_aget(l_bufferedImageCacheables, l_index))))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rectangelList = jm_getVector_0(l_motionRectangles)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_rectangelList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index2 = 0
    jfirst_N73454 = 1
    Repeat
        If (Not jfirst_N73454) Then
            l_index2 = (l_index2 + 1)
        EndIf
        jfirst_N73454 = 0
        If (Not (l_index2 < l_size)) Then
            Exit
        EndIf
        l_motionRectangle = jm_get_1__hI(l_rectangelList, l_index2)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rectangle = jm_getRectangle_0(l_motionRectangle)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N73571 = 1
        Repeat
            If (Not jfirst_N73571) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N73571 = 0
            If (Not (l_index < MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES(this))) Then
                Exit
            EndIf
            jm_setColor_1__hU(jr_aget(l_bufferedImageGraphicsArray, l_index), Color__sget_ORANGE())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_drawRect_4__hIIII(jr_aget(l_bufferedImageGraphicsArray, l_index), jgetf_x(l_rectangle), jgetf_y(l_rectangle), jgetf_width(l_rectangle), jgetf_height(l_rectangle))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imagePersistanceUtil = ImagePersistanceUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES(this) > 1) Then
        jm_saveWithImageIO_2__hSU(l_imagePersistanceUtil, jm_toString_0(l_filePathStringBuffer1), jm_getBufferedImage_0(jr_aget(l_bufferedImageCacheables, 1)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_saveWithImageIO_2__hSU(l_imagePersistanceUtil, jm_toString_0(l_filePathStringBuffer2), jm_getBufferedImage_0(jr_aget(l_bufferedImageCacheables, 0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES(this) > 2) Then
        jm_saveWithImageIO_2__hSU(l_imagePersistanceUtil, jm_toString_0(l_filePathStringBuffer3), jm_getBufferedImage_0(jr_aget(l_bufferedImageCacheables, 2)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_26e3d8bac39f9313 "_2"
; jstr jls_5a1f5f3ef5c4a84e "No Motion Rectangle Results for Frame: "
; jstr jls_5d98ec0427152056 "_1"
; jstr jls_83f1357240925fa0 "Motion Image File Path 2: "
; jstr jls_9f6a7f7312fbb1b8 "Motion Image File Path 1: "
; jstr jls_b14a7b8059d9c055 "_"

