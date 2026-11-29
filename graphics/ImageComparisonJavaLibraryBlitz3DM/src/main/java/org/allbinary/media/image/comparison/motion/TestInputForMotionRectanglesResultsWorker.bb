; jpackage org.allbinary.media.image.comparison.motion
; jclass TestInputForMotionRectanglesResultsWorker extends Object implements MotionRectanglesResultsListener
; jfield TestInputForMotionRectanglesResultsWorker logUtil commonStrings index running motionRectanglesVector
Global TestInputForMotionRectanglesResultsWorker__sinit% = 0
Function TestInputForMotionRectanglesResultsWorker__clinit%()
    If (TestInputForMotionRectanglesResultsWorker__sinit <> 0) Then
        Return 0
    EndIf
    TestInputForMotionRectanglesResultsWorker__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TestInputForMotionRectanglesResultsWorker__initFields%(this%)
    TestInputForMotionRectanglesResultsWorker__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestInputForMotionRectanglesResultsWorker__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TestInputForMotionRectanglesResultsWorker__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestInputForMotionRectanglesResultsWorker__initFields(this)
    TestInputForMotionRectanglesResultsWorker__uset_motionRectanglesVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TestInputForMotionRectanglesResultsWorker__new_0%()
    Local this%
    TestInputForMotionRectanglesResultsWorker__clinit()
    this = jnew(jcid_TestInputForMotionRectanglesResultsWorker, jsize_TestInputForMotionRectanglesResultsWorker)
    TestInputForMotionRectanglesResultsWorker__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TestInputForMotionRectanglesResultsWorker__m_getMotionRectanglesVector_0%(this%)
    Return TestInputForMotionRectanglesResultsWorker__uget_motionRectanglesVector(this)
    Return 0
    Return 0
