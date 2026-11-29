; jpackage org.allbinary.init
; jinterface UpdateInterface
; jabstract UpdateInterface update_0
Global UpdateInterface__sinit% = 0
Function UpdateInterface__clinit%()
    If (UpdateInterface__sinit <> 0) Then
        Return 0
    EndIf
    UpdateInterface__sinit = 1
    Return 0
    Return 0
End Function

