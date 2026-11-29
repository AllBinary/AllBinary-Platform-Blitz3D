; jpackage org.allbinary.media.audio.music
; jclass BaseMusicService extends Service
; jfield BaseMusicService logUtil commonStrings commonStateStrings ALREADY_PLAYING WAITING_FOR_MUSIC_TO_END player songId leftVolume rightVolume
Global BaseMusicService__sinit% = 0
Function BaseMusicService__clinit%()
    If (BaseMusicService__sinit <> 0) Then
        Return 0
    EndIf
    BaseMusicService__sinit = 1
    Service__clinit()
    Return 0
    Return 0
End Function
Function BaseMusicService__initFields%(this%)
    BaseMusicService__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseMusicService__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseMusicService__uset_commonStateStrings(this, CommonStateStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseMusicService__uset_ALREADY_PLAYING(this, jr_str(jls_36e1a53c01881ca8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseMusicService__uset_WAITING_FOR_MUSIC_TO_END(this, jr_str(jls_509ce892010b8e3e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseMusicService__uset_player(this, NullAndroidCanvas__sget_NULL_MEDIA_PLAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseMusicService__uset_songId(this, ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseMusicService__uset_leftVolume(this, ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseMusicService__uset_rightVolume(this, ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseMusicService__init_0%(this%)
    Service__init_0(this)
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
Function BaseMusicService__m_onBind_1__pO%(this%, p_intent%)
    Local l_intent%
    l_intent = p_intent
    jm_putF_3__hSOS(BaseMusicService__uget_logUtil(this), jgetf_START(BaseMusicService__uget_commonStrings(this)), this, jgetf_BIND(BaseMusicService__uget_commonStateStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function BaseMusicService__m_onCreate_0%(this%)
    jm_putF_3__hSOS(BaseMusicService__uget_logUtil(this), jgetf_START(BaseMusicService__uget_commonStrings(this)), this, jgetf_CREATE(BaseMusicService__uget_commonStateStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseMusicService__m_onDestroy_0%(this%)
    jm_putF_3__hSOS(BaseMusicService__uget_logUtil(this), jgetf_START(BaseMusicService__uget_commonStrings(this)), this, jgetf_DESTROY(BaseMusicService__uget_commonStateStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (BaseMusicService__uget_player(this) <> NullAndroidCanvas__sget_NULL_MEDIA_PLAYER()) Then
        jm_putF_3__hSOS(BaseMusicService__uget_logUtil(this), jgetf_START(BaseMusicService__uget_commonStrings(this)), this, jgetf_PAUSE(BaseMusicService__uget_commonStateStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_stop_0(BaseMusicService__uget_player(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_reset_0(BaseMusicService__uget_player(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_release_0(BaseMusicService__uget_player(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BaseMusicService__m_pause_0%(this%)
    If (BaseMusicService__uget_player(this) <> NullAndroidCanvas__sget_NULL_MEDIA_PLAYER()) Then
        jm_putF_3__hSOS(BaseMusicService__uget_logUtil(this), jgetf_START(BaseMusicService__uget_commonStrings(this)), this, jgetf_PAUSE(BaseMusicService__uget_commonStateStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_pause_0(BaseMusicService__uget_player(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BaseMusicService__m_resume_0%(this%)
    Local jt_0%
    jt_0 = (BaseMusicService__uget_player(this) <> NullAndroidCanvas__sget_NULL_MEDIA_PLAYER())
    If jt_0 Then
        jt_0 = (jm_isPlaying_0(BaseMusicService__uget_player(this)) = 0)
    EndIf
    If jt_0 Then
        jm_putF_3__hSOS(BaseMusicService__uget_logUtil(this), jgetf_START(BaseMusicService__uget_commonStrings(this)), this, jgetf_RESUME(BaseMusicService__uget_commonStateStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_start_0(BaseMusicService__uget_player(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BaseMusicService__m_start_0%(this%)
    BaseMusicService__uset_player(this, MediaPlayer__s_create_2__hOI(this, BaseMusicService__uget_songId(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVolume_2__hDD(BaseMusicService__uget_player(this), jd((jf((jl2d(BaseMusicService__uget_leftVolume(this)))) / jf(1120403456))), jd((jf((jl2d(BaseMusicService__uget_rightVolume(this)))) / jf(1120403456))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLooping_1__hZ(BaseMusicService__uget_player(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_start_0(BaseMusicService__uget_player(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseMusicService__m_onStart_2__pOI%(this%, p_intent%, p_startid%)
    Local l_intent%, l_startid%
    l_intent = p_intent
    l_startid = p_startid
    jm_onStartCommandIntent_1__hO(this, l_intent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(BaseMusicService__uget_logUtil(this), jgetf_START(BaseMusicService__uget_commonStrings(this)), this, jgetf_START(BaseMusicService__uget_commonStateStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseMusicService__m_onStartCommand_3__pOII%(this%, p_intent%, p_flags%, p_startId%)
    Local l_intent%, l_flags%, l_startId%
    l_intent = p_intent
    l_flags = p_flags
    l_startId = p_startId
    jm_onStartCommandIntent_1__hO(this, l_intent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Service__sget_START_STICKY()
    Return 0
    Return 0
End Function
Function BaseMusicService__m_onStartCommandIntent_1__pO%(this%, p_intent%)
    Local l_intent%, l_musicStrings%, l_command%, jt_0%, l_player%, l_runnable%, l_thread%
    l_intent = p_intent
    jm_putF_3__hSOS(BaseMusicService__uget_logUtil(this), jgetf_START(BaseMusicService__uget_commonStrings(this)), this, jgetf_ON_START_COMMAND(BaseMusicService__uget_commonStateStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_musicStrings = MusicStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_intent <> 0) Then
        l_command = jm_getIntExtra_2__hSI(l_intent, jgetf_ON_START_COMMAND(BaseMusicService__uget_commonStateStrings(this)), ($FFFFFFFF))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(BaseMusicService__uget_logUtil(this), jr_concat(jgetf_COMMAND_LABEL(CommonLabels__s_getInstance_0()), jr_strOfLong(l_command)), this, jgetf_ON_START_COMMAND(BaseMusicService__uget_commonStateStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_command = 1) Then
            jm_pause_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return 0
        ElseIf (l_command = 2) Then
            jm_resume_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return 0
        Else
            BaseMusicService__uset_songId(this, jm_getIntExtra_2__hSI(l_intent, jgetf_SONG_EXTRA(l_musicStrings), ($FFFFFFFF)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            BaseMusicService__uset_leftVolume(this, jm_getIntExtra_2__hSI(l_intent, jgetf_LEFT_VOLUME(l_musicStrings), ($FFFFFFFF)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            BaseMusicService__uset_rightVolume(this, jm_getIntExtra_2__hSI(l_intent, jgetf_RIGHT_VOLUME(l_musicStrings), ($FFFFFFFF)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jthrow(RuntimeException__new_1(jr_str(jls_1d1efc388f0ac88f)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (BaseMusicService__uget_songId(this) <> ($FFFFFFFF)) Then
        System__s_gc_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jt_0 = (BaseMusicService__uget_player(this) <> NullAndroidCanvas__sget_NULL_MEDIA_PLAYER())
        If jt_0 Then
            jt_0 = (jm_isPlaying_0(BaseMusicService__uget_player(this)) <> 0)
        EndIf
        If jt_0 Then
            l_player = BaseMusicService__uget_player(this)
            jm_putF_3__hSOS(BaseMusicService__uget_logUtil(this), BaseMusicService__uget_ALREADY_PLAYING(this), this, jgetf_ON_START_COMMAND(BaseMusicService__uget_commonStateStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_runnable = MusicRunnable__new_3(this, l_player, l_intent)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_thread = Thread__new_1(l_runnable)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_start_0(l_thread)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return 0
        EndIf
        jm_start_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jclass MusicRunnable extends Service
; jfield MusicRunnable baseMusicService player intent
; jouter MusicRunnable BaseMusicService
Global MusicRunnable__sinit% = 0
Function MusicRunnable__clinit%()
    If (MusicRunnable__sinit <> 0) Then
        Return 0
    EndIf
    MusicRunnable__sinit = 1
    Service__clinit()
    Return 0
    Return 0
End Function
Function MusicRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function BaseMusicService__init_3%(this%, p_baseMusicService%, p_player%, p_intent%)
    Local l_baseMusicService%, l_player%, l_intent%
    l_baseMusicService = p_baseMusicService
    l_player = p_player
    l_intent = p_intent
    Service__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseMusicService__initFields(this)
    BaseMusicService__uset_baseMusicService(this, l_baseMusicService)
    BaseMusicService__uset_player(this, l_player)
    BaseMusicService__uset_intent(this, l_intent)
    Return 0
    Return 0
End Function
Function BaseMusicService__new_3%(p_baseMusicService%, p_player%, p_intent%)
    Local this%
    BaseMusicService__clinit()
    this = jnew(jcid_BaseMusicService, jsize_BaseMusicService)
    BaseMusicService__init_3(this, p_baseMusicService, p_player, p_intent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseMusicService__m_run_0%(this%)
    Local l_logUtil%, l_commonStrings%, l_commonStateStrings%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStateStrings = CommonStateStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        While (jm_isPlaying_0(BaseMusicService__uget_player(this)) <> 0)
            jm_putF_3__hSOS(l_logUtil, jgetf_WAITING_FOR_MUSIC_TO_END(BaseMusicService__uget_baseMusicService(this)), this, jgetf_ON_START_COMMAND(l_commonStateStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
            Thread__s_sleep_1__hI(1200)
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_onStartCommandIntent_1__hO(BaseMusicService__uget_baseMusicService(this), BaseMusicService__uget_intent(this))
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
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), this, jgetf_ON_START_COMMAND(l_commonStateStrings), l_e)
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
; jstr jls_1d1efc388f0ac88f "Started service without intent"
; jstr jls_36e1a53c01881ca8 "This is one song per music service"
; jstr jls_509ce892010b8e3e "Waiting for music to end"

