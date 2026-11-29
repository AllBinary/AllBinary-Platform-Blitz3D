; jpackage org.allbinary.media.audio
; jclass NoPlayer extends BasicPlayer
Global NoPlayer__sinit% = 0
Global NoPlayer__sv_NO_PLAYER% = 0
Function NoPlayer__sget_NO_PLAYER%()
    NoPlayer__clinit()
    Return NoPlayer__sv_NO_PLAYER
    Return 0
End Function
Function NoPlayer__sset_NO_PLAYER%(v%)
    NoPlayer__clinit()
    NoPlayer__sv_NO_PLAYER = v
    Return v
    Return 0
End Function
Function NoPlayer__clinit%()
    If (NoPlayer__sinit <> 0) Then
        Return 0
    EndIf
    NoPlayer__sinit = 1
    BasicPlayer__clinit()
    NoPlayer__sv_NO_PLAYER = NoPlayer__new_0()
    Return 0
    Return 0
End Function
Function NoPlayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoPlayer__init_0%(this%)
    BasicPlayer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoPlayer__initFields(this)
    Return 0
    Return 0
End Function
Function NoPlayer__new_0%()
    Local this%
    NoPlayer__clinit()
    this = jnew(jcid_NoPlayer, jsize_NoPlayer)
    NoPlayer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoPlayer__m_close_0%(this%)
    Return 0
    Return 0
End Function
Function NoPlayer__m_getContentType_0%(this%)
    Return jgetf_NULL_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function NoPlayer__m_getControl_1__pS%(this%, p_controlType%)
    Local l_controlType%
    l_controlType = p_controlType
    Return NullControl__new_0()
    Return 0
    Return 0
End Function
Function NoPlayer__m_getControls_0%(this%)
    Return jr_newArray(0)
    Return 0
    Return 0
End Function

