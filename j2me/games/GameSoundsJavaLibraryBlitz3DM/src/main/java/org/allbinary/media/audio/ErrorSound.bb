; jpackage org.allbinary.media.audio
; jclass ErrorSound extends CompositeSound
Global ErrorSound__sinit% = 0
Global ErrorSound__sv_soundInterface% = 0
Function ErrorSound__sget_soundInterface%()
    ErrorSound__clinit()
    Return ErrorSound__sv_soundInterface
    Return 0
End Function
Function ErrorSound__sset_soundInterface%(v%)
    ErrorSound__clinit()
    ErrorSound__sv_soundInterface = v
    Return v
    Return 0
End Function
Function ErrorSound__clinit%()
    If (ErrorSound__sinit <> 0) Then
        Return 0
    EndIf
    ErrorSound__sinit = 1
    CompositeSound__clinit()
    ErrorSound__sv_soundInterface = ErrorSound__new_0()
    Return 0
    Return 0
End Function
Function ErrorSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function ErrorSound__init_0%(this%)
    CompositeSound__init_1(this, jr_str(jls_d750da61f9e57155))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ErrorSound__initFields(this)
    Return 0
    Return 0
End Function
Function ErrorSound__new_0%()
    Local this%
    ErrorSound__clinit()
    this = jnew(jcid_ErrorSound, jsize_ErrorSound)
    ErrorSound__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ErrorSound__s_getInstance_0%()
    ErrorSound__clinit()
    Return ErrorSound__sget_soundInterface()
    Return 0
    Return 0
End Function
; jstr jls_d750da61f9e57155 "resource:/wav/error.wav"

