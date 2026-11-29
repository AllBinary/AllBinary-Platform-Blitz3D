; jpackage org.allbinary.game.combat.damage
; jclass ExplosionResources extends Object
; jfield ExplosionResources EXPLOSION_90_RESOURCE EXPLOSION_60_RESOURCE HALF_EXPLOSION_RESOURCE THIRD_EXPLOSION_RESOURCE
Global ExplosionResources__sinit% = 0
Global ExplosionResources__sv_instance% = 0
Function ExplosionResources__sget_instance%()
    ExplosionResources__clinit()
    Return ExplosionResources__sv_instance
    Return 0
End Function
Function ExplosionResources__sset_instance%(v%)
    ExplosionResources__clinit()
    ExplosionResources__sv_instance = v
    Return v
    Return 0
End Function
Function ExplosionResources__clinit%()
    If (ExplosionResources__sinit <> 0) Then
        Return 0
    EndIf
    ExplosionResources__sinit = 1
    Object__clinit()
    ExplosionResources__sv_instance = ExplosionResources__new_0()
    Return 0
    Return 0
End Function
Function ExplosionResources__initFields%(this%)
    ExplosionResources__uset_EXPLOSION_90_RESOURCE(this, jr_str(jls_f49af1380febf45d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ExplosionResources__uset_EXPLOSION_60_RESOURCE(this, jr_str(jls_c8cee0768f4348bf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ExplosionResources__uset_HALF_EXPLOSION_RESOURCE(this, jr_str(jls_f8cdbae04839ddd9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ExplosionResources__uset_THIRD_EXPLOSION_RESOURCE(this, jr_str(jls_99a4f0d2bbfc77a6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ExplosionResources__s_getInstance_0%()
    ExplosionResources__clinit()
    Return ExplosionResources__sget_instance()
    Return 0
    Return 0
End Function
Function ExplosionResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ExplosionResources__initFields(this)
    Return 0
    Return 0
End Function
Function ExplosionResources__new_0%()
    Local this%
    ExplosionResources__clinit()
    this = jnew(jcid_ExplosionResources, jsize_ExplosionResources)
    ExplosionResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_99a4f0d2bbfc77a6 "/explosion_sprite_15_by_15.png"
; jstr jls_c8cee0768f4348bf "/explosion_sprite_60_by_60.png"
; jstr jls_f49af1380febf45d "/explosion_sprite_90_by_90.png"
; jstr jls_f8cdbae04839ddd9 "/explosion_sprite_30_by_30.png"

