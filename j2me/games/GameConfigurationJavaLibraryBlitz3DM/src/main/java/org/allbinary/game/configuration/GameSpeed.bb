; jpackage org.allbinary.game.configuration
; jclass GameSpeed extends Object
Global GameSpeed__sinit% = 0
Global GameSpeed__sv_instance% = 0
Function GameSpeed__sget_instance%()
    GameSpeed__clinit()
    Return GameSpeed__sv_instance
    Return 0
End Function
Function GameSpeed__sset_instance%(v%)
    GameSpeed__clinit()
    GameSpeed__sv_instance = v
    Return v
    Return 0
End Function
Function GameSpeed__clinit%()
    If (GameSpeed__sinit <> 0) Then
        Return 0
    EndIf
    GameSpeed__sinit = 1
    Object__clinit()
    GameSpeed__sv_instance = GameSpeed__new_0()
    Return 0
    Return 0
End Function
Function GameSpeed__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameSpeed__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameSpeed__initFields(this)
    Return 0
End Function
Function GameSpeed__new_0%()
    Local this%
    GameSpeed__clinit()
    this = jnew(jcid_GameSpeed, jsize_GameSpeed)
    GameSpeed__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameSpeed__m_getSpeed_0%(this%)
    Local l_speedGameConfiguration%
    l_speedGameConfiguration = jgetf_SPEED(GameConfigurationCentral__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return (((jm_intValue_0(jm_getMaxValue_0(l_speedGameConfiguration)) - jm_intValue_0(jm_getValue_0(l_speedGameConfiguration))) + 1))
    Return 0
    Return 0
End Function
Function GameSpeed__m_getDelay_0%(this%)
    Local l_speedGameConfiguration%
    l_speedGameConfiguration = jgetf_SPEED(GameConfigurationCentral__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return (19 * ((jm_intValue_0(jm_getMaxValue_0(l_speedGameConfiguration)) - jm_intValue_0(jm_getValue_0(l_speedGameConfiguration)))))
    Return 0
    Return 0
End Function
Function GameSpeed__s_getInstance_0%()
    GameSpeed__clinit()
    Return GameSpeed__sget_instance()
    Return 0
    Return 0
End Function

