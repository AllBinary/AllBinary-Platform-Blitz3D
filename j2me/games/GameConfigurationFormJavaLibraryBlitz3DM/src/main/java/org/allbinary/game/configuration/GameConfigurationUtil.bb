; jpackage org.allbinary.game.configuration
; jclass GameConfigurationUtil extends Object
; jfield GameConfigurationUtil logUtil commonStrings GAUGE_UPDATE FROM TO COMPETITION_VALUE
Global GameConfigurationUtil__sinit% = 0
Global GameConfigurationUtil__sv_instance% = 0
Function GameConfigurationUtil__sget_instance%()
    GameConfigurationUtil__clinit()
    Return GameConfigurationUtil__sv_instance
    Return 0
End Function
Function GameConfigurationUtil__sset_instance%(v%)
    GameConfigurationUtil__clinit()
    GameConfigurationUtil__sv_instance = v
    Return v
    Return 0
End Function
Function GameConfigurationUtil__clinit%()
    If (GameConfigurationUtil__sinit <> 0) Then
        Return 0
    EndIf
    GameConfigurationUtil__sinit = 1
    Object__clinit()
    GameConfigurationUtil__sv_instance = GameConfigurationUtil__new_0()
    Return 0
    Return 0
End Function
Function GameConfigurationUtil__initFields%(this%)
    GameConfigurationUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationUtil__uset_GAUGE_UPDATE(this, jr_str(jls_9f8c1d3b03f8d77d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationUtil__uset_FROM(this, jr_str(jls_2f2dcc8d6aeba326))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationUtil__uset_TO(this, jr_str(jls_5bae7780a31bb89f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationUtil__uset_COMPETITION_VALUE(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameConfigurationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameConfigurationUtil__initFields(this)
    Return 0
End Function
Function GameConfigurationUtil__new_0%()
    Local this%
    GameConfigurationUtil__clinit()
    this = jnew(jcid_GameConfigurationUtil, jsize_GameConfigurationUtil)
    GameConfigurationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameConfigurationUtil__s_getInstance_0%()
    GameConfigurationUtil__clinit()
    Return GameConfigurationUtil__sget_instance()
    Return 0
    Return 0
End Function
Function GameConfigurationUtil__m_change_2__pOO%(this%, p_gameOptionsForm%, p_gauge%)
    Local l_gameOptionsForm%, l_gauge%, l_gameConfigurationSingleton%, l_gameConfiguration%
    l_gameOptionsForm = p_gameOptionsForm
    l_gauge = p_gauge
    jm_update_1__hO__xGameConfigurationGauge(this, l_gauge)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameConfigurationSingleton = GameConfigurationSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameConfiguration = jm_getInstanceByName_1__hS(l_gameConfigurationSingleton, jm_getLabel_0(l_gauge))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateChallange_2__hOO__xGameOptionsForm_GameConfiguration(this, l_gameOptionsForm, l_gameConfiguration)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameConfigurationUtil__m_update_1__pO%(this%, p_gauge%)
    Local l_gauge%, l_gameConfigurationSingleton%, l_gameConfiguration%, l_smallIntegerSingletonFactory%
    Local l_value%, l_stringBuffer%
    l_gauge = p_gauge
    l_gameConfigurationSingleton = GameConfigurationSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameConfiguration = jm_getInstanceByName_1__hS(l_gameConfigurationSingleton, jm_getLabel_0(l_gauge))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_value = jm_getAt_1__hU(l_smallIntegerSingletonFactory, (jm_getValue_0(l_gauge) + jm_intValue_0(jm_getMinValue_0(l_gameConfiguration))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, GameConfigurationUtil__uget_GAUGE_UPDATE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_gameConfiguration))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, GameConfigurationUtil__uget_FROM(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getValue_0(l_gameConfiguration)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, GameConfigurationUtil__uget_TO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(l_value))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GameConfigurationUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_UPDATE(GameConfigurationUtil__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setValue_1__hO__xInteger(l_gameConfiguration, l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameConfigurationUtil__m_setDefault_1__pO%(this%, p_gauge%)
    Local l_gauge%, l_gameConfigurationSingleton%, l_gameConfiguration%, l_stringBuffer%
    l_gauge = p_gauge
    l_gameConfigurationSingleton = GameConfigurationSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameConfiguration = jm_getInstanceByName_1__hS(l_gameConfigurationSingleton, jm_getLabel_0(l_gauge))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_9bf9adc1646df46e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_gameConfiguration))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, GameConfigurationUtil__uget_TO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_intValue_0(jm_getDefaultValue_0(l_gameConfiguration)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GameConfigurationUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_d16b26f218cfb8cd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setValue_1__hI(l_gauge, (jm_intValue_0(jm_getDefaultValue_0(l_gameConfiguration)) - jm_intValue_0(jm_getMinValue_0(l_gameConfiguration))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setValue_1__hU(l_gameConfiguration, jm_getDefaultValue_0(l_gameConfiguration))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameConfigurationUtil__m_updateChallange_2__pOO%(this%, p_gameOptionsForm%, p_gameConfiguration%)
    Local l_gameOptionsForm%, l_gameConfiguration%, l_gameConfigurationSingleton%, l_gameConfigurationCentral%
    Local l_size%, l_index%, jfirst_N81035%, l_item%, l_gauge%, l_name%, l_nextGameConfiguration%
    l_gameOptionsForm = p_gameOptionsForm
    l_gameConfiguration = p_gameConfiguration
    l_gameConfigurationSingleton = GameConfigurationSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameConfigurationCentral = GameConfigurationCentral__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_gameConfiguration = jgetf_CHALLENGE_LEVEL(l_gameConfigurationCentral)) Then
        jm_putF_3__hSOS(GameConfigurationUtil__uget_logUtil(this), jgetf_START(GameConfigurationUtil__uget_commonStrings(this)), this, jr_str(jls_7df846e82d44dbf1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setValue_1__hU(jgetf_COLLIDE_DAMAGE(l_gameConfigurationCentral), jm_getValue_0(l_gameConfiguration))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setValue_1__hU(jgetf_ATTACK_CHALLENGE_LEVEL(l_gameConfigurationCentral), jm_getValue_0(l_gameConfiguration))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setValue_1__hU(jgetf_DURABILITY_CHALLENGE_LEVEL(l_gameConfigurationCentral), jm_getValue_0(l_gameConfiguration))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setValue_1__hU(jgetf_SPEED_CHALLENGE_LEVEL(l_gameConfigurationCentral), jm_getValue_0(l_gameConfiguration))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_size = jm_size_0(l_gameOptionsForm)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N81035 = 1
        Repeat
            If (Not jfirst_N81035) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N81035 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_item = jm_get_1__hI(l_gameOptionsForm, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If jisa(jclass(l_item), jcid_GameConfigurationGauge) Then
                l_gauge = l_item
                l_name = jm_getLabel_0(l_item)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_nextGameConfiguration = jm_getInstanceByName_1__hS(l_gameConfigurationSingleton, l_name)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_nextGameConfiguration = jgetf_COLLIDE_DAMAGE(l_gameConfigurationCentral)) Then
                    jm_setValue_1__hI(l_gauge, (jm_intValue_0(jm_getValue_0(jgetf_COLLIDE_DAMAGE(l_gameConfigurationCentral))) - jm_intValue_0(jm_getMinValue_0(l_gameConfiguration))))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (l_nextGameConfiguration = jgetf_DURABILITY_CHALLENGE_LEVEL(l_gameConfigurationCentral)) Then
                    jm_setValue_1__hI(l_gauge, (jm_intValue_0(jm_getValue_0(jgetf_DURABILITY_CHALLENGE_LEVEL(l_gameConfigurationCentral))) - jm_intValue_0(jm_getMinValue_0(l_gameConfiguration))))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (l_nextGameConfiguration = jgetf_ATTACK_CHALLENGE_LEVEL(l_gameConfigurationCentral)) Then
                    jm_setValue_1__hI(l_gauge, (jm_intValue_0(jm_getValue_0(jgetf_ATTACK_CHALLENGE_LEVEL(l_gameConfigurationCentral))) - jm_intValue_0(jm_getMinValue_0(l_gameConfiguration))))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (l_nextGameConfiguration = jgetf_SPEED_CHALLENGE_LEVEL(l_gameConfigurationCentral)) Then
                    jm_setValue_1__hI(l_gauge, (jm_intValue_0(jm_getValue_0(jgetf_SPEED_CHALLENGE_LEVEL(l_gameConfigurationCentral))) - jm_intValue_0(jm_getMinValue_0(l_gameConfiguration))))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameConfigurationUtil__m_updateCompetitionValue_0%(this%)
    Local l_gameConfigurationCentral%
    jm_putF_3__hSOS(GameConfigurationUtil__uget_logUtil(this), jgetf_START(GameConfigurationUtil__uget_commonStrings(this)), this, jr_str(jls_b86921717bbfec3a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameConfigurationCentral = GameConfigurationCentral__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationUtil__uset_COMPETITION_VALUE(this, (((jm_intValue_0(jm_getValue_0(jgetf_COLLIDE_DAMAGE(l_gameConfigurationCentral))) + jm_intValue_0(jm_getValue_0(jgetf_ATTACK_CHALLENGE_LEVEL(l_gameConfigurationCentral)))) + jm_intValue_0(jm_getValue_0(jgetf_DURABILITY_CHALLENGE_LEVEL(l_gameConfigurationCentral)))) + jm_intValue_0(jm_getValue_0(jgetf_SPEED_CHALLENGE_LEVEL(l_gameConfigurationCentral)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationUtil__uset_COMPETITION_VALUE(this, (jishr(GameConfigurationUtil__uget_COMPETITION_VALUE(this), 2)))
    Return 0
    Return 0
End Function
Function GameConfigurationUtil__m_getCompetitionValue_0%(this%)
    Return GameConfigurationUtil__uget_COMPETITION_VALUE(this)
    Return 0
    Return 0
End Function
; jstr jls_2f2dcc8d6aeba326 " from: "
; jstr jls_5bae7780a31bb89f " to: "
; jstr jls_7df846e82d44dbf1 "updateChallange"
; jstr jls_9bf9adc1646df46e "Gauge Default: "
; jstr jls_9f8c1d3b03f8d77d "Gauge Update: "
; jstr jls_b86921717bbfec3a "updateCompetitionValue"
; jstr jls_d16b26f218cfb8cd "setDefault"

