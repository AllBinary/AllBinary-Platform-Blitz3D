; jpackage org.allbinary.game.combat.weapon
; jclass SimpleWeaponProperties extends Object
; jfield SimpleWeaponProperties damage dissipation range
Global SimpleWeaponProperties__sinit% = 0
Function SimpleWeaponProperties__clinit%()
    If (SimpleWeaponProperties__sinit <> 0) Then
        Return 0
    EndIf
    SimpleWeaponProperties__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SimpleWeaponProperties__initFields%(this%)
    Return 0
    Return 0
End Function
Function SimpleWeaponProperties__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SimpleWeaponProperties__initFields(this)
    Return 0
End Function
Function SimpleWeaponProperties__new_0%()
    Local this%
    SimpleWeaponProperties__clinit()
    this = jnew(jcid_SimpleWeaponProperties, jsize_SimpleWeaponProperties)
    SimpleWeaponProperties__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimpleWeaponProperties__m_set_1__pO%(this%, p_simpleWeaponProperties%)
    Local l_simpleWeaponProperties%
    l_simpleWeaponProperties = p_simpleWeaponProperties
    jm_setDamage_1__hI(this, jm_getDamage_0(l_simpleWeaponProperties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDissipation_1__hI(this, jm_getDissipation_0(l_simpleWeaponProperties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRange_1__hI(this, jm_getRange_0(l_simpleWeaponProperties))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SimpleWeaponProperties__m_setDamage_1__pI%(this%, p_damage%)
    Local l_damage%
    l_damage = p_damage
    SimpleWeaponProperties__uset_damage(this, l_damage)
    Return 0
    Return 0
End Function
Function SimpleWeaponProperties__m_getDamage_0%(this%)
    Return SimpleWeaponProperties__uget_damage(this)
    Return 0
    Return 0
End Function
Function SimpleWeaponProperties__m_setDissipation_1__pI%(this%, p_dissipation%)
    Local l_dissipation%
    l_dissipation = p_dissipation
    SimpleWeaponProperties__uset_dissipation(this, l_dissipation)
    Return 0
    Return 0
End Function
Function SimpleWeaponProperties__m_getDissipation_0%(this%)
    Return SimpleWeaponProperties__uget_dissipation(this)
    Return 0
    Return 0
End Function
Function SimpleWeaponProperties__m_getRange_0%(this%)
    Return SimpleWeaponProperties__uget_range(this)
    Return 0
    Return 0
End Function
Function SimpleWeaponProperties__m_setRange_1__pI%(this%, p_range%)
    Local l_range%
    l_range = p_range
    SimpleWeaponProperties__uset_range(this, l_range)
    Return 0
    Return 0
End Function

