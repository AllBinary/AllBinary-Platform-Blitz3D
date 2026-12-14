; jpackage org.allbinary.thread
; jclass ThreadUtil extends Object
; jfield ThreadUtil logUtil JOIN
Global ThreadUtil__sinit% = 0
Global ThreadUtil__sv_instance% = 0
Function ThreadUtil__sget_instance%()
    ThreadUtil__clinit()
    Return ThreadUtil__sv_instance
    Return 0
End Function
Function ThreadUtil__sset_instance%(v%)
    ThreadUtil__clinit()
    ThreadUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ThreadUtil__clinit%()
    If (ThreadUtil__sinit <> 0) Then
        Return 0
    EndIf
    ThreadUtil__sinit = 1
    Object__clinit()
    ThreadUtil__sv_instance = ThreadUtil__new_0()
    Return 0
    Return 0
End Function
Function ThreadUtil__initFields%(this%)
    ThreadUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThreadUtil__uset_JOIN(this, jr_str(jls_731b886d80d2ea13))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThreadUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ThreadUtil__initFields(this)
    Return 0
End Function
Function ThreadUtil__new_0%()
    Local this%
    ThreadUtil__clinit()
    this = jnew(jcid_ThreadUtil, jsize_ThreadUtil)
    ThreadUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThreadUtil__s_getInstance_0%()
    ThreadUtil__clinit()
    Return ThreadUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ThreadUtil__m_isRunning_1__pO%(this%, p_thread%)
    Local l_thread%, jt_0%
    l_thread = p_thread
    jt_0 = (l_thread <> 0)
    If jt_0 Then
        jt_0 = (jm_isAlive_0(l_thread) <> 0)
    EndIf
    If jt_0 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThreadUtil__m_join_1__pO%(this%, p_thread%)
    Local l_thread%
    l_thread = p_thread
    If (jm_isRunning_1__hO__xThread(ThreadUtil__s_getInstance_0(), l_thread) <> 0) Then
        jm_putF_3__hSOS(ThreadUtil__uget_logUtil(this), jr_str(jls_039b53b99e655714), this, ThreadUtil__uget_JOIN(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_join_0(l_thread)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_039b53b99e655714 "Waiting for Thread To Join/End"
; jstr jls_731b886d80d2ea13 "join"

