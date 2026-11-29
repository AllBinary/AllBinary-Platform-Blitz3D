; jpackage org.allbinary.media
; jclass AllBinaryVibrationME extends Object
Global AllBinaryVibrationME__sinit% = 0
Function AllBinaryVibrationME__clinit%()
    If (AllBinaryVibrationME__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryVibrationME__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryVibrationME__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryVibrationME__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AllBinaryVibrationME__initFields(this)
    Return 0
End Function
Function AllBinaryVibrationME__new_0%()
    Local this%
    AllBinaryVibrationME__clinit()
    this = jnew(jcid_AllBinaryVibrationME, jsize_AllBinaryVibrationME)
    AllBinaryVibrationME__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryVibrationME__m_vibrate_3__pIII%(this%, p_duration%, p_type%, p_volume%)
    Local l_duration%, l_type%, l_volume%
    l_duration = p_duration
    l_type = p_type
    l_volume = p_volume
    Return 0
    Return 0
End Function

