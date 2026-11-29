; jpackage org.allbinary.logic.system.hardware.components.interfaces
; jinterface BridgeInterface
Global BridgeInterface__sinit% = 0
Function BridgeInterface__clinit%()
    If (BridgeInterface__sinit <> 0) Then
        Return 0
    EndIf
    BridgeInterface__sinit = 1
    Return 0
    Return 0
End Function

