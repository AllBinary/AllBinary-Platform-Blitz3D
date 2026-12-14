; jpackage org.allbinary.game.combat.damage
; jclass DamageUtil extends Object
; jfield DamageUtil logUtil COLLIDE
Global DamageUtil__sinit% = 0
Global DamageUtil__sv_instance% = 0
Function DamageUtil__sget_instance%()
    DamageUtil__clinit()
    Return DamageUtil__sv_instance
    Return 0
End Function
Function DamageUtil__sset_instance%(v%)
    DamageUtil__clinit()
    DamageUtil__sv_instance = v
    Return v
    Return 0
End Function
Function DamageUtil__clinit%()
    If (DamageUtil__sinit <> 0) Then
        Return 0
    EndIf
    DamageUtil__sinit = 1
    Object__clinit()
    DamageUtil__sv_instance = DamageUtil__new_0()
    Return 0
    Return 0
End Function
Function DamageUtil__initFields%(this%)
    DamageUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DamageUtil__uset_COLLIDE(this, jr_str(jls_7165153ad99a31a5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DamageUtil__s_getInstance_0%()
    DamageUtil__clinit()
    Return DamageUtil__sget_instance()
    Return 0
    Return 0
End Function
Function DamageUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DamageUtil__initFields(this)
    Return 0
    Return 0
End Function
Function DamageUtil__new_0%()
    Local this%
    DamageUtil__clinit()
    this = jnew(jcid_DamageUtil, jsize_DamageUtil)
    DamageUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DamageUtil__m_process_2__pOO%(this%, p_damageableInterface%, p_damageableInterface2%)
    Local l_damageableInterface%, l_damageableInterface2%
    l_damageableInterface = p_damageableInterface
    l_damageableInterface2 = p_damageableInterface2
    jm_damage_2__hII(l_damageableInterface, jm_getDamage_1__hI(l_damageableInterface2, 0), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DamageUtil__m_debugDamage_2__pOO%(this%, p_collidableInterfaceCompositeInterface1%, p_collidableInterfaceCompositeInterface%)
    Local l_collidableInterfaceCompositeInterface1%, l_collidableInterfaceCompositeInterface%
    Local l_collidableDestroyableDamageableLayer%, l_damage%, l_stringBuffer%
    l_collidableInterfaceCompositeInterface1 = p_collidableInterfaceCompositeInterface1
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    l_collidableDestroyableDamageableLayer = l_collidableInterfaceCompositeInterface
    l_damage = jm_getDamage_1__hI(l_collidableDestroyableDamageableLayer, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_damage > 20000) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_07eca3713497c2ba))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(l_collidableInterfaceCompositeInterface1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_4d124200de69a0ba))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(l_collidableInterfaceCompositeInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_a45ab4969094ea64))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_damage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS__xString_CollidableCompositeLayer_String(DamageUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), l_collidableInterfaceCompositeInterface1, DamageUtil__uget_COLLIDE(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_07eca3713497c2ba "Collision "
; jstr jls_4d124200de69a0ba " with: "
; jstr jls_7165153ad99a31a5 "collide"
; jstr jls_a45ab4969094ea64 " damage: "

