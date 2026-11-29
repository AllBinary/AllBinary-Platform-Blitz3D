; jpackage org.allbinary.game
; jinterface IntermissionInterface
; jabstract IntermissionInterface getTimeDelayHelper_0
; jabstract IntermissionInterface isEnabled_0
; jabstract IntermissionInterface setEnabled_1
; jabstract IntermissionInterface setListener_1
Global IntermissionInterface__sinit% = 0
Function IntermissionInterface__clinit%()
    If (IntermissionInterface__sinit <> 0) Then
        Return 0
    EndIf
    IntermissionInterface__sinit = 1
    Return 0
    Return 0
End Function

