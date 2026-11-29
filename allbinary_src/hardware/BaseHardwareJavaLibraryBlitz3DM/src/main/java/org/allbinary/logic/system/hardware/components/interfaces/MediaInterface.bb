; jpackage org.allbinary.logic.system.hardware.components.interfaces
; jinterface MediaInterface
Global MediaInterface__sinit% = 0
Function MediaInterface__clinit%()
    If (MediaInterface__sinit <> 0) Then
        Return 0
    EndIf
    MediaInterface__sinit = 1
    Return 0
    Return 0
End Function

