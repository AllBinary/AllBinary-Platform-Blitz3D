; jpackage org.allbinary.media.image.comparison
; jclass SaveImageComparisonWorker extends Object implements ImageComparisonResultsListener
; jfield SaveImageComparisonWorker logUtil commonStrings running imageComparisonInfoVector
Global SaveImageComparisonWorker__sinit% = 0
Function SaveImageComparisonWorker__clinit%()
    If (SaveImageComparisonWorker__sinit <> 0) Then
        Return 0
    EndIf
    SaveImageComparisonWorker__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SaveImageComparisonWorker__initFields%(this%)
    SaveImageComparisonWorker__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SaveImageComparisonWorker__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SaveImageComparisonWorker__uset_imageComparisonInfoVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SaveImageComparisonWorker__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SaveImageComparisonWorker__initFields(this)
    Return 0
    Return 0
End Function
Function SaveImageComparisonWorker__new_0%()
    Local this%
    SaveImageComparisonWorker__clinit()
    this = jnew(jcid_SaveImageComparisonWorker, jsize_SaveImageComparisonWorker)
    SaveImageComparisonWorker__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SaveImageComparisonWorker__m_onImageComparisonResultsEvent_1__pO%(this%, p_imageComparisonResultsEvent%)
    Local l_imageComparisonResultsEvent%
    l_imageComparisonResultsEvent = p_imageComparisonResultsEvent
    jm_add_1__hO(SaveImageComparisonWorker__uget_imageComparisonInfoVector(this), l_imageComparisonResultsEvent)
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
Function SaveImageComparisonWorker__m_onEvent_1__pO%(this%, p_allBinaryEventObject%)
    Local l_allBinaryEventObject%
    l_allBinaryEventObject = p_allBinaryEventObject
    jm_onImageComparisonResultsEvent_1__hO(this, l_allBinaryEventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SaveImageComparisonWorker__m_isRunning_0%(this%)
    Return SaveImageComparisonWorker__uget_running(this)
    Return 0
    Return 0
End Function
Function SaveImageComparisonWorker__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    SaveImageComparisonWorker__uset_running(this, l_running)
    Return 0
    Return 0
End Function
Function SaveImageComparisonWorker__m_run_0%(this%)
    Local l_timeHelper%, l_imageComparisonResultsEvent%, l_imageComparisonInfo%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(SaveImageComparisonWorker__uget_logUtil(this), jgetf_START(SaveImageComparisonWorker__uget_commonStrings(this)), this, jgetf_RUN(SaveImageComparisonWorker__uget_commonStrings(this)))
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
        l_imageComparisonResultsEvent = jm_get_1__hI(SaveImageComparisonWorker__uget_imageComparisonInfoVector(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_imageComparisonInfo = jm_getImageComparisonResult_0(l_imageComparisonResultsEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(SaveImageComparisonWorker__uget_logUtil(this), jm_toString_0(l_imageComparisonInfo), this, jgetf_RUN(SaveImageComparisonWorker__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_save_2__hOU(ComparisonImageInputOutput__new_0(), l_imageComparisonInfo, jm_getFrameTwo_0(l_imageComparisonInfo))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_remove_1__hO(SaveImageComparisonWorker__uget_imageComparisonInfoVector(this), l_imageComparisonInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(SaveImageComparisonWorker__uget_logUtil(this), jr_concat(jgetf_ELAPSED(CommonLabels__s_getInstance_0()), jr_strOfLong(jm_getElapsedTNT_0(l_timeHelper))), this, jgetf_RUN(SaveImageComparisonWorker__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(SaveImageComparisonWorker__uget_logUtil(this), jgetf_END(SaveImageComparisonWorker__uget_commonStrings(this)), this, jgetf_RUN(SaveImageComparisonWorker__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(SaveImageComparisonWorker__uget_logUtil(this), jgetf_EXCEPTION(SaveImageComparisonWorker__uget_commonStrings(this)), this, jgetf_RUN(SaveImageComparisonWorker__uget_commonStrings(this)), l_e)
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

