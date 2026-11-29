; jpackage org.allbinary.input.automation.module
; jclass TestInputAutomationActionWorker extends AbstractInputAutomationWorker
; jfield TestInputAutomationActionWorker logUtil sleep
Global TestInputAutomationActionWorker__sinit% = 0
Function TestInputAutomationActionWorker__clinit%()
    If (TestInputAutomationActionWorker__sinit <> 0) Then
        Return 0
    EndIf
    TestInputAutomationActionWorker__sinit = 1
    AbstractInputAutomationWorker__clinit()
    Return 0
    Return 0
End Function
Function TestInputAutomationActionWorker__initFields%(this%)
    TestInputAutomationActionWorker__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TestInputAutomationActionWorker__init_4%(this%, p_sleep%, p_inputAutomationActionInterface%, p_imageComparatorConstraintsInterface%, p_motionRectangleConstraintsInterface%)
    Local l_sleep%, l_inputAutomationActionInterface%, l_imageComparatorConstraintsInterface%
    Local l_motionRectangleConstraintsInterface%
    l_sleep = p_sleep
    l_inputAutomationActionInterface = p_inputAutomationActionInterface
    l_imageComparatorConstraintsInterface = p_imageComparatorConstraintsInterface
    l_motionRectangleConstraintsInterface = p_motionRectangleConstraintsInterface
    AbstractInputAutomationWorker__init_1(this, l_inputAutomationActionInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestInputAutomationActionWorker__initFields(this)
    jm_putF_3__hSOS(TestInputAutomationActionWorker__uget_logUtil(this), jr_str(jls_4ab1892aeab738bb), this, jgetf_CONSTRUCTOR(TestInputAutomationActionWorker__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestInputAutomationActionWorker__uset_sleep(this, l_sleep)
    Return 0
    Return 0
End Function
Function TestInputAutomationActionWorker__new_4%(p_sleep%, p_inputAutomationActionInterface%, p_imageComparatorConstraintsInterface%, p_motionRectangleConstraintsInterface%)
    Local this%
    TestInputAutomationActionWorker__clinit()
    this = jnew(jcid_TestInputAutomationActionWorker, jsize_TestInputAutomationActionWorker)
    TestInputAutomationActionWorker__init_4(this, p_sleep, p_inputAutomationActionInterface, p_imageComparatorConstraintsInterface, p_motionRectangleConstraintsInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TestInputAutomationActionWorker__m_processBetweenWorkers_0%(this%)
    Thread__s_sleep_1__hI(2000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TestInputAutomationActionWorker__m_process_0%(this%)
    Local l_hashtable%, l_set%, l_inputTypeNameArray%, l_size%, l_index%, jfirst_N71549%, l_inputTypeNameString%
    Local l_robot%
    jm_putF_3__hSOS(TestInputAutomationActionWorker__uget_logUtil(this), jgetf_START(TestInputAutomationActionWorker__uget_commonStrings(this)), this, jgetf_PROCESS(TestInputAutomationActionWorker__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashtable = jm_get_0(InputRobotFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_set = jm_keySet_0(l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputTypeNameArray = jm_toArray_0(l_set)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_inputTypeNameArray)
    l_index = 0
    jfirst_N71549 = 1
    Repeat
        If (Not jfirst_N71549) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71549 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_inputTypeNameString = jr_aget(l_inputTypeNameArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_robot = jm_get_1__hS(l_hashtable, l_inputTypeNameString)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (TestInputAutomationActionWorker__uget_sleep(this) > 0) Then
            Thread__s_sleep_1__hI(TestInputAutomationActionWorker__uget_sleep(this))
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
; jstr jls_4ab1892aeab738bb "BasicTestAttackWorder"

