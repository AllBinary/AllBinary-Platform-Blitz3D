; jpackage org.allbinary.animation.compound
; jinterface CompoundAnimationInterface extends AnimationInterface
; jabstract CompoundAnimationInterface nextAnimation_0
; jabstract CompoundAnimationInterface previousAnimation_0
; jabstract CompoundAnimationInterface setAnimation_1
; jabstract CompoundAnimationInterface getCurrentAnimation_0
Global CompoundAnimationInterface__sinit% = 0
Function CompoundAnimationInterface__clinit%()
    If (CompoundAnimationInterface__sinit <> 0) Then
        Return 0
    EndIf
    CompoundAnimationInterface__sinit = 1
    Return 0
    Return 0
End Function

