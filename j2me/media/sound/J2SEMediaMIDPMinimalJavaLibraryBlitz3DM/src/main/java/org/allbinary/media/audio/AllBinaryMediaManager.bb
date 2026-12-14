; jpackage org.allbinary.media.audio
; jclass AllBinaryMediaManager extends Object
Global AllBinaryMediaManager__sinit% = 0
Global AllBinaryMediaManager__sv_THIS% = 0
Function AllBinaryMediaManager__sget_THIS%()
    AllBinaryMediaManager__clinit()
    Return AllBinaryMediaManager__sv_THIS
    Return 0
End Function
Function AllBinaryMediaManager__sset_THIS%(v%)
    AllBinaryMediaManager__clinit()
    AllBinaryMediaManager__sv_THIS = v
    Return v
    Return 0
End Function
Global AllBinaryMediaManager__sv_CREATE_PLAYER% = 0
Function AllBinaryMediaManager__sget_CREATE_PLAYER%()
    AllBinaryMediaManager__clinit()
    Return AllBinaryMediaManager__sv_CREATE_PLAYER
    Return 0
End Function
Function AllBinaryMediaManager__sset_CREATE_PLAYER%(v%)
    AllBinaryMediaManager__clinit()
    AllBinaryMediaManager__sv_CREATE_PLAYER = v
    Return v
    Return 0
End Function
Function AllBinaryMediaManager__clinit%()
    If (AllBinaryMediaManager__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryMediaManager__sinit = 1
    Object__clinit()
    AllBinaryMediaManager__sv_THIS = jr_str(jls_519b55ba4b53c6a5)
    AllBinaryMediaManager__sv_CREATE_PLAYER = jr_str(jls_f2cd41e098f5f736)
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryMediaManager__initFields(this)
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__new_0%()
    Local this%
    AllBinaryMediaManager__clinit()
    this = jnew(jcid_AllBinaryMediaManager, jsize_AllBinaryMediaManager)
    AllBinaryMediaManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryMediaManager__s_isMuted_0%()
    AllBinaryMediaManager__clinit()
    Return 0
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__s_setMuted_1__pZ%(p_aMuted%)
    Local l_aMuted%
    AllBinaryMediaManager__clinit()
    l_aMuted = p_aMuted
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__s_update_0%()
    AllBinaryMediaManager__clinit()
    Return 1
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__s_init_1__pO%(p_soundsFactoryInterface%)
    Local l_soundsFactoryInterface%, l_logUtil%, l_commonString%
    AllBinaryMediaManager__clinit()
    l_soundsFactoryInterface = p_soundsFactoryInterface
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonString = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSSS(l_logUtil, jgetf_START(l_commonString), AllBinaryMediaManager__sget_THIS(), jgetf_INIT(l_commonString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addNormalPortion_2__hIS(ProgressCanvasFactory__s_getInstance_0(), 50, jr_str(jls_d5ddfae94fbec629))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(Sounds__new_1(l_soundsFactoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__s_shutdown_1__pO%(p_soundsFactoryInterface%)
    Local l_soundsFactoryInterface%
    AllBinaryMediaManager__clinit()
    l_soundsFactoryInterface = p_soundsFactoryInterface
    jm_stopAll_0(Sounds__new_1(l_soundsFactoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_closeAll_0(Sounds__new_1(l_soundsFactoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_gc_0(TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__s_createPlayer_1__pS%(p_resource%)
    Local l_resource%, jt_0%, jt_1%, l_inputStream%, l_bufferedInputStream%, jt_2%, l_e%, l_logUtil%
    Local l_commonString%
    AllBinaryMediaManager__clinit()
    l_resource = p_resource
    jt_0 = (l_resource <> 0)
    If jt_0 Then
        jt_0 = (Manager__sget_TONE_DEVICE_LOCATOR() <> 0)
    EndIf
    jt_1 = jt_0
    If jt_1 Then
        jt_1 = (jm_startsWith_1__hS(l_resource, Manager__sget_TONE_DEVICE_LOCATOR()) <> 0)
    EndIf
    If jt_1 Then
        Return AllBinaryMediaManager__s_createPlayerFromInputStream_2__hOS__xByteArrayInputStream_String(ByteArrayInputStream__new_1(jgetf_NULL_BYTE_ARRAY(NullUtil__s_getInstance_0())), jm_getName_0(jgetf_MIME_AUDIO_TONE(AudioContentTypeDataFactory__s_getInstance_0())))
    ElseIf (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_SOUND(GameFeatureFactory__s_getInstance_0())) <> 0) Then
        Repeat
            l_inputStream = jm_getResourceAsStream_1__hS(ResourceUtil__s_getInstance_0(), l_resource)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_bufferedInputStream = BufferedInputStream__new_1(l_inputStream)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return PCClipWavPlayer__new_1(l_bufferedInputStream)
            Exit
        Forever
        jt_2 = (jexc <> 0)
        If jt_2 Then
            jt_2 = (jr_catch(jcid_Exception))
        EndIf
        If jt_2 Then
            l_e = jexc
            jexc = 0
            l_logUtil = LogUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_commonString = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonString), AllBinaryMediaManager__sget_THIS(), AllBinaryMediaManager__uget_CREATE_PLAYER(0), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return NoPlayer__sget_NO_PLAYER()
        EndIf
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        Return NoPlayer__sget_NO_PLAYER()
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__s_createPlayerFromInputStream_2__pOS%(p_stream%, p_type%)
    Local l_stream%, l_type%
    AllBinaryMediaManager__clinit()
    l_stream = p_stream
    l_type = p_type
    jthrow(MediaException__new_1(jr_str(jls_72ec7b1e21d972a9)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__s_playTone_3__pIII%(p_frequency%, p_time%, p_volume%)
    Local l_frequency%, l_time%, l_volume%
    AllBinaryMediaManager__clinit()
    l_frequency = p_frequency
    l_time = p_time
    l_volume = p_volume
    jthrow(MediaException__new_1(jr_str(jls_72ec7b1e21d972a9)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__s_isInitialized_0%()
    AllBinaryMediaManager__clinit()
    Return 1
    Return 0
    Return 0
End Function
; jstr jls_519b55ba4b53c6a5 "AllBinaryMediaManagerPC"
; jstr jls_72ec7b1e21d972a9 "No Impl"
; jstr jls_d5ddfae94fbec629 "Media Manager"
; jstr jls_f2cd41e098f5f736 "createPlayer"

