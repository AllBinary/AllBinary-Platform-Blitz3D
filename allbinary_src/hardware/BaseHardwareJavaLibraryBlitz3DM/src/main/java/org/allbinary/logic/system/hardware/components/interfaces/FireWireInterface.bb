; jpackage org.allbinary.logic.system.hardware.components.interfaces
; jinterface FireWireInterface
Global FireWireInterface__sinit% = 0
Function FireWireInterface__clinit%()
    If (FireWireInterface__sinit <> 0) Then
        Return 0
    EndIf
    FireWireInterface__sinit = 1
    Return 0
    Return 0
End Function

