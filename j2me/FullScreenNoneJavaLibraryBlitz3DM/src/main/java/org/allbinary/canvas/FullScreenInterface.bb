; jpackage org.allbinary.canvas
; jinterface FullScreenInterface
Global FullScreenInterface__sinit% = 0
Function FullScreenInterface__clinit%()
    If (FullScreenInterface__sinit <> 0) Then
        Return 0
    EndIf
    FullScreenInterface__sinit = 1
    Return 0
    Return 0
End Function

