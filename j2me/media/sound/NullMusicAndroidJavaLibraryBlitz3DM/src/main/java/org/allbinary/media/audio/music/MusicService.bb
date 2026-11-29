; jpackage org.allbinary.media.audio.music
; jclass MusicService extends BaseMusicService
Global MusicService__sinit% = 0
Function MusicService__clinit%()
    If (MusicService__sinit <> 0) Then
        Return 0
    EndIf
    MusicService__sinit = 1
    BaseMusicService__clinit()
    Return 0
    Return 0
End Function
Function MusicService__initFields%(this%)
    Return 0
    Return 0
End Function
Function MusicService__init_0%(this%)
    BaseMusicService__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MusicService__initFields(this)
    Return 0
End Function
Function MusicService__new_0%()
    Local this%
    MusicService__clinit()
    this = jnew(jcid_MusicService, jsize_MusicService)
    MusicService__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

