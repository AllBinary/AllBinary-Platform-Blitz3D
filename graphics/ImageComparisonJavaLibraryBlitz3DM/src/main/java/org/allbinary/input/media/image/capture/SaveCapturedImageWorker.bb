; jpackage org.allbinary.input.media.image.capture
; jclass SaveCapturedImageWorker extends BasicEventHandler implements CapturedImageWorkerResultsListener
; jfield SaveCapturedImageWorker logUtil commonStrings running capturedImageWorkerResultsEventVector
Global SaveCapturedImageWorker__sinit% = 0
Function SaveCapturedImageWorker__clinit%()
    If (SaveCapturedImageWorker__sinit <> 0) Then
        Return 0
    EndIf
    SaveCapturedImageWorker__sinit = 1
    BasicEventHandler__clinit()
    Return 0
    Return 0
End Function
Function SaveCapturedImageWorker__initFields%(this%)
    SaveCapturedImageWorker__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SaveCapturedImageWorker__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SaveCapturedImageWorker__uset_capturedImageWorkerResultsEventVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SaveCapturedImageWorker__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SaveCapturedImageWorker__initFields(this)
    Return 0
    Return 0
End Function
Function SaveCapturedImageWorker__new_0%()
    Local this%
    SaveCapturedImageWorker__clinit()
    this = jnew(jcid_SaveCapturedImageWorker, jsize_SaveCapturedImageWorker)
    SaveCapturedImageWorker__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SaveCapturedImageWorker__m_isRunning_0%(this%)
    Return SaveCapturedImageWorker__uget_running(this)
    Return 0
    Return 0
End Function
Function SaveCapturedImageWorker__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    SaveCapturedImageWorker__uset_running(this, l_running)
    Return 0
    Return 0
End Function
Function SaveCapturedImageWorker__m_onCaptureEvent_1__pO%(this%, p_capturedImageEvent%)
    Local l_capturedImageEvent%
    l_capturedImageEvent = p_capturedImageEvent
    jm_add_1__hO(SaveCapturedImageWorker__uget_capturedImageWorkerResultsEventVector(this), l_capturedImageEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_run_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SaveCapturedImageWorker__m_onEvent_1__pO%(this%, p_allBinaryEventObject%)
    Local l_allBinaryEventObject%
    l_allBinaryEventObject = p_allBinaryEventObject
    jm_onCaptureEvent_1__hO(this, l_allBinaryEventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SaveCapturedImageWorker__m_run_0%(this%)
    Local l_timeHelper%, l_capturedImageWorkerResultsEvent%, l_screenBufferedImage%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(SaveCapturedImageWorker__uget_logUtil(this), jgetf_START(SaveCapturedImageWorker__uget_commonStrings(this)), this, jgetf_RUN(SaveCapturedImageWorker__uget_commonStrings(this)))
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
        l_capturedImageWorkerResultsEvent = (jm_get_1__hI(SaveCapturedImageWorker__uget_capturedImageWorkerResultsEventVector(this), 0))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_screenBufferedImage = jm_getBufferedImage_0(l_capturedImageWorkerResultsEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_save_2__hOU(CapturedImageInputOutput__new_0(), l_screenBufferedImage, jm_getFrame_0(l_capturedImageWorkerResultsEvent))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_remove_1__hO(SaveCapturedImageWorker__uget_capturedImageWorkerResultsEventVector(this), l_capturedImageWorkerResultsEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(SaveCapturedImageWorker__uget_logUtil(this), jr_concat(jgetf_ELAPSED(CommonLabels__s_getInstance_0()), jr_strOfLong(jm_getElapsedTNT_0(l_timeHelper))), this, jgetf_RUN(SaveCapturedImageWorker__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setRunning_1__hZ(this, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(SaveCapturedImageWorker__uget_logUtil(this), jgetf_END(SaveCapturedImageWorker__uget_commonStrings(this)), this, jgetf_RUN(SaveCapturedImageWorker__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(SaveCapturedImageWorker__uget_logUtil(this), jgetf_EXCEPTION(SaveCapturedImageWorker__uget_commonStrings(this)), this, jgetf_RUN(SaveCapturedImageWorker__uget_commonStrings(this)), l_e)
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

