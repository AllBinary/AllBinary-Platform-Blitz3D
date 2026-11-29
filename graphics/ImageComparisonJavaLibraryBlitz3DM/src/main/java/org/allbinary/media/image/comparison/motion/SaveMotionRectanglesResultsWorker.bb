; jpackage org.allbinary.media.image.comparison.motion
; jclass SaveMotionRectanglesResultsWorker extends Object implements MotionRectanglesResultsListener
; jfield SaveMotionRectanglesResultsWorker logUtil commonStrings running motionRectanglesVector
Global SaveMotionRectanglesResultsWorker__sinit% = 0
Function SaveMotionRectanglesResultsWorker__clinit%()
    If (SaveMotionRectanglesResultsWorker__sinit <> 0) Then
        Return 0
    EndIf
    SaveMotionRectanglesResultsWorker__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SaveMotionRectanglesResultsWorker__initFields%(this%)
    SaveMotionRectanglesResultsWorker__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SaveMotionRectanglesResultsWorker__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SaveMotionRectanglesResultsWorker__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SaveMotionRectanglesResultsWorker__initFields(this)
    SaveMotionRectanglesResultsWorker__uset_motionRectanglesVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SaveMotionRectanglesResultsWorker__new_0%()
    Local this%
    SaveMotionRectanglesResultsWorker__clinit()
    this = jnew(jcid_SaveMotionRectanglesResultsWorker, jsize_SaveMotionRectanglesResultsWorker)
    SaveMotionRectanglesResultsWorker__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SaveMotionRectanglesResultsWorker__m_getMotionRectanglesVector_0%(this%)
    Return SaveMotionRectanglesResultsWorker__uget_motionRectanglesVector(this)
    Return 0
    Return 0
End Function
Function SaveMotionRectanglesResultsWorker__m_onMotionRectanglesImageComparisonResultsEvent_1__pO%(this%, p_motionRectanglesResultsEvent%)
    Local l_motionRectanglesResultsEvent%
    l_motionRectanglesResultsEvent = p_motionRectanglesResultsEvent
    jm_add_1__hO(jm_getMotionRectanglesVector_0(this), l_motionRectanglesResultsEvent)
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
Function SaveMotionRectanglesResultsWorker__m_onEvent_1__pO%(this%, p_allBinaryEventObject%)
    Local l_allBinaryEventObject%
    l_allBinaryEventObject = p_allBinaryEventObject
    jm_onMotionRectanglesImageComparisonResultsEvent_1__hO(this, l_allBinaryEventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SaveMotionRectanglesResultsWorker__m_isRunning_0%(this%)
    Return SaveMotionRectanglesResultsWorker__uget_running(this)
    Return 0
    Return 0
End Function
Function SaveMotionRectanglesResultsWorker__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    SaveMotionRectanglesResultsWorker__uset_running(this, l_running)
    Return 0
    Return 0
End Function
Function SaveMotionRectanglesResultsWorker__m_run_0%(this%)
    Local l_timeHelper%, l_motionRectanglesResultsEvent%, l_motionRectangles%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(SaveMotionRectanglesResultsWorker__uget_logUtil(this), jgetf_START(SaveMotionRectanglesResultsWorker__uget_commonStrings(this)), this, jgetf_RUN(SaveMotionRectanglesResultsWorker__uget_commonStrings(this)))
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
        l_motionRectanglesResultsEvent = jm_get_1__hI(jm_getMotionRectanglesVector_0(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_motionRectangles = jm_getMotionRectangles_0(l_motionRectanglesResultsEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_save_2__hOU(MotionRectanglesImageInputOutput__new_0(), l_motionRectangles, jm_getFrame_0(l_motionRectanglesResultsEvent))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_remove_1__hO(jm_getMotionRectanglesVector_0(this), l_motionRectangles)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(SaveMotionRectanglesResultsWorker__uget_logUtil(this), jr_concat(jgetf_ELAPSED(CommonLabels__s_getInstance_0()), jr_strOfLong(jm_getElapsedTNT_0(l_timeHelper))), this, jgetf_RUN(SaveMotionRectanglesResultsWorker__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(SaveMotionRectanglesResultsWorker__uget_logUtil(this), jgetf_END(SaveMotionRectanglesResultsWorker__uget_commonStrings(this)), this, jgetf_RUN(SaveMotionRectanglesResultsWorker__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(SaveMotionRectanglesResultsWorker__uget_logUtil(this), jgetf_EXCEPTION(SaveMotionRectanglesResultsWorker__uget_commonStrings(this)), this, jgetf_RUN(SaveMotionRectanglesResultsWorker__uget_commonStrings(this)), l_e)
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

