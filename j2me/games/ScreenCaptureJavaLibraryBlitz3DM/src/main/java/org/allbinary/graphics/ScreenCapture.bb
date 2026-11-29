; jpackage org.allbinary.graphics
; jclass ScreenCapture extends Object
Global ScreenCapture__sinit% = 0
Function ScreenCapture__clinit%()
    If (ScreenCapture__sinit <> 0) Then
        Return 0
    EndIf
    ScreenCapture__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ScreenCapture__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScreenCapture__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ScreenCapture__initFields(this)
    Return 0
End Function
Function ScreenCapture__new_0%()
    Local this%
    ScreenCapture__clinit()
    this = jnew(jcid_ScreenCapture, jsize_ScreenCapture)
    ScreenCapture__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScreenCapture__m_saveFrame_0%(this%)
    Return 0
    Return 0
End Function
Function ScreenCapture__m_startRecording_0%(this%)
    Return 0
    Return 0
End Function
Function ScreenCapture__m_endRecording_0%(this%)
    Return 0
    Return 0
End Function

