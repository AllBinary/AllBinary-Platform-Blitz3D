; jpackage org.allbinary.graphics.canvas.transition.progress
; jclass ProgressEndListener extends Object
Global ProgressEndListener__sinit% = 0
Global ProgressEndListener__sv_instance% = 0
Function ProgressEndListener__sget_instance%()
    ProgressEndListener__clinit()
    Return ProgressEndListener__sv_instance
    Return 0
End Function
Function ProgressEndListener__sset_instance%(v%)
    ProgressEndListener__clinit()
    ProgressEndListener__sv_instance = v
    Return v
    Return 0
End Function
Function ProgressEndListener__clinit%()
    If (ProgressEndListener__sinit <> 0) Then
        Return 0
    EndIf
    ProgressEndListener__sinit = 1
    Object__clinit()
    ProgressEndListener__sv_instance = ProgressEndListener__new_0()
    Return 0
    Return 0
End Function
Function ProgressEndListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function ProgressEndListener__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ProgressEndListener__initFields(this)
    Return 0
End Function
Function ProgressEndListener__new_0%()
    Local this%
    ProgressEndListener__clinit()
    this = jnew(jcid_ProgressEndListener, jsize_ProgressEndListener)
    ProgressEndListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProgressEndListener__m_onEndEvent_0%(this%)
    Return 0
    Return 0
End Function

