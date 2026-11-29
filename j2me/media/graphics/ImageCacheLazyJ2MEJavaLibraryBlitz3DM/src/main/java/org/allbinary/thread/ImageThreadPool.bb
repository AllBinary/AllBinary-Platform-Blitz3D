; jpackage org.allbinary.thread
; jclass ImageThreadPool extends ThreadPool
; jfield ImageThreadPool logUtil
Global ImageThreadPool__sinit% = 0
Global ImageThreadPool__sv_instance% = 0
Function ImageThreadPool__sget_instance%()
    ImageThreadPool__clinit()
    Return ImageThreadPool__sv_instance
    Return 0
End Function
Function ImageThreadPool__sset_instance%(v%)
    ImageThreadPool__clinit()
    ImageThreadPool__sv_instance = v
    Return v
    Return 0
End Function
Function ImageThreadPool__clinit%()
    If (ImageThreadPool__sinit <> 0) Then
        Return 0
    EndIf
    ImageThreadPool__sinit = 1
    ThreadPool__clinit()
    ImageThreadPool__sv_instance = ImageThreadPool__new_3(jr_str(jls_bee06c41c25aaa92), 1, ThreadPool__sget_NORMAL_PRIORITY())
    Return 0
    Return 0
End Function
Function ImageThreadPool__initFields%(this%)
    ImageThreadPool__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageThreadPool__s_getInstance_0%()
    ImageThreadPool__clinit()
    Return ImageThreadPool__sget_instance()
    Return 0
    Return 0
End Function
Function ImageThreadPool__init_3%(this%, p_poolName%, p_numThreads%, p_priority%)
    Local l_poolName%, l_numThreads%, l_priority%
    l_poolName = p_poolName
    l_numThreads = p_numThreads
    l_priority = p_priority
    ThreadPool__init_3(this, l_poolName, l_numThreads, l_priority)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageThreadPool__initFields(this)
    Return 0
    Return 0
End Function
Function ImageThreadPool__new_3%(p_poolName%, p_numThreads%, p_priority%)
    Local this%
    ImageThreadPool__clinit()
    this = jnew(jcid_ImageThreadPool, jsize_ImageThreadPool)
    ImageThreadPool__init_3(this, p_poolName, p_numThreads, p_priority)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageThreadPool__m_runTask_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    ThreadPool__m_runTask_1__hO(this, l_task)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageThreadPool__m_startTask_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    Return 0
    Return 0
End Function
Function ImageThreadPool__m_completedTask_1__pO%(this%, p_task%)
    Local l_task%
    l_task = p_task
    Return 0
    Return 0
End Function
; jstr jls_bee06c41c25aaa92 "ImageLoader"

