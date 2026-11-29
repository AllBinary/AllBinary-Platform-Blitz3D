; jpackage org.allbinary.game.layer
; jclass AdvancedRTSProperties extends Object
; jfield AdvancedRTSProperties shakeListener vibration duration waypointBehaviorBase
Global AdvancedRTSProperties__sinit% = 0
Function AdvancedRTSProperties__clinit%()
    If (AdvancedRTSProperties__sinit <> 0) Then
        Return 0
    EndIf
    AdvancedRTSProperties__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AdvancedRTSProperties__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdvancedRTSProperties__s_createPropertiesSimulated_0%()
    AdvancedRTSProperties__clinit()
    Return AdvancedRTSProperties__new_4(NoShakeAnimationListener__sget_NO_SHAKE_ANIMATION_LISTENER(), AllBinaryNoVibration__sget_NO_VIBRATION(), 0, WaypointBehaviorBase__new_0())
    Return 0
    Return 0
End Function
Function AdvancedRTSProperties__s_createProperties_0%()
    AdvancedRTSProperties__clinit()
    Return AdvancedRTSProperties__new_4(ShakeAnimationListenerFactory__s_getInstance_0(), AllBinaryVibration__s_getInstance_0(), (jm_intValue_0(jm_getValue_0(jgetf_VIBRATION(GameConfigurationCentral__s_getInstance_0()))) * 100), WaypointBehaviorBase__new_0())
    Return 0
    Return 0
End Function
Function AdvancedRTSProperties__init_4%(this%, p_shakeListener%, p_vibration%, p_duration%, p_waypointBehaviorBase%)
    Local l_shakeListener%, l_vibration%, l_duration%, l_waypointBehaviorBase%
    l_shakeListener = p_shakeListener
    l_vibration = p_vibration
    l_duration = p_duration
    l_waypointBehaviorBase = p_waypointBehaviorBase
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvancedRTSProperties__initFields(this)
    AdvancedRTSProperties__uset_shakeListener(this, l_shakeListener)
    AdvancedRTSProperties__uset_vibration(this, l_vibration)
    AdvancedRTSProperties__uset_duration(this, l_duration)
    AdvancedRTSProperties__uset_waypointBehaviorBase(this, l_waypointBehaviorBase)
    Return 0
    Return 0
End Function
Function AdvancedRTSProperties__new_4%(p_shakeListener%, p_vibration%, p_duration%, p_waypointBehaviorBase%)
    Local this%
    AdvancedRTSProperties__clinit()
    this = jnew(jcid_AdvancedRTSProperties, jsize_AdvancedRTSProperties)
    AdvancedRTSProperties__init_4(this, p_shakeListener, p_vibration, p_duration, p_waypointBehaviorBase)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

