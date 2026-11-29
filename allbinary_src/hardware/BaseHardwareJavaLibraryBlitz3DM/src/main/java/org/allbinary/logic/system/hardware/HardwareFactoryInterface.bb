; jpackage org.allbinary.logic.system.hardware
; jinterface HardwareFactoryInterface
Global HardwareFactoryInterface__sinit% = 0
Function HardwareFactoryInterface__clinit%()
    If (HardwareFactoryInterface__sinit <> 0) Then
        Return 0
    EndIf
    HardwareFactoryInterface__sinit = 1
    Return 0
    Return 0
End Function

