; jpackage org.allbinary.ag.weapon.media.audio
; jclass ExplosionBasicSound extends CompositeSound
Global ExplosionBasicSound__sinit% = 0
Global ExplosionBasicSound__sv_soundInterface% = 0
Function ExplosionBasicSound__sget_soundInterface%()
    ExplosionBasicSound__clinit()
    Return ExplosionBasicSound__sv_soundInterface
    Return 0
End Function
Function ExplosionBasicSound__sset_soundInterface%(v%)
    ExplosionBasicSound__clinit()
    ExplosionBasicSound__sv_soundInterface = v
    Return v
    Return 0
End Function
Function ExplosionBasicSound__clinit%()
    If (ExplosionBasicSound__sinit <> 0) Then
        Return 0
    EndIf
    ExplosionBasicSound__sinit = 1
    CompositeSound__clinit()
    ExplosionBasicSound__sv_soundInterface = ExplosionBasicSound__new_0()
    Return 0
    Return 0
End Function
Function ExplosionBasicSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function ExplosionBasicSound__init_0%(this%)
    CompositeSound__init_1(this, jr_str(jls_3606bfa844068b9e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ExplosionBasicSound__initFields(this)
    Return 0
    Return 0
End Function
Function ExplosionBasicSound__new_0%()
    Local this%
    ExplosionBasicSound__clinit()
    this = jnew(jcid_ExplosionBasicSound, jsize_ExplosionBasicSound)
    ExplosionBasicSound__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ExplosionBasicSound__s_getInstance_0%()
    ExplosionBasicSound__clinit()
    Return ExplosionBasicSound__sget_soundInterface()
    Return 0
    Return 0
End Function
; jstr jls_3606bfa844068b9e "resource:/wav/explosion.wav"

