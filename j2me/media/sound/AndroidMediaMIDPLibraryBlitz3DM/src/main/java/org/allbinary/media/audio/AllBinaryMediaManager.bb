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
Global AllBinaryMediaManager__sv_mostUsedTotal% = 0
Function AllBinaryMediaManager__sget_mostUsedTotal%()
    AllBinaryMediaManager__clinit()
    Return AllBinaryMediaManager__sv_mostUsedTotal
    Return 0
End Function
Function AllBinaryMediaManager__sset_mostUsedTotal%(v%)
    AllBinaryMediaManager__clinit()
    AllBinaryMediaManager__sv_mostUsedTotal = v
    Return v
    Return 0
End Function
Function AllBinaryMediaManager__clinit%()
    If (AllBinaryMediaManager__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryMediaManager__sinit = 1
    Object__clinit()
    AllBinaryMediaManager__sv_THIS = jr_str(jls_29d886fa85a2600a)
    AllBinaryMediaManager__sv_mostUsedTotal = 0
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
    AllBinaryMediaManager__s_shutdown_1__hO(l_soundsFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addNormalPortion_2__hIS(ProgressCanvasFactory__s_getInstance_0(), 50, jr_str(jls_d5ddfae94fbec629))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_gc_0(TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(Sounds__new_1(l_soundsFactoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSSS(l_logUtil, jgetf_END(l_commonString), AllBinaryMediaManager__sget_THIS(), jgetf_INIT(l_commonString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__s_shutdown_1__pO%(p_soundsFactoryInterface%)
    Local l_soundsFactoryInterface%, l_logUtil%, l_commonString%, l_soundInterfaceArray%, l_player%
    Local l_player2%, l_androidMediaPlayerWrapper%, l_i%, jfirst_N76307%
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
    jm_putF_3__hSSS(l_logUtil, jgetf_START(l_commonString), AllBinaryMediaManager__sget_THIS(), jr_str(jls_5924f03a95ee6f72))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isInitialized_0(l_soundsFactoryInterface) <> 0) Then
        jm_stopAll_0(Sounds__new_1(l_soundsFactoryInterface))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_soundInterfaceArray = jm_getSoundInterfaceArray_0(l_soundsFactoryInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_player = 0
        l_player2 = 0
        l_androidMediaPlayerWrapper = 0
        l_i = 0
        jfirst_N76307 = 1
        Repeat
            If (Not jfirst_N76307) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N76307 = 0
            If (Not (l_i < jr_alen(l_soundInterfaceArray))) Then
                Exit
            EndIf
            If (jr_aget(l_soundInterfaceArray, l_i) <> 0) Then
                l_player = jm_getPlayerP_0(jr_aget(l_soundInterfaceArray, l_i))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_player <> 0) Then
                    l_player2 = jm_getPlayerP_0((l_player))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If jisa(jclass(l_player2), jcid_AndroidMediaPlayerWrapper) Then
                        l_androidMediaPlayerWrapper = l_player2
                        jm_waitForMediaPlayer_1__hU(MediaPlayerUtil__s_getInstance_0(), jm_getMediaPlayer_0(l_androidMediaPlayerWrapper))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    Else
                        jthrow(Exception__new_1(jr_concat(jr_str(jls_361b5fb9ca0b6595), jr_classNameOf(l_player))))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                EndIf
            EndIf
        Forever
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
        jm_setInitialized_1__hZ(l_soundsFactoryInterface, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        AllBinaryMediaManager__sset_mostUsedTotal(0)
    EndIf
    jm_putF_3__hSSS(l_logUtil, jgetf_START(l_commonString), AllBinaryMediaManager__sget_THIS(), jr_str(jls_5924f03a95ee6f72))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryMediaManager__s_createPlayer_1__pS%(p_resource%)
    Local l_resource%, l_logUtil%, jt_0%, l_e%
    AllBinaryMediaManager__clinit()
    l_resource = p_resource
    AllBinaryMediaManager__sset_mostUsedTotal((AllBinaryMediaManager__sget_mostUsedTotal() + 1))
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_SOUND(GameFeatureFactory__s_getInstance_0())) <> 0) Then
        Repeat
            Return AndroidMediaPlayerWrapper__new_1(l_resource)
            Exit
        Forever
        jt_0 = (jexc <> 0)
        If jt_0 Then
            jt_0 = (jr_catch(jcid_Exception))
        EndIf
        If jt_0 Then
            l_e = jexc
            jexc = 0
            jm_put_4__hSSSU(l_logUtil, jr_concat(jr_concat(jr_str(jls_89df01c2a5efb857), jgetf_TOTAL_LABEL(CommonLabels__s_getInstance_0())), jr_strOfLong(AllBinaryMediaManager__sget_mostUsedTotal())), AllBinaryMediaManager__sget_THIS(), jr_str(jls_f2cd41e098f5f736), l_e)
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
    jthrow(MediaException__new_1(jr_str(jls_bc33cce881de6161)))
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
    jthrow(MediaException__new_1(jr_str(jls_a62c0b7515a95c69)))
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
; jstr jls_29d886fa85a2600a "AllBinaryMediaManagerAndroid"
; jstr jls_361b5fb9ca0b6595 "Unknown Property Player: "
; jstr jls_5924f03a95ee6f72 "shutdown"
; jstr jls_89df01c2a5efb857 "Could not create AndroidMediaPlayerWrapper using NoPlayer at "
; jstr jls_a62c0b7515a95c69 "No Tone Player"
; jstr jls_bc33cce881de6161 "No Input Stream Player"
; jstr jls_d5ddfae94fbec629 "Media Manager"
; jstr jls_f2cd41e098f5f736 "createPlayer"

