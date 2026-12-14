; jpackage org.allbinary.thread
; jclass ThreadPool extends Object
; jfield ThreadPool logUtil commonStrings NULL_RUNNABLE threadPoolStrings threadObjectUtil poolName priority isAlive taskQueue threadID numThreads runningTask
Global ThreadPool__sinit% = 0
Global ThreadPool__sv_ROOT_NAME% = 0
Function ThreadPool__sget_ROOT_NAME%()
    ThreadPool__clinit()
    Return ThreadPool__sv_ROOT_NAME
    Return 0
End Function
Function ThreadPool__sset_ROOT_NAME%(v%)
    ThreadPool__clinit()
    ThreadPool__sv_ROOT_NAME = v
    Return v
    Return 0
End Function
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
    ThreadPool__sv_ROOT_NAME = jr_str(jls_7bec9d839d547939)
    ThreadPool__sv_NORMAL_PRIORITY = Thread__sget_NORM_PRIORITY()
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
    ThreadPool__uset_isAlive(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThreadPool__uset_taskQueue(this, jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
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
    ThreadPool__uset_poolName(this, l_poolName)
    ThreadPool__uset_priority(this, l_priority)
    ThreadPool__uset_numThreads(this, l_numThreads)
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
Function ThreadPool__m_init_0%(this%)
    Local l_pooledThread%, l_i%, jfirst_N70721%
    If (ThreadPool__uget_isAlive(this) = 0) Then
        ThreadPool__uset_isAlive(this, 1)
        ThreadPool__uset_taskQueue(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_pooledThread = 0
        l_i = 0
        jfirst_N70721 = 1
        Repeat
            If (Not jfirst_N70721) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N70721 = 0
            If (Not (l_i < ThreadPool__uget_numThreads(this))) Then
                Exit
            EndIf
            l_pooledThread = PooledThread__new_1(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setPriority_1__hI(l_pooledThread, ThreadPool__uget_priority(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_start_0(l_pooledThread)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ThreadPool__m_runAPriorityTask_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThreadPool__m_runTaskWithPriority_1__pO%(this%, p_task%)
    Local l_task%, l_size%, l_runnable%, l_lowerPriorityRunnable%, l_index%, jfirst_N71167%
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
        jfirst_N71167 = 1
        Repeat
            If (Not jfirst_N71167) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71167 = 0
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
            jm_add_1__hO__xPriorityRunnable(ThreadPool__uget_taskQueue(this), l_task)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            l_index = jm_indexOf_1__hO__xPriorityRunnable(ThreadPool__uget_taskQueue(this), l_lowerPriorityRunnable)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_addAt_2__hIO__xint_PriorityRunnable(ThreadPool__uget_taskQueue(this), l_index, l_task)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_notify_0(this)
        If (jexc <> 0) Then
            Return 0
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
        jm_add_1__hO__xRunnable(ThreadPool__uget_taskQueue(this), l_task)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_notify_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ThreadPool__m_getTask_0%(this%)
    Local l_runnable%
    While (jm_size_0(ThreadPool__uget_taskQueue(this)) = 0)
        If (ThreadPool__uget_isAlive(this) = 0) Then
            Return ThreadPool__uget_NULL_RUNNABLE(this)
        EndIf
        jm_wait_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_runnable = jm_removeAt_1__hI(ThreadPool__uget_taskQueue(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_runnable
    Return 0
    Return 0
End Function
Function ThreadPool__m_clear_0%(this%)
    If (ThreadPool__uget_isAlive(this) <> 0) Then
        jm_clear_0(ThreadPool__uget_taskQueue(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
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
    jm_notifyAll_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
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
Function ThreadPool__m_createName_0%(this%)
    Return jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), ThreadPool__uget_poolName(this)), ThreadPool__sget_ROOT_NAME()), (ThreadPool__uset_threadID(this, (ThreadPool__uget_threadID(this) + 1)) - 1)))
    Return 0
    Return 0
End Function
; jstr jls_7bec9d839d547939 "-PooledThread-"

