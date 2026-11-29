; jpackage org.allbinary.input.automation.module.game
; jinterface HitPointGameObjectInterface extends MeteredGameObjectInterface
; jabstract HitPointGameObjectInterface isMoreThan_1
; jabstract HitPointGameObjectInterface isCloseDeath_0
; jabstract HitPointGameObjectInterface isDamaged_0
Global HitPointGameObjectInterface__sinit% = 0
Function HitPointGameObjectInterface__clinit%()
    If (HitPointGameObjectInterface__sinit <> 0) Then
        Return 0
    EndIf
    HitPointGameObjectInterface__sinit = 1
    Return 0
    Return 0
End Function

