; jpackage org.allbinary.input.automation.module.game
; jinterface MeteredGameObjectInterface
; jabstract MeteredGameObjectInterface getRatios_0
; jabstract MeteredGameObjectInterface isGood_0
; jabstract MeteredGameObjectInterface isDropping_0
Global MeteredGameObjectInterface__sinit% = 0
Function MeteredGameObjectInterface__clinit%()
    If (MeteredGameObjectInterface__sinit <> 0) Then
        Return 0
    EndIf
    MeteredGameObjectInterface__sinit = 1
    Return 0
    Return 0
End Function

