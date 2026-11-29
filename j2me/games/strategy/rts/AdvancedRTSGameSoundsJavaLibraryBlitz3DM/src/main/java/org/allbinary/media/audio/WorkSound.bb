; jpackage org.allbinary.media.audio
; jclass WorkSound extends CompositeSound
Global WorkSound__sinit% = 0
Global WorkSound__sv_soundInterface% = 0
Function WorkSound__sget_soundInterface%()
    WorkSound__clinit()
    Return WorkSound__sv_soundInterface
    Return 0
End Function
Function WorkSound__sset_soundInterface%(v%)
    WorkSound__clinit()
    WorkSound__sv_soundInterface = v
    Return v
    Return 0
End Function
Function WorkSound__clinit%()
    If (WorkSound__sinit <> 0) Then
        Return 0
    EndIf
    WorkSound__sinit = 1
    CompositeSound__clinit()
    WorkSound__sv_soundInterface = WorkSound__new_0()
    Return 0
    Return 0
End Function
Function WorkSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function WorkSound__init_0%(this%)
    CompositeSound__init_1(this, jr_str(jls_75b7742662c6c154))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkSound__initFields(this)
    Return 0
    Return 0
End Function
Function WorkSound__new_0%()
    Local this%
    WorkSound__clinit()
    this = jnew(jcid_WorkSound, jsize_WorkSound)
    WorkSound__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkSound__s_getInstance_0%()
    WorkSound__clinit()
    Return WorkSound__sget_soundInterface()
    Return 0
    Return 0
End Function
; jstr jls_75b7742662c6c154 "resource:/wav/work.wav"

