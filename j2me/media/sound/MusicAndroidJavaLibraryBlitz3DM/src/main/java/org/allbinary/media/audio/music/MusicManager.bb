; jpackage org.allbinary.media.audio.music
; jclass MusicManager extends Object
; jfield MusicManager PLAY FOR commonStrings musicStrings commonStateStrings basicArrayListUtil resourceUtil androidServicesUtil gameTickTimeDelayHelper timeDelayHelper timeDelayHelper2 songList currentSongSound nextSongSound leftVolume rightVolume musicServiceClass currentIntent
Global MusicManager__sinit% = 0
Function MusicManager__clinit%()
    If (MusicManager__sinit <> 0) Then
        Return 0
    EndIf
    MusicManager__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MusicManager__initFields%(this%)
    MusicManager__uset_PLAY(this, jr_str(jls_3bf1527ef2de6888))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_FOR(this, jr_str(jls_8c54780ded3b7d7d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_musicStrings(this, MusicStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_commonStateStrings(this, CommonStateStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_basicArrayListUtil(this, BasicArrayListUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_resourceUtil(this, ResourceUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_androidServicesUtil(this, AndroidServicesUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_gameTickTimeDelayHelper(this, GameTickTimeDelayHelperFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_timeDelayHelper(this, TimeDelayHelper__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_timeDelayHelper2(this, TimeDelayHelper__new_1(1200))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_currentSongSound(this, NoSound__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_nextSongSound(this, NoSound__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_leftVolume(this, 100)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_rightVolume(this, 100)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MusicManager__init_2%(this%, p_musicServiceClass%, p_songList%)
    Local l_musicServiceClass%, l_songList%
    l_musicServiceClass = p_musicServiceClass
    l_songList = p_songList
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__initFields(this)
    PreLogUtil__s_put_3__hSOS(jr_concat(jgetf_CONTEXT(MusicManager__uget_commonStateStrings(this)), jr_strOf(jm_getContext_0(MusicManager__uget_resourceUtil(this)))), this, jgetf_CONSTRUCTOR(MusicManager__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_musicServiceClass(this, l_musicServiceClass)
    MusicManager__uset_currentIntent(this, Intent__new_2(jm_getContext_0(MusicManager__uget_resourceUtil(this)), l_musicServiceClass))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_songList(this, l_songList)
    Return 0
    Return 0
End Function
Function MusicManager__new_2%(p_musicServiceClass%, p_songList%)
    Local this%
    MusicManager__clinit()
    this = jnew(jcid_MusicManager, jsize_MusicManager)
    MusicManager__init_2(this, p_musicServiceClass, p_songList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MusicManager__m_nextSong_3__pOII%(this%, p_nextSongSound%, p_leftVolume%, p_rightVolume%)
    Local l_nextSongSound%, l_leftVolume%, l_rightVolume%
    l_nextSongSound = p_nextSongSound
    l_leftVolume = p_leftVolume
    l_rightVolume = p_rightVolume
    If (l_nextSongSound = 0) Then
        l_nextSongSound = NoSound__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    MusicManager__uset_nextSongSound(this, l_nextSongSound)
    MusicManager__uset_leftVolume(this, l_leftVolume)
    MusicManager__uset_rightVolume(this, l_rightVolume)
    jm_reset_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MusicManager__m_reset_0%(this%)
    jsetf_delay(MusicManager__uget_timeDelayHelper(this), 0)
    Return 0
    Return 0
End Function
Function MusicManager__m_process_0%(this%)
    If (jm_size_0(MusicManager__uget_songList(this)) = 0) Then
        Return 0
    EndIf
    If (jm_isTime_1__hL(MusicManager__uget_timeDelayHelper(this), jgetf_startTime(MusicManager__uget_gameTickTimeDelayHelper(this))) <> 0) Then
        jm_startNewSong_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jm_isTime_1__hL(MusicManager__uget_timeDelayHelper2(this), jgetf_startTime(MusicManager__uget_gameTickTimeDelayHelper(this))) <> 0) Then
        If (jm_isServiceRunning_1__hS(MusicManager__uget_androidServicesUtil(this), jm_getName_0(MusicManager__uget_musicServiceClass(this))) <> 0) Then
        Else
            jm_startNewSong_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function MusicManager__m_show_0%(this%)
    Local l_index%, jfirst_N71307%, l_sound%, l_duration%
    l_index = jm_size_0(MusicManager__uget_songList(this))
    jfirst_N71307 = 1
    Repeat
        jfirst_N71307 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_sound = jm_get_1__hI(MusicManager__uget_songList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_duration = jm_getDuration_0(l_sound)
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), MusicManager__uget_PLAY(this)), jm_getResource_0(l_sound)), MusicManager__uget_FOR(this)), l_duration)), this, jgetf_PROCESS(MusicManager__uget_commonStrings(this)))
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
Function MusicManager__m_startNewSong_0%(this%)
    Local l_duration%, jt_0%, l_e%, l_resource%
    Repeat
        jm_stopService_1__hO(jm_getContext_0(MusicManager__uget_resourceUtil(this)), MusicManager__uget_currentIntent(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (MusicManager__uget_nextSongSound(this) = NoSound__s_getInstance_0()) Then
            MusicManager__uset_currentSongSound(this, jm_getRandom_1__hO(MusicManager__uget_basicArrayListUtil(this), MusicManager__uget_songList(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            MusicManager__uset_currentSongSound(this, MusicManager__uget_nextSongSound(this))
            MusicManager__uset_nextSongSound(this, NoSound__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_duration = jm_getDuration_0(MusicManager__uget_currentSongSound(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), MusicManager__uget_PLAY(this)), jm_getResource_0(MusicManager__uget_currentSongSound(this))), MusicManager__uget_FOR(this)), l_duration)), this, jgetf_PROCESS(MusicManager__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jsetf_delay(MusicManager__uget_timeDelayHelper(this), l_duration)
        jm_putExtra_2__hSI(MusicManager__uget_currentIntent(this), jgetf_SONG_EXTRA(MusicManager__uget_musicStrings(this)), jm_intValue_0(jm_getResourceId_1__hS(MusicManager__uget_resourceUtil(this), jm_getResource_0(MusicManager__uget_currentSongSound(this)))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putExtra_2__hSI(MusicManager__uget_currentIntent(this), jgetf_LEFT_VOLUME(MusicManager__uget_musicStrings(this)), MusicManager__uget_leftVolume(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putExtra_2__hSI(MusicManager__uget_currentIntent(this), jgetf_RIGHT_VOLUME(MusicManager__uget_musicStrings(this)), MusicManager__uget_rightVolume(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_startService_1__hO(jm_getContext_0(MusicManager__uget_resourceUtil(this)), MusicManager__uget_currentIntent(this))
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
        l_resource = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (MusicManager__uget_currentSongSound(this) <> 0) Then
            l_resource = jm_getResource_0(MusicManager__uget_currentSongSound(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        PreLogUtil__s_putOE_4__hSOSU(jr_concat(jgetf_EXCEPTION_LABEL(MusicManager__uget_commonStrings(this)), l_resource), this, jgetf_PROCESS(MusicManager__uget_commonStrings(this)), l_e)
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
Function MusicManager__m_stop_0%(this%)
    jm_stopService_1__hO(jm_getContext_0(MusicManager__uget_resourceUtil(this)), MusicManager__uget_currentIntent(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MusicManager__s_pause_2__pOO%(p_activity%, p_musicServiceClass%)
    Local l_activity%, l_musicServiceClass%, l_commonStateStrings%, l_musicPauseIntent%
    MusicManager__clinit()
    l_activity = p_activity
    l_musicServiceClass = p_musicServiceClass
    l_commonStateStrings = CommonStateStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_musicPauseIntent = Intent__new_2(l_activity, l_musicServiceClass)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putExtra_2__hSI(l_musicPauseIntent, jgetf_ON_START_COMMAND(l_commonStateStrings), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_startService_1__hO(l_activity, l_musicPauseIntent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MusicManager__s_resume_2__pOO%(p_activity%, p_musicServiceClass%)
    Local l_activity%, l_musicServiceClass%, l_commonStateStrings%, l_musicResumeIntent%
    MusicManager__clinit()
    l_activity = p_activity
    l_musicServiceClass = p_musicServiceClass
    If (jm_isServiceRunning_1__hS(AndroidServicesUtil__s_getInstance_0(), jm_getName_0(l_musicServiceClass)) <> 0) Then
        l_commonStateStrings = CommonStateStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_musicResumeIntent = Intent__new_2(l_activity, l_musicServiceClass)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putExtra_2__hSI(l_musicResumeIntent, jgetf_ON_START_COMMAND(l_commonStateStrings), 2)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_startService_1__hO(l_activity, l_musicResumeIntent)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_3bf1527ef2de6888 "Play "
; jstr jls_8c54780ded3b7d7d " for: "

