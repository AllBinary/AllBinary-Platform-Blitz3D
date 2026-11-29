; jpackage org.allbinary.input.automation.module.game.test
; jclass TestInputAutomationCaptureWorker extends AbstractInputAutomationWorker
; jfield TestInputAutomationCaptureWorker logUtil genericProfileActions MESSAGE PROCESS_DATA_WORKER_RESULTS IMAGE_AVAILABLE_SO_PROCESSING IMAGE_NOT_AVAILABLE
Global TestInputAutomationCaptureWorker__sinit% = 0
Function TestInputAutomationCaptureWorker__clinit%()
    If (TestInputAutomationCaptureWorker__sinit <> 0) Then
        Return 0
    EndIf
    TestInputAutomationCaptureWorker__sinit = 1
    AbstractInputAutomationWorker__clinit()
    Return 0
    Return 0
End Function
Function TestInputAutomationCaptureWorker__initFields%(this%)
    TestInputAutomationCaptureWorker__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestInputAutomationCaptureWorker__uset_MESSAGE(this, jr_str(jls_580335a55b0f878f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestInputAutomationCaptureWorker__uset_PROCESS_DATA_WORKER_RESULTS(this, jr_str(jls_937c534225ae9138))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestInputAutomationCaptureWorker__uset_IMAGE_AVAILABLE_SO_PROCESSING(this, jr_str(jls_1dd2373d2e1e3c89))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestInputAutomationCaptureWorker__uset_IMAGE_NOT_AVAILABLE(this, jr_str(jls_6a0495ea4bc59dd9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TestInputAutomationCaptureWorker__init_4%(this%, p_inputAutomationActionInterface%, p_genericProfileActions%, p_imageComparatorConstraintsInterface%, p_motionRectangleConstraintsInterface%)
    Local l_inputAutomationActionInterface%, l_genericProfileActions%, l_imageComparatorConstraintsInterface%
    Local l_motionRectangleConstraintsInterface%
    l_inputAutomationActionInterface = p_inputAutomationActionInterface
    l_genericProfileActions = p_genericProfileActions
    l_imageComparatorConstraintsInterface = p_imageComparatorConstraintsInterface
    l_motionRectangleConstraintsInterface = p_motionRectangleConstraintsInterface
    AbstractInputAutomationWorker__init_1(this, l_inputAutomationActionInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestInputAutomationCaptureWorker__initFields(this)
    jm_putF_3__hSOS(TestInputAutomationCaptureWorker__uget_logUtil(this), TestInputAutomationCaptureWorker__uget_MESSAGE(this), this, jgetf_CONSTRUCTOR(TestInputAutomationCaptureWorker__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGenericProfileActions_1__hO(this, l_genericProfileActions)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TestInputAutomationCaptureWorker__new_4%(p_inputAutomationActionInterface%, p_genericProfileActions%, p_imageComparatorConstraintsInterface%, p_motionRectangleConstraintsInterface%)
    Local this%
    TestInputAutomationCaptureWorker__clinit()
    this = jnew(jcid_TestInputAutomationCaptureWorker, jsize_TestInputAutomationCaptureWorker)
    TestInputAutomationCaptureWorker__init_4(this, p_inputAutomationActionInterface, p_genericProfileActions, p_imageComparatorConstraintsInterface, p_motionRectangleConstraintsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TestInputAutomationCaptureWorker__m_processDataWorkerResults_0%(this%)
    Local l_cacheInterface%, l_anyType%, l_hashMap%, l_set%, l_actionNameArray%, l_size%, l_index%
    Local jfirst_N71987%, l_actionNameString%, l_genericProfileAction%, l_genericProfileActionScript%
    Local l_vector%
    l_cacheInterface = CapturedBufferedImagesCacheSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(jm_keySet_0(l_cacheInterface)) > 0) Then
        jm_putF_3__hSOS(TestInputAutomationCaptureWorker__uget_logUtil(this), TestInputAutomationCaptureWorker__uget_IMAGE_AVAILABLE_SO_PROCESSING(this), this, TestInputAutomationCaptureWorker__uget_PROCESS_DATA_WORKER_RESULTS(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_anyType = jr_aget(jm_toArray_0(jm_keySet_0(l_cacheInterface)), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_hashMap = jm_getHashMap_0(jm_getGenericProfileActions_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_set = jm_keySet_0(l_hashMap)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_actionNameArray = jm_toArray_0(l_set)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_size = jr_alen(l_actionNameArray)
        l_index = 0
        jfirst_N71987 = 1
        Repeat
            If (Not jfirst_N71987) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71987 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_actionNameString = jr_aget(l_actionNameArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_genericProfileAction = jm_get_1__hS(l_hashMap, l_actionNameString)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_genericProfileActionScript = jm_getGenericProfileActionScript_0(l_genericProfileAction)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_vector = jm_getProfileActionConditionInterfaceVector_0(l_genericProfileActionScript)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_get_1__hO(l_cacheInterface, l_anyType)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(TestInputAutomationCaptureWorker__uget_logUtil(this), TestInputAutomationCaptureWorker__uget_IMAGE_NOT_AVAILABLE(this), this, TestInputAutomationCaptureWorker__uget_PROCESS_DATA_WORKER_RESULTS(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TestInputAutomationCaptureWorker__m_process_0%(this%)
    jm_putF_3__hSOS(TestInputAutomationCaptureWorker__uget_logUtil(this), jgetf_START(TestInputAutomationCaptureWorker__uget_commonStrings(this)), this, jgetf_PROCESS(TestInputAutomationCaptureWorker__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_startDataWorkers_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_processDataWorkerResults_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TestInputAutomationCaptureWorker__m_getGenericProfileActions_0%(this%)
    Return TestInputAutomationCaptureWorker__uget_genericProfileActions(this)
    Return 0
    Return 0
End Function
Function TestInputAutomationCaptureWorker__m_setGenericProfileActions_1__pO%(this%, p_genericProfileActions%)
    Local l_genericProfileActions%
    l_genericProfileActions = p_genericProfileActions
    TestInputAutomationCaptureWorker__uset_genericProfileActions(this, l_genericProfileActions)
    Return 0
    Return 0
End Function
; jstr jls_1dd2373d2e1e3c89 "Image Available so processing"
; jstr jls_580335a55b0f878f "GenericInputAutomationCaptureWorker"
; jstr jls_6a0495ea4bc59dd9 "Image Not Available"
; jstr jls_937c534225ae9138 "processDataWorkerResults"

