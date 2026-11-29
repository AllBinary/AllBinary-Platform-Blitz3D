; jpackage org.allbinary.media.audio
; jclass NoSound extends Sound
Global NoSound__sinit% = 0
Global NoSound__sv_instance% = 0
Function NoSound__sget_instance%()
    NoSound__clinit()
    Return NoSound__sv_instance
    Return 0
End Function
Function NoSound__sset_instance%(v%)
    NoSound__clinit()
    NoSound__sv_instance = v
    Return v
    Return 0
End Function
Function NoSound__clinit%()
    If (NoSound__sinit <> 0) Then
        Return 0
    EndIf
    NoSound__sinit = 1
    Sound__clinit()
    NoSound__sv_instance = NoSound__new_0()
    Return 0
    Return 0
End Function
Function NoSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoSound__s_getInstance_0%()
    NoSound__clinit()
    Return NoSound__sget_instance()
    Return 0
    Return 0
End Function
Function NoSound__init_0%(this%)
    Sound__init_1(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoSound__initFields(this)
    jm_setPlayerP_1__hU(this, NoPlayer__sget_NO_PLAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoSound__new_0%()
    Local this%
    NoSound__clinit()
    this = jnew(jcid_NoSound, jsize_NoSound)
    NoSound__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

