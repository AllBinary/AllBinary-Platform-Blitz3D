; jpackage org.allbinary.direction
; jinterface DirectionalInterface
; jabstract DirectionalInterface setFrameByDirection_1
; jabstract DirectionalInterface setFrameToAngle_1
; jabstract DirectionalInterface adjustFrameToAngle_1
; jabstract DirectionalInterface adjustFrame_1
Global DirectionalInterface__sinit% = 0
Function DirectionalInterface__clinit%()
    If (DirectionalInterface__sinit <> 0) Then
        Return 0
    EndIf
    DirectionalInterface__sinit = 1
    Return 0
    Return 0
End Function

