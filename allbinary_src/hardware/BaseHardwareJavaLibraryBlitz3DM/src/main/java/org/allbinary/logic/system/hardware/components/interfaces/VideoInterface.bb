; jpackage org.allbinary.logic.system.hardware.components.interfaces
; jinterface VideoInterface
Global VideoInterface__sinit% = 0
Function VideoInterface__clinit%()
    If (VideoInterface__sinit <> 0) Then
        Return 0
    EndIf
    VideoInterface__sinit = 1
    Return 0
    Return 0
End Function

