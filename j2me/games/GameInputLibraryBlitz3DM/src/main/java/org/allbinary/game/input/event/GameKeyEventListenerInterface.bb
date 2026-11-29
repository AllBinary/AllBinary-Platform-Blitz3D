; jpackage org.allbinary.game.input.event
; jinterface GameKeyEventListenerInterface extends DownGameKeyEventListenerInterface UpGameKeyEventListenerInterface PressGameKeyEventListenerInterface
Global GameKeyEventListenerInterface__sinit% = 0
Function GameKeyEventListenerInterface__clinit%()
    If (GameKeyEventListenerInterface__sinit <> 0) Then
        Return 0
    EndIf
    GameKeyEventListenerInterface__sinit = 1
    Return 0
    Return 0
End Function

