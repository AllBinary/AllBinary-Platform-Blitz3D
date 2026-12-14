; jpackage org.allbinary.thread
; jclass PooledThread extends Thread
; jfield PooledThread logUtil commonStrings threadObjectUtil threadPool INTERRUPT_EXCEPTION
Global PooledThread__sinit% = 0
Function PooledThread__clinit%()
    If (PooledThread__sinit <> 0) Then
        Return 0
    EndIf
    PooledThread__sinit = 1
    Thread__clinit()
    Return 0
    Return 0
End Function
Function PooledThread__initFields%(this%)
    PooledThread__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PooledThread__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PooledThread__uset_threadObjectUtil(this, ThreadObjectUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PooledThread__uset_INTERRUPT_EXCEPTION(this, jr_str(jls_0181f6a06d748b2a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PooledThread__init_1%(this%, p_threadPool%)
    Local l_threadPool%
    l_threadPool = p_threadPool
    Thread__init_1(this, jm_createName_0(l_threadPool))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PooledThread__initFields(this)
    jm_putF_3__hSOS(PooledThread__uget_logUtil(this), jgetf_CONSTRUCTOR(PooledThread__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(PooledThread__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PooledThread__uset_threadPool(this, l_threadPool)
    Return 0
    Return 0
End Function
Function PooledThread__new_1%(p_threadPool%)
    Local this%
    PooledThread__clinit()
    this = jnew(jcid_PooledThread, jsize_PooledThread)
    PooledThread__init_1(this, p_threadPool)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PooledThread__m_run_0%(this%)
    Local l_task2%, jt_0%, l_ex%, l_logUtil%, jt_1%, l_e%
    jm_threadStarted_0(PooledThread__uget_threadPool(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (1 <> 0)
        l_task2 = jgetf_NULL_PRIORITY_RUNNABLE(PooledThread__uget_threadObjectUtil(this))
        Repeat
            l_task2 = jm_getTask_0(PooledThread__uget_threadPool(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jsetf_runningTask(PooledThread__uget_threadPool(this), 1)
            jm_startTask_1__hO__xRunnable(PooledThread__uget_threadPool(this), l_task2)
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        Forever
        jt_0 = (jexc <> 0)
        If jt_0 Then
            jt_0 = (jr_catch(jcid_InterruptedException))
        EndIf
        If jt_0 Then
            l_ex = jexc
            jexc = 0
            l_logUtil = LogUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(l_logUtil, PooledThread__uget_INTERRUPT_EXCEPTION(this), this, jgetf_RUN(PooledThread__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        EndIf
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_task2 = jgetf_NULL_PRIORITY_RUNNABLE(PooledThread__uget_threadObjectUtil(this))) Then
            Exit
        EndIf
        Repeat
            jm_run_0(l_task2)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_completedTask_1__hO__xRunnable(PooledThread__uget_threadPool(this), l_task2)
            If (jexc <> 0) Then
                Exit
            EndIf
            jsetf_runningTask(PooledThread__uget_threadPool(this), 0)
            Exit
        Forever
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            l_logUtil = LogUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_4__hSOSU(l_logUtil, jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_EXCEPTION_LABEL(PooledThread__uget_commonStrings(this))), jm_toString_1__hO__xRunnable(StringUtil__s_getInstance_0(), l_task2))), this, jgetf_RUN(PooledThread__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_threadStopped_0(PooledThread__uget_threadPool(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0181f6a06d748b2a "Exit InterruptedException"

