; jpackage org.allbinary.game.configuration
; jclass GameConfigurationGauge extends Gauge
Global GameConfigurationGauge__sinit% = 0
Function GameConfigurationGauge__clinit%()
    If (GameConfigurationGauge__sinit <> 0) Then
        Return 0
    EndIf
    GameConfigurationGauge__sinit = 1
    Gauge__clinit()
    Return 0
    Return 0
End Function
Function GameConfigurationGauge__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameConfigurationGauge__init_1%(this%, p_gameConfiguration%)
    Local l_gameConfiguration%
    l_gameConfiguration = p_gameConfiguration
    Gauge__init_4(this, jm_getName_0(l_gameConfiguration), jm_booleanValue_0(jm_isModifiable_0(l_gameConfiguration)), (jm_intValue_0(jm_getMaxValue_0(l_gameConfiguration)) - jm_intValue_0(jm_getMinValue_0(l_gameConfiguration))), (jm_intValue_0(jm_getValue_0(l_gameConfiguration)) - jm_intValue_0(jm_getMinValue_0(l_gameConfiguration))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationGauge__initFields(this)
    Return 0
    Return 0
End Function
Function GameConfigurationGauge__new_1%(p_gameConfiguration%)
    Local this%
    GameConfigurationGauge__clinit()
    this = jnew(jcid_GameConfigurationGauge, jsize_GameConfigurationGauge)
    GameConfigurationGauge__init_1(this, p_gameConfiguration)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

