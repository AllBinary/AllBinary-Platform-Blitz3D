; jpackage org.allbinary.debug
; jinterface DebugInterface
; jabstract DebugInterface start_0
; jabstract DebugInterface stop_0
; jabstract DebugInterface getStartTime_0
; jabstract DebugInterface getMaxTime_0
; jabstract DebugInterface isRunning_0
Global DebugInterface__sinit% = 0
Function DebugInterface__clinit%()
    If (DebugInterface__sinit <> 0) Then
        Return 0
    EndIf
    DebugInterface__sinit = 1
    Return 0
    Return 0
End Function

