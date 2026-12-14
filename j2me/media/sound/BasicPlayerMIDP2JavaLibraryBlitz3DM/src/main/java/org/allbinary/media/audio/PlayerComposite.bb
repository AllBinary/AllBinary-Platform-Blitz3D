; jpackage org.allbinary.media.audio
; jclass PlayerComposite extends Object implements Controllable Player
; jfield PlayerComposite logUtil commonStrings player timeElapsedHelper gameTickTimeDelayHelper
Global PlayerComposite__sinit% = 0
Function PlayerComposite__clinit%()
    If (PlayerComposite__sinit <> 0) Then
        Return 0
    EndIf
    PlayerComposite__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PlayerComposite__initFields%(this%)
    PlayerComposite__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerComposite__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerComposite__uset_timeElapsedHelper(this, TimeDelayHelper__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerComposite__uset_gameTickTimeDelayHelper(this, GameTickTimeDelayHelperFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerComposite__init_2%(this%, p_player%, p_repeatTime%)
    Local l_player%, l_repeatTime%
    l_player = p_player
    l_repeatTime = p_repeatTime
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerComposite__initFields(this)
    PlayerComposite__uset_player(this, l_player)
    jsetf_delay(PlayerComposite__uget_timeElapsedHelper(this), l_repeatTime)
    Return 0
    Return 0
End Function
Function PlayerComposite__new_2%(p_player%, p_repeatTime%)
    Local this%
    PlayerComposite__clinit()
    this = jnew(jcid_PlayerComposite, jsize_PlayerComposite)
    PlayerComposite__init_2(this, p_player, p_repeatTime)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlayerComposite__m_addPlayerListener_1__pO%(this%, p_playerListener%)
    Local l_playerListener%
    l_playerListener = p_playerListener
    jm_addPlayerListener_1__hO__xPlayerListener(PlayerComposite__uget_player(this), l_playerListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerComposite__m_removePlayerListener_1__pO%(this%, p_playerListener%)
    Local l_playerListener%
    l_playerListener = p_playerListener
    jm_removePlayerListener_1__hO__xPlayerListener(PlayerComposite__uget_player(this), l_playerListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerComposite__m_close_0%(this%)
    jm_close_0(PlayerComposite__uget_player(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerComposite__m_deallocate_0%(this%)
    jm_deallocate_0(PlayerComposite__uget_player(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerComposite__m_getContentType_0%(this%)
    Return jm_getContentType_0(PlayerComposite__uget_player(this))
    Return 0
    Return 0
End Function
Function PlayerComposite__m_getDuration_0%(this%)
    Return jm_getDuration_0(PlayerComposite__uget_player(this))
    Return 0
    Return 0
End Function
Function PlayerComposite__m_getMediaTime_0%(this%)
    Return jm_getMediaTime_0(PlayerComposite__uget_player(this))
    Return 0
    Return 0
End Function
Function PlayerComposite__m_getTimeBase_0%(this%)
    Return jm_getTimeBase_0((PlayerComposite__uget_player(this)))
    Return 0
    Return 0
End Function
Function PlayerComposite__m_setTimeBase_1__pO%(this%, p_timeBase%)
    Local l_timeBase%
    l_timeBase = p_timeBase
    jm_setTimeBase_1__hO__xTimeBase((PlayerComposite__uget_player(this)), l_timeBase)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerComposite__m_prefetch_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_prefetch_0(PlayerComposite__uget_player(this))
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
        jm_put_4__hSOSU(PlayerComposite__uget_logUtil(this), jgetf_EXCEPTION(PlayerComposite__uget_commonStrings(this)), this, jr_str(jls_4c203b76e2847e3b), l_e)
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
Function PlayerComposite__m_realize_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_realize_0(PlayerComposite__uget_player(this))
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
        jm_put_4__hSOSU(PlayerComposite__uget_logUtil(this), jgetf_EXCEPTION(PlayerComposite__uget_commonStrings(this)), this, jr_str(jls_7d4e6b66b4d15185), l_e)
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
Function PlayerComposite__m_getState_0%(this%)
    Return jm_getState_0(PlayerComposite__uget_player(this))
    Return 0
    Return 0
End Function
Function PlayerComposite__m_setLoopCount_1__pI%(this%, p_count%)
    Local l_count%
    l_count = p_count
    jm_setLoopCount_1__hI(PlayerComposite__uget_player(this), l_count)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerComposite__m_setMediaTime_1__pL%(this%, p_now%)
    Local l_now%, jt_0%, l_e%
    l_now = p_now
    Repeat
        Return jm_setMediaTime_1__hL(PlayerComposite__uget_player(this), l_now)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(PlayerComposite__uget_logUtil(this), jgetf_EXCEPTION(PlayerComposite__uget_commonStrings(this)), this, jr_str(jls_a0ea30b18142cc58), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return ($FFFFFFFF)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerComposite__m_start_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_isTime_1__hL(PlayerComposite__uget_timeElapsedHelper(this), jgetf_startTime(PlayerComposite__uget_gameTickTimeDelayHelper(this))) <> 0) Then
            jm_start_0(PlayerComposite__uget_player(this))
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
        jm_put_4__hSOSU(PlayerComposite__uget_logUtil(this), jgetf_EXCEPTION(PlayerComposite__uget_commonStrings(this)), this, jgetf_START_METHOD_NAME(PlayerComposite__uget_commonStrings(this)), l_e)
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
Function PlayerComposite__m_stop_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_stop_0(PlayerComposite__uget_player(this))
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
        jm_put_4__hSOSU(PlayerComposite__uget_logUtil(this), jgetf_EXCEPTION(PlayerComposite__uget_commonStrings(this)), this, jr_str(jls_ef399b2d446bb37b), l_e)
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
Function PlayerComposite__m_getControl_1__pS%(this%, p_controlType%)
    Local l_controlType%
    l_controlType = p_controlType
    Return jm_getControl_1__hS(PlayerComposite__uget_player(this), l_controlType)
    Return 0
    Return 0
End Function
Function PlayerComposite__m_getControls_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerComposite__m_setVolume_2__pII%(this%, p_leftVolume%, p_rightVolume%)
    Local l_leftVolume%, l_rightVolume%, l_controllable2%
    l_leftVolume = p_leftVolume
    l_rightVolume = p_rightVolume
    l_controllable2 = (PlayerComposite__uget_player(this))
    jm_setVolume_2__hII(l_controllable2, l_leftVolume, l_rightVolume)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerComposite__m_getPlayerP_0%(this%)
    Return PlayerComposite__uget_player(this)
    Return 0
    Return 0
End Function
; jstr jls_4c203b76e2847e3b "prefetch"
; jstr jls_7d4e6b66b4d15185 "realize"
; jstr jls_a0ea30b18142cc58 "setMediaTime"
; jstr jls_ef399b2d446bb37b "stop"

