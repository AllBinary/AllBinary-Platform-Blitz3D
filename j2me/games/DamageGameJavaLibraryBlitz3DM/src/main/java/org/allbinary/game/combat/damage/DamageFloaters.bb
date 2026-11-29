; jpackage org.allbinary.game.combat.damage
; jclass DamageFloaters extends Paintable
Global DamageFloaters__sinit% = 0
Global DamageFloaters__sv_SINGLETON% = 0
Function DamageFloaters__sget_SINGLETON%()
    DamageFloaters__clinit()
    Return DamageFloaters__sv_SINGLETON
    Return 0
End Function
Function DamageFloaters__sset_SINGLETON%(v%)
    DamageFloaters__clinit()
    DamageFloaters__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function DamageFloaters__clinit%()
    If (DamageFloaters__sinit <> 0) Then
        Return 0
    EndIf
    DamageFloaters__sinit = 1
    Paintable__clinit()
    DamageFloaters__sv_SINGLETON = DamageFloaters__new_0()
    Return 0
    Return 0
End Function
Function DamageFloaters__initFields%(this%)
    Return 0
    Return 0
End Function
Function DamageFloaters__init_0%(this%)
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DamageFloaters__initFields(this)
    Return 0
End Function
Function DamageFloaters__new_0%()
    Local this%
    DamageFloaters__clinit()
    this = jnew(jcid_DamageFloaters, jsize_DamageFloaters)
    DamageFloaters__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DamageFloaters__s_getInstance_0%()
    DamageFloaters__clinit()
    Return DamageFloaters__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function DamageFloaters__m_add_1__pI%(this%, p_damage%)
    Local l_damage%
    l_damage = p_damage
    Return 0
    Return 0
End Function

