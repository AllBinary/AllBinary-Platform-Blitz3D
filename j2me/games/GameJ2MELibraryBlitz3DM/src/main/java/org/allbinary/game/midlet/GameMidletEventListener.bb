; jpackage org.allbinary.game.midlet
; jinterface GameMidletEventListener extends EventListenerInterface
; jabstract GameMidletEventListener onGameEnd_1
Global GameMidletEventListener__sinit% = 0
Function GameMidletEventListener__clinit%()
    If (GameMidletEventListener__sinit <> 0) Then
        Return 0
    EndIf
    GameMidletEventListener__sinit = 1
    Return 0
    Return 0
End Function

