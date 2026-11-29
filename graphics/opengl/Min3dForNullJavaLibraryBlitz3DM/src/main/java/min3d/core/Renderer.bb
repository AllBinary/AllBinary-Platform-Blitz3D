; jpackage min3d.core
; jinterface Renderer
; jabstract Renderer onSurfaceCreated_2
; jabstract Renderer onSurfaceChanged_3
; jabstract Renderer onDrawFrame_1
Global Renderer__sinit% = 0
Function Renderer__clinit%()
    If (Renderer__sinit <> 0) Then
        Return 0
    EndIf
    Renderer__sinit = 1
    Return 0
    Return 0
End Function

