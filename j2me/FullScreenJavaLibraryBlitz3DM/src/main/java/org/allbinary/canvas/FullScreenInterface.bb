; jpackage org.allbinary.canvas
; jinterface FullScreenInterface
; jabstract FullScreenInterface isFullScreenMode_0
; jabstract FullScreenInterface setFullScreenMode_1
; jabstract FullScreenInterface stopWaiting_0
; jabstract FullScreenInterface waitOnNotify_1
Global FullScreenInterface__sinit% = 0
Function FullScreenInterface__clinit%()
    If (FullScreenInterface__sinit <> 0) Then
        Return 0
    EndIf
    FullScreenInterface__sinit = 1
    Return 0
    Return 0
End Function

