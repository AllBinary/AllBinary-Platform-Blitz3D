; jpackage org.allbinary.logic.system.hardware.components.interfaces
; jinterface UsbInterface
Global UsbInterface__sinit% = 0
Function UsbInterface__clinit%()
    If (UsbInterface__sinit <> 0) Then
        Return 0
    EndIf
    UsbInterface__sinit = 1
    Return 0
    Return 0
End Function

