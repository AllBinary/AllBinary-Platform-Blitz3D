; jpackage org.allbinary.game.combat
; jclass CombatBaseBehavior extends Object
; jfield CombatBaseBehavior damageableBaseBehavior destroyableBaseBehavior readyForExplosion
Global CombatBaseBehavior__sinit% = 0
Global CombatBaseBehavior__sv_NULL_COMBAT_BEHAVIOR% = 0
Function CombatBaseBehavior__sget_NULL_COMBAT_BEHAVIOR%()
    CombatBaseBehavior__clinit()
    Return CombatBaseBehavior__sv_NULL_COMBAT_BEHAVIOR
    Return 0
End Function
Function CombatBaseBehavior__sset_NULL_COMBAT_BEHAVIOR%(v%)
    CombatBaseBehavior__clinit()
    CombatBaseBehavior__sv_NULL_COMBAT_BEHAVIOR = v
    Return v
    Return 0
End Function
Function CombatBaseBehavior__clinit%()
    If (CombatBaseBehavior__sinit <> 0) Then
        Return 0
    EndIf
    CombatBaseBehavior__sinit = 1
    Object__clinit()
    CombatBaseBehavior__sv_NULL_COMBAT_BEHAVIOR = CombatBaseBehavior__new_2(DamageableBaseBehavior__s_getInstance_0(), DestroyableBaseBehavior__s_getInstance_0())
    Return 0
    Return 0
End Function
Function CombatBaseBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function CombatBaseBehavior__init_2%(this%, p_damageableBaseBehavior%, p_destroyableBaseBehavior%)
    Local l_damageableBaseBehavior%, l_destroyableBaseBehavior%
    l_damageableBaseBehavior = p_damageableBaseBehavior
    l_destroyableBaseBehavior = p_destroyableBaseBehavior
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CombatBaseBehavior__initFields(this)
    CombatBaseBehavior__uset_damageableBaseBehavior(this, l_damageableBaseBehavior)
    CombatBaseBehavior__uset_destroyableBaseBehavior(this, l_destroyableBaseBehavior)
    Return 0
    Return 0
End Function
Function CombatBaseBehavior__new_2%(p_damageableBaseBehavior%, p_destroyableBaseBehavior%)
    Local this%
    CombatBaseBehavior__clinit()
    this = jnew(jcid_CombatBaseBehavior, jsize_CombatBaseBehavior)
    CombatBaseBehavior__init_2(this, p_damageableBaseBehavior, p_destroyableBaseBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CombatBaseBehavior__m_getDamageableBaseBehavior_0%(this%)
    Return CombatBaseBehavior__uget_damageableBaseBehavior(this)
    Return 0
    Return 0
End Function
Function CombatBaseBehavior__m_getDestroyableBaseBehavior_0%(this%)
    Return CombatBaseBehavior__uget_destroyableBaseBehavior(this)
    Return 0
    Return 0
End Function
Function CombatBaseBehavior__m_isReadyForExplosion_0%(this%)
    Return CombatBaseBehavior__uget_readyForExplosion(this)
    Return 0
    Return 0
End Function
Function CombatBaseBehavior__m_setReadyForExplosion_1__pZ%(this%, p_readyForExplosion%)
    Local l_readyForExplosion%
    l_readyForExplosion = p_readyForExplosion
    CombatBaseBehavior__uset_readyForExplosion(this, l_readyForExplosion)
    Return 0
    Return 0
End Function

