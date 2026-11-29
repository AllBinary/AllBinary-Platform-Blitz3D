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
    AllBinaryMediaManager__sv_THIS = jr_str(jls_9e6609c7836b44aa)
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
Function AllBinaryMediaManager__s_createPlayerFromInputStream_2__pOS%(p_stream%, p_type%)
    Local l_stream%, l_type%, l_logUtil%, l_commonString%
    AllBinaryMediaManager__clinit()
    l_stream = p_stream
    l_type = p_type
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonString = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSSS(l_logUtil, jgetf_START(l_commonString), AllBinaryMediaManager__sget_THIS(), jr_str(jls_6d8610dbca9dd137))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NoPlayer__sget_NO_PLAYER()
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__s_createPlayer_1__pS%(p_locator%)
    Local l_locator%, l_logUtil%, l_commonString%
    AllBinaryMediaManager__clinit()
    l_locator = p_locator
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonString = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSSS(l_logUtil, jgetf_START(l_commonString), AllBinaryMediaManager__sget_THIS(), jr_str(jls_72a2c5e560fe4bbb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NoPlayer__sget_NO_PLAYER()
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__s_playTone_3__pIII%(p_frequency%, p_time%, p_volume%)
    Local l_frequency%, l_time%, l_volume%
    AllBinaryMediaManager__clinit()
    l_frequency = p_frequency
    l_time = p_time
    l_volume = p_volume
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__s_getSupportedContentTypes_1__pS%(p_protocol%)
    Local l_protocol%
    AllBinaryMediaManager__clinit()
    l_protocol = p_protocol
    Return jm_getArrayInstance_0(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__s_getSupportedProtocols_1__pS%(p_content_type%)
    Local l_content_type%
    AllBinaryMediaManager__clinit()
    l_content_type = p_content_type
    Return jm_getArrayInstance_0(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
; jstr jls_6d8610dbca9dd137 "creatPlayer(InputStream)"
; jstr jls_72a2c5e560fe4bbb "creatPlayer(locator)"
; jstr jls_9e6609c7836b44aa "AllBinaryMediaManagerNoMediaMIDP1"
; jstr jls_d5ddfae94fbec629 "Media Manager"

