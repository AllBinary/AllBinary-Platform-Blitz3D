; jpackage org.allbinary.media.audio.music
; jclass MusicStrings extends Object
; jfield MusicStrings SONG_EXTRA LEFT_VOLUME RIGHT_VOLUME
Global MusicStrings__sinit% = 0
Global MusicStrings__sv_instance% = 0
Function MusicStrings__sget_instance%()
    MusicStrings__clinit()
    Return MusicStrings__sv_instance
    Return 0
End Function
Function MusicStrings__sset_instance%(v%)
    MusicStrings__clinit()
    MusicStrings__sv_instance = v
    Return v
    Return 0
End Function
Function MusicStrings__clinit%()
    If (MusicStrings__sinit <> 0) Then
        Return 0
    EndIf
    MusicStrings__sinit = 1
    Object__clinit()
    MusicStrings__sv_instance = MusicStrings__new_0()
    Return 0
    Return 0
End Function
Function MusicStrings__initFields%(this%)
    MusicStrings__uset_SONG_EXTRA(this, jr_str(jls_c184d7ee5f39c2a4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicStrings__uset_LEFT_VOLUME(this, jr_str(jls_cf741bc311adff32))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicStrings__uset_RIGHT_VOLUME(this, jr_str(jls_fcb6a7600df54ae3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MusicStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MusicStrings__initFields(this)
    Return 0
End Function
Function MusicStrings__new_0%()
    Local this%
    MusicStrings__clinit()
    this = jnew(jcid_MusicStrings, jsize_MusicStrings)
    MusicStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MusicStrings__s_getInstance_0%()
    MusicStrings__clinit()
    Return MusicStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_c184d7ee5f39c2a4 "SONG"
; jstr jls_cf741bc311adff32 "LEFT_VOLUME"
; jstr jls_fcb6a7600df54ae3 "RIGHT_VOLUME"

