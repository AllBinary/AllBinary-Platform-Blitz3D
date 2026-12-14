; jpackage org.allbinary.game.layer
; jclass Aggression extends Object
; jfield Aggression ram projectile drops
Global Aggression__sinit% = 0
Function Aggression__clinit%()
    If (Aggression__sinit <> 0) Then
        Return 0
    EndIf
    Aggression__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Aggression__initFields%(this%)
    Aggression__uset_ram(this, jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Aggression__uset_projectile(this, jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Aggression__uset_drops(this, jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Aggression__init_3%(this%, p_ram%, p_projectile%, p_drops%)
    Local l_ram%, l_projectile%, l_drops%
    l_ram = p_ram
    l_projectile = p_projectile
    l_drops = p_drops
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Aggression__initFields(this)
    jm_setRam_1__hO__xInteger(this, l_ram)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setProjectile_1__hO__xInteger(this, l_projectile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDrops_1__hO__xInteger(this, l_drops)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Aggression__new_3%(p_ram%, p_projectile%, p_drops%)
    Local this%
    Aggression__clinit()
    this = jnew(jcid_Aggression, jsize_Aggression)
    Aggression__init_3(this, p_ram, p_projectile, p_drops)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Aggression__m_getRam_0%(this%)
    Return Aggression__uget_ram(this)
    Return 0
    Return 0
End Function
Function Aggression__m_setRam_1__pO%(this%, p_ram%)
    Local l_ram%
    l_ram = p_ram
    Aggression__uset_ram(this, l_ram)
    Return 0
    Return 0
End Function
Function Aggression__m_getProjectile_0%(this%)
    Return Aggression__uget_projectile(this)
    Return 0
    Return 0
End Function
Function Aggression__m_setProjectile_1__pO%(this%, p_projectile%)
    Local l_projectile%
    l_projectile = p_projectile
    Aggression__uset_projectile(this, l_projectile)
    Return 0
    Return 0
End Function
Function Aggression__m_getDrops_0%(this%)
    Return Aggression__uget_drops(this)
    Return 0
    Return 0
End Function
Function Aggression__m_setDrops_1__pO%(this%, p_drops%)
    Local l_drops%
    l_drops = p_drops
    Aggression__uset_drops(this, l_drops)
    Return 0
    Return 0
End Function

