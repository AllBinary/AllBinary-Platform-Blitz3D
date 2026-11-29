; jpackage org.allbinary.animation
; jinterface RotationAnimationInterface extends IndexedAnimationInterface DirectionalInterface
; jabstract RotationAnimationInterface getAngleInfoP_0
; jabstract RotationAnimationInterface nextRotation_0
; jabstract RotationAnimationInterface previousRotation_0
Global RotationAnimationInterface__sinit% = 0
Function RotationAnimationInterface__clinit%()
    If (RotationAnimationInterface__sinit <> 0) Then
        Return 0
    EndIf
    RotationAnimationInterface__sinit = 1
    Return 0
    Return 0
End Function

