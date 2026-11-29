; jpackage org.allbinary.input.automation.module
; jclass AbstractInputAutomationWorker extends Object implements RunnableInterface
; jfield AbstractInputAutomationWorker logUtil commonStrings index running inputAutomationActionInterface captureWorkerInterface imageComparisonWorker motionRectanglesWorker captureThread
Global AbstractInputAutomationWorker__sinit% = 0
Function AbstractInputAutomationWorker__clinit%()
    If (AbstractInputAutomationWorker__sinit <> 0) Then
        Return 0
    EndIf
    AbstractInputAutomationWorker__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__initFields%(this%)
    AbstractInputAutomationWorker__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbstractInputAutomationWorker__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__init_1%(this%, p_inputAutomationActionInterface%)
    Local l_inputAutomationActionInterface%
    l_inputAutomationActionInterface = p_inputAutomationActionInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbstractInputAutomationWorker__initFields(this)
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__new_1%(p_inputAutomationActionInterface%)
    Local this%
    AbstractInputAutomationWorker__clinit()
    this = jnew(jcid_AbstractInputAutomationWorker, jsize_AbstractInputAutomationWorker)
    AbstractInputAutomationWorker__init_1(this, p_inputAutomationActionInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbstractInputAutomationWorker__m_setThread_1__pO%(this%, p_thread%)
    Local l_thread%
    l_thread = p_thread
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__m_isRunning_0%(this%)
    Return AbstractInputAutomationWorker__uget_running(this)
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    AbstractInputAutomationWorker__uset_running(this, l_running)
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__m_isAnyDataWorkerRunning_0%(this%)
    Local jt_0%, jt_1%, jt_2%, jt_3%
    jt_3 = (AbstractInputAutomationWorker__uget_captureThread(this) <> 0)
    If jt_3 Then
        jt_0 = (jm_isAlive_0(AbstractInputAutomationWorker__uget_captureThread(this)) <> 0)
        If Not jt_0 Then
            jt_0 = (jm_isRunning_0(jm_getCaptureWorker_0(this)) <> 0)
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (jm_isRunning_0(jm_getMotionRectanglesWorker_0(this)) <> 0)
        EndIf
        jt_2 = jt_1
        If Not jt_2 Then
            jt_2 = (jm_isRunning_0(jm_getImageComparisonWorker_0(this)) <> 0)
        EndIf
        jt_3 = (jt_2)
    EndIf
    If jt_3 Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__m_startDataWorkers_0%(this%)
    If (AbstractInputAutomationWorker__u_isAnyDataWorkerRunning_0(this) = 0) Then
        AbstractInputAutomationWorker__uset_captureThread(this, Thread__new_1(jm_getCaptureWorker_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(AbstractInputAutomationWorker__uget_logUtil(this), jr_concat(jr_str(jls_495bb95b4c56a65f), jm_toString_0(jm_getState_0(AbstractInputAutomationWorker__uget_captureThread(this)))), this, jr_str(jls_a095ea75a177e7af))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_start_0(AbstractInputAutomationWorker__uget_captureThread(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__m_waitForDataWorkers_0%(this%)
    While (AbstractInputAutomationWorker__u_isAnyDataWorkerRunning_0(this) <> 0)
        jm_putF_3__hSOS(AbstractInputAutomationWorker__uget_logUtil(this), jr_str(jls_5706de961fb376d7), this, jgetf_RUN(AbstractInputAutomationWorker__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Thread__s_sleep_1__hI(250)
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__m_stopDataWorkers_0%(this%)
    jm_setRunning_1__hZ(jm_getCaptureWorker_0(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__m_process_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__m_run_0%(this%)
    Local l_timeHelper%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(AbstractInputAutomationWorker__uget_logUtil(this), jgetf_START(AbstractInputAutomationWorker__uget_commonStrings(this)), this, jgetf_RUN(AbstractInputAutomationWorker__uget_commonStrings(this)))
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
        While (jm_isRunning_0(this) <> 0)
            jm_setStartTimeTNT_0(l_timeHelper)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_process_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            AbstractInputAutomationWorker__uset_index(this, (AbstractInputAutomationWorker__uget_index(this) + 1))
            jm_putF_3__hSOS(AbstractInputAutomationWorker__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jgetf_ELAPSED(CommonLabels__s_getInstance_0()), jr_strOfLong(jm_getElapsedTNT_0(l_timeHelper))), jr_str(jls_b70a2976c5320d72)), jr_strOfLong(AbstractInputAutomationWorker__uget_index(this))), this, jgetf_RUN(AbstractInputAutomationWorker__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_stopDataWorkers_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_waitForDataWorkers_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(AbstractInputAutomationWorker__uget_logUtil(this), jgetf_END(AbstractInputAutomationWorker__uget_commonStrings(this)), this, jgetf_RUN(AbstractInputAutomationWorker__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(AbstractInputAutomationWorker__uget_logUtil(this), jgetf_EXCEPTION(AbstractInputAutomationWorker__uget_commonStrings(this)), this, jgetf_RUN(AbstractInputAutomationWorker__uget_commonStrings(this)), l_e)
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
Function AbstractInputAutomationWorker__m_getInputAutomationActionInterface_0%(this%)
    Return AbstractInputAutomationWorker__uget_inputAutomationActionInterface(this)
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__m_setInputAutomationActionInterface_1__pO%(this%, p_inputAutomationActionInterface%)
    Local l_inputAutomationActionInterface%
    l_inputAutomationActionInterface = p_inputAutomationActionInterface
    AbstractInputAutomationWorker__uset_inputAutomationActionInterface(this, l_inputAutomationActionInterface)
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__m_getCaptureWorker_0%(this%)
    Return AbstractInputAutomationWorker__uget_captureWorkerInterface(this)
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__m_setCaptureWorker_1__pO%(this%, p_captureWorkerInterface%)
    Local l_captureWorkerInterface%
    l_captureWorkerInterface = p_captureWorkerInterface
    AbstractInputAutomationWorker__uset_captureWorkerInterface(this, l_captureWorkerInterface)
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__m_getImageComparisonWorker_0%(this%)
    Return AbstractInputAutomationWorker__uget_imageComparisonWorker(this)
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__m_setImageComparisonWorker_1__pO%(this%, p_imageComparisonWorker%)
    Local l_imageComparisonWorker%
    l_imageComparisonWorker = p_imageComparisonWorker
    AbstractInputAutomationWorker__uset_imageComparisonWorker(this, l_imageComparisonWorker)
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__m_getMotionRectanglesWorker_0%(this%)
    Return AbstractInputAutomationWorker__uget_motionRectanglesWorker(this)
    Return 0
    Return 0
End Function
Function AbstractInputAutomationWorker__m_setMotionRectanglesWorker_1__pO%(this%, p_motionRectanglesWorker%)
    Local l_motionRectanglesWorker%
    l_motionRectanglesWorker = p_motionRectanglesWorker
    AbstractInputAutomationWorker__uset_motionRectanglesWorker(this, l_motionRectanglesWorker)
    Return 0
    Return 0
End Function
; jstr jls_495bb95b4c56a65f "Starting CaptureWorkers - Need more images - Thread State: "
; jstr jls_5706de961fb376d7 "Waiting"
; jstr jls_a095ea75a177e7af "startCaptureWorkers"
; jstr jls_b70a2976c5320d72 " Index: "

