; jpackage org.allbinary.game.midlet
; jinterface DemoGameMidletEventListener extends EventListenerInterface
; jabstract DemoGameMidletEventListener onDemoStart_0
; jabstract DemoGameMidletEventListener onGameStart_0
; jabstract DemoGameMidletEventListener onDemoGameMidletEvent_1
Global DemoGameMidletEventListener__sinit% = 0
Function DemoGameMidletEventListener__clinit%()
    If (DemoGameMidletEventListener__sinit <> 0) Then
        Return 0
    EndIf
    DemoGameMidletEventListener__sinit = 1
    Return 0
    Return 0
End Function

