; jpackage org.allbinary.logic.system.security.licensing
; jinterface LockedUtilInterface
; jabstract LockedUtilInterface isLocked_0
; jabstract LockedUtilInterface isLockedFeature_1
Global LockedUtilInterface__sinit% = 0
Function LockedUtilInterface__clinit%()
    If (LockedUtilInterface__sinit <> 0) Then
        Return 0
    EndIf
    LockedUtilInterface__sinit = 1
    Return 0
    Return 0
End Function

