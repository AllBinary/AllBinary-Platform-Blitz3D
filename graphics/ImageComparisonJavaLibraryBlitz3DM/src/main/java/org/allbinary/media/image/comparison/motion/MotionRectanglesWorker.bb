; jpackage org.allbinary.media.image.comparison.motion
; jclass MotionRectanglesWorker extends BasicEventHandler implements ImageComparisonResultsListener
; jfield MotionRectanglesWorker logUtil commonStrings imageComparisonInfoVector motionRectangleConstraintsInterface index running
Global MotionRectanglesWorker__sinit% = 0
Function MotionRectanglesWorker__clinit%()
    If (MotionRectanglesWorker__sinit <> 0) Then
        Return 0
    EndIf
    MotionRectanglesWorker__sinit = 1
    BasicEventHandler__clinit()
    Return 0
    Return 0
End Function
Function MotionRectanglesWorker__initFields%(this%)
    MotionRectanglesWorker__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionRectanglesWorker__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionRectanglesWorker__uset_imageComparisonInfoVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionRectanglesWorker__init_1%(this%, p_motionRectangleConstraintsInterface%)
    Local l_motionRectangleConstraintsInterface%
    l_motionRectangleConstraintsInterface = p_motionRectangleConstraintsInterface
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionRectanglesWorker__initFields(this)
    MotionRectanglesWorker__uset_motionRectangleConstraintsInterface(this, l_motionRectangleConstraintsInterface)
    Return 0
    Return 0
End Function
Function MotionRectanglesWorker__new_1%(p_motionRectangleConstraintsInterface%)
    Local this%
    MotionRectanglesWorker__clinit()
    this = jnew(jcid_MotionRectanglesWorker, jsize_MotionRectanglesWorker)
    MotionRectanglesWorker__init_1(this, p_motionRectangleConstraintsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionRectanglesWorker__m_onImageComparisonResultsEvent_1__pO%(this%, p_imageComparisonResultsEvent%)
    Local l_imageComparisonResultsEvent%
    l_imageComparisonResultsEvent = p_imageComparisonResultsEvent
    jm_add_1__hO(MotionRectanglesWorker__uget_imageComparisonInfoVector(this), l_imageComparisonResultsEvent)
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
Function MotionRectanglesWorker__m_onEvent_1__pO%(this%, p_allBinaryEventObject%)
    Local l_allBinaryEventObject%
    l_allBinaryEventObject = p_allBinaryEventObject
    jm_onImageComparisonResultsEvent_1__hO(this, l_allBinaryEventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionRectanglesWorker__m_isRunning_0%(this%)
    Return MotionRectanglesWorker__uget_running(this)
    Return 0
    Return 0
End Function
Function MotionRectanglesWorker__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    MotionRectanglesWorker__uset_running(this, l_running)
    Return 0
    Return 0
End Function
Function MotionRectanglesWorker__m_run_0%(this%)
    Local l_timeHelper%, l_imageComparisonResultsEvent%, l_imageComparisonInfo%, l_allMotionRectangles%
    Local l_consolidatedMotionRectangles%, l_constrainedMotionRectangles%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(MotionRectanglesWorker__uget_logUtil(this), jgetf_START(MotionRectanglesWorker__uget_commonStrings(this)), this, jgetf_RUN(MotionRectanglesWorker__uget_commonStrings(this)))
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
        l_imageComparisonResultsEvent = jm_get_1__hI(MotionRectanglesWorker__uget_imageComparisonInfoVector(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_imageComparisonInfo = jm_getImageComparisonResult_0(l_imageComparisonResultsEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(MotionRectanglesWorker__uget_logUtil(this), jm_toString_0(l_imageComparisonInfo), this, jgetf_RUN(MotionRectanglesWorker__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_allMotionRectangles = AllMotionRectangles__new_1(l_imageComparisonInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(AllMotionRectanglesResultsCacheSingleton__s_getInstance_0(), MotionRectanglesResultsFrameCacheable__new_2(l_allMotionRectangles, jm_getFrameTwo_0(l_imageComparisonInfo)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_consolidatedMotionRectangles = ConsolidateMotionRectangles__new_1(l_allMotionRectangles)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(ConsolidatedMotionRectanglesResultsCacheSingleton__s_getInstance_0(), MotionRectanglesResultsFrameCacheable__new_2(l_consolidatedMotionRectangles, jm_getFrameTwo_0(l_imageComparisonInfo)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_constrainedMotionRectangles = ConstrainedMotionRectangles__new_2(MotionRectanglesWorker__uget_motionRectangleConstraintsInterface(this), l_consolidatedMotionRectangles)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_applyMotionRectangleConstraints_1__hO(l_constrainedMotionRectangles, l_consolidatedMotionRectangles)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(ConstrainedMotionRectanglesResultsCacheSingleton__s_getInstance_0(), MotionRectanglesResultsFrameCacheable__new_2(l_constrainedMotionRectangles, jm_getFrameTwo_0(l_imageComparisonInfo)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_fireEvent_1__hO(this, MotionRectanglesResultsEvent__new_3(this, jm_getFrameTwo_0(l_imageComparisonInfo), l_constrainedMotionRectangles))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_remove_1__hO(MotionRectanglesWorker__uget_imageComparisonInfoVector(this), l_imageComparisonResultsEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        MotionRectanglesWorker__uset_index(this, (MotionRectanglesWorker__uget_index(this) + 1))
        jm_putF_3__hSOS(MotionRectanglesWorker__uget_logUtil(this), jr_concat(jgetf_ELAPSED(CommonLabels__s_getInstance_0()), jr_strOfLong(jm_getElapsedTNT_0(l_timeHelper))), this, jgetf_RUN(MotionRectanglesWorker__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setRunning_1__hZ(this, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(MotionRectanglesWorker__uget_logUtil(this), jgetf_END(MotionRectanglesWorker__uget_commonStrings(this)), this, jgetf_RUN(MotionRectanglesWorker__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(MotionRectanglesWorker__uget_logUtil(this), jgetf_EXCEPTION(MotionRectanglesWorker__uget_commonStrings(this)), this, jgetf_RUN(MotionRectanglesWorker__uget_commonStrings(this)), l_e)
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

