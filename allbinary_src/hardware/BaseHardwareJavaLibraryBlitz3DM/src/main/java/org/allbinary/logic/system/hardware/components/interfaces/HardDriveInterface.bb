; jpackage org.allbinary.logic.system.hardware.components.interfaces
; jinterface HardDriveInterface
Global HardDriveInterface__sinit% = 0
Function HardDriveInterface__clinit%()
    If (HardDriveInterface__sinit <> 0) Then
        Return 0
    EndIf
    HardDriveInterface__sinit = 1
    Return 0
    Return 0
End Function

