; jpackage org.allbinary.media.audio.music
; jclass BaseMusicService extends Object
Global BaseMusicService__sinit% = 0
Function BaseMusicService__clinit%()
    If (BaseMusicService__sinit <> 0) Then
        Return 0
    EndIf
    BaseMusicService__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BaseMusicService__initFields%(this%)
    Return 0
    Return 0
End Function
Function BaseMusicService__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BaseMusicService__initFields(this)
    Return 0
End Function
Function BaseMusicService__new_0%()
    Local this%
    BaseMusicService__clinit()
    this = jnew(jcid_BaseMusicService, jsize_BaseMusicService)
    BaseMusicService__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

