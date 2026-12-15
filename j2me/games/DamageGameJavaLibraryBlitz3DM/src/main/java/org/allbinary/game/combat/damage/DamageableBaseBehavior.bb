; jpackage org.allbinary.game.combat.damage
; jclass DamageableBaseBehavior extends Object implements DamageableInterface
Global DamageableBaseBehavior__sinit% = 0
Global DamageableBaseBehavior__sv_instance% = 0
Function DamageableBaseBehavior__sget_instance%()
    DamageableBaseBehavior__clinit()
    Return DamageableBaseBehavior__sv_instance
    Return 0
End Function
Function DamageableBaseBehavior__sset_instance%(v%)
    DamageableBaseBehavior__clinit()
    DamageableBaseBehavior__sv_instance = v
    Return v
    Return 0
End Function
Function DamageableBaseBehavior__clinit%()
    If (DamageableBaseBehavior__sinit <> 0) Then
        Return 0
    EndIf
    DamageableBaseBehavior__sinit = 1
    Object__clinit()
    DamageableBaseBehavior__sv_instance = DamageableBaseBehavior__new_0()
    Return 0
    Return 0
End Function
Function DamageableBaseBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function DamageableBaseBehavior__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DamageableBaseBehavior__initFields(this)
    Return 0
End Function
Function DamageableBaseBehavior__new_0%()
    Local this%
    DamageableBaseBehavior__clinit()
    this = jnew(jcid_DamageableBaseBehavior, jsize_DamageableBaseBehavior)
    DamageableBaseBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DamageableBaseBehavior__s_getInstance_0%()
    DamageableBaseBehavior__clinit()
    Return DamageableBaseBehavior__sget_instance()
    Return 0
    Return 0
End Function
Function DamageableBaseBehavior__m_getName_0%(this%)
    Return jm_getName_0(jr_classOfObject(this))
    Return 0
    Return 0
End Function
Function DamageableBaseBehavior__m_damage_2__pII%(this%, p_damage%, p_damageType%)
    Local l_damage%, l_damageType%
    l_damage = p_damage
    l_damageType = p_damageType
    Return 0
    Return 0
End Function
Function DamageableBaseBehavior__m_getDamage_1__pI%(this%, p_damageType%)
    Local l_damageType%
    l_damageType = p_damageType
    Return 6000
    Return 0
    Return 0
End Function

