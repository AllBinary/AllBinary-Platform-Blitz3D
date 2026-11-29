; jpackage org.allbinary.game.input
; jinterface GameInputProcessorInterface
; jabstract GameInputProcessorInterface onInput_1
Global GameInputProcessorInterface__sinit% = 0
Function GameInputProcessorInterface__clinit%()
    If (GameInputProcessorInterface__sinit <> 0) Then
        Return 0
    EndIf
    GameInputProcessorInterface__sinit = 1
    Return 0
    Return 0
End Function

