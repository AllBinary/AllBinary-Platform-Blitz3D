; jpackage org.allbinary.logic.system.os
; jinterface OperatingSystemInterface
; jabstract OperatingSystemInterface getName_0
; jabstract OperatingSystemInterface getVersion_0
; jabstract OperatingSystemInterface getArch_0
; jabstract OperatingSystemInterface getCharacterSet_0
; jabstract OperatingSystemInterface isOverScan_0
; jabstract OperatingSystemInterface getOverScanXPercent_0
; jabstract OperatingSystemInterface getOverScanYPercent_0
; jabstract OperatingSystemInterface isScalable_0
; jabstract OperatingSystemInterface isAutoHide_0
; jabstract OperatingSystemInterface toString_0
Global OperatingSystemInterface__sinit% = 0
Function OperatingSystemInterface__clinit%()
    If (OperatingSystemInterface__sinit <> 0) Then
        Return 0
    EndIf
    OperatingSystemInterface__sinit = 1
    Return 0
    Return 0
End Function

