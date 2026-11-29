; jpackage org.allbinary.input.automation.module.game.skill
; jclass GameSkillType extends Object
; jfield GameSkillType SPELL_GAME_SKILL_TYPE name
Global GameSkillType__sinit% = 0
Global GameSkillType__sv_MANA% = 0
Function GameSkillType__sget_MANA%()
    GameSkillType__clinit()
    Return GameSkillType__sv_MANA
    Return 0
End Function
Function GameSkillType__sset_MANA%(v%)
    GameSkillType__clinit()
    GameSkillType__sv_MANA = v
    Return v
    Return 0
End Function
Global GameSkillType__sv_REPLENISH% = 0
Function GameSkillType__sget_REPLENISH%()
    GameSkillType__clinit()
    Return GameSkillType__sv_REPLENISH
    Return 0
End Function
Function GameSkillType__sset_REPLENISH%(v%)
    GameSkillType__clinit()
    GameSkillType__sv_REPLENISH = v
    Return v
    Return 0
End Function
Global GameSkillType__sv_TIMED% = 0
Function GameSkillType__sget_TIMED%()
    GameSkillType__clinit()
    Return GameSkillType__sv_TIMED
    Return 0
End Function
Function GameSkillType__sset_TIMED%(v%)
    GameSkillType__clinit()
    GameSkillType__sv_TIMED = v
    Return v
    Return 0
End Function
Global GameSkillType__sv_ATTACK% = 0
Function GameSkillType__sget_ATTACK%()
    GameSkillType__clinit()
    Return GameSkillType__sv_ATTACK
    Return 0
End Function
Function GameSkillType__sset_ATTACK%(v%)
    GameSkillType__clinit()
    GameSkillType__sv_ATTACK = v
    Return v
    Return 0
End Function
Global GameSkillType__sv_TRANSPORT% = 0
Function GameSkillType__sget_TRANSPORT%()
    GameSkillType__clinit()
    Return GameSkillType__sv_TRANSPORT
    Return 0
End Function
Function GameSkillType__sset_TRANSPORT%(v%)
    GameSkillType__clinit()
    GameSkillType__sv_TRANSPORT = v
    Return v
    Return 0
End Function
Function GameSkillType__clinit%()
    If (GameSkillType__sinit <> 0) Then
        Return 0
    EndIf
    GameSkillType__sinit = 1
    Object__clinit()
    GameSkillType__sv_MANA = GameSkillType__new_1(jr_str(jls_02fcc64668dd1b6a))
    GameSkillType__sv_REPLENISH = GameSkillType__new_1(jr_str(jls_ebb32cc5707d7ce5))
    GameSkillType__sv_TIMED = GameSkillType__new_1(jr_str(jls_984c52a196b00be4))
    GameSkillType__sv_ATTACK = GameSkillType__new_1(jr_str(jls_dcfafcb4323b102c))
    GameSkillType__sv_TRANSPORT = GameSkillType__new_1(jr_str(jls_f5f0c488ed56cf78))
    Return 0
    Return 0
End Function
Function GameSkillType__initFields%(this%)
    GameSkillType__uset_SPELL_GAME_SKILL_TYPE(this, jr_str(jls_cf825795ef944635))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameSkillType__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameSkillType__initFields(this)
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameSkillType__new_1%(p_name%)
    Local this%
    GameSkillType__clinit()
    this = jnew(jcid_GameSkillType, jsize_GameSkillType)
    GameSkillType__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameSkillType__m_getName_0%(this%)
    Return GameSkillType__uget_name(this)
    Return 0
    Return 0
End Function
Function GameSkillType__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    GameSkillType__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function GameSkillType__m_toString_0%(this%)
    Return jr_concat(GameSkillType__uget_SPELL_GAME_SKILL_TYPE(this), jm_getName_0(this))
    Return 0
    Return 0
End Function
; jstr jls_02fcc64668dd1b6a "Mana"
; jstr jls_984c52a196b00be4 "Timed"
; jstr jls_cf825795ef944635 "SpellGameSkillType: "
; jstr jls_dcfafcb4323b102c "Attack"
; jstr jls_ebb32cc5707d7ce5 "Replenish"
; jstr jls_f5f0c488ed56cf78 "Transport"

