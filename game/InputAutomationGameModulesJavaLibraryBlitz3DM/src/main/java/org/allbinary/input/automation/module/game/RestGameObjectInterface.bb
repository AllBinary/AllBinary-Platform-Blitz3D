; jpackage org.allbinary.input.automation.module.game
; jinterface RestGameObjectInterface
; jabstract RestGameObjectInterface isRestNeeded_0
; jabstract RestGameObjectInterface isAGoodTimeToRest_0
Global RestGameObjectInterface__sinit% = 0
Function RestGameObjectInterface__clinit%()
    If (RestGameObjectInterface__sinit <> 0) Then
        Return 0
    EndIf
    RestGameObjectInterface__sinit = 1
    Return 0
    Return 0
End Function

