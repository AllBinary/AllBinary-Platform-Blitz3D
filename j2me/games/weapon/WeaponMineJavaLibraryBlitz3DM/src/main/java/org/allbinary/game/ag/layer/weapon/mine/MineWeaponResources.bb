; jpackage org.allbinary.game.ag.layer.weapon.mine
; jclass MineWeaponResources extends BasicGameResources
; jfield MineWeaponResources DROP_TEXT_RESOURCE DROP_RESOURCE DROP_ICON_RESOURCE
Global MineWeaponResources__sinit% = 0
Global MineWeaponResources__sv_instance% = 0
Function MineWeaponResources__sget_instance%()
    MineWeaponResources__clinit()
    Return MineWeaponResources__sv_instance
    Return 0
End Function
Function MineWeaponResources__sset_instance%(v%)
    MineWeaponResources__clinit()
    MineWeaponResources__sv_instance = v
    Return v
    Return 0
End Function
Function MineWeaponResources__clinit%()
    If (MineWeaponResources__sinit <> 0) Then
        Return 0
    EndIf
    MineWeaponResources__sinit = 1
    BasicGameResources__clinit()
    MineWeaponResources__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function MineWeaponResources__initFields%(this%)
    MineWeaponResources__uset_DROP_TEXT_RESOURCE(this, jr_str(jls_58966bdf956d8b61))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MineWeaponResources__uset_DROP_RESOURCE(this, jr_str(jls_fb1e09c6beb0b171))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MineWeaponResources__uset_DROP_ICON_RESOURCE(this, jr_str(jls_8be8f2b4781fcea6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MineWeaponResources__s_getInstance_0%()
    MineWeaponResources__clinit()
    If (MineWeaponResources__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        MineWeaponResources__sset_instance(MineWeaponResources__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return MineWeaponResources__sget_instance()
    Return 0
    Return 0
End Function
Function MineWeaponResources__init_0%(this%)
    Local l_ROOT%, l_SMALL%, l_MEDIUM%, l_SIZE_FOUR%, l_SIZE_FIVE%, l_SIZE_SIX%, jt_0%, l_SIZE%
    BasicGameResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MineWeaponResources__initFields(this)
    l_ROOT = jr_str(jls_098e34b54121cd66)
    l_SMALL = jr_str(jls_78d853c7a5d73d7d)
    l_MEDIUM = l_SMALL
    l_SIZE_FOUR = l_SMALL
    l_SIZE_FIVE = l_SMALL
    l_SIZE_SIX = l_SMALL
    jt_0 = jr_newArray(5)
    jr_aput(jt_0, 0, l_SMALL)
    jr_aput(jt_0, 1, l_MEDIUM)
    jr_aput(jt_0, 2, l_SIZE_FOUR)
    jr_aput(jt_0, 3, l_SIZE_FIVE)
    jr_aput(jt_0, 4, l_SIZE_SIX)
    l_SIZE = jt_0
    BasicGameResources__m_init_2__hSA(this, l_ROOT, l_SIZE)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MineWeaponResources__new_0%()
    Local this%
    MineWeaponResources__clinit()
    this = jnew(jcid_MineWeaponResources, jsize_MineWeaponResources)
    MineWeaponResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_098e34b54121cd66 "/mine"
; jstr jls_58966bdf956d8b61 "/mine_drop_text_20_by_20.png"
; jstr jls_78d853c7a5d73d7d "_20_by_20.png"
; jstr jls_8be8f2b4781fcea6 "/mine_drop_icon_20_by_20.png"
; jstr jls_fb1e09c6beb0b171 "/mine_drop_20_by_20.png"

