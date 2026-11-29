; jpackage org.allbinary.input.media.image.capture
; jclass ScreenCaptureImagesWorker extends BasicEventHandler implements CaptureWorkerInterface
; jfield ScreenCaptureImagesWorker logUtil commonStrings running screenScavangerRobot
Global ScreenCaptureImagesWorker__sinit% = 0
Global ScreenCaptureImagesWorker__sv_index% = 0
Function ScreenCaptureImagesWorker__sget_index%()
    ScreenCaptureImagesWorker__clinit()
    Return ScreenCaptureImagesWorker__sv_index
    Return 0
End Function
Function ScreenCaptureImagesWorker__sset_index%(v%)
    ScreenCaptureImagesWorker__clinit()
    ScreenCaptureImagesWorker__sv_index = v
    Return v
    Return 0
End Function
Function ScreenCaptureImagesWorker__clinit%()
    If (ScreenCaptureImagesWorker__sinit <> 0) Then
        Return 0
    EndIf
    ScreenCaptureImagesWorker__sinit = 1
    BasicEventHandler__clinit()
    Return 0
    Return 0
End Function
Function ScreenCaptureImagesWorker__initFields%(this%)
    ScreenCaptureImagesWorker__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScreenCaptureImagesWorker__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScreenCaptureImagesWorker__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScreenCaptureImagesWorker__initFields(this)
    ScreenCaptureImagesWorker__uset_screenScavangerRobot(this, ScreenScavangerRobot__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScreenCaptureImagesWorker__sset_index(ProcessingFrameIndexFactory__s_next_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScreenCaptureImagesWorker__new_0%()
    Local this%
    ScreenCaptureImagesWorker__clinit()
    this = jnew(jcid_ScreenCaptureImagesWorker, jsize_ScreenCaptureImagesWorker)
    ScreenCaptureImagesWorker__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScreenCaptureImagesWorker__m_isRunning_0%(this%)
    Return ScreenCaptureImagesWorker__uget_running(this)
    Return 0
    Return 0
End Function
Function ScreenCaptureImagesWorker__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    ScreenCaptureImagesWorker__uset_running(this, l_running)
    Return 0
    Return 0
End Function
Function ScreenCaptureImagesWorker__m_setThread_1__pO%(this%, p_thread%)
    Local l_thread%
    l_thread = p_thread
    Return 0
    Return 0
End Function
Function ScreenCaptureImagesWorker__m_run_0%(this%)
    Local l_timeHelper%, l_bufferedImage%, l_frame%, l_capturedImageEvent%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(ScreenCaptureImagesWorker__uget_logUtil(this), jgetf_START(ScreenCaptureImagesWorker__uget_commonStrings(this)), this, jgetf_RUN(ScreenCaptureImagesWorker__uget_commonStrings(this)))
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
        While (ScreenCaptureImagesWorker__u_isRunning_0(this) <> 0)
            jm_setStartTimeTNT_0(l_timeHelper)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_bufferedImage = jr_aget(jm_getScreenAsBufferedImages_0(ScreenCaptureImagesWorker__uget_screenScavangerRobot(this)), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_frame = Long__new_1(ScreenCaptureImagesWorker__uget_index(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            ScreenCaptureImagesWorker__sset_index((ScreenCaptureImagesWorker__sget_index() + 1))
            jm_add_1__hO(CapturedBufferedImagesCacheSingleton__s_getInstance_0(), BufferedImageFrameCacheable__new_2(l_bufferedImage, l_frame))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_capturedImageEvent = CapturedImageWorkerResultsEvent__new_3(this, l_frame, l_bufferedImage)
            If (jexc <> 0) Then
                Exit
            EndIf
            ScreenCaptureImagesWorker__u_fireEvent_1__hO(this, l_capturedImageEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(ScreenCaptureImagesWorker__uget_logUtil(this), jr_concat(jgetf_ELAPSED(CommonLabels__s_getInstance_0()), jr_strOfLong(jm_getElapsedTNT_0(l_timeHelper))), this, jgetf_RUN(ScreenCaptureImagesWorker__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setRunning_1__hZ(this, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(ScreenCaptureImagesWorker__uget_logUtil(this), jgetf_END(ScreenCaptureImagesWorker__uget_commonStrings(this)), this, jgetf_RUN(ScreenCaptureImagesWorker__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ScreenCaptureImagesWorker__uget_logUtil(this), jgetf_EXCEPTION(ScreenCaptureImagesWorker__uget_commonStrings(this)), this, jgetf_RUN(ScreenCaptureImagesWorker__uget_commonStrings(this)), l_e)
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

