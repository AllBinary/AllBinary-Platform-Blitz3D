; jpackage org.allbinary.thread
; jclass NullPriorityRunnable extends Object implements PriorityRunnable
Global NullPriorityRunnable__sinit% = 0
Function NullPriorityRunnable__clinit%()
    If (NullPriorityRunnable__sinit <> 0) Then
        Return 0
    EndIf
    NullPriorityRunnable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NullPriorityRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullPriorityRunnable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullPriorityRunnable__initFields(this)
    Return 0
End Function
Function NullPriorityRunnable__new_0%()
    Local this%
    NullPriorityRunnable__clinit()
    this = jnew(jcid_NullPriorityRunnable, jsize_NullPriorityRunnable)
    NullPriorityRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullPriorityRunnable__m_getPriority_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullPriorityRunnable__m_isDone_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function NullPriorityRunnable__m_reset_0%(this%)
    Return 0
    Return 0
End Function
Function NullPriorityRunnable__m_run_0%(this%)
    Return 0
    Return 0
End Function

