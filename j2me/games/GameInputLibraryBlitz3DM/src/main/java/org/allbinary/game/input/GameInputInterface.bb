; jpackage org.allbinary.game.input
; jinterface GameInputInterface extends NamedInterface
; jabstract GameInputInterface processInput_1
; jabstract GameInputInterface initInputProcessors_0
Global GameInputInterface__sinit% = 0
Function GameInputInterface__clinit%()
    If (GameInputInterface__sinit <> 0) Then
        Return 0
    EndIf
    GameInputInterface__sinit = 1
    Return 0
    Return 0
End Function

