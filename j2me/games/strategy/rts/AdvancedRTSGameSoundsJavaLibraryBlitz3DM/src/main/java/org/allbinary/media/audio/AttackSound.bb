; jpackage org.allbinary.media.audio
; jclass AttackSound extends CompositeSound
Global AttackSound__sinit% = 0
Global AttackSound__sv_soundInterface% = 0
Function AttackSound__sget_soundInterface%()
    AttackSound__clinit()
    Return AttackSound__sv_soundInterface
    Return 0
End Function
Function AttackSound__sset_soundInterface%(v%)
    AttackSound__clinit()
    AttackSound__sv_soundInterface = v
    Return v
    Return 0
End Function
Function AttackSound__clinit%()
    If (AttackSound__sinit <> 0) Then
        Return 0
    EndIf
    AttackSound__sinit = 1
    CompositeSound__clinit()
    AttackSound__sv_soundInterface = AttackSound__new_0()
    Return 0
    Return 0
End Function
Function AttackSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function AttackSound__init_0%(this%)
    CompositeSound__init_1(this, jr_str(jls_9f192139b33f0615))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AttackSound__initFields(this)
    Return 0
    Return 0
End Function
Function AttackSound__new_0%()
    Local this%
    AttackSound__clinit()
    this = jnew(jcid_AttackSound, jsize_AttackSound)
    AttackSound__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AttackSound__s_getInstance_0%()
    AttackSound__clinit()
    Return AttackSound__sget_soundInterface()
    Return 0
    Return 0
End Function
; jstr jls_9f192139b33f0615 "resource:/wav/attack.wav"

