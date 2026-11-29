; jpackage org.allbinary.media.image.search
; jclass ImageComparisonSearchWorker extends BasicEventHandler implements ImageComparisonResultsListener
; jfield ImageComparisonSearchWorker logUtil commonStrings imageComparisonInfoVector index running imageSearchConstraintsInterface
Global ImageComparisonSearchWorker__sinit% = 0
Function ImageComparisonSearchWorker__clinit%()
    If (ImageComparisonSearchWorker__sinit <> 0) Then
        Return 0
    EndIf
    ImageComparisonSearchWorker__sinit = 1
    BasicEventHandler__clinit()
    Return 0
    Return 0
End Function
Function ImageComparisonSearchWorker__initFields%(this%)
    ImageComparisonSearchWorker__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonSearchWorker__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparisonSearchWorker__init_1%(this%, p_imageSearchConstraintsInterface%)
    Local l_imageSearchConstraintsInterface%
    l_imageSearchConstraintsInterface = p_imageSearchConstraintsInterface
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonSearchWorker__initFields(this)
    ImageComparisonSearchWorker__uset_imageComparisonInfoVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageComparisonSearchWorker__uset_imageSearchConstraintsInterface(this, l_imageSearchConstraintsInterface)
    Return 0
    Return 0
End Function
Function ImageComparisonSearchWorker__new_1%(p_imageSearchConstraintsInterface%)
    Local this%
    ImageComparisonSearchWorker__clinit()
    this = jnew(jcid_ImageComparisonSearchWorker, jsize_ImageComparisonSearchWorker)
    ImageComparisonSearchWorker__init_1(this, p_imageSearchConstraintsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageComparisonSearchWorker__m_onImageComparisonResultsEvent_1__pO%(this%, p_imageComparisonResultsEvent%)
    Local l_imageComparisonResultsEvent%
    l_imageComparisonResultsEvent = p_imageComparisonResultsEvent
    jm_add_1__hU(ImageComparisonSearchWorker__uget_imageComparisonInfoVector(this), jm_getImageComparisonResult_0(l_imageComparisonResultsEvent))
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
Function ImageComparisonSearchWorker__m_onEvent_1__pO%(this%, p_allBinaryEventObject%)
    Local l_allBinaryEventObject%
    l_allBinaryEventObject = p_allBinaryEventObject
    jm_onImageComparisonResultsEvent_1__hO(this, l_allBinaryEventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageComparisonSearchWorker__m_isRunning_0%(this%)
    Return ImageComparisonSearchWorker__uget_running(this)
    Return 0
    Return 0
End Function
Function ImageComparisonSearchWorker__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    ImageComparisonSearchWorker__uset_running(this, l_running)
    Return 0
    Return 0
End Function
Function ImageComparisonSearchWorker__m_run_0%(this%)
    Local l_timeHelper%, l_imageComparisonInfo%, l_latestBufferedImage%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(ImageComparisonSearchWorker__uget_logUtil(this), jgetf_START(ImageComparisonSearchWorker__uget_commonStrings(this)), this, jgetf_RUN(ImageComparisonSearchWorker__uget_commonStrings(this)))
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
        l_imageComparisonInfo = jm_get_1__hI(ImageComparisonSearchWorker__uget_imageComparisonInfoVector(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(ImageComparisonSearchWorker__uget_logUtil(this), jm_toString_0(l_imageComparisonInfo), this, jgetf_RUN(ImageComparisonSearchWorker__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_latestBufferedImage = jr_aget(jm_getBufferedImages_0(l_imageComparisonInfo), 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_remove_1__hO(ImageComparisonSearchWorker__uget_imageComparisonInfoVector(this), l_imageComparisonInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        ImageComparisonSearchWorker__uset_index(this, (ImageComparisonSearchWorker__uget_index(this) + 1))
        jm_putF_3__hSOS(ImageComparisonSearchWorker__uget_logUtil(this), jr_concat(jgetf_ELAPSED(CommonLabels__s_getInstance_0()), jr_strOfLong(jm_getElapsedTNT_0(l_timeHelper))), this, jgetf_RUN(ImageComparisonSearchWorker__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setRunning_1__hZ(this, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(ImageComparisonSearchWorker__uget_logUtil(this), jgetf_END(ImageComparisonSearchWorker__uget_commonStrings(this)), this, jgetf_RUN(ImageComparisonSearchWorker__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(ImageComparisonSearchWorker__uget_logUtil(this), jgetf_EXCEPTION(ImageComparisonSearchWorker__uget_commonStrings(this)), this, jgetf_RUN(ImageComparisonSearchWorker__uget_commonStrings(this)), l_e)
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

