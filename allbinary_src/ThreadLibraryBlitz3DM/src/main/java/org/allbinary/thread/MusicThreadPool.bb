; jpackage org.allbinary.thread
; jclass MusicThreadPool extends ThreadPool
Global MusicThreadPool__sinit% = 0
Global MusicThreadPool__sv_THREAD_POOL% = 0
Function MusicThreadPool__sget_THREAD_POOL%()
    MusicThreadPool__clinit()
    Return MusicThreadPool__sv_THREAD_POOL
    Return 0
End Function
Function MusicThreadPool__sset_THREAD_POOL%(v%)
    MusicThreadPool__clinit()
    MusicThreadPool__sv_THREAD_POOL = v
    Return v
    Return 0
End Function
Function MusicThreadPool__clinit%()
    If (MusicThreadPool__sinit <> 0) Then
        Return 0
    EndIf
    MusicThreadPool__sinit = 1
    ThreadPool__clinit()
    MusicThreadPool__sv_THREAD_POOL = ThreadPool__new_3(jr_str(jls_47dcbd834e669233), 2, ThreadPool__sget_NORMAL_PRIORITY())
    Return 0
    Return 0
End Function
Function MusicThreadPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function MusicThreadPool__s_getInstance_0%()
    MusicThreadPool__clinit()
    Return MusicThreadPool__sget_THREAD_POOL()
    Return 0
    Return 0
End Function
Function MusicThreadPool__init_3%(this%, p_poolName%, p_numThreads%, p_priority%)
    Local l_poolName%, l_numThreads%, l_priority%
    l_poolName = p_poolName
    l_numThreads = p_numThreads
    l_priority = p_priority
    ThreadPool__init_3(this, l_poolName, l_numThreads, l_priority)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicThreadPool__initFields(this)
    Return 0
    Return 0
End Function
Function MusicThreadPool__new_3%(p_poolName%, p_numThreads%, p_priority%)
    Local this%
    MusicThreadPool__clinit()
    this = jnew(jcid_MusicThreadPool, jsize_MusicThreadPool)
    MusicThreadPool__init_3(this, p_poolName, p_numThreads, p_priority)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MusicThreadPool__m_runTask_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    jm_putF_3__hSOS(MusicThreadPool__uget_logUtil(this), jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(StringMaker__new_0(), jm_toString_1__hO__xRunnable(StringUtil__s_getInstance_0(), l_task)), System__s_currentTimeMillis_0())), this, jgetf_ADD_TASK(MusicThreadPool__uget_threadPoolStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThreadPool__m_runTask_1__hO__xRunnable(this, l_task)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MusicThreadPool__m_startTask_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    jm_putF_3__hSOS(MusicThreadPool__uget_logUtil(this), jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START_TASK(MusicThreadPool__uget_threadPoolStrings(this))), jm_toString_1__hO__xRunnable(StringUtil__s_getInstance_0(), l_task)), System__s_currentTimeMillis_0())), this, jgetf_RUN(MusicThreadPool__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MusicThreadPool__m_completedTask_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    jm_putF_3__hSOS(MusicThreadPool__uget_logUtil(this), jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_COMPLETE_TASK(MusicThreadPool__uget_threadPoolStrings(this))), jm_toString_1__hO__xRunnable(StringUtil__s_getInstance_0(), l_task)), System__s_currentTimeMillis_0())), this, jgetf_RUN(MusicThreadPool__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_47dcbd834e669233 "Music"

