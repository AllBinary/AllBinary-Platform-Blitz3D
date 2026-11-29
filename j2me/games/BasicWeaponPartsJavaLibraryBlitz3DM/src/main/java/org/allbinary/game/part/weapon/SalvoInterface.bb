; jpackage org.allbinary.game.part.weapon
; jinterface SalvoInterface
; jabstract SalvoInterface process_3
; jabstract SalvoInterface processScore_5
Global SalvoInterface__sinit% = 0
Function SalvoInterface__clinit%()
    If (SalvoInterface__sinit <> 0) Then
        Return 0
    EndIf
    SalvoInterface__sinit = 1
    Return 0
    Return 0
End Function

