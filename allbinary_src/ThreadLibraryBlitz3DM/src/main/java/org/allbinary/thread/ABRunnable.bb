; jpackage org.allbinary.thread
; jclass ABRunnable extends Object implements RunnableInterface
; jfield ABRunnable running
Global ABRunnable__sinit% = 0
Function ABRunnable__clinit%()
    If (ABRunnable__sinit <> 0) Then
        Return 0
    EndIf
    ABRunnable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ABRunnable__initFields%(this%)
    ABRunnable__uset_running(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABRunnable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ABRunnable__initFields(this)
    Return 0
End Function
Function ABRunnable__new_0%()
    Local this%
    ABRunnable__clinit()
    this = jnew(jcid_ABRunnable, jsize_ABRunnable)
    ABRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABRunnable__m_setThread_1__pO%(this%, p_thread%)
    Local l_thread%
    l_thread = p_thread
    Return 0
    Return 0
End Function
Function ABRunnable__m_isRunning_0%(this%)
    Return ABRunnable__uget_running(this)
    Return 0
    Return 0
End Function
Function ABRunnable__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    ABRunnable__uset_running(this, l_running)
    Return 0
    Return 0
End Function
Function ABRunnable__m_run_0%(this%)
    Return 0
    Return 0
End Function
Function ABRunnable__m_getType_0%(this%)
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function

