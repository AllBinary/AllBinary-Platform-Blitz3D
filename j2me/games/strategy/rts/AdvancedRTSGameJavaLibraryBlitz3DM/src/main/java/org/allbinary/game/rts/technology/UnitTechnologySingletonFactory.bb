; jpackage org.allbinary.game.rts.technology
; jclass UnitTechnologySingletonFactory extends Object
; jfield UnitTechnologySingletonFactory damage health reload repair speed
Global UnitTechnologySingletonFactory__sinit% = 0
Global UnitTechnologySingletonFactory__sv_instance% = 0
Function UnitTechnologySingletonFactory__sget_instance%()
    UnitTechnologySingletonFactory__clinit()
    Return UnitTechnologySingletonFactory__sv_instance
    Return 0
End Function
Function UnitTechnologySingletonFactory__sset_instance%(v%)
    UnitTechnologySingletonFactory__clinit()
    UnitTechnologySingletonFactory__sv_instance = v
    Return v
    Return 0
End Function
Function UnitTechnologySingletonFactory__clinit%()
    If (UnitTechnologySingletonFactory__sinit <> 0) Then
        Return 0
    EndIf
    UnitTechnologySingletonFactory__sinit = 1
    Object__clinit()
    UnitTechnologySingletonFactory__sv_instance = UnitTechnologySingletonFactory__new_0()
    Return 0
    Return 0
End Function
Function UnitTechnologySingletonFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function UnitTechnologySingletonFactory__s_getInstance_0%()
    UnitTechnologySingletonFactory__clinit()
    Return UnitTechnologySingletonFactory__sget_instance()
    Return 0
    Return 0
End Function
Function UnitTechnologySingletonFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitTechnologySingletonFactory__initFields(this)
    Return 0
    Return 0
End Function
Function UnitTechnologySingletonFactory__new_0%()
    Local this%
    UnitTechnologySingletonFactory__clinit()
    this = jnew(jcid_UnitTechnologySingletonFactory, jsize_UnitTechnologySingletonFactory)
    UnitTechnologySingletonFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UnitTechnologySingletonFactory__m_init_0%(this%)
    jm_setDamage_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHealth_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setReload_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRepair_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSpeed_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitTechnologySingletonFactory__m_getDamage_0%(this%)
    Return UnitTechnologySingletonFactory__uget_damage(this)
    Return 0
    Return 0
End Function
Function UnitTechnologySingletonFactory__m_setDamage_1__pI%(this%, p_damage%)
    Local l_damage%
    l_damage = p_damage
    UnitTechnologySingletonFactory__uset_damage(this, l_damage)
    Return 0
    Return 0
End Function
Function UnitTechnologySingletonFactory__m_getHealth_0%(this%)
    Return UnitTechnologySingletonFactory__uget_health(this)
    Return 0
    Return 0
End Function
Function UnitTechnologySingletonFactory__m_setHealth_1__pI%(this%, p_health%)
    Local l_health%
    l_health = p_health
    UnitTechnologySingletonFactory__uset_health(this, l_health)
    Return 0
    Return 0
End Function
Function UnitTechnologySingletonFactory__m_getReload_0%(this%)
    Return UnitTechnologySingletonFactory__uget_reload(this)
    Return 0
    Return 0
End Function
Function UnitTechnologySingletonFactory__m_setReload_1__pI%(this%, p_reload%)
    Local l_reload%
    l_reload = p_reload
    UnitTechnologySingletonFactory__uset_reload(this, l_reload)
    Return 0
    Return 0
End Function
Function UnitTechnologySingletonFactory__m_getRepair_0%(this%)
    Return UnitTechnologySingletonFactory__uget_repair(this)
    Return 0
    Return 0
End Function
Function UnitTechnologySingletonFactory__m_setRepair_1__pI%(this%, p_repair%)
    Local l_repair%
    l_repair = p_repair
    UnitTechnologySingletonFactory__uset_repair(this, l_repair)
    Return 0
    Return 0
End Function
Function UnitTechnologySingletonFactory__m_getSpeed_0%(this%)
    Return UnitTechnologySingletonFactory__uget_speed(this)
    Return 0
    Return 0
End Function
Function UnitTechnologySingletonFactory__m_setSpeed_1__pI%(this%, p_speed%)
    Local l_speed%
    l_speed = p_speed
    UnitTechnologySingletonFactory__uset_speed(this, l_speed)
    Return 0
    Return 0
End Function

