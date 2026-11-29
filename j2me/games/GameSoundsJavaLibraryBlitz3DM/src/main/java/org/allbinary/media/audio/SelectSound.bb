; jpackage org.allbinary.media.audio
; jclass SelectSound extends CompositeSound
Global SelectSound__sinit% = 0
Global SelectSound__sv_soundInterface% = 0
Function SelectSound__sget_soundInterface%()
    SelectSound__clinit()
    Return SelectSound__sv_soundInterface
    Return 0
End Function
Function SelectSound__sset_soundInterface%(v%)
    SelectSound__clinit()
    SelectSound__sv_soundInterface = v
    Return v
    Return 0
End Function
Function SelectSound__clinit%()
    If (SelectSound__sinit <> 0) Then
        Return 0
    EndIf
    SelectSound__sinit = 1
    CompositeSound__clinit()
    SelectSound__sv_soundInterface = SelectSound__new_0()
    Return 0
    Return 0
End Function
Function SelectSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function SelectSound__init_0%(this%)
    CompositeSound__init_1(this, jr_str(jls_9beb43d010fd279a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectSound__initFields(this)
    Return 0
    Return 0
End Function
Function SelectSound__new_0%()
    Local this%
    SelectSound__clinit()
    this = jnew(jcid_SelectSound, jsize_SelectSound)
    SelectSound__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SelectSound__s_getInstance_0%()
    SelectSound__clinit()
    Return SelectSound__sget_soundInterface()
    Return 0
    Return 0
End Function
; jstr jls_9beb43d010fd279a "resource:/wav/select.wav"

