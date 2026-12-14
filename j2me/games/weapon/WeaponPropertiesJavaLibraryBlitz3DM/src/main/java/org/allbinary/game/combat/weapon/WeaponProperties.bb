; jpackage org.allbinary.game.combat.weapon
; jclass WeaponProperties extends SimpleWeaponProperties
; jfield WeaponProperties reloadTime targetingTime speed MAX ZERO
Global WeaponProperties__sinit% = 0
Global WeaponProperties__sv_NULL_WEAPON_PROPERTIES% = 0
Function WeaponProperties__sget_NULL_WEAPON_PROPERTIES%()
    WeaponProperties__clinit()
    Return WeaponProperties__sv_NULL_WEAPON_PROPERTIES
    Return 0
End Function
Function WeaponProperties__sset_NULL_WEAPON_PROPERTIES%(v%)
    WeaponProperties__clinit()
    WeaponProperties__sv_NULL_WEAPON_PROPERTIES = v
    Return v
    Return 0
End Function
Global WeaponProperties__sv_messageSent% = 0
Function WeaponProperties__sget_messageSent%()
    WeaponProperties__clinit()
    Return WeaponProperties__sv_messageSent
    Return 0
End Function
Function WeaponProperties__sset_messageSent%(v%)
    WeaponProperties__clinit()
    WeaponProperties__sv_messageSent = v
    Return v
    Return 0
End Function
Global WeaponProperties__sv_DAMAGE% = 0
Function WeaponProperties__sget_DAMAGE%()
    WeaponProperties__clinit()
    Return WeaponProperties__sv_DAMAGE
    Return 0
End Function
Function WeaponProperties__sset_DAMAGE%(v%)
    WeaponProperties__clinit()
    WeaponProperties__sv_DAMAGE = v
    Return v
    Return 0
End Function
Global WeaponProperties__sv_RANGE% = 0
Function WeaponProperties__sget_RANGE%()
    WeaponProperties__clinit()
    Return WeaponProperties__sv_RANGE
    Return 0
End Function
Function WeaponProperties__sset_RANGE%(v%)
    WeaponProperties__clinit()
    WeaponProperties__sv_RANGE = v
    Return v
    Return 0
End Function
Global WeaponProperties__sv_RELOAD% = 0
Function WeaponProperties__sget_RELOAD%()
    WeaponProperties__clinit()
    Return WeaponProperties__sv_RELOAD
    Return 0
End Function
Function WeaponProperties__sset_RELOAD%(v%)
    WeaponProperties__clinit()
    WeaponProperties__sv_RELOAD = v
    Return v
    Return 0
End Function
Function WeaponProperties__clinit%()
    If (WeaponProperties__sinit <> 0) Then
        Return 0
    EndIf
    WeaponProperties__sinit = 1
    SimpleWeaponProperties__clinit()
    WeaponProperties__sv_NULL_WEAPON_PROPERTIES = WeaponProperties__new_5(0, 0, 0, 0, jr_i16(0))
    WeaponProperties__sv_messageSent = 0
    WeaponProperties__sv_DAMAGE = jr_str(jls_dda6708d96454d3d)
    WeaponProperties__sv_RANGE = jr_str(jls_4b73db5588f43f00)
    WeaponProperties__sv_RELOAD = jr_str(jls_500909464616eaf4)
    Return 0
    Return 0
