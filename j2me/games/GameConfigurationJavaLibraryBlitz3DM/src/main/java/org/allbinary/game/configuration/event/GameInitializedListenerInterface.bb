; jpackage org.allbinary.game.configuration.event
; jinterface GameInitializedListenerInterface extends EventListenerInterface
; jabstract GameInitializedListenerInterface onGameInitialized_1
Global GameInitializedListenerInterface__sinit% = 0
Function GameInitializedListenerInterface__clinit%()
    If (GameInitializedListenerInterface__sinit <> 0) Then
        Return 0
    EndIf
    GameInitializedListenerInterface__sinit = 1
    Return 0
    Return 0
End Function

