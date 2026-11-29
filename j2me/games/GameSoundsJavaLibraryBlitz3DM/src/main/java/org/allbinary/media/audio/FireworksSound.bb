; jpackage org.allbinary.media.audio
; jclass FireworksSound extends CompositeSound
Global FireworksSound__sinit% = 0
Global FireworksSound__sv_soundInterface% = 0
Function FireworksSound__sget_soundInterface%()
    FireworksSound__clinit()
    Return FireworksSound__sv_soundInterface
    Return 0
End Function
Function FireworksSound__sset_soundInterface%(v%)
    FireworksSound__clinit()
    FireworksSound__sv_soundInterface = v
    Return v
    Return 0
End Function
Function FireworksSound__clinit%()
    If (FireworksSound__sinit <> 0) Then
        Return 0
    EndIf
    FireworksSound__sinit = 1
    CompositeSound__clinit()
    FireworksSound__sv_soundInterface = FireworksSound__new_0()
    Return 0
    Return 0
End Function
Function FireworksSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function FireworksSound__init_0%(this%)
    CompositeSound__init_1(this, jr_str(jls_7be7202dba3574b8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FireworksSound__initFields(this)
    Return 0
    Return 0
End Function
Function FireworksSound__new_0%()
    Local this%
    FireworksSound__clinit()
    this = jnew(jcid_FireworksSound, jsize_FireworksSound)
    FireworksSound__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FireworksSound__s_getInstance_0%()
    FireworksSound__clinit()
    Return FireworksSound__sget_soundInterface()
    Return 0
    Return 0
End Function
; jstr jls_7be7202dba3574b8 "resource:/wav/fireworks.wav"

