; jpackage org.allbinary.graphics
; jinterface ScreenListenerInterface
; jabstract ScreenListenerInterface onFullScreen_1
; jabstract ScreenListenerInterface onFullScreenDisplay_0
Global ScreenListenerInterface__sinit% = 0
Function ScreenListenerInterface__clinit%()
    If (ScreenListenerInterface__sinit <> 0) Then
        Return 0
    EndIf
    ScreenListenerInterface__sinit = 1
    Return 0
    Return 0
End Function

