; jpackage org.allbinary.device
; jinterface GraphicsInterface
; jabstract GraphicsInterface setFontDebug_2
Global GraphicsInterface__sinit% = 0
Function GraphicsInterface__clinit%()
    If (GraphicsInterface__sinit <> 0) Then
        Return 0
    EndIf
    GraphicsInterface__sinit = 1
    Return 0
    Return 0
End Function

