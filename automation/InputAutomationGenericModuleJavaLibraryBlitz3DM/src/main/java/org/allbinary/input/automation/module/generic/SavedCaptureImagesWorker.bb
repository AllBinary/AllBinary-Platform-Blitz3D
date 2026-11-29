; jpackage org.allbinary.input.automation.module.generic
; jclass SavedCaptureImagesWorker extends BasicEventHandler implements CaptureWorkerInterface
; jfield SavedCaptureImagesWorker logUtil commonStrings running screenScavangerRobot savedCaptureGenericProfileDataWorkerType
Global SavedCaptureImagesWorker__sinit% = 0
Global SavedCaptureImagesWorker__sv_index% = 0
Function SavedCaptureImagesWorker__sget_index%()
    SavedCaptureImagesWorker__clinit()
    Return SavedCaptureImagesWorker__sv_index
    Return 0
End Function
Function SavedCaptureImagesWorker__sset_index%(v%)
    SavedCaptureImagesWorker__clinit()
    SavedCaptureImagesWorker__sv_index = v
    Return v
    Return 0
End Function
Function SavedCaptureImagesWorker__clinit%()
    If (SavedCaptureImagesWorker__sinit <> 0) Then
        Return 0
    EndIf
    SavedCaptureImagesWorker__sinit = 1
    BasicEventHandler__clinit()
    Return 0
    Return 0
End Function
Function SavedCaptureImagesWorker__initFields%(this%)
    SavedCaptureImagesWorker__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SavedCaptureImagesWorker__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SavedCaptureImagesWorker__init_1%(this%, p_savedCaptureGenericProfileDataWorkerType%)
    Local l_savedCaptureGenericProfileDataWorkerType%
    l_savedCaptureGenericProfileDataWorkerType = p_savedCaptureGenericProfileDataWorkerType
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SavedCaptureImagesWorker__initFields(this)
    SavedCaptureImagesWorker__uset_savedCaptureGenericProfileDataWorkerType(this, l_savedCaptureGenericProfileDataWorkerType)
    SavedCaptureImagesWorker__uset_screenScavangerRobot(this, ScreenScavangerRobot__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SavedCaptureImagesWorker__sset_index(ProcessingFrameIndexFactory__s_next_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SavedCaptureImagesWorker__new_1%(p_savedCaptureGenericProfileDataWorkerType%)
    Local this%
    SavedCaptureImagesWorker__clinit()
    this = jnew(jcid_SavedCaptureImagesWorker, jsize_SavedCaptureImagesWorker)
    SavedCaptureImagesWorker__init_1(this, p_savedCaptureGenericProfileDataWorkerType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SavedCaptureImagesWorker__m_setThread_1__pO%(this%, p_thread%)
    Local l_thread%
    l_thread = p_thread
    Return 0
    Return 0
End Function
Function SavedCaptureImagesWorker__m_isRunning_0%(this%)
    Return SavedCaptureImagesWorker__uget_running(this)
    Return 0
    Return 0
End Function
Function SavedCaptureImagesWorker__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    SavedCaptureImagesWorker__uset_running(this, l_running)
    Return 0
    Return 0
End Function
Function SavedCaptureImagesWorker__m_run_0%(this%)
    Local l_timeHelper%, l_frame%, l_filePathStringBuffer%, l_filePath%, l_file%, l_bufferedImage%
    Local l_capturedImageEvent%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(SavedCaptureImagesWorker__uget_logUtil(this), jgetf_START(SavedCaptureImagesWorker__uget_commonStrings(this)), this, jgetf_RUN(SavedCaptureImagesWorker__uget_commonStrings(this)))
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
            l_frame = Long__new_1(SavedCaptureImagesWorker__uget_index(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_filePathStringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_filePathStringBuffer, jm_getPath_0(SavedCaptureImagesWorker__uget_savedCaptureGenericProfileDataWorkerType(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_filePathStringBuffer, LongUtil__s_fillIn_1__hS(jm_toString_0(l_frame)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_filePathStringBuffer, jm_getExtension_0(jgetf_JPG(MediaDataFactory__s_getInstance_0())))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_filePath = jm_toString_0(l_filePathStringBuffer)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(SavedCaptureImagesWorker__uget_logUtil(this), jr_concat(jr_str(jls_a78f6b806bf03900), l_filePath), this, jgetf_RUN(SavedCaptureImagesWorker__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_file = File__new_1(l_filePath)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isFile_0(l_file) <> 0) Then
                l_bufferedImage = ImageIO__s_read_1__hO(l_file)
                If (jexc <> 0) Then
                    Exit
                EndIf
                SavedCaptureImagesWorker__sset_index((SavedCaptureImagesWorker__sget_index() + 1))
                jm_add_1__hO(CapturedBufferedImagesCacheSingleton__s_getInstance_0(), BufferedImageFrameCacheable__new_2(l_bufferedImage, l_frame))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_capturedImageEvent = CapturedImageWorkerResultsEvent__new_3(this, l_frame, l_bufferedImage)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_fireEvent_1__hO(this, l_capturedImageEvent)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_putF_3__hSOS(SavedCaptureImagesWorker__uget_logUtil(this), jr_concat(jr_str(jls_d48b6b8573bacd37), l_filePath), this, jgetf_RUN(SavedCaptureImagesWorker__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_putF_3__hSOS(SavedCaptureImagesWorker__uget_logUtil(this), jr_concat(jgetf_ELAPSED(CommonLabels__s_getInstance_0()), jr_strOfLong(jm_getElapsedTNT_0(l_timeHelper))), this, jgetf_RUN(SavedCaptureImagesWorker__uget_commonStrings(this)))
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
        jm_putF_3__hSOS(SavedCaptureImagesWorker__uget_logUtil(this), jgetf_END(SavedCaptureImagesWorker__uget_commonStrings(this)), this, jgetf_RUN(SavedCaptureImagesWorker__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(SavedCaptureImagesWorker__uget_logUtil(this), jgetf_EXCEPTION(SavedCaptureImagesWorker__uget_commonStrings(this)), this, jgetf_RUN(SavedCaptureImagesWorker__uget_commonStrings(this)), l_e)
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
; jstr jls_a78f6b806bf03900 "Loading Image File Path: "
; jstr jls_d48b6b8573bacd37 "Could Not Load File: "

