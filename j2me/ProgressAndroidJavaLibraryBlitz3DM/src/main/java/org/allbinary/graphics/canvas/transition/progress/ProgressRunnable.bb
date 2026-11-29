; jpackage org.allbinary.graphics.canvas.transition.progress
; jclass ProgressRunnable extends ARunnable
; jfield ProgressRunnable midletActivity progressCanvas
Global ProgressRunnable__sinit% = 0
Function ProgressRunnable__clinit%()
    If (ProgressRunnable__sinit <> 0) Then
        Return 0
    EndIf
    ProgressRunnable__sinit = 1
    ARunnable__clinit()
    Return 0
    Return 0
End Function
Function ProgressRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function ProgressRunnable__init_2%(this%, p_midletActivity%, p_progressCanvas%)
    Local l_midletActivity%, l_progressCanvas%, l_midletActivity2%
    l_midletActivity = p_midletActivity
    l_progressCanvas = p_progressCanvas
    ARunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProgressRunnable__initFields(this)
    l_midletActivity2 = l_midletActivity
    ProgressRunnable__uset_midletActivity(this, l_midletActivity2)
    ProgressRunnable__uset_progressCanvas(this, l_progressCanvas)
    Return 0
    Return 0
End Function
Function ProgressRunnable__new_2%(p_midletActivity%, p_progressCanvas%)
    Local this%
    ProgressRunnable__clinit()
    this = jnew(jcid_ProgressRunnable, jsize_ProgressRunnable)
    ProgressRunnable__init_2(this, p_midletActivity, p_progressCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProgressRunnable__m_run_0%(this%)
    Return 0
    Return 0
End Function

