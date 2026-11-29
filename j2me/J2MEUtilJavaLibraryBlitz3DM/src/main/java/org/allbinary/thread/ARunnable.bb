; jpackage org.allbinary.thread
; jclass ARunnable extends Object implements Runnable
Global ARunnable__sinit% = 0
Function ARunnable__clinit%()
    If (ARunnable__sinit <> 0) Then
        Return 0
    EndIf
    ARunnable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ARunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function ARunnable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ARunnable__initFields(this)
    Return 0
End Function
Function ARunnable__new_0%()
    Local this%
    ARunnable__clinit()
    this = jnew(jcid_ARunnable, jsize_ARunnable)
    ARunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ARunnable__m_run_0%(this%)
    Return 0
    Return 0
End Function

