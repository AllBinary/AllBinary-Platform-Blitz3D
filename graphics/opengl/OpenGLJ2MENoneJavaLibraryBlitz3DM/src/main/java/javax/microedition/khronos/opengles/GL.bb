; jpackage javax.microedition.khronos.opengles
; jinterface GL
Global GL__sinit% = 0
Function GL__clinit%()
    If (GL__sinit <> 0) Then
        Return 0
    EndIf
    GL__sinit = 1
    Return 0
    Return 0
End Function

