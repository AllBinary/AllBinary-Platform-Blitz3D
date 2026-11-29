; jpackage org.allbinary.media.audio.music
; jclass MusicManagerFactory extends Object
Global MusicManagerFactory__sinit% = 0
Function MusicManagerFactory__clinit%()
    If (MusicManagerFactory__sinit <> 0) Then
        Return 0
    EndIf
    MusicManagerFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MusicManagerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function MusicManagerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MusicManagerFactory__initFields(this)
    Return 0
End Function
Function MusicManagerFactory__new_0%()
    Local this%
    MusicManagerFactory__clinit()
    this = jnew(jcid_MusicManagerFactory, jsize_MusicManagerFactory)
    MusicManagerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MusicManagerFactory__s_createMusicManager_1__pO%(p_soundList%)
    Local l_soundList%
    MusicManagerFactory__clinit()
    l_soundList = p_soundList
    Return MusicManager__new_2(jr_str(jls_e3a54fe8cb2bd1ad), l_soundList)
    Return 0
    Return 0
End Function
; jstr jls_e3a54fe8cb2bd1ad "MusicService"

