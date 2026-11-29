; jpackage org.allbinary.media.image.comparison
; jclass ImageComparisonWorker extends BasicEventHandler implements CapturedImageWorkerResultsListener
; jfield ImageComparisonWorker logUtil commonStrings bufferedImageVector imageComparatorConstraintsInterface imageComparator running index2
Global ImageComparisonWorker__sinit% = 0
Function ImageComparisonWorker__clinit%()
    If (ImageComparisonWorker__sinit <> 0) Then
        Return 0
    EndIf
    ImageComparisonWorker__sinit = 1
    BasicEventHandler__clinit()
    Return 0
    Return 0
End Function
Function ImageComparisonWorker__initFields%(this%)
    ImageComparisonWorker__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonWorker__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonWorker__uset_bufferedImageVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparisonWorker__init_1%(this%, p_imageComparatorConstraintsInterface%)
    Local l_imageComparatorConstraintsInterface%
    l_imageComparatorConstraintsInterface = p_imageComparatorConstraintsInterface
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonWorker__initFields(this)
    ImageComparisonWorker__uset_imageComparatorConstraintsInterface(this, l_imageComparatorConstraintsInterface)
    ImageComparisonWorker__uset_imageComparator(this, ImageComparator__new_1(l_imageComparatorConstraintsInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparisonWorker__new_1%(p_imageComparatorConstraintsInterface%)
    Local this%
    ImageComparisonWorker__clinit()
    this = jnew(jcid_ImageComparisonWorker, jsize_ImageComparisonWorker)
    ImageComparisonWorker__init_1(this, p_imageComparatorConstraintsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageComparisonWorker__m_isRunning_0%(this%)
    Return ImageComparisonWorker__uget_running(this)
    Return 0
    Return 0
End Function
Function ImageComparisonWorker__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    ImageComparisonWorker__uset_running(this, l_running)
    Return 0
    Return 0
End Function
Function ImageComparisonWorker__m_onCaptureEvent_1__pO%(this%, p_capturedImageWorkerResultsEvent%)
    Local l_capturedImageWorkerResultsEvent%
    l_capturedImageWorkerResultsEvent = p_capturedImageWorkerResultsEvent
    jm_add_1__hO(ImageComparisonWorker__uget_bufferedImageVector(this), l_capturedImageWorkerResultsEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(ImageComparisonWorker__uget_bufferedImageVector(this)) > 1) Then
        jm_run_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparisonWorker__m_onEvent_1__pO%(this%, p_allBinaryEventObject%)
    Local l_allBinaryEventObject%
    l_allBinaryEventObject = p_allBinaryEventObject
    jm_onCaptureEvent_1__hO(this, l_allBinaryEventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparisonWorker__m_run_0%(this%)
    Local l_timeHelper%, l_capturedImageWorkerResultsEvent%, jt_0%, l_imageComparisonResult%
    Local l_frame%, l_imageComparisonResultFrameCacheable%, l_message%, jt_1%, l_e%
    Repeat
        jm_putF_3__hSOS(ImageComparisonWorker__uget_logUtil(this), jgetf_START(ImageComparisonWorker__uget_commonStrings(this)), this, jgetf_RUN(ImageComparisonWorker__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setRunning_1__hZ(this, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_timeHelper = TimeDelayHelper__new_1(1000)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setStartTimeTNT_0(l_timeHelper)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isFrameAllowed_1__hI(ImageComparisonWorker__uget_imageComparatorConstraintsInterface(this), ImageComparisonWorker__uget_index2(this)) <> 0) Then
            l_capturedImageWorkerResultsEvent = jr_newArray(2)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_capturedImageWorkerResultsEvent, 0, jm_get_1__hI(ImageComparisonWorker__uget_bufferedImageVector(this), 0))
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_capturedImageWorkerResultsEvent, 1, jm_get_1__hI(ImageComparisonWorker__uget_bufferedImageVector(this), 1))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_0 = (jm_isImageValid_1__hU(ImageComparisonWorker__uget_imageComparatorConstraintsInterface(this), jm_getBufferedImage_0(jr_aget(l_capturedImageWorkerResultsEvent, 0))) <> 0)
            If jt_0 Then
                jt_0 = (jm_isImageValid_1__hU(ImageComparisonWorker__uget_imageComparatorConstraintsInterface(this), jm_getBufferedImage_0(jr_aget(l_capturedImageWorkerResultsEvent, 1))) <> 0)
            EndIf
            If jt_0 Then
                l_imageComparisonResult = jm_compare_5__hUUUUI(ImageComparisonWorker__uget_imageComparator(this), jm_getBufferedImage_0(jr_aget(l_capturedImageWorkerResultsEvent, 0)), jm_getBufferedImage_0(jr_aget(l_capturedImageWorkerResultsEvent, 1)), jm_getFrame_0(jr_aget(l_capturedImageWorkerResultsEvent, 0)), jm_getFrame_0(jr_aget(l_capturedImageWorkerResultsEvent, 1)), 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_frame = jm_getFrame_0(jr_aget(l_capturedImageWorkerResultsEvent, 1))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_imageComparisonResultFrameCacheable = ImageComparisonResultFrameCacheable__new_2(l_imageComparisonResult, l_frame)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hO(ImageComparisonResultCacheSingleton__s_getInstance_0(), l_imageComparisonResultFrameCacheable)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_fireEvent_1__hO(this, ImageComparisonResultsEvent__new_2(this, l_imageComparisonResult))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(ImageComparisonWorker__uget_logUtil(this), jm_toString_0(jm_appendlong_1__hO(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_8b72980b141bab7f)), jm_toString_0(l_imageComparisonResult)), jr_str(jls_73aa19f8dbf3813c)), l_frame)), this, jgetf_RUN(ImageComparisonWorker__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_putF_3__hSOS(ImageComparisonWorker__uget_logUtil(this), jr_str(jls_1126a43eedeeefd0), this, jgetf_RUN(ImageComparisonWorker__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        jm_removeAt_1(ImageComparisonWorker__uget_bufferedImageVector(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        ImageComparisonWorker__uset_index2(this, (ImageComparisonWorker__uget_index2(this) + 1))
        l_message = jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_027c59e4070d137d)), ImageComparisonWorker__uget_index2(this)), jgetf_ELAPSED(CommonLabels__s_getInstance_0())), jm_getElapsedTNT_0(l_timeHelper)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(ImageComparisonWorker__uget_logUtil(this), l_message, this, jgetf_RUN(ImageComparisonWorker__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setRunning_1__hZ(this, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(ImageComparisonWorker__uget_logUtil(this), jgetf_END(ImageComparisonWorker__uget_commonStrings(this)), this, jgetf_RUN(ImageComparisonWorker__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ImageComparisonWorker__uget_logUtil(this), jgetf_EXCEPTION(ImageComparisonWorker__uget_commonStrings(this)), this, jgetf_RUN(ImageComparisonWorker__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_027c59e4070d137d "Frame: "
; jstr jls_1126a43eedeeefd0 "An Image Was Not Valid: Image Worker Event Processing terminated"
; jstr jls_73aa19f8dbf3813c " for frame: "
; jstr jls_8b72980b141bab7f "Image Comparison Result: "

