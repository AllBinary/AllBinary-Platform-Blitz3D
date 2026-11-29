; jpackage org.allbinary.media.audio.music
; jclass MusicManager extends Object
; jfield MusicManager commonStrings commonSeps basicArrayListUtil gameTickTimeDelayHelper playerStateUtil timeDelayHelper playerListener PLAY SONG NEXT_SONG STOPPING ENDING WAITING_FOR_MEDIA_TO_END ALREADY_PLAYING ALREADY_ENDED songList currentSongSound nextSongSound reset noDuration stopped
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
    MusicManager__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_basicArrayListUtil(this, BasicArrayListUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_gameTickTimeDelayHelper(this, GameTickTimeDelayHelperFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_playerStateUtil(this, PlayerStateUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_timeDelayHelper(this, TimeDelayHelper__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_playerListener(this, MusicManagerPlayerListener__new_2(this, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_PLAY(this, jr_str(jls_3bf1527ef2de6888))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_SONG(this, jr_str(jls_8c54780ded3b7d7d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_NEXT_SONG(this, jr_concat(jgetf_NEXT(CommonLabels__s_getInstance_0()), jr_str(jls_36ec4dd020e09730)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_STOPPING(this, jr_str(jls_fc8d27f19c263dd8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_ENDING(this, jr_str(jls_5af4b3f7e1b88856))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_WAITING_FOR_MEDIA_TO_END(this, jr_str(jls_cc1f2fee4c6a9b4e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_ALREADY_PLAYING(this, jr_str(jls_2a707f7fe8285ed4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_ALREADY_ENDED(this, jr_str(jls_4dcfb5952c5907e6))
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
    MusicManager__uset_stopped(this, 1)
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
Function MusicManager__m_startNewSong_0%(this%)
    Local l_randomSongSound%
    If (MusicManager__uget_nextSongSound(this) = NoSound__s_getInstance_0()) Then
        l_randomSongSound = jm_getRandom_1__hO(MusicManager__uget_basicArrayListUtil(this), MusicManager__uget_songList(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_nextSong_3__hOII(this, l_randomSongSound, 0, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_process_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MusicManager__m_nextSong_3__pOII%(this%, p_nextSongSound%, p_leftVolume%, p_rightVolume%)
    Local l_nextSongSound%, l_leftVolume%, l_rightVolume%
    l_nextSongSound = p_nextSongSound
    l_leftVolume = p_leftVolume
    l_rightVolume = p_rightVolume
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), MusicManager__uget_NEXT_SONG(this)), jm_getResource_0(l_nextSongSound))), this, jgetf_PROCESS(MusicManager__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_nextSongSound(this, l_nextSongSound)
    jm_reset_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__uset_stopped(this, 0)
    Return 0
    Return 0
End Function
Function MusicManager__m_reset_0%(this%)
    MusicManager__uset_reset(this, 1)
    Return 0
    Return 0
End Function
Function MusicManager__m_process_0%(this%)
    Local jt_0%, jt_1%, l_endingCurrentSongSound%, l_nextSongSound%, l_startingCurrentSongSound%
    Local l_duration%, l_NO_DURATION_FOR%, jt_2%, jt_3%, l_e%, l_resource%
    Repeat
        If (MusicManager__uget_stopped(this) <> 0) Then
            Return 0
        EndIf
        If (jm_size_0(MusicManager__uget_songList(this)) = 0) Then
            Return 0
        EndIf
        jt_0 = (jm_isTime_1__hL(MusicManager__uget_timeDelayHelper(this), jgetf_startTime(MusicManager__uget_gameTickTimeDelayHelper(this))) <> 0)
        If jt_0 Then
            jt_0 = (MusicManager__uget_noDuration(this) = 0)
        EndIf
        jt_1 = (jt_0)
        If Not jt_1 Then
            jt_1 = (MusicManager__uget_reset(this) <> 0)
        EndIf
        If jt_1 Then
            MusicManager__uset_reset(this, 0)
            MusicManager__uset_noDuration(this, 0)
            l_endingCurrentSongSound = MusicManager__uget_currentSongSound(this)
            l_nextSongSound = MusicManager__uget_nextSongSound(this)
            MusicManager__uset_nextSongSound(this, NoSound__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_nextSongSound = NoSound__s_getInstance_0()) Then
                MusicManager__uset_currentSongSound(this, jm_getRandom_1__hO(BasicArrayListUtil__s_getInstance_0(), MusicManager__uget_songList(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                MusicManager__uset_currentSongSound(this, l_nextSongSound)
            EndIf
            l_startingCurrentSongSound = MusicManager__uget_currentSongSound(this)
            l_duration = jm_getDuration_0(MusicManager__uget_currentSongSound(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jsetf_delay(MusicManager__uget_timeDelayHelper(this), l_duration)
            If (l_duration <= 0) Then
                l_NO_DURATION_FOR = jr_str(jls_886081938f312471)
                PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), l_NO_DURATION_FOR), jm_getResource_0(MusicManager__uget_currentSongSound(this)))), this, jgetf_PROCESS(MusicManager__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_addPlayerListener_1__hO(jm_getPlayerP_0(MusicManager__uget_currentSongSound(this)), MusicManager__uget_playerListener(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                MusicManager__uset_noDuration(this, 1)
            EndIf
            If (l_endingCurrentSongSound <> NoSound__s_getInstance_0()) Then
                jt_2 = (l_endingCurrentSongSound = l_startingCurrentSongSound)
                If jt_2 Then
                    jt_2 = (jm_getState_0(jm_getPlayerP_0(l_endingCurrentSongSound)) = Player__sget_STARTED())
                EndIf
                If jt_2 Then
                    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), MusicManager__uget_ALREADY_PLAYING(this)), jm_getResource_0(l_endingCurrentSongSound))), this, jgetf_PROCESS(MusicManager__uget_commonStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), MusicManager__uget_STOPPING(this)), jm_getResource_0(l_endingCurrentSongSound)), MusicManager__uget_SONG(this)), l_duration)), this, jgetf_PROCESS(MusicManager__uget_commonStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_stop_0(jm_getPlayerP_0(l_endingCurrentSongSound))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_waitForStateChange_2__hOO(this, l_endingCurrentSongSound, l_startingCurrentSongSound)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    If (jm_getState_0(jm_getPlayerP_0(l_endingCurrentSongSound)) = Player__sget_STARTED()) Then
                        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), MusicManager__uget_STOPPING(this)), jm_getResource_0(l_endingCurrentSongSound)), MusicManager__uget_SONG(this)), l_duration)), this, jgetf_PROCESS(MusicManager__uget_commonStrings(this)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_stop_0(jm_getPlayerP_0(l_endingCurrentSongSound))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_waitForStateChange_2__hOO(this, l_endingCurrentSongSound, l_startingCurrentSongSound)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    Else
                        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), MusicManager__uget_ALREADY_ENDED(this)), MusicManager__uget_PLAY(this)), jm_getResource_0(l_startingCurrentSongSound))), this, jgetf_PROCESS(MusicManager__uget_commonStrings(this)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        If (AvianUtil__s_isAvian_0() <> 0) Then
                            jm_stop_0(jm_getPlayerP_0(l_endingCurrentSongSound))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            jm_stop_0(jm_getPlayerP_0(l_startingCurrentSongSound))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                        jm_start_0(jm_getPlayerP_0(l_startingCurrentSongSound))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                EndIf
            Else
                PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), MusicManager__uget_PLAY(this)), jm_getResource_0(MusicManager__uget_currentSongSound(this))), MusicManager__uget_SONG(this)), l_duration)), this, jgetf_PROCESS(MusicManager__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_start_0(jm_getPlayerP_0(MusicManager__uget_currentSongSound(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Exit
    Forever
    jt_3 = (jexc <> 0)
    If jt_3 Then
        jt_3 = (jr_catch(jcid_Exception))
    EndIf
    If jt_3 Then
        l_e = jexc
        jexc = 0
        l_resource = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (MusicManager__uget_currentSongSound(this) <> NoSound__s_getInstance_0()) Then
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
Function MusicManager__m_waitForStateChange_2__pOO%(this%, p_endingCurrentSongSound%, p_startingCurrentSongSound%)
    Local l_endingCurrentSongSound%, l_startingCurrentSongSound%
    l_endingCurrentSongSound = p_endingCurrentSongSound
    l_startingCurrentSongSound = p_startingCurrentSongSound
    While (jm_getState_0(jm_getPlayerP_0(l_endingCurrentSongSound)) = Player__sget_STARTED())
        PreLogUtil__s_put_3__hSOS(MusicManager__uget_WAITING_FOR_MEDIA_TO_END(this), this, jgetf_PROCESS(MusicManager__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Thread__s_sleep_1__hI(100)
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_convert_1__hI(MusicManager__uget_playerStateUtil(this), jm_getState_0(jm_getPlayerP_0(l_endingCurrentSongSound)))), jgetf_SPACE(MusicManager__uget_commonSeps(this))), MusicManager__uget_PLAY(this)), jm_getResource_0(l_startingCurrentSongSound))), this, jgetf_PROCESS(MusicManager__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_start_0(jm_getPlayerP_0(l_startingCurrentSongSound))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MusicManager__m_stop_0%(this%)
    Local l_currentSongSound%, jt_0%, l_e%, l_resource%
    Repeat
        l_currentSongSound = MusicManager__uget_currentSongSound(this)
        If (l_currentSongSound <> NoSound__s_getInstance_0()) Then
            MusicManager__uset_stopped(this, 1)
            PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), MusicManager__uget_ENDING(this)), jm_getResource_0(l_currentSongSound))), this, jgetf_PROCESS(MusicManager__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_stop_0(jm_getPlayerP_0(l_currentSongSound))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_setStartTime_1__hI(MusicManager__uget_timeDelayHelper(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_END(MusicManager__uget_commonStrings(this))), jm_toString_1__hO(StringUtil__s_getInstance_0(), l_currentSongSound))), this, jgetf_END(MusicManager__uget_commonStrings(this)))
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
        If (l_currentSongSound <> NoSound__s_getInstance_0()) Then
            l_resource = jm_getResource_0(l_currentSongSound)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        PreLogUtil__s_putOE_4__hSOSU(jr_concat(jgetf_EXCEPTION_LABEL(MusicManager__uget_commonStrings(this)), l_resource), this, jgetf_END(MusicManager__uget_commonStrings(this)), l_e)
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
; jclass MusicManagerPlayerListener extends Object implements PlayerListener
; jfield MusicManagerPlayerListener jouter musicManager
; jouter MusicManagerPlayerListener MusicManager
Global MusicManagerPlayerListener__sinit% = 0
Function MusicManagerPlayerListener__clinit%()
    If (MusicManagerPlayerListener__sinit <> 0) Then
        Return 0
    EndIf
    MusicManagerPlayerListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MusicManagerPlayerListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function MusicManager__init_1%(this%, p_musicManager%)
    Local l_musicManager%
    l_musicManager = p_musicManager
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MusicManager__initFields(this)
    MusicManager__uset_musicManager(this, l_musicManager)
    Return 0
    Return 0
