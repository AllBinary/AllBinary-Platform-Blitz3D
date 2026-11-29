; jpackage org.allbinary.media
; jclass AllBinaryVibration extends AllBinaryVibrationME
; jfield AllBinaryVibration vibrator
Global AllBinaryVibration__sinit% = 0
Global AllBinaryVibration__sv_VIBRATION% = 0
Function AllBinaryVibration__sget_VIBRATION%()
    AllBinaryVibration__clinit()
    Return AllBinaryVibration__sv_VIBRATION
    Return 0
End Function
Function AllBinaryVibration__sset_VIBRATION%(v%)
    AllBinaryVibration__clinit()
    AllBinaryVibration__sv_VIBRATION = v
    Return v
    Return 0
End Function
Function AllBinaryVibration__clinit%()
    If (AllBinaryVibration__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryVibration__sinit = 1
    AllBinaryVibrationME__clinit()
    AllBinaryVibration__sv_VIBRATION = AllBinaryNoVibration__sget_NO_VIBRATION()
    Return 0
    Return 0
End Function
Function AllBinaryVibration__initFields%(this%)
    AllBinaryVibration__uset_vibrator(this, jm_getSystemService_1__hU(jm_getContext_0(ResourceUtil__s_getInstance_0()), Context__sget_VIBRATOR_SERVICE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryVibration__init_0%(this%)
    AllBinaryVibrationME__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryVibration__initFields(this)
    Return 0
    Return 0
End Function
Function AllBinaryVibration__new_0%()
    Local this%
    AllBinaryVibration__clinit()
    this = jnew(jcid_AllBinaryVibration, jsize_AllBinaryVibration)
    AllBinaryVibration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryVibration__s_getInstance_0%()
    AllBinaryVibration__clinit()
    Return AllBinaryVibration__sget_VIBRATION()
    Return 0
    Return 0
End Function
Function AllBinaryVibration__s_init_0%()
    AllBinaryVibration__clinit()
    If (jm_intValue_0(jm_getValue_0(jgetf_VIBRATION(GameConfigurationCentral__s_getInstance_0()))) = 0) Then
        AllBinaryVibration__sset_VIBRATION(AllBinaryNoVibration__sget_NO_VIBRATION())
    Else
        AllBinaryVibration__sset_VIBRATION(AllBinaryVibration__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryVibration__m_vibrate_3__pIII%(this%, p_duration%, p_type%, p_volume%)
    Local l_duration%, l_type%, l_volume%
    l_duration = p_duration
    l_type = p_type
    l_volume = p_volume
    jm_vibrate_1__hL(AllBinaryVibration__uget_vibrator(this), l_duration)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