End Function
Function WeaponProperties__initFields%(this%)
    WeaponProperties__uset_speed(this, BasicDecimal__sget_ZERO_BIGDECIMAL())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponProperties__uset_MAX(this, 10240)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponProperties__uset_ZERO(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeaponProperties__init_5%(this%, p_reloadTime%, p_targetingTime%, p_speed%, p_damage%, p_dissipation%)
    Local l_reloadTime%, l_targetingTime%, l_speed%, l_damage%, l_dissipation%, jt_0%, l_MESSAGE%
    Local l_commonStrings%, l_unscaledDamage%, l_scaledDissipation%, l_value%
    l_reloadTime = p_reloadTime
    l_targetingTime = p_targetingTime
    l_speed = p_speed
    l_damage = p_damage
    l_dissipation = p_dissipation
    SimpleWeaponProperties__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponProperties__initFields(this)
    jt_0 = ((l_speed < WeaponProperties__uget_MAX(this)) And (l_speed <> 0))
    If jt_0 Then
        jt_0 = (WeaponProperties__sget_messageSent() = 0)
    EndIf
    If jt_0 Then
        l_MESSAGE = jr_str(jls_29ba68e33e2ad972)
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(StringMaker__new_0(), l_MESSAGE), l_speed)), this, jgetf_CONSTRUCTOR(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
        WeaponProperties__sset_messageSent(1)
    EndIf
    jm_setReloadTime_1__hL(this, l_reloadTime)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTargetingTime_1__hL(this, l_targetingTime)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDamage_1__hI(this, l_damage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setDissipation_1__hI(this, l_dissipation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSpeed_1__hO__xBasicDecimal(this, BasicDecimal__new_1(l_speed))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_dissipation <> WeaponProperties__uget_ZERO(this)) Then
        l_unscaledDamage = (jm_getUnscaled_0(WeaponProperties__uget_speed(this)) * l_damage)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_scaledDissipation = (l_dissipation * jm_getScaledFactorValue_0(WeaponProperties__uget_speed(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_value = (jldiv(l_unscaledDamage, l_scaledDissipation))
        jm_setRange_1__hI(this, jidiv(((l_value * 9)), 10))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WeaponProperties__new_5%(p_reloadTime%, p_targetingTime%, p_speed%, p_damage%, p_dissipation%)
    Local this%
    WeaponProperties__clinit()
    this = jnew(jcid_WeaponProperties, jsize_WeaponProperties)
    WeaponProperties__init_5(this, p_reloadTime, p_targetingTime, p_speed, p_damage, p_dissipation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WeaponProperties__m_setReloadTime_1__pL%(this%, p_reloadTime%)
    Local l_reloadTime%
    l_reloadTime = p_reloadTime
    WeaponProperties__uset_reloadTime(this, l_reloadTime)
    Return 0
    Return 0
End Function
Function WeaponProperties__m_getReloadTime_0%(this%)
    Return WeaponProperties__uget_reloadTime(this)
    Return 0
    Return 0
End Function
Function WeaponProperties__m_setTargetingTime_1__pL%(this%, p_targetingTime%)
    Local l_targetingTime%
    l_targetingTime = p_targetingTime
    WeaponProperties__uset_targetingTime(this, l_targetingTime)
    Return 0
    Return 0
End Function
Function WeaponProperties__m_getTargetingTime_0%(this%)
    Return WeaponProperties__uget_targetingTime(this)
    Return 0
    Return 0
End Function
Function WeaponProperties__m_getSpeed_0%(this%)
    Return WeaponProperties__uget_speed(this)
    Return 0
    Return 0
End Function
Function WeaponProperties__m_setSpeed_1__pO%(this%, p_speed%)
    Local l_speed%
    l_speed = p_speed
    WeaponProperties__uset_speed(this, l_speed)
    Return 0
    Return 0
End Function
Function WeaponProperties__m_getDamageI_1__pI%(this%, p_range%)
    Local l_range%
    l_range = p_range
    Return (jm_getDamage_0(this) - (jidiv(((jm_getDissipation_0(this) * l_range)), jm_getScaled_0(WeaponProperties__uget_speed(this)))))
    Return 0
    Return 0
End Function
Function WeaponProperties__m_toStringArray_0%(this%)
    Local l_index%, l_stringArray%, l_stringBuffer%, jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%
    l_index = 0
    l_stringArray = jr_newArray(3)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = l_stringArray
    jt_0 = l_index
    l_index = l_index + 1
    jr_aset(jt_1, jt_0, jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(l_stringBuffer, WeaponProperties__sget_DAMAGE()), jm_getDamage_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_3 = l_stringArray
    jt_2 = l_index
    l_index = l_index + 1
    jr_aset(jt_3, jt_2, jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(l_stringBuffer, WeaponProperties__sget_RANGE()), jm_getRange_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_5 = l_stringArray
    jt_4 = l_index
    l_index = l_index + 1
    jr_aset(jt_5, jt_4, jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(l_stringBuffer, WeaponProperties__sget_RELOAD()), jm_getReloadTime_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_stringArray
    Return 0
    Return 0
End Function
Function WeaponProperties__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(jm_append_1__hS(l_stringBuffer, WeaponProperties__sget_DAMAGE()), jm_getDamage_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(jm_append_1__hS(l_stringBuffer, WeaponProperties__sget_RANGE()), jm_getRange_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hL(jm_append_1__hS(l_stringBuffer, WeaponProperties__sget_RELOAD()), jm_getReloadTime_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_29ba68e33e2ad972 "Danger Danger Danger: Speed probably to slow if using 1 degree calculations as velocity for a single axis could be below 1024: "
; jstr jls_4b73db5588f43f00 "Range: "
; jstr jls_500909464616eaf4 "Reload: "
; jstr jls_dda6708d96454d3d "Damage: "

