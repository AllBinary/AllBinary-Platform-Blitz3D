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
Function AllBinaryMediaManager__clinit%()
    If (AllBinaryMediaManager__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryMediaManager__sinit = 1
    Object__clinit()
    AllBinaryMediaManager__sv_THIS = jr_str(jls_f07af12c466d74ee)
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
    Local l_resource%, l_inputStream%
    AllBinaryMediaManager__clinit()
    l_resource = p_resource
    If (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_SOUND(GameFeatureFactory__s_getInstance_0())) <> 0) Then
        If (jm_compareTo_2__hSS(TsUtil__s_getInstance_0(), l_resource, Manager__sget_TONE_DEVICE_LOCATOR()) = 0) Then
            Return Manager__s_createPlayer_1__hS(l_resource)
        Else
            l_inputStream = jm_getResourceAsStream_1__hS(ResourceUtil__s_getInstance_0(), l_resource)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return jm_createPlayerFromInputStream_2__hOS__xInputStream_String(MIDPUtil__s_getInstance_0(), l_inputStream, jm_getName_0(jgetf_MIME_AUDIO_WAV(AudioContentTypeDataFactory__s_getInstance_0())))
        EndIf
    Else
        Return NoPlayer__sget_NO_PLAYER()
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
    If (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_SOUND(GameFeatureFactory__s_getInstance_0())) <> 0) Then
        Manager__s_playTone_3__hIII(l_frequency, l_time, l_volume)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_d5ddfae94fbec629 "Media Manager"
; jstr jls_f07af12c466d74ee "AllBinaryMediaManagerNoMIPD2"

