; jpackage org.allbinary.media.audio
; jclass GameYouWinSound extends CompositeSound
Global GameYouWinSound__sinit% = 0
Global GameYouWinSound__sv_soundInterface% = 0
Function GameYouWinSound__sget_soundInterface%()
    GameYouWinSound__clinit()
    Return GameYouWinSound__sv_soundInterface
    Return 0
End Function
Function GameYouWinSound__sset_soundInterface%(v%)
    GameYouWinSound__clinit()
    GameYouWinSound__sv_soundInterface = v
    Return v
    Return 0
End Function
Function GameYouWinSound__clinit%()
    If (GameYouWinSound__sinit <> 0) Then
        Return 0
    EndIf
    GameYouWinSound__sinit = 1
    CompositeSound__clinit()
    GameYouWinSound__sv_soundInterface = GameYouWinSound__new_0()
    Return 0
    Return 0
End Function
Function GameYouWinSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameYouWinSound__init_0%(this%)
    CompositeSound__init_1(this, jr_str(jls_9a88d2ac8868fdbe))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameYouWinSound__initFields(this)
    Return 0
    Return 0
End Function
Function GameYouWinSound__new_0%()
    Local this%
    GameYouWinSound__clinit()
    this = jnew(jcid_GameYouWinSound, jsize_GameYouWinSound)
    GameYouWinSound__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameYouWinSound__s_getInstance_0%()
    GameYouWinSound__clinit()
    Return GameYouWinSound__sget_soundInterface()
    Return 0
    Return 0
End Function
; jstr jls_9a88d2ac8868fdbe "resource:/wav/youwin.wav"

