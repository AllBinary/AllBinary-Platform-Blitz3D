; jpackage org.allbinary.input.automation.module.game.skill
; jclass GameSkill extends Object
; jfield GameSkill gameSkillType extra time vector GAME_SKILL_LABEL EXTRA_LABEL TIME_LABEL
Global GameSkill__sinit% = 0
Global GameSkill__sv_hashMap% = 0
Function GameSkill__sget_hashMap%()
    GameSkill__clinit()
    Return GameSkill__sv_hashMap
    Return 0
End Function
Function GameSkill__sset_hashMap%(v%)
    GameSkill__clinit()
    GameSkill__sv_hashMap = v
    Return v
    Return 0
End Function
Function GameSkill__clinit%()
    If (GameSkill__sinit <> 0) Then
        Return 0
    EndIf
    GameSkill__sinit = 1
    Object__clinit()
    GameSkill__sv_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function GameSkill__initFields%(this%)
    GameSkill__uset_GAME_SKILL_LABEL(this, jr_str(jls_16e3fa1e83664759))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameSkill__uset_EXTRA_LABEL(this, jr_str(jls_fce8b7d1d1bae7c2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameSkill__uset_TIME_LABEL(this, jr_str(jls_5dd6a22054969a2e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameSkill__init_3%(this%, p_gameSkillType%, p_extra%, p_time%)
    Local l_gameSkillType%, l_extra%, l_time%
    l_gameSkillType = p_gameSkillType
    l_extra = p_extra
    l_time = p_time
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameSkill__initFields(this)
    jm_setGameSkillType_1__hO(this, l_gameSkillType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setExtra_1__hS(this, l_extra)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTime_1__hI(this, l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameSkill__uset_vector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(GameSkill__sget_hashMap(), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(jm_getGameSkillType_0(this))), jgetf_SPACE(CommonSeps__s_getInstance_0())), l_extra)), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameSkill__new_3%(p_gameSkillType%, p_extra%, p_time%)
    Local this%
    GameSkill__clinit()
    this = jnew(jcid_GameSkill, jsize_GameSkill)
    GameSkill__init_3(this, p_gameSkillType, p_extra, p_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameSkill__m_getGameSkillType_0%(this%)
    Return GameSkill__uget_gameSkillType(this)
    Return 0
    Return 0
End Function
Function GameSkill__m_setGameSkillType_1__pO%(this%, p_gameSkillType%)
    Local l_gameSkillType%
    l_gameSkillType = p_gameSkillType
    GameSkill__uset_gameSkillType(this, l_gameSkillType)
    Return 0
    Return 0
End Function
Function GameSkill__m_getExtra_0%(this%)
    Return GameSkill__uget_extra(this)
    Return 0
    Return 0
End Function
Function GameSkill__m_setExtra_1__pS%(this%, p_extra%)
    Local l_extra%
    l_extra = p_extra
    GameSkill__uset_extra(this, l_extra)
    Return 0
    Return 0
End Function
Function GameSkill__m_getTime_0%(this%)
    Return GameSkill__uget_time(this)
    Return 0
    Return 0
End Function
Function GameSkill__m_setTime_1__pI%(this%, p_time%)
    Local l_time%
    l_time = p_time
    GameSkill__uset_time(this, l_time)
    Return 0
    Return 0
End Function
Function GameSkill__m_addProperty_1__pO%(this%, p_gameSkillPropertyInterface%)
    Local l_gameSkillPropertyInterface%
    l_gameSkillPropertyInterface = p_gameSkillPropertyInterface
    jm_add_1__hO(GameSkill__uget_vector(this), l_gameSkillPropertyInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameSkill__m_getProperties_0%(this%)
    Return GameSkill__uget_vector(this)
    Return 0
    Return 0
End Function
Function GameSkill__s_getInstance_2__pOS%(p_gameSkillType%, p_extra%)
    Local l_gameSkillType%, l_extra%
    GameSkill__clinit()
    l_gameSkillType = p_gameSkillType
    l_extra = p_extra
    Return jm_get_1__hS(GameSkill__sget_hashMap(), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_gameSkillType)), jgetf_SPACE(CommonSeps__s_getInstance_0())), l_extra)))
    Return 0
    Return 0
End Function
Function GameSkill__m_toString_0%(this%)
    Local l_commonSeps%, l_stringBuffer%
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, GameSkill__uget_GAME_SKILL_LABEL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getGameSkillType_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, GameSkill__uget_EXTRA_LABEL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getExtra_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, GameSkill__uget_TIME_LABEL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hI(l_stringBuffer, jm_getTime_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_16e3fa1e83664759 "GameSkill: "
; jstr jls_5dd6a22054969a2e "Time: "
; jstr jls_fce8b7d1d1bae7c2 "Extra: "

