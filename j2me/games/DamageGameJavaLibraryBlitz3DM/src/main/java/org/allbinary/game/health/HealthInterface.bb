; jpackage org.allbinary.game.health
; jinterface HealthInterface
; jabstract HealthInterface isAlive_0
; jabstract HealthInterface damage_1
; jabstract HealthInterface heal_1
; jabstract HealthInterface healMax_0
; jabstract HealthInterface getMaxHealth_0
; jabstract HealthInterface setMaxHealth_1
; jabstract HealthInterface getHealth_0
; jabstract HealthInterface addListener_1
Global HealthInterface__sinit% = 0
Function HealthInterface__clinit%()
    If (HealthInterface__sinit <> 0) Then
        Return 0
    EndIf
    HealthInterface__sinit = 1
    Return 0
    Return 0
End Function

