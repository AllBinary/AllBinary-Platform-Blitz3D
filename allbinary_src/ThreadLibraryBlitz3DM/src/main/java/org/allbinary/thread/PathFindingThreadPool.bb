; jpackage org.allbinary.thread
; jclass PathFindingThreadPool extends ThreadPool
Global PathFindingThreadPool__sinit% = 0
Global PathFindingThreadPool__sv_instance% = 0
Function PathFindingThreadPool__sget_instance%()
    PathFindingThreadPool__clinit()
    Return PathFindingThreadPool__sv_instance
    Return 0
End Function
Function PathFindingThreadPool__sset_instance%(v%)
    PathFindingThreadPool__clinit()
    PathFindingThreadPool__sv_instance = v
    Return v
    Return 0
End Function
Function PathFindingThreadPool__clinit%()
    If (PathFindingThreadPool__sinit <> 0) Then
        Return 0
    EndIf
    PathFindingThreadPool__sinit = 1
    ThreadPool__clinit()
    PathFindingThreadPool__sv_instance = PathFindingThreadPool__new_3(jr_str(jls_765e6de5eff6bc56), 1, 1)
    Return 0
    Return 0
End Function
Function PathFindingThreadPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function PathFindingThreadPool__s_getInstance_0%()
    PathFindingThreadPool__clinit()
    Return PathFindingThreadPool__sget_instance()
    Return 0
    Return 0
End Function
Function PathFindingThreadPool__init_3%(this%, p_poolName%, p_numThreads%, p_priority%)
    Local l_poolName%, l_numThreads%, l_priority%
    l_poolName = p_poolName
    l_numThreads = p_numThreads
    l_priority = p_priority
    ThreadPool__init_3(this, l_poolName, l_numThreads, ThreadPool__sget_NORMAL_PRIORITY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathFindingThreadPool__initFields(this)
    Return 0
    Return 0
End Function
Function PathFindingThreadPool__new_3%(p_poolName%, p_numThreads%, p_priority%)
    Local this%
    PathFindingThreadPool__clinit()
    this = jnew(jcid_PathFindingThreadPool, jsize_PathFindingThreadPool)
    PathFindingThreadPool__init_3(this, p_poolName, p_numThreads, p_priority)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathFindingThreadPool__m_runTaskWithPriority_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    ThreadPool__m_runTaskWithPriority_1__hO__xPriorityRunnable(this, l_task)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingThreadPool__m_runTask_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    ThreadPool__m_runTask_1__hO__xRunnable(this, l_task)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathFindingThreadPool__m_startTask_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    Return 0
    Return 0
End Function
Function PathFindingThreadPool__m_completedTask_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    Return 0
    Return 0
End Function
; jstr jls_765e6de5eff6bc56 "PathFinding"

