; jpackage org.allbinary.input.automation.module.generic
; jclass GenericInputAutomationWorker extends AbstractInputAutomationWorker
; jfield GenericInputAutomationWorker logUtil PROCESS_DATA_WORKER_RESULTS lastFrame frame genericProfile
Global GenericInputAutomationWorker__sinit% = 0
Function GenericInputAutomationWorker__clinit%()
    If (GenericInputAutomationWorker__sinit <> 0) Then
        Return 0
    EndIf
    GenericInputAutomationWorker__sinit = 1
    AbstractInputAutomationWorker__clinit()
    Return 0
    Return 0
End Function
Function GenericInputAutomationWorker__initFields%(this%)
    GenericInputAutomationWorker__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericInputAutomationWorker__uset_PROCESS_DATA_WORKER_RESULTS(this, jr_str(jls_937c534225ae9138))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericInputAutomationWorker__uset_lastFrame(this, Long__new_1(($FFFFFFFF)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericInputAutomationWorker__init_4%(this%, p_inputAutomationActionInterface%, p_genericProfile%, p_motionRectangleConstraintsInterface%, p_imageComparatorConstraintsInterface%)
    Local l_inputAutomationActionInterface%, l_genericProfile%, l_motionRectangleConstraintsInterface%
    Local l_imageComparatorConstraintsInterface%, l_vector%, l_size%, l_index%, jfirst_N70828%
    Local l_genericProfileDataWorkerType%
    l_inputAutomationActionInterface = p_inputAutomationActionInterface
    l_genericProfile = p_genericProfile
    l_motionRectangleConstraintsInterface = p_motionRectangleConstraintsInterface
    l_imageComparatorConstraintsInterface = p_imageComparatorConstraintsInterface
    AbstractInputAutomationWorker__init_1(this, l_inputAutomationActionInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericInputAutomationWorker__initFields(this)
    jm_putF_3__hSOS(GenericInputAutomationWorker__uget_logUtil(this), jgetf_START(GenericInputAutomationWorker__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(GenericInputAutomationWorker__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCaptureWorker_1__hU(this, GenericProfileCaptureWorkerFactory__s_getInstance_1__hO(l_genericProfile))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setInputAutomationActionInterface_1__hO(this, l_inputAutomationActionInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setImageComparisonWorker_1__hO(this, ImageComparisonWorker__new_1(l_imageComparatorConstraintsInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMotionRectanglesWorker_1__hO(this, MotionRectanglesWorker__new_1(l_motionRectangleConstraintsInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGenericProfile_1__hO(this, l_genericProfile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = jm_getGenericProfileDataWorkerTypeVector_0(jm_getGenericProfile_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70828 = 1
    Repeat
        If (Not jfirst_N70828) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70828 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_genericProfileDataWorkerType = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(GenericInputAutomationWorker__uget_logUtil(this), jr_concat(jr_str(jls_4ad030edf5c42404), jr_strOf(l_genericProfileDataWorkerType)), this, jgetf_CONSTRUCTOR(GenericInputAutomationWorker__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_genericProfileDataWorkerType = GenericProfileDataWorkerType__sget_COMPARISON()) Then
            jm_addListenerInterface_1__hU(jm_getCaptureWorker_0(this), jm_getImageComparisonWorker_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_genericProfileDataWorkerType = GenericProfileDataWorkerType__sget_MOTION()) Then
            jm_addListenerInterface_1__hU(jm_getImageComparisonWorker_0(this), jm_getMotionRectanglesWorker_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericInputAutomationWorker__new_4%(p_inputAutomationActionInterface%, p_genericProfile%, p_motionRectangleConstraintsInterface%, p_imageComparatorConstraintsInterface%)
    Local this%
    GenericInputAutomationWorker__clinit()
    this = jnew(jcid_GenericInputAutomationWorker, jsize_GenericInputAutomationWorker)
    GenericInputAutomationWorker__init_4(this, p_inputAutomationActionInterface, p_genericProfile, p_motionRectangleConstraintsInterface, p_imageComparatorConstraintsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericInputAutomationWorker__m_processDataWorkerResults_0%(this%)
    Local l_cacheInterface%, l_keyArray%, l_hashMap%, l_set%, l_actionNameArray%, l_size%, l_index%
    Local jfirst_N72095%, l_actionNameString%, l_genericProfileAction%, l_genericProfileActionScript%
    Local l_vector%
    jm_putF_3__hSOS(GenericInputAutomationWorker__uget_logUtil(this), jgetf_START(GenericInputAutomationWorker__uget_commonStrings(this)), this, GenericInputAutomationWorker__uget_PROCESS_DATA_WORKER_RESULTS(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_waitForDataWorkers_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cacheInterface = CapturedBufferedImagesCacheSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keyArray = jm_toArray_0(jm_keySet_0(l_cacheInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jr_alen(l_keyArray) > 0) Then
        jm_putF_3__hSOS(GenericInputAutomationWorker__uget_logUtil(this), jr_str(jls_aa7badd788ea5b32), this, GenericInputAutomationWorker__uget_PROCESS_DATA_WORKER_RESULTS(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setFrame_1__hO(this, jr_aget(l_keyArray, (jr_alen(l_keyArray) - 1)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (GenericInputAutomationWorker__u_getFrame_0(this) > GenericInputAutomationWorker__uget_lastFrame(this)) Then
            jm_putF_3__hSOS(GenericInputAutomationWorker__uget_logUtil(this), jr_concat(jr_str(jls_b60b0798255b876f), jr_strOf(GenericInputAutomationWorker__u_getFrame_0(this))), this, GenericInputAutomationWorker__uget_PROCESS_DATA_WORKER_RESULTS(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_hashMap = jm_getHashMap_0(jm_getGenericProfileActions_0(jm_getGenericProfile_0(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_set = jm_keySet_0(l_hashMap)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(GenericInputAutomationWorker__uget_logUtil(this), jr_concat(jr_concat(jr_str(jls_112e626b00eb4335), jr_strOfLong(jm_size_0(l_set))), jr_str(jls_06df33001c1d7187)), this, GenericInputAutomationWorker__uget_PROCESS_DATA_WORKER_RESULTS(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_actionNameArray = jm_toArray_0(l_set)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_size = jr_alen(l_actionNameArray)
            l_index = 0
            jfirst_N72095 = 1
            Repeat
                If (Not jfirst_N72095) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N72095 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                l_actionNameString = jr_aget(l_actionNameArray, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(GenericInputAutomationWorker__uget_logUtil(this), jr_concat(jr_str(jls_445a2c32918fa4e5), l_actionNameString), this, GenericInputAutomationWorker__uget_PROCESS_DATA_WORKER_RESULTS(this))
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
                CaptureWorkerUtil__s_processProfileActionConditions_2__hOO(l_vector, GenericInputAutomationWorker__u_getFrame_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Return 0
            EndIf
            GenericInputAutomationWorker__uset_lastFrame(this, jm_getFrame_0(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jm_putF_3__hSOS(GenericInputAutomationWorker__uget_logUtil(this), jr_str(jls_6a0495ea4bc59dd9), this, GenericInputAutomationWorker__uget_PROCESS_DATA_WORKER_RESULTS(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GenericInputAutomationWorker__m_process_0%(this%)
    jm_putF_3__hSOS(GenericInputAutomationWorker__uget_logUtil(this), jgetf_START(GenericInputAutomationWorker__uget_commonStrings(this)), this, jgetf_PROCESS(GenericInputAutomationWorker__uget_commonStrings(this)))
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
Function GenericInputAutomationWorker__m_getGenericProfile_0%(this%)
    Return GenericInputAutomationWorker__uget_genericProfile(this)
    Return 0
    Return 0
End Function
Function GenericInputAutomationWorker__m_setGenericProfile_1__pO%(this%, p_genericProfile%)
    Local l_genericProfile%
    l_genericProfile = p_genericProfile
    GenericInputAutomationWorker__uset_genericProfile(this, l_genericProfile)
    Return 0
    Return 0
End Function
Function GenericInputAutomationWorker__m_getFrame_0%(this%)
    Return GenericInputAutomationWorker__uget_frame(this)
    Return 0
    Return 0
End Function
Function GenericInputAutomationWorker__m_setFrame_1__pO%(this%, p_frame%)
    Local l_frame%
    l_frame = p_frame
    GenericInputAutomationWorker__uset_frame(this, l_frame)
    Return 0
    Return 0
End Function
; jstr jls_06df33001c1d7187 "Actions"
; jstr jls_112e626b00eb4335 "Processing "
; jstr jls_445a2c32918fa4e5 "Processing Action: "
; jstr jls_4ad030edf5c42404 "Adding Listener: "
; jstr jls_6a0495ea4bc59dd9 "Image Not Available"
; jstr jls_937c534225ae9138 "processDataWorkerResults"
; jstr jls_aa7badd788ea5b32 "Image Available"
; jstr jls_b60b0798255b876f "Processing new frame: "

