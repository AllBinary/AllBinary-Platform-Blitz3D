; jpackage org.allbinary.logic.system.hardware.components.interfaces
; jinterface EthernetInterface
Global EthernetInterface__sinit% = 0
Function EthernetInterface__clinit%()
    If (EthernetInterface__sinit <> 0) Then
        Return 0
    EndIf
    EthernetInterface__sinit = 1
    Return 0
    Return 0
End Function

