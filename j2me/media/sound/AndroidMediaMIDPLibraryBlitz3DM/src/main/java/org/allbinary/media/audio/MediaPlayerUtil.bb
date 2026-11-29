; jpackage org.allbinary.media.audio
; jclass MediaPlayerUtil extends Object
; jfield MediaPlayerUtil logUtil
Global MediaPlayerUtil__sinit% = 0
Global MediaPlayerUtil__sv_instance% = 0
Function MediaPlayerUtil__sget_instance%()
    MediaPlayerUtil__clinit()
    Return MediaPlayerUtil__sv_instance
    Return 0
End Function
Function MediaPlayerUtil__sset_instance%(v%)
    MediaPlayerUtil__clinit()
    MediaPlayerUtil__sv_instance = v
    Return v
    Return 0
End Function
Function MediaPlayerUtil__clinit%()
    If (MediaPlayerUtil__sinit <> 0) Then
        Return 0
    EndIf
    MediaPlayerUtil__sinit = 1
    Object__clinit()
    MediaPlayerUtil__sv_instance = MediaPlayerUtil__new_0()
    Return 0
    Return 0
End Function
Function MediaPlayerUtil__initFields%(this%)
    MediaPlayerUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MediaPlayerUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MediaPlayerUtil__initFields(this)
    Return 0
End Function
Function MediaPlayerUtil__new_0%()
    Local this%
    MediaPlayerUtil__clinit()
    this = jnew(jcid_MediaPlayerUtil, jsize_MediaPlayerUtil)
    MediaPlayerUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MediaPlayerUtil__s_getInstance_0%()
    MediaPlayerUtil__clinit()
    Return MediaPlayerUtil__sget_instance()
    Return 0
    Return 0
End Function
Function MediaPlayerUtil__m_waitForMediaPlayer_1__pO%(this%, p_mediaPlayer%)
    Local l_mediaPlayer%, l_MESSAGE%, l_METHOD_NAME%, l_index%
    l_mediaPlayer = p_mediaPlayer
    l_MESSAGE = jr_str(jls_d6a1342188e4f19b)
    l_METHOD_NAME = jr_str(jls_49256b9819abacbb)
    l_index = 0
    While ((jm_isPlaying_0(l_mediaPlayer) <> 0) And (l_index < 50))
        jm_putF_3__hSOS(MediaPlayerUtil__uget_logUtil(this), l_MESSAGE, this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Exit
        EndIf
        Thread__s_sleep_1__hI(100)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (l_index + 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_49256b9819abacbb "wait"
; jstr jls_d6a1342188e4f19b "Not Stopped Waiting"

