; jpackage org.allbinary.graphics.displayable
; jinterface StateControlledInterface
; jabstract StateControlledInterface setState_1
Global StateControlledInterface__sinit% = 0
Function StateControlledInterface__clinit%()
    If (StateControlledInterface__sinit <> 0) Then
        Return 0
    EndIf
    StateControlledInterface__sinit = 1
    Return 0
    Return 0
End Function

