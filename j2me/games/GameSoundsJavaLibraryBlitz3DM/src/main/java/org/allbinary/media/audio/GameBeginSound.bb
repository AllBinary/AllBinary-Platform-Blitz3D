; jpackage org.allbinary.media.audio
; jclass GameBeginSound extends CompositeSound
Global GameBeginSound__sinit% = 0
Global GameBeginSound__sv_soundInterface% = 0
Function GameBeginSound__sget_soundInterface%()
    GameBeginSound__clinit()
    Return GameBeginSound__sv_soundInterface
    Return 0
End Function
Function GameBeginSound__sset_soundInterface%(v%)
    GameBeginSound__clinit()
    GameBeginSound__sv_soundInterface = v
    Return v
    Return 0
End Function
Function GameBeginSound__clinit%()
    If (GameBeginSound__sinit <> 0) Then
        Return 0
    EndIf
    GameBeginSound__sinit = 1
    CompositeSound__clinit()
    GameBeginSound__sv_soundInterface = GameBeginSound__new_0()
    Return 0
    Return 0
End Function
Function GameBeginSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameBeginSound__init_0%(this%)
    CompositeSound__init_1(this, jr_str(jls_e9dd42fe4549831a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameBeginSound__initFields(this)
    Return 0
    Return 0
End Function
Function GameBeginSound__new_0%()
    Local this%
    GameBeginSound__clinit()
    this = jnew(jcid_GameBeginSound, jsize_GameBeginSound)
    GameBeginSound__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameBeginSound__s_getInstance_0%()
    GameBeginSound__clinit()
    Return GameBeginSound__sget_soundInterface()
    Return 0
    Return 0
End Function
; jstr jls_e9dd42fe4549831a "resource:/wav/begin.wav"

