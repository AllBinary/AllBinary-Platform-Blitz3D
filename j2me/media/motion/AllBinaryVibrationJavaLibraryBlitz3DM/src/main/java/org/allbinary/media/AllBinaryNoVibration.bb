; jpackage org.allbinary.media
; jclass AllBinaryNoVibration extends AllBinaryVibrationME
Global AllBinaryNoVibration__sinit% = 0
Global AllBinaryNoVibration__sv_NO_VIBRATION% = 0
Function AllBinaryNoVibration__sget_NO_VIBRATION%()
    AllBinaryNoVibration__clinit()
    Return AllBinaryNoVibration__sv_NO_VIBRATION
    Return 0
End Function
Function AllBinaryNoVibration__sset_NO_VIBRATION%(v%)
    AllBinaryNoVibration__clinit()
    AllBinaryNoVibration__sv_NO_VIBRATION = v
    Return v
    Return 0
End Function
Function AllBinaryNoVibration__clinit%()
    If (AllBinaryNoVibration__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryNoVibration__sinit = 1
    AllBinaryVibrationME__clinit()
    AllBinaryNoVibration__sv_NO_VIBRATION = AllBinaryNoVibration__new_0()
    Return 0
    Return 0
End Function
Function AllBinaryNoVibration__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryNoVibration__init_0%(this%)
    AllBinaryVibrationME__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AllBinaryNoVibration__initFields(this)
    Return 0
End Function
Function AllBinaryNoVibration__new_0%()
    Local this%
    AllBinaryNoVibration__clinit()
    this = jnew(jcid_AllBinaryNoVibration, jsize_AllBinaryNoVibration)
    AllBinaryNoVibration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryNoVibration__m_vibrate_3__pIII%(this%, p_duration%, p_type%, p_volume%)
    Local l_duration%, l_type%, l_volume%
    l_duration = p_duration
    l_type = p_type
    l_volume = p_volume
    Return 0
    Return 0
End Function

