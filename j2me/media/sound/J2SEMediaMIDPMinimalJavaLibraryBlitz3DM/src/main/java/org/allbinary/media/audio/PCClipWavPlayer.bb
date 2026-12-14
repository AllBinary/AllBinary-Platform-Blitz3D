; jpackage org.allbinary.media.audio
; jclass PCClipWavPlayer extends BasicPlayer implements LineListener
; jfield PCClipWavPlayer logUtil audioInputStream clip
Global PCClipWavPlayer__sinit% = 0
Function PCClipWavPlayer__clinit%()
    If (PCClipWavPlayer__sinit <> 0) Then
        Return 0
    EndIf
    PCClipWavPlayer__sinit = 1
    BasicPlayer__clinit()
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__initFields%(this%)
    PCClipWavPlayer__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__init_1%(this%, p_inputStream%)
    Local l_inputStream%, l_audioInputStream%, l_clip%, jt_0%, l_e%
    l_inputStream = p_inputStream
    BasicPlayer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCClipWavPlayer__initFields(this)
    l_audioInputStream = AudioInputStream__new_3(ByteArrayInputStream__new_1(jgetf_NULL_BYTE_ARRAY(NullUtil__s_getInstance_0())), NullAudioFormat__sget_NULL_AUDIO_FORMAT(), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_clip = NullClip__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_audioInputStream = AudioSystem__s_getAudioInputStream_1__hO__xInputStream(l_inputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_clip = jm_create_1__hO__xAudioInputStream(this, l_audioInputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_clip = 0) Then
            jm_put_4__hSOSO(PCClipWavPlayer__uget_logUtil(this), jr_str(jls_aee6c7ba30321d73), this, jgetf_CONSTRUCTOR(PCClipWavPlayer__uget_commonStrings(this)), Exception__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            jthrow(RuntimeException__new_0())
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
        jm_put_4__hSOSU(PCClipWavPlayer__uget_logUtil(this), jgetf_EXCEPTION(PCClipWavPlayer__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(PCClipWavPlayer__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCClipWavPlayer__uset_audioInputStream(this, l_audioInputStream)
    PCClipWavPlayer__uset_clip(this, l_clip)
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__new_1%(p_inputStream%)
    Local this%
    PCClipWavPlayer__clinit()
    this = jnew(jcid_PCClipWavPlayer, jsize_PCClipWavPlayer)
    PCClipWavPlayer__init_1(this, p_inputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PCClipWavPlayer__m_close_0%(this%)
    jm_runTask_1__hO__xARunnable(MusicThreadPool__s_getInstance_0(), PCClipWavPlayer_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__m_close2_0%(this%)
    jm_drain_0(PCClipWavPlayer__uget_clip(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_flush_0(PCClipWavPlayer__uget_clip(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_close_0(PCClipWavPlayer__uget_clip(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__m_getContentType_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__m_start_0%(this%)
    jm_runTask_1__hO__xARunnable(MusicThreadPool__s_getInstance_0(), PCClipWavPlayer_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__m_start2_0%(this%)
    jm_setFramePosition_1__hI(PCClipWavPlayer__uget_clip(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_loop_1__hI(PCClipWavPlayer__uget_clip(this), jm_getLoopCount_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_start_0(PCClipWavPlayer__uget_clip(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPlayer__m_start_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__m_create_1__pO%(this%, p_audioInputStream%)
    Local l_audioInputStream%, l_clip%
    l_audioInputStream = p_audioInputStream
    l_clip = AudioSystem__s_getClip_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addLineListener_1__hO(l_clip, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_open_1__hO__xAudioInputStream(l_clip, l_audioInputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_clip
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__m_stop_0%(this%)
    jm_runTask_1__hO__xARunnable(MusicThreadPool__s_getInstance_0(), PCClipWavPlayer_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__m_stop2_0%(this%)
    jm_stop_0(PCClipWavPlayer__uget_clip(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPlayer__m_stop_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__m_getControl_1__pS%(this%, p_controlType%)
    Local l_controlType%
    l_controlType = p_controlType
    Return NullControl__new_0()
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__m_getControls_0%(this%)
    Return jr_newArray(0)
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__m_setVolume_2__pII%(this%, p_leftVolume%, p_rightVolume%)
    Local l_leftVolume%, l_rightVolume%
    l_leftVolume = p_leftVolume
    l_rightVolume = p_rightVolume
    jm_setVolumeF_1__hD(this, jd((jf((jl2d(l_leftVolume))) / jf(1120403456))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__m_getVolume_0%(this%)
    Local l_masterGainFloatControl%
    l_masterGainFloatControl = jm_getControl_1__hU(PCClipWavPlayer__uget_clip(this), jgetf_MASTER_GAIN(FloatControl__sget_Type()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Math__s_pow_2(1092616192, jl2d(jd((jf(jm_getValue_0(l_masterGainFloatControl)) / jf(1101004800)))))
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__m_setVolumeF_1__pD%(this%, p_volume%)
    Local l_volume%, l_masterGainFloatControl%
    l_volume = p_volume
    If ((jf(l_volume) < jf(0)) Or (jf(l_volume) > jf(1065353216))) Then
        jthrow(IllegalArgumentException__new_1(jr_concat(jr_str(jls_332424be4a255f40), jr_strOfFloat(l_volume))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_masterGainFloatControl = jm_getControl_1__hU(PCClipWavPlayer__uget_clip(this), jgetf_MASTER_GAIN(FloatControl__sget_Type()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setValue_1__hD(l_masterGainFloatControl, jd((jf(1101004800) * jf(Math__s_log10_1(l_volume)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__m_getDuration_0%(this%)
    Return jldiv(jm_getMicrosecondLength_0(PCClipWavPlayer__uget_clip(this)), 1000)
    Return 0
    Return 0
End Function
Function PCClipWavPlayer__m_update_1__pO%(this%, p_event%)
    Local l_event%, l_size%, l_index%, jfirst_N85747%, l_listener%
    l_event = p_event
    If (jm_equals_1__hU(jm_getType_0(l_event), jgetf_STOP(LineEvent__sget_Type())) <> 0) Then
        l_size = jm_size_0(PCClipWavPlayer__uget_listenersList(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N85747 = 1
        Repeat
            If (Not jfirst_N85747) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N85747 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_listener = jm_get_1__hI(PCClipWavPlayer__uget_listenersList(this), l_size)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_playerUpdate_3__hOSN(l_listener, this, PlayerListener__sget_END_OF_MEDIA(), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jclass PCClipWavPlayer_1 extends ARunnable
; jfield PCClipWavPlayer_1 jouter
; jouter PCClipWavPlayer_1 PCClipWavPlayer
Function PCClipWavPlayer_1__clinit%()
    Return 0
    Return 0
End Function
Function PCClipWavPlayer_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function PCClipWavPlayer_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_PCClipWavPlayer_1, jsize_PCClipWavPlayer_1)
    PCClipWavPlayer_1__uset_jouter(this, p_jouter)
    ARunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCClipWavPlayer_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PCClipWavPlayer_1__m_run_0%(this%)
    Local jt_0%, l_e%
    Repeat
        PCClipWavPlayer_1__u_close2_0(this)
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
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(PCClipWavPlayer_1__uget_commonStrings(this)), this, jgetf_PROCESS(PCClipWavPlayer_1__uget_commonStrings(this)), l_e)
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
; jclass PCClipWavPlayer_2 extends ARunnable
; jfield PCClipWavPlayer_2 jouter
; jouter PCClipWavPlayer_2 PCClipWavPlayer
Function PCClipWavPlayer_2__clinit%()
    Return 0
    Return 0
End Function
Function PCClipWavPlayer_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function PCClipWavPlayer_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_PCClipWavPlayer_2, jsize_PCClipWavPlayer_2)
    PCClipWavPlayer_2__uset_jouter(this, p_jouter)
    ARunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCClipWavPlayer_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PCClipWavPlayer_2__m_run_0%(this%)
    Local jt_0%, l_e%
    Repeat
        PCClipWavPlayer_2__u_start2_0(this)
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
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(PCClipWavPlayer_2__uget_commonStrings(this)), this, jgetf_PROCESS(PCClipWavPlayer_2__uget_commonStrings(this)), l_e)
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
; jclass PCClipWavPlayer_3 extends ARunnable
; jfield PCClipWavPlayer_3 jouter
; jouter PCClipWavPlayer_3 PCClipWavPlayer
Function PCClipWavPlayer_3__clinit%()
    Return 0
    Return 0
End Function
Function PCClipWavPlayer_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function PCClipWavPlayer_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_PCClipWavPlayer_3, jsize_PCClipWavPlayer_3)
    PCClipWavPlayer_3__uset_jouter(this, p_jouter)
    ARunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PCClipWavPlayer_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PCClipWavPlayer_3__m_run_0%(this%)
    Local jt_0%, l_e%
    Repeat
        PCClipWavPlayer_3__u_stop2_0(this)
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
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(PCClipWavPlayer_3__uget_commonStrings(this)), this, jgetf_PROCESS(PCClipWavPlayer_3__uget_commonStrings(this)), l_e)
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
; jstr jls_332424be4a255f40 "Volume: "
; jstr jls_aee6c7ba30321d73 "Clip was null"

