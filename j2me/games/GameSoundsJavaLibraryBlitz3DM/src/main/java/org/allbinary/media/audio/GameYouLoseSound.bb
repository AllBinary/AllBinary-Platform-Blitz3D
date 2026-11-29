; jpackage org.allbinary.media.audio
; jclass GameYouLoseSound extends CompositeSound
Global GameYouLoseSound__sinit% = 0
Global GameYouLoseSound__sv_soundInterface% = 0
Function GameYouLoseSound__sget_soundInterface%()
    GameYouLoseSound__clinit()
    Return GameYouLoseSound__sv_soundInterface
    Return 0
End Function
Function GameYouLoseSound__sset_soundInterface%(v%)
    GameYouLoseSound__clinit()
    GameYouLoseSound__sv_soundInterface = v
    Return v
    Return 0
End Function
Function GameYouLoseSound__clinit%()
    If (GameYouLoseSound__sinit <> 0) Then
        Return 0
    EndIf
    GameYouLoseSound__sinit = 1
    CompositeSound__clinit()
    GameYouLoseSound__sv_soundInterface = GameYouLoseSound__new_0()
    Return 0
    Return 0
End Function
Function GameYouLoseSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameYouLoseSound__init_0%(this%)
    CompositeSound__init_1(this, jr_str(jls_e3170df31ee9f8fb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameYouLoseSound__initFields(this)
    Return 0
    Return 0
End Function
Function GameYouLoseSound__new_0%()
    Local this%
    GameYouLoseSound__clinit()
    this = jnew(jcid_GameYouLoseSound, jsize_GameYouLoseSound)
    GameYouLoseSound__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameYouLoseSound__s_getInstance_0%()
    GameYouLoseSound__clinit()
    Return GameYouLoseSound__sget_soundInterface()
    Return 0
    Return 0
End Function
; jstr jls_e3170df31ee9f8fb "resource:/wav/youlose.wav"

