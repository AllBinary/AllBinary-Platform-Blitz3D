; jpackage org.allbinary.game.health
; jclass Health extends Object implements HealthInterface
; jfield Health health maxHealth healthListenerInterface
Global Health__sinit% = 0
Global Health__sv_NULL_HEALTH% = 0
Function Health__sget_NULL_HEALTH%()
    Health__clinit()
    Return Health__sv_NULL_HEALTH
    Return 0
End Function
Function Health__sset_NULL_HEALTH%(v%)
    Health__clinit()
    Health__sv_NULL_HEALTH = v
    Return v
    Return 0
End Function
Global Health__sv_NAME% = 0
Function Health__sget_NAME%()
    Health__clinit()
    Return Health__sv_NAME
    Return 0
End Function
Function Health__sset_NAME%(v%)
    Health__clinit()
    Health__sv_NAME = v
    Return v
    Return 0
End Function
Global Health__sv_HEALTH_LABEL% = 0
Function Health__sget_HEALTH_LABEL%()
    Health__clinit()
    Return Health__sv_HEALTH_LABEL
    Return 0
End Function
Function Health__sset_HEALTH_LABEL%(v%)
    Health__clinit()
    Health__sv_HEALTH_LABEL = v
    Return v
    Return 0
End Function
Global Health__sv_MAX_HEALTH_LABEL% = 0
Function Health__sget_MAX_HEALTH_LABEL%()
    Health__clinit()
    Return Health__sv_MAX_HEALTH_LABEL
    Return 0
End Function
Function Health__sset_MAX_HEALTH_LABEL%(v%)
    Health__clinit()
    Health__sv_MAX_HEALTH_LABEL = v
    Return v
    Return 0
End Function
Function Health__clinit%()
    If (Health__sinit <> 0) Then
        Return 0
    EndIf
    Health__sinit = 1
    Object__clinit()
    Health__sv_NULL_HEALTH = Health__new_1(0)
    Health__sv_NAME = jr_str(jls_d0b62a5c0b4b1be5)
    Health__sv_HEALTH_LABEL = jr_str(jls_85ea6c85c4f75ea9)
    Health__sv_MAX_HEALTH_LABEL = jr_str(jls_2a9ad37cf738642d)
    Return 0
    Return 0
End Function
Function Health__initFields%(this%)
    Health__uset_healthListenerInterface(this, NullHealthListener__sget_NULL_HEALTH_LISTENER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Health__init_1%(this%, p_maxHealth%)
    Local l_maxHealth%
    l_maxHealth = p_maxHealth
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Health__initFields(this)
    jm_setMaxHealth_1__hI(this, l_maxHealth)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHealth_1__hI(this, l_maxHealth)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Health__new_1%(p_maxHealth%)
    Local this%
    Health__clinit()
    this = jnew(jcid_Health, jsize_Health)
    Health__init_1(this, p_maxHealth)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Health__m_heal_1__pI%(this%, p_ahealth%)
    Local l_ahealth%, l_newHealth%
    l_ahealth = p_ahealth
    l_newHealth = (jm_getHealth_0(this) + l_ahealth)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_newHealth > jm_getMaxHealth_0(this)) Then
        jm_setHealth_1__hI(this, jm_getMaxHealth_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setHealth_1__hI(this, l_newHealth)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Health__m_healMax_0%(this%)
    jm_setHealth_1__hI(this, jm_getMaxHealth_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Health__m_isDamaged_0%(this%)
    If (jm_getHealth_0(this) <> jm_getMaxHealth_0(this)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Health__m_damage_1__pI%(this%, p_ahealth%)
    Local l_ahealth%, l_stringBuffer%, l_health%
    l_ahealth = p_ahealth
    If (l_ahealth < 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_2be5072d744fa301))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_ahealth)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        ForcedLogUtil__s_log_2__hSO(jm_toString_0(l_stringBuffer), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    l_health = (jm_getHealth_0(this) - l_ahealth)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHealth_1__hI(this, l_health)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Health__m_isAlive_0%(this%)
    If (jm_getHealth_0(this) <= 0) Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function Health__m_getMaxHealth_0%(this%)
    Return Health__uget_maxHealth(this)
    Return 0
    Return 0
End Function
Function Health__m_setMaxHealth_1__pI%(this%, p_maxHealth%)
    Local l_maxHealth%
    l_maxHealth = p_maxHealth
    Health__uset_maxHealth(this, l_maxHealth)
    Return 0
    Return 0
End Function
Function Health__m_setHealth_1__pI%(this%, p_health%)
    Local l_health%
    l_health = p_health
    If (l_health > jm_getMaxHealth_0(this)) Then
        Health__uset_health(this, jm_getMaxHealth_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_health < 0) Then
        Health__uset_health(this, 0)
    Else
        Health__uset_health(this, l_health)
    EndIf
    If (Health__uget_healthListenerInterface(this) <> 0) Then
        jm_onHealthChange_0(Health__uget_healthListenerInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Health__m_getHealth_0%(this%)
    Return Health__uget_health(this)
    Return 0
    Return 0
End Function
Function Health__m_addListener_1__pO%(this%, p_healthGraphic%)
    Local l_healthGraphic%
    l_healthGraphic = p_healthGraphic
    Health__uset_healthListenerInterface(this, l_healthGraphic)
    Return 0
    Return 0
End Function
Function Health__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, Health__sget_HEALTH_LABEL())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, Health__uget_health(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, Health__sget_MAX_HEALTH_LABEL())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, Health__uget_maxHealth(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_2a9ad37cf738642d " Max: "
; jstr jls_2be5072d744fa301 "******* Trying to heal when damaging. Damage: "
; jstr jls_85ea6c85c4f75ea9 "Health: "
; jstr jls_d0b62a5c0b4b1be5 "Health Resource"

