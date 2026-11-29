; jpackage org.allbinary.game.ag.life
; jinterface LifeInterface
; jabstract LifeInterface get_0
; jabstract LifeInterface set_1
; jabstract LifeInterface reset_0
; jabstract LifeInterface add_1
; jabstract LifeInterface deaths_1
; jabstract LifeInterface getMaxlives_0
; jabstract LifeInterface isAlive_0
Global LifeInterface__sinit% = 0
Function LifeInterface__clinit%()
    If (LifeInterface__sinit <> 0) Then
        Return 0
    EndIf
    LifeInterface__sinit = 1
    Return 0
    Return 0
End Function

