; jpackage org.eclipse.swt.widgets
; jclass EclipseDisplay extends Object
Global EclipseDisplay__sinit% = 0
Function EclipseDisplay__clinit%()
    If (EclipseDisplay__sinit <> 0) Then
        Return 0
    EndIf
    EclipseDisplay__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function EclipseDisplay__initFields%(this%)
    Return 0
    Return 0
End Function
Function EclipseDisplay__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return EclipseDisplay__initFields(this)
    Return 0
End Function
Function EclipseDisplay__new_0%()
    Local this%
    EclipseDisplay__clinit()
    this = jnew(jcid_EclipseDisplay, jsize_EclipseDisplay)
    EclipseDisplay__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EclipseDisplay__m_sleep_0%(this%)
    Return 0
    Return 0
End Function

