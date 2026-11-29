; jpackage org.allbinary.game.combat.damage
; jinterface DamageableInterface extends NamedInterface
; jabstract DamageableInterface damage_2
; jabstract DamageableInterface getDamage_1
Global DamageableInterface__sinit% = 0
Function DamageableInterface__clinit%()
    If (DamageableInterface__sinit <> 0) Then
        Return 0
    EndIf
    DamageableInterface__sinit = 1
    Return 0
    Return 0
End Function

