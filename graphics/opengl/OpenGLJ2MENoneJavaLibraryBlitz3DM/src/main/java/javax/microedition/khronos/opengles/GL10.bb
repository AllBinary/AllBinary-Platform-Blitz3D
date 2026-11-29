; jpackage javax.microedition.khronos.opengles
; jinterface GL10 extends GL
Global GL10__sinit% = 0
Function GL10__clinit%()
    If (GL10__sinit <> 0) Then
        Return 0
    EndIf
    GL10__sinit = 1
    Return 0
    Return 0
End Function

