; jpackage org.allbinary.logic.system.hardware.components.interfaces
; jinterface MonitorInterface
Global MonitorInterface__sinit% = 0
Function MonitorInterface__clinit%()
    If (MonitorInterface__sinit <> 0) Then
        Return 0
    EndIf
    MonitorInterface__sinit = 1
    Return 0
    Return 0
End Function

