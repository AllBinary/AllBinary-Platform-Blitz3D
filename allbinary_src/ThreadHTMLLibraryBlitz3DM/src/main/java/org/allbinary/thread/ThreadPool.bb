; jpackage org.allbinary.thread
; jclass ThreadPool extends Object
; jfield ThreadPool logUtil commonStrings NULL_RUNNABLE threadPoolStrings threadObjectUtil isAlive taskQueue numThreads runningTask currentPriorityRunnable
Global ThreadPool__sinit% = 0
Global ThreadPool__sv_NORMAL_PRIORITY% = 0
Function ThreadPool__sget_NORMAL_PRIORITY%()
    ThreadPool__clinit()
    Return ThreadPool__sv_NORMAL_PRIORITY
    Return 0
End Function
Function ThreadPool__sset_NORMAL_PRIORITY%(v%)
    ThreadPool__clinit()
    ThreadPool__sv_NORMAL_PRIORITY = v
    Return v
    Return 0
End Function
Function ThreadPool__clinit%()
    If (ThreadPool__sinit <> 0) Then
        Return 0
    EndIf
    ThreadPool__sinit = 1
    Object__clinit()
    ThreadPool__sv_NORMAL_PRIORITY = 5
    Return 0
    Return 0
End Function
Function ThreadPool__initFields%(this%)
    ThreadPool__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThreadPool__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThreadPool__uset_NULL_RUNNABLE(this, NullRunnable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThreadPool__uset_threadPoolStrings(this, ThreadPoolStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThreadPool__uset_threadObjectUtil(this, ThreadObjectUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThreadPool__uset_taskQueue(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThreadPool__uset_currentPriorityRunnable(this, jgetf_NULL_PRIORITY_RUNNABLE(ThreadPool__uget_threadObjectUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThreadPool__init_3%(this%, p_poolName%, p_numThreads%, p_priority%)
    Local l_poolName%, l_numThreads%, l_priority%
    l_poolName = p_poolName
    l_numThreads = p_numThreads
    l_priority = p_priority
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThreadPool__initFields(this)
    Return 0
    Return 0
End Function
Function ThreadPool__new_3%(p_poolName%, p_numThreads%, p_priority%)
    Local this%
    ThreadPool__clinit()
    this = jnew(jcid_ThreadPool, jsize_ThreadPool)
    ThreadPool__init_3(this, p_poolName, p_numThreads, p_priority)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThreadPool__m_runAPriorityTask_0%(this%)
    Local l_runnable%
    If (jm_isDone_0(ThreadPool__uget_currentPriorityRunnable(this)) = 0) Then
        jm_run_0(ThreadPool__uget_currentPriorityRunnable(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_runnable = jm_getTask_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_runnable = ThreadPool__uget_NULL_RUNNABLE(this)) Then
            Return 0
        EndIf
        ThreadPool__uset_currentPriorityRunnable(this, l_runnable)
        If (((ThreadPool__uget_currentPriorityRunnable(this) = jgetf_NULL_PRIORITY_RUNNABLE(ThreadPool__uget_threadObjectUtil(this)))) = 0) Then
            jm_reset_0(ThreadPool__uget_currentPriorityRunnable(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_run_0(ThreadPool__uget_currentPriorityRunnable(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ThreadPool__m_runATask_0%(this%)
    Local l_runnable%
    l_runnable = jm_getTask_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_runnable <> 0) Then
        jm_run_0(l_runnable)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ThreadPool__m_init_0%(this%)
    If (ThreadPool__uget_isAlive(this) = 0) Then
        ThreadPool__uset_isAlive(this, 1)
        ThreadPool__uset_taskQueue(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ThreadPool__m_runTaskWithPriority_1__pO%(this%, p_task%)
    Local l_task%, l_size%, l_runnable%, l_lowerPriorityRunnable%, l_index%, jfirst_N69281%
    l_task = p_task
    If (ThreadPool__uget_isAlive(this) = 0) Then
        jm_init_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_task <> 0) Then
        l_size = jm_size_0(ThreadPool__uget_taskQueue(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_runnable = 0
        l_lowerPriorityRunnable = jgetf_NULL_PRIORITY_RUNNABLE(ThreadPool__uget_threadObjectUtil(this))
        l_index = 0
        jfirst_N69281 = 1
        Repeat
            If (Not jfirst_N69281) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N69281 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_runnable = jm_get_1__hI(ThreadPool__uget_taskQueue(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_getPriority_0(l_runnable) > jm_getPriority_0(l_task)) Then
                l_lowerPriorityRunnable = l_runnable
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_lowerPriorityRunnable = jgetf_NULL_PRIORITY_RUNNABLE(ThreadPool__uget_threadObjectUtil(this))) Then
            jm_add_1__hO(ThreadPool__uget_taskQueue(this), l_task)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_index = jm_indexOf_1__hO(ThreadPool__uget_taskQueue(this), l_lowerPriorityRunnable)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_addAt_2__hIO(ThreadPool__uget_taskQueue(this), l_index, l_task)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ThreadPool__m_runTask_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    If (ThreadPool__uget_isAlive(this) = 0) Then
        jm_init_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_task <> 0) Then
        jm_add_1__hO(ThreadPool__uget_taskQueue(this), l_task)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ThreadPool__m_getTask_0%(this%)
    If (jm_isEmpty_0(ThreadPool__uget_taskQueue(this)) <> 0) Then
        Return ThreadPool__uget_NULL_RUNNABLE(this)
    EndIf
    Return jm_removeAt_1__hI(ThreadPool__uget_taskQueue(this), 0)
    Return 0
    Return 0
End Function
Function ThreadPool__m_clear_0%(this%)
    jm_clear_0(ThreadPool__uget_taskQueue(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThreadPool__m_close_0%(this%)
    If (ThreadPool__uget_isAlive(this) <> 0) Then
        ThreadPool__uset_isAlive(this, 0)
        jm_clear_0(ThreadPool__uget_taskQueue(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        ThreadPool__uset_currentPriorityRunnable(this, jgetf_NULL_PRIORITY_RUNNABLE(ThreadPool__uget_threadObjectUtil(this)))
    EndIf
    Return 0
    Return 0
End Function
Function ThreadPool__m_join_0%(this%)
    ThreadPool__uset_isAlive(this, 0)
    jm_clear_0(ThreadPool__uget_taskQueue(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThreadPool__uset_currentPriorityRunnable(this, jgetf_NULL_PRIORITY_RUNNABLE(ThreadPool__uget_threadObjectUtil(this)))
    Return 0
    Return 0
End Function
Function ThreadPool__m_isBusy_0%(this%)
    If (ThreadPool__uget_isAlive(this) = 0) Then
        Return 0
    EndIf
    If (jm_size_0(ThreadPool__uget_taskQueue(this)) > 0) Then
        Return 1
    EndIf
    If (ThreadPool__uget_runningTask(this) <> 0) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function ThreadPool__m_threadStarted_0%(this%)
    Return 0
    Return 0
End Function
Function ThreadPool__m_threadStopped_0%(this%)
    If (ThreadPool__uget_numThreads(this) = 1) Then
        ThreadPool__uset_isAlive(this, 0)
        jm_clear_0(ThreadPool__uget_taskQueue(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        ThreadPool__uset_currentPriorityRunnable(this, jgetf_NULL_PRIORITY_RUNNABLE(ThreadPool__uget_threadObjectUtil(this)))
    EndIf
    Return 0
    Return 0
End Function
Function ThreadPool__m_startTask_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    Return 0
    Return 0
End Function
Function ThreadPool__m_completedTask_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    Return 0
    Return 0
End Function

