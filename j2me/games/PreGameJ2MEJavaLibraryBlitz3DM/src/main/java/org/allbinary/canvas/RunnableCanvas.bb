; jpackage org.allbinary.canvas
; jclass RunnableCanvas extends MyCanvas implements RunnableInterface
; jfield RunnableCanvas nullUtil stdUtil systemWrapper tsUtil thread currentThread running loopTimeHelper runnableCanvasRefreshHelper commonLabels threadObjectUtil SET_RUNNING IS_RUNNING THREAD NOT_EQUAL PAUSE_SLEEP START_PAUSE END_PAUSE PROCESS_LOOP_SLEEP pauseWait notified
Global RunnableCanvas__sinit% = 0
Function RunnableCanvas__clinit%()
    If (RunnableCanvas__sinit <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__sinit = 1
    MyCanvas__clinit()
    Return 0
    Return 0
End Function
Function RunnableCanvas__initFields%(this%)
    RunnableCanvas__uset_nullUtil(this, NullUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_stdUtil(this, StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_systemWrapper(this, ABSystemWrapper__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_thread(this, NullThread__sget_NULL_THREAD())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_currentThread(this, NullThread__sget_NULL_THREAD())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_loopTimeHelper(this, TimeDelayHelper__new_1(jgetf_WAIT(NullWaitGameRunnable__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_runnableCanvasRefreshHelper(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_commonLabels(this, CommonLabels__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_threadObjectUtil(this, ThreadObjectUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_SET_RUNNING(this, jr_str(jls_abd6c20ac5bf2400))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_IS_RUNNING(this, jr_str(jls_39044c41f340c67b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_THREAD(this, jr_str(jls_f5a5047095ca5310))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_NOT_EQUAL(this, jr_str(jls_464ed3cb60b60c23))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_PAUSE_SLEEP(this, jr_str(jls_998bcef49990996c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_START_PAUSE(this, jr_str(jls_4ba060d5eef58d52))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_END_PAUSE(this, jr_str(jls_8f3f2d06b837a341))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_PROCESS_LOOP_SLEEP(this, jr_str(jls_b5eebfab6ac5ead2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_pauseWait(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_notified(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RunnableCanvas__init_3%(this%, p_commandListener%, p_childNameList%, p_hasParam%)
    Local l_commandListener%, l_childNameList%, l_hasParam%
    l_commandListener = p_commandListener
    l_childNameList = p_childNameList
    l_hasParam = p_hasParam
    MyCanvas__init_2(this, jgetf_UNKNOWN(CommonStrings__s_getInstance_0()), l_childNameList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__initFields(this)
    jm_putF_3__hSOS(RunnableCanvas__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_eeee13346a99253a)), jgetf_delay(RunnableCanvas__uget_loopTimeHelper(this)))), this, jgetf_CONSTRUCTOR(RunnableCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__uset_runnableCanvasRefreshHelper(this, RunnableCanvasRefreshHelper__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_commandListener <> 0) Then
        jm_initCommands_1__hO__xCommandListener(this, l_commandListener)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_hasParam <> 0) Then
        jm_putF_3__hSOS(RunnableCanvas__uget_logUtil(this), jr_str(jls_1a707f1bd8d4c3f7), this, jr_str(jls_936343c900fdb8f1))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function RunnableCanvas__new_3%(p_commandListener%, p_childNameList%, p_hasParam%)
    Local this%
    RunnableCanvas__clinit()
    this = jnew(jcid_RunnableCanvas, jsize_RunnableCanvas)
    RunnableCanvas__init_3(this, p_commandListener, p_childNameList, p_hasParam)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RunnableCanvas__m_initCommands_1__pO%(this%, p_cmdListener%)
    Local l_cmdListener%
    l_cmdListener = p_cmdListener
    jm_putF_3__hSOS(RunnableCanvas__uget_logUtil(this), jgetf_NOT_IMPLEMENTED(RunnableCanvas__uget_commonStrings(this)), this, jr_str(jls_936343c900fdb8f1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_isMainCanvas_0%(this%)
    If (jm_getCustomCommandListener_0(this) <> 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_setThread_1__pO%(this%, p_thread%)
    Local l_thread%
    l_thread = p_thread
    RunnableCanvas__uset_thread(this, l_thread)
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    RunnableCanvas__uset_running(this, l_running)
    If (RunnableCanvas__uget_running(this) = 0) Then
        RunnableCanvas__uset_thread(this, NullThread__sget_NULL_THREAD())
        jm_notifyObject_1__hO(RunnableCanvas__uget_threadObjectUtil(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_putF_3__hSOS(RunnableCanvas__uget_logUtil(this), jm_toString_0(jm_appendboolean_1__hZ(jm_append_1__hS(StringMaker__new_0(), RunnableCanvas__uget_IS_RUNNING(this)), RunnableCanvas__uget_running(this))), this, RunnableCanvas__uget_SET_RUNNING(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_isRunning_0%(this%)
    Local l_stringBuffer%
    If (RunnableCanvas__uget_thread(this) = RunnableCanvas__uget_currentThread(this)) Then
        Return RunnableCanvas__uget_running(this)
    Else
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, RunnableCanvas__uget_THREAD(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (RunnableCanvas__uget_thread(this) <> 0) Then
            jm_append_1__hS(l_stringBuffer, jm_toString_0(RunnableCanvas__uget_thread(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_append_1__hS(l_stringBuffer, RunnableCanvas__uget_NOT_EQUAL(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (RunnableCanvas__uget_currentThread(this) <> 0) Then
            jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(StringUtil__s_getInstance_0(), RunnableCanvas__uget_currentThread(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_putF_3__hSOS(RunnableCanvas__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, RunnableCanvas__uget_IS_RUNNING(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_getLoopTimeHelperP_0%(this%)
    Return RunnableCanvas__uget_loopTimeHelper(this)
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_setWait_1__pI%(this%, p_wait%)
    Local l_wait%
    l_wait = p_wait
    jsetf_delay(RunnableCanvas__uget_loopTimeHelper(this), l_wait)
    RunnableCanvas__uset_pauseWait(this, (l_wait * 3))
    jm_putF_3__hSOS(RunnableCanvas__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_d9f4230dd6dae3ce)), jgetf_delay(RunnableCanvas__uget_loopTimeHelper(this)))), this, jgetf_CONSTRUCTOR(RunnableCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_getWait_0%(this%)
    Return jgetf_delay(RunnableCanvas__uget_loopTimeHelper(this))
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_setCurrentThread_0%(this%)
    RunnableCanvas__uset_currentThread(this, Thread__s_currentThread_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_setCurrentThreadFake_0%(this%)
    RunnableCanvas__uset_currentThread(this, RunnableCanvas__uget_thread(this))
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_showNotify_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_stopWaiting_0(this)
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
        jm_put_4__hSOSU(RunnableCanvas__uget_logUtil(this), jgetf_EXCEPTION(RunnableCanvas__uget_commonStrings(this)), this, jr_str(jls_d09487f38217b13d), l_e)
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
Function RunnableCanvas__m_stopWaiting_0%(this%)
    RunnableCanvas__uset_notified(this, 1)
    jm_notifyObject_1__hO(RunnableCanvas__uget_threadObjectUtil(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_repaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_waitOnNotify_1__pL%(this%, p_wait%)
    Local l_wait%
    l_wait = p_wait
    If (RunnableCanvas__uget_notified(this) = 0) Then
        If (l_wait > 0) Then
            jm_waitObjectFor_2__hOL(RunnableCanvas__uget_threadObjectUtil(this), this, l_wait)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_waitObject_1__hO(RunnableCanvas__uget_threadObjectUtil(this), this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_processSleep_0%(this%)
    Thread__s_sleep_1__hL(RunnableCanvas__uget_pauseWait(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_isPausable_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_processGameSleep_1__pL%(this%, p_sleep%)
    Local l_sleep%
    l_sleep = p_sleep
    Thread__s_sleep_1__hL(l_sleep)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_processLoopSleep_0%(this%)
    Local l_stringMaker%, jt_0%, l_currentTimeMillis%, jt_1%, jt_2%, l_elapsedTime%, l_wait%
    jm_process_0(RunnableCanvas__uget_runnableCanvasRefreshHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isPaused_0(this) <> 0) Then
        l_stringMaker = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jt_0 = (jm_isRunning_0(this) <> 0)
        If jt_0 Then
            jt_0 = (jm_isSingleThread_0(this) = 0)
        EndIf
        If jt_0 Then
            jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_currentTimeMillis = jm_currentTimeMillis_0(RunnableCanvas__uget_systemWrapper(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(RunnableCanvas__uget_logUtil(this), jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(jm_appendlong_1__hL(jm_append_1__hS(l_stringMaker, RunnableCanvas__uget_START_PAUSE(this)), l_currentTimeMillis), RunnableCanvas__uget_PAUSE_SLEEP(this)), RunnableCanvas__uget_pauseWait(this))), this, RunnableCanvas__uget_PROCESS_LOOP_SLEEP(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            Repeat
                jt_1 = (jm_isPaused_0(this) <> 0)
                If jt_1 Then
                    jt_1 = (jm_isRunning_0(this) <> 0)
                EndIf
                jt_2 = jt_1
                If jt_2 Then
                    jt_2 = (jm_isSingleThread_0(this) = 0)
                EndIf
                If Not jt_2 Then Exit
                jm_processSleep_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_isPausable_0(this) = 0) Then
                    jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_putF_3__hSOS(RunnableCanvas__uget_logUtil(this), jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(l_stringMaker, RunnableCanvas__uget_END_PAUSE(this)), l_currentTimeMillis)), this, RunnableCanvas__uget_PROCESS_LOOP_SLEEP(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Return 0
                EndIf
            Forever
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    l_elapsedTime = jm_getElapsedTNT_0(RunnableCanvas__uget_loopTimeHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_wait = jgetf_delay(RunnableCanvas__uget_loopTimeHelper(this))
    If (l_elapsedTime > l_wait) Then
        l_elapsedTime = l_wait
    Else
        jm_processGameSleep_1__hL(this, (l_wait - l_elapsedTime))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_isSingleThread_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_run_0%(this%)
    jm_setCurrentThread_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_end2_0%(this%)
    Return 0
    Return 0
End Function
Function RunnableCanvas__m_getType_0%(this%)
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
; jstr jls_1a707f1bd8d4c3f7 "commandListener was null"
; jstr jls_39044c41f340c67b "isRunning"
; jstr jls_464ed3cb60b60c23 " != "
; jstr jls_4ba060d5eef58d52 "start pause - game thread sleep at: "
; jstr jls_8f3f2d06b837a341 "end pause - game thread sleep at: "
; jstr jls_936343c900fdb8f1 "initCommands"
; jstr jls_998bcef49990996c "pause sleep"
; jstr jls_abd6c20ac5bf2400 "setRunning"
; jstr jls_b5eebfab6ac5ead2 "processLoopSleep"
; jstr jls_d09487f38217b13d "showNotify"
; jstr jls_d9f4230dd6dae3ce "setWait - delay: "
; jstr jls_eeee13346a99253a "RunnableCanvas delay: "
; jstr jls_f5a5047095ca5310 "Thread: "

