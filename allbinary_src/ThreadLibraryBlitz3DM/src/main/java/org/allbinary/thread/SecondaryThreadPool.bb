; jpackage org.allbinary.thread
; jclass SecondaryThreadPool extends ThreadPool
Global SecondaryThreadPool__sinit% = 0
Global SecondaryThreadPool__sv_instance% = 0
Function SecondaryThreadPool__sget_instance%()
    SecondaryThreadPool__clinit()
    Return SecondaryThreadPool__sv_instance
    Return 0
End Function
Function SecondaryThreadPool__sset_instance%(v%)
    SecondaryThreadPool__clinit()
    SecondaryThreadPool__sv_instance = v
    Return v
    Return 0
End Function
Function SecondaryThreadPool__clinit%()
    If (SecondaryThreadPool__sinit <> 0) Then
        Return 0
    EndIf
    SecondaryThreadPool__sinit = 1
    ThreadPool__clinit()
    SecondaryThreadPool__sv_instance = SecondaryThreadPool__new_3(jr_str(jls_0c7d6cf19426e01d), 1, ThreadPool__sget_NORMAL_PRIORITY())
    Return 0
    Return 0
End Function
Function SecondaryThreadPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function SecondaryThreadPool__s_getInstance_0%()
    SecondaryThreadPool__clinit()
    Return SecondaryThreadPool__sget_instance()
    Return 0
    Return 0
End Function
Function SecondaryThreadPool__init_3%(this%, p_poolName%, p_numThreads%, p_priority%)
    Local l_poolName%, l_numThreads%, l_priority%
    l_poolName = p_poolName
    l_numThreads = p_numThreads
    l_priority = p_priority
    ThreadPool__init_3(this, l_poolName, l_numThreads, l_priority)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SecondaryThreadPool__initFields(this)
    Return 0
    Return 0
End Function
Function SecondaryThreadPool__new_3%(p_poolName%, p_numThreads%, p_priority%)
    Local this%
    SecondaryThreadPool__clinit()
    this = jnew(jcid_SecondaryThreadPool, jsize_SecondaryThreadPool)
    SecondaryThreadPool__init_3(this, p_poolName, p_numThreads, p_priority)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SecondaryThreadPool__m_runTask_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    jm_putF_3__hSOS(SecondaryThreadPool__uget_logUtil(this), jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(StringMaker__new_0(), jm_toString_1__hO__xRunnable(StringUtil__s_getInstance_0(), l_task)), System__s_currentTimeMillis_0())), this, jgetf_ADD_TASK(SecondaryThreadPool__uget_threadPoolStrings(this)))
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
Function SecondaryThreadPool__m_startTask_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    jm_putF_3__hSOS(SecondaryThreadPool__uget_logUtil(this), jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START_TASK(SecondaryThreadPool__uget_threadPoolStrings(this))), jm_toString_1__hO__xRunnable(StringUtil__s_getInstance_0(), l_task)), System__s_currentTimeMillis_0())), this, jgetf_RUN(SecondaryThreadPool__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SecondaryThreadPool__m_completedTask_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    jm_putF_3__hSOS(SecondaryThreadPool__uget_logUtil(this), jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_COMPLETE_TASK(SecondaryThreadPool__uget_threadPoolStrings(this))), jm_toString_1__hO__xRunnable(StringUtil__s_getInstance_0(), l_task)), System__s_currentTimeMillis_0())), this, jgetf_RUN(SecondaryThreadPool__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0c7d6cf19426e01d "Secondary"

