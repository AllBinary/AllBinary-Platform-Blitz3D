; jpackage org.allbinary.media.audio
; jclass AndroidMediaPlayerWrapper extends BasicPlayer
; jfield AndroidMediaPlayerWrapper logUtil mediaPlayer
Global AndroidMediaPlayerWrapper__sinit% = 0
Global AndroidMediaPlayerWrapper__sv_NULL_ANDROID_MEDIA_PLAYER_WRAPPER% = 0
Function AndroidMediaPlayerWrapper__sget_NULL_ANDROID_MEDIA_PLAYER_WRAPPER%()
    AndroidMediaPlayerWrapper__clinit()
    Return AndroidMediaPlayerWrapper__sv_NULL_ANDROID_MEDIA_PLAYER_WRAPPER
    Return 0
End Function
Function AndroidMediaPlayerWrapper__sset_NULL_ANDROID_MEDIA_PLAYER_WRAPPER%(v%)
    AndroidMediaPlayerWrapper__clinit()
    AndroidMediaPlayerWrapper__sv_NULL_ANDROID_MEDIA_PLAYER_WRAPPER = v
    Return v
    Return 0
End Function
Function AndroidMediaPlayerWrapper__clinit%()
    If (AndroidMediaPlayerWrapper__sinit <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerWrapper__sinit = 1
    BasicPlayer__clinit()
    AndroidMediaPlayerWrapper__sv_NULL_ANDROID_MEDIA_PLAYER_WRAPPER = AndroidMediaPlayerWrapper__s_createPlayerWrapper_0()
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapper__initFields%(this%)
    AndroidMediaPlayerWrapper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerWrapper__uset_mediaPlayer(this, NullAndroidCanvas__sget_NULL_MEDIA_PLAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapper__s_createPlayerWrapper_0%()
    Local jt_0%, l_e%
    AndroidMediaPlayerWrapper__clinit()
    Repeat
        Return AndroidMediaPlayerWrapper__new_1(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(RuntimeException__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapper__init_1%(this%, p_resource%)
    Local l_resource%, l_resourceUtil%, l_mediaPlayer%, jt_0%, l_e%
    l_resource = p_resource
    BasicPlayer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidMediaPlayerWrapper__initFields(this)
    Repeat
        If (l_resource = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())) Then
        Else
            l_resourceUtil = ResourceUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_mediaPlayer = MediaPlayer__s_create_2__hUI(jm_getContext_0(l_resourceUtil), jm_intValue_0(jm_getResourceId_1__hS(l_resourceUtil, l_resource)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_mediaPlayer = 0) Then
                jthrow(Exception__new_1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_f858bda14f930b6e)), l_resource), jr_str(jls_9db783a37de81e74)), jm_toString_0(jm_getResourceId_1__hS(l_resourceUtil, l_resource))))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_setMediaPlayer_1__hO(this, l_mediaPlayer)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setLooping_1__hZ(AndroidMediaPlayerWrapper__uget_mediaPlayer(this), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(AndroidMediaPlayerWrapper__uget_logUtil(this), jr_concat(jgetf_EXCEPTION_LABEL(AndroidMediaPlayerWrapper__uget_commonStrings(this)), l_resource), this, jgetf_CONSTRUCTOR(AndroidMediaPlayerWrapper__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapper__new_1%(p_resource%)
    Local this%
    AndroidMediaPlayerWrapper__clinit()
    this = jnew(jcid_AndroidMediaPlayerWrapper, jsize_AndroidMediaPlayerWrapper)
    AndroidMediaPlayerWrapper__init_1(this, p_resource)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidMediaPlayerWrapper__m_setLoopCount_1__pI%(this%, p_count%)
    Local l_count%, jt_0%
    l_count = p_count
    BasicPlayer__m_setLoopCount_1__hI(this, l_count)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (AndroidMediaPlayerWrapper__uget_mediaPlayer(this) <> NullAndroidCanvas__sget_NULL_MEDIA_PLAYER())
    If jt_0 Then
        jt_0 = (AndroidMediaPlayerWrapper__uget_mediaPlayer(this) <> 0)
    EndIf
    If jt_0 Then
        If (l_count = 0) Then
            jm_setLooping_1__hZ(AndroidMediaPlayerWrapper__uget_mediaPlayer(this), 0)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapper__m_addPlayerListener_1__pO%(this%, p_playerListener%)
    Local l_playerListener%
    l_playerListener = p_playerListener
    BasicPlayer__m_addPlayerListener_1__hO(this, l_playerListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapper__m_removePlayerListener_1__pO%(this%, p_playerListener%)
    Local l_playerListener%
    l_playerListener = p_playerListener
    BasicPlayer__m_removePlayerListener_1__hO(this, l_playerListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapper__m_getState_0%(this%)
    If (jm_isPlaying_0(AndroidMediaPlayerWrapper__uget_mediaPlayer(this)) <> 0) Then
        Return Player__sget_STARTED()
    Else
        Return Player__sget_PREFETCHED()
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapper__m_close_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_release_0(AndroidMediaPlayerWrapper__uget_mediaPlayer(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        AndroidMediaPlayerWrapper__uset_mediaPlayer(this, NullAndroidCanvas__sget_NULL_MEDIA_PLAYER())
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(AndroidMediaPlayerWrapper__uget_logUtil(this), jgetf_EXCEPTION(AndroidMediaPlayerWrapper__uget_commonStrings(this)), this, jgetf_CLOSE(AndroidMediaPlayerWrapper__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapper__m_start_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_isPlaying_0(AndroidMediaPlayerWrapper__uget_mediaPlayer(this)) <> 0) Then
            jm_pause_0(AndroidMediaPlayerWrapper__uget_mediaPlayer(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_seekTo_1__hI(AndroidMediaPlayerWrapper__uget_mediaPlayer(this), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_start_0(AndroidMediaPlayerWrapper__uget_mediaPlayer(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        BasicPlayer__m_start_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(AndroidMediaPlayerWrapper__uget_logUtil(this), jgetf_EXCEPTION(AndroidMediaPlayerWrapper__uget_commonStrings(this)), this, jgetf_START_METHOD_NAME(AndroidMediaPlayerWrapper__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapper__m_stop_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_stop_0(AndroidMediaPlayerWrapper__uget_mediaPlayer(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_prepare_0(AndroidMediaPlayerWrapper__uget_mediaPlayer(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        BasicPlayer__m_stop_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(AndroidMediaPlayerWrapper__uget_logUtil(this), jgetf_EXCEPTION(AndroidMediaPlayerWrapper__uget_commonStrings(this)), this, jr_str(jls_ef399b2d446bb37b), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapper__m_update_1__pS%(this%, p_event%)
    Local l_event%, l_size%, l_index%, jfirst_N75437%, l_listener%
    l_event = p_event
    jm_putF_3__hSOS(AndroidMediaPlayerWrapper__uget_logUtil(this), jr_concat(jr_str(jls_ca44d1d2bcce24c8), l_event), this, jgetf_UPDATE(AndroidMediaPlayerWrapper__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(AndroidMediaPlayerWrapper__uget_listenersList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N75437 = 1
    Repeat
        If (Not jfirst_N75437) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75437 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_listener = jr_aget(jgetf_objectArray(AndroidMediaPlayerWrapper__uget_listenersList(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_playerUpdate_3__hOSU(l_listener, this, l_event, jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapper__m_setVolume_2__pII%(this%, p_leftVolume%, p_rightVolume%)
    Local l_leftVolume%, l_rightVolume%
    l_leftVolume = p_leftVolume
    l_rightVolume = p_rightVolume
    jm_setVolume_2__hDD(AndroidMediaPlayerWrapper__uget_mediaPlayer(this), jd((jf((jl2d(l_leftVolume))) / jf(1120403456))), jd((jf((jl2d(l_rightVolume))) / jf(1120403456))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapper__m_getDuration_0%(this%)
    Return jm_getDuration_0(AndroidMediaPlayerWrapper__uget_mediaPlayer(this))
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapper__m_setMediaPlayer_1__pO%(this%, p_mediaPlayer%)
    Local l_mediaPlayer%
    l_mediaPlayer = p_mediaPlayer
    AndroidMediaPlayerWrapper__uset_mediaPlayer(this, l_mediaPlayer)
    Return 0
    Return 0
End Function
Function AndroidMediaPlayerWrapper__m_getMediaPlayer_0%(this%)
    Return AndroidMediaPlayerWrapper__uget_mediaPlayer(this)
    Return 0
    Return 0
End Function
; jstr jls_9db783a37de81e74 " with id: "
; jstr jls_ca44d1d2bcce24c8 "LineEvent: "
; jstr jls_ef399b2d446bb37b "stop"
; jstr jls_f858bda14f930b6e "Failed to create media player for: "