End Function
Function TestInputForMotionRectanglesResultsWorker__m_onMotionRectanglesImageComparisonResultsEvent_1__pO%(this%, p_motionRectanglesImageComparisonResultsEvent%)
    Local l_motionRectanglesImageComparisonResultsEvent%
    l_motionRectanglesImageComparisonResultsEvent = p_motionRectanglesImageComparisonResultsEvent
    jm_add_1__hU(jm_getMotionRectanglesVector_0(this), jm_getMotionRectangles_0(l_motionRectanglesImageComparisonResultsEvent))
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
Function TestInputForMotionRectanglesResultsWorker__m_onEvent_1__pO%(this%, p_allBinaryEventObject%)
    Local l_allBinaryEventObject%
    l_allBinaryEventObject = p_allBinaryEventObject
    jm_onMotionRectanglesImageComparisonResultsEvent_1__hO(this, l_allBinaryEventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TestInputForMotionRectanglesResultsWorker__m_isRunning_0%(this%)
    Return TestInputForMotionRectanglesResultsWorker__uget_running(this)
    Return 0
    Return 0
End Function
Function TestInputForMotionRectanglesResultsWorker__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    TestInputForMotionRectanglesResultsWorker__uset_running(this, l_running)
    Return 0
    Return 0
End Function
Function TestInputForMotionRectanglesResultsWorker__m_run_0%(this%)
    Local l_timeHelper%, l_motionRectangles%, l_motionRectangleVector%, l_rectangle%, l_robotHashtable%
    Local l_inputTypeNameArray%, l_size%, l_index%, jfirst_N72789%, l_inputTypeNameString%, l_inputRobotInterface%
    Local jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(TestInputForMotionRectanglesResultsWorker__uget_logUtil(this), jgetf_START(TestInputForMotionRectanglesResultsWorker__uget_commonStrings(this)), this, jgetf_RUN(TestInputForMotionRectanglesResultsWorker__uget_commonStrings(this)))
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
        l_motionRectangles = jm_get_1__hI(jm_getMotionRectanglesVector_0(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_motionRectangleVector = jm_getVector_0(l_motionRectangles)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_size_0(l_motionRectangleVector) > 0) Then
            l_rectangle = jm_get_1__hI(l_motionRectangleVector, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_robotHashtable = jm_get_0(InputRobotFactory__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            l_inputTypeNameArray = jm_toArray_0(jm_keySet_0(l_robotHashtable))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jr_alen(l_inputTypeNameArray)
            l_index = 0
            jfirst_N72789 = 1
            Repeat
                If (Not jfirst_N72789) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N72789 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                l_inputTypeNameString = jr_aget(l_inputTypeNameArray, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_inputRobotInterface = jm_get_1__hS(l_robotHashtable, l_inputTypeNameString)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_mouseMoveToTarget_1__hO(l_inputRobotInterface, l_rectangle)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_compareTo_1__hS(jm_getName_0(l_inputRobotInterface), TempInputRobotNames__sget_DX_NAME()) = 0) Then
                    jm_mousePress_1__hU(l_inputRobotInterface, InputEvent__sget_BUTTON1_MASK())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Thread__s_sleep_1__hI(300)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_mouseRelease_1__hU(l_inputRobotInterface, InputEvent__sget_BUTTON1_MASK())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_mousePress_1__hU(l_inputRobotInterface, InputEvent__sget_BUTTON2_MASK())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Thread__s_sleep_1__hI(300)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_mouseRelease_1__hU(l_inputRobotInterface, InputEvent__sget_BUTTON2_MASK())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_mousePress_1__hU(l_inputRobotInterface, InputEvent__sget_BUTTON3_MASK())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Thread__s_sleep_1__hI(300)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_mouseRelease_1__hU(l_inputRobotInterface, InputEvent__sget_BUTTON3_MASK())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_keyPress_1__hU(l_inputRobotInterface, AwtKeyEvent__sget_VK_1())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Thread__s_sleep_1__hI(300)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_keyRelease_1__hU(l_inputRobotInterface, AwtKeyEvent__sget_VK_1())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_keyPress_1__hU(l_inputRobotInterface, AwtKeyEvent__sget_VK_2())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Thread__s_sleep_1__hI(300)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_keyRelease_1__hU(l_inputRobotInterface, AwtKeyEvent__sget_VK_2())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_keyPress_1__hU(l_inputRobotInterface, AwtKeyEvent__sget_VK_3())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Thread__s_sleep_1__hI(300)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_keyRelease_1__hU(l_inputRobotInterface, AwtKeyEvent__sget_VK_3())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_keyPress_1__hU(l_inputRobotInterface, AwtKeyEvent__sget_VK_4())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Thread__s_sleep_1__hI(300)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_keyRelease_1__hU(l_inputRobotInterface, AwtKeyEvent__sget_VK_4())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_keyPress_1__hU(l_inputRobotInterface, AwtKeyEvent__sget_VK_F1())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Thread__s_sleep_1__hI(300)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_keyRelease_1__hU(l_inputRobotInterface, AwtKeyEvent__sget_VK_F1())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        TestInputForMotionRectanglesResultsWorker__uset_index(this, (TestInputForMotionRectanglesResultsWorker__uget_index(this) + 1))
        jm_remove_1__hO(jm_getMotionRectanglesVector_0(this), l_motionRectangles)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(TestInputForMotionRectanglesResultsWorker__uget_logUtil(this), jr_concat(jgetf_ELAPSED(CommonLabels__s_getInstance_0()), jr_strOfLong(jm_getElapsedTNT_0(l_timeHelper))), this, jgetf_RUN(TestInputForMotionRectanglesResultsWorker__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(TestInputForMotionRectanglesResultsWorker__uget_logUtil(this), jgetf_END(TestInputForMotionRectanglesResultsWorker__uget_commonStrings(this)), this, jgetf_RUN(TestInputForMotionRectanglesResultsWorker__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(TestInputForMotionRectanglesResultsWorker__uget_logUtil(this), jgetf_EXCEPTION(TestInputForMotionRectanglesResultsWorker__uget_commonStrings(this)), this, jgetf_RUN(TestInputForMotionRectanglesResultsWorker__uget_commonStrings(this)), l_e)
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

