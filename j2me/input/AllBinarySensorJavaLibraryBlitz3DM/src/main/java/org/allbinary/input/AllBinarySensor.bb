; jpackage org.allbinary.input
; jclass AllBinarySensor extends Object implements AllBinarySensorListener
; jfield AllBinarySensor logUtil commonStrings
Global AllBinarySensor__sinit% = 0
Global AllBinarySensor__sv_NULL_ALLBINARY_SENSOR% = 0
Function AllBinarySensor__sget_NULL_ALLBINARY_SENSOR%()
    AllBinarySensor__clinit()
    Return AllBinarySensor__sv_NULL_ALLBINARY_SENSOR
    Return 0
End Function
Function AllBinarySensor__sset_NULL_ALLBINARY_SENSOR%(v%)
    AllBinarySensor__clinit()
    AllBinarySensor__sv_NULL_ALLBINARY_SENSOR = v
    Return v
    Return 0
End Function
Global AllBinarySensor__sv_max% = 0
Function AllBinarySensor__sget_max%()
    AllBinarySensor__clinit()
    Return AllBinarySensor__sv_max
    Return 0
End Function
Function AllBinarySensor__sset_max%(v%)
    AllBinarySensor__clinit()
    AllBinarySensor__sv_max = v
    Return v
    Return 0
End Function
Function AllBinarySensor__clinit%()
    If (AllBinarySensor__sinit <> 0) Then
        Return 0
    EndIf
    AllBinarySensor__sinit = 1
    Object__clinit()
    AllBinarySensor__sv_NULL_ALLBINARY_SENSOR = AllBinarySensor__new_0()
    AllBinarySensor__sv_max = 100
    Return 0
    Return 0
End Function
Function AllBinarySensor__initFields%(this%)
    AllBinarySensor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinarySensor__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinarySensor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinarySensor__initFields(this)
    Return 0
    Return 0
End Function
Function AllBinarySensor__new_0%()
    Local this%
    AllBinarySensor__clinit()
    this = jnew(jcid_AllBinarySensor, jsize_AllBinarySensor)
    AllBinarySensor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinarySensor__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function AllBinarySensor__m_update_0%(this%)
    Return 0
    Return 0
End Function
Function AllBinarySensor__s_setMax_1__pI%(p_max%)
    Local l_max%
    AllBinarySensor__clinit()
    l_max = p_max
    AllBinarySensor__sset_max(l_max)
    Return 0
    Return 0
End Function
Function AllBinarySensor__s_getMax_0%()
    AllBinarySensor__clinit()
    Return AllBinarySensor__sget_max()
    Return 0
    Return 0
End Function
Function AllBinarySensor__m_getId_0%(this%)
    Return AllBinarySensor__s_getMax_0()
    Return 0
    Return 0
End Function
Function AllBinarySensor__m_shutdown_0%(this%)
    jm_putF_3__hSOS(AllBinarySensor__uget_logUtil(this), jgetf_START(AllBinarySensor__uget_commonStrings(this)), this, jr_str(jls_5924f03a95ee6f72))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinarySensor__m_onSensorChange_0%(this%)
    ForcedLogUtil__s_log_2__hSO(jgetf_NOT_IMPLEMENTED(AllBinarySensor__uget_commonStrings(this)), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_5924f03a95ee6f72 "shutdown"