End Function
Function MusicManager__new_1%(p_musicManager%)
    Local this%
    MusicManager__clinit()
    this = jnew(jcid_MusicManager, jsize_MusicManager)
    MusicManager__init_1(this, p_musicManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MusicManager__m_playerUpdate_3__pOSO%(this%, p_player%, p_event%, p_eventData%)
    Local l_player%, l_event%, l_eventData%, jt_0%, jt_1%
    l_player = p_player
    l_event = p_event
    l_eventData = p_eventData
    PreLogUtil__s_put_3__hSOS(l_event, this, jgetf_PROCESS(jgetf_commonStrings(MusicManager__uget_musicManager(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_event = PlayerListener__sget_END_OF_MEDIA())
    If Not jt_0 Then
        jt_0 = (l_event = PlayerListener__sget_STOPPED())
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (l_event = PlayerListener__sget_CLOSED())
    EndIf
    If jt_1 Then
        jm_reset_0(MusicManager__uget_musicManager(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_2a707f7fe8285ed4 "Already Playing: "
; jstr jls_36ec4dd020e09730 " Song: "
; jstr jls_3bf1527ef2de6888 "Play "
; jstr jls_4dcfb5952c5907e6 "Last Song already ended: "
; jstr jls_5af4b3f7e1b88856 "Ending Current Song: "
; jstr jls_886081938f312471 "No Duration for: "
; jstr jls_8c54780ded3b7d7d " for: "
; jstr jls_cc1f2fee4c6a9b4e "Waiting for media to end"
; jstr jls_fc8d27f19c263dd8 "Stopping Current Song: "

