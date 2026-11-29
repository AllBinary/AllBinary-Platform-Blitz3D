; jpackage org.allbinary.logic.system.hardware.components.interfaces
; jinterface CpuInterface
; jabstract CpuInterface getProcessor_0
; jabstract CpuInterface getVendorId_0
; jabstract CpuInterface getCpuFamily_0
; jabstract CpuInterface getModel_0
; jabstract CpuInterface getModelName_0
; jabstract CpuInterface getStepping_0
; jabstract CpuInterface getCpuSpeed_0
; jabstract CpuInterface getCacheSize_0
; jabstract CpuInterface compareTo_1
Global CpuInterface__sinit% = 0
Function CpuInterface__clinit%()
    If (CpuInterface__sinit <> 0) Then
        Return 0
    EndIf
    CpuInterface__sinit = 1
    Return 0
    Return 0
End Function

