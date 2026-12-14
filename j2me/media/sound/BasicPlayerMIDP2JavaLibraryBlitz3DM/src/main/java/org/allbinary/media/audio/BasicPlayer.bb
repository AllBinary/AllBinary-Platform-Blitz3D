; jpackage org.allbinary.media.audio
; jclass BasicPlayer extends Object implements Player TimeBaseInterface Controllable2
; jfield BasicPlayer listenersList timeBase stateP loopCountP
Global BasicPlayer__sinit% = 0
Global BasicPlayer__sv_CONTROL_TYPE% = 0
Function BasicPlayer__sget_CONTROL_TYPE%()
    BasicPlayer__clinit()
    Return BasicPlayer__sv_CONTROL_TYPE
    Return 0
End Function
Function BasicPlayer__sset_CONTROL_TYPE%(v%)
    BasicPlayer__clinit()
    BasicPlayer__sv_CONTROL_TYPE = v
    Return v
    Return 0
End Function
Function BasicPlayer__clinit%()
    If (BasicPlayer__sinit <> 0) Then
        Return 0
    EndIf
    BasicPlayer__sinit = 1
    Object__clinit()
    BasicPlayer__sv_CONTROL_TYPE = jr_str(jls_600070ed8a96e3c0)
    Return 0
    Return 0
End Function
Function BasicPlayer__initFields%(this%)
    BasicPlayer__uset_listenersList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPlayer__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPlayer__initFields(this)
    jm_setLoopCount_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setState_1__hI(this, Player__sget_UNREALIZED())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPlayer__new_0%()
    Local this%
    BasicPlayer__clinit()
    this = jnew(jcid_BasicPlayer, jsize_BasicPlayer)
    BasicPlayer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicPlayer__m_getContentType_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function BasicPlayer__m_getControl_1__pS%(this%, p_controlType%)
    Local l_controlType%
    l_controlType = p_controlType
    Return NullControl__new_0()
    Return 0
    Return 0
End Function
Function BasicPlayer__m_getControls_0%(this%)
    Return jr_newArray(0)
    Return 0
    Return 0
End Function
Function BasicPlayer__m_close_0%(this%)
    Return 0
    Return 0
End Function
Function BasicPlayer__m_addPlayerListener_1__pO%(this%, p_playerListener%)
    Local l_playerListener%
    l_playerListener = p_playerListener
    If (jm_contains_1__hO__xPlayerListener(BasicPlayer__uget_listenersList(this), l_playerListener) = 0) Then
        jm_add_1__hO__xPlayerListener(BasicPlayer__uget_listenersList(this), l_playerListener)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BasicPlayer__m_removePlayerListener_1__pO%(this%, p_playerListener%)
    Local l_playerListener%
    l_playerListener = p_playerListener
    jm_remove_1__hO__xPlayerListener(BasicPlayer__uget_listenersList(this), l_playerListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPlayer__m_getState_0%(this%)
    Return BasicPlayer__uget_stateP(this)
    Return 0
    Return 0
End Function
Function BasicPlayer__m_setState_1__pI%(this%, p_state%)
    Local l_state%
    l_state = p_state
    BasicPlayer__uset_stateP(this, l_state)
    Return 0
    Return 0
End Function
Function BasicPlayer__m_getDuration_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function BasicPlayer__m_getMediaTime_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function BasicPlayer__m_getTimeBase_0%(this%)
    Return BasicPlayer__uget_timeBase(this)
    Return 0
    Return 0
End Function
Function BasicPlayer__m_setTimeBase_1__pO%(this%, p_timeBase%)
    Local l_timeBase%
    l_timeBase = p_timeBase
    BasicPlayer__uset_timeBase(this, l_timeBase)
    Return 0
    Return 0
End Function
Function BasicPlayer__m_deallocate_0%(this%)
    Return 0
    Return 0
End Function
Function BasicPlayer__m_prefetch_0%(this%)
    Return 0
    Return 0
End Function
Function BasicPlayer__m_realize_0%(this%)
    Return 0
    Return 0
End Function
Function BasicPlayer__m_setLoopCount_1__pI%(this%, p_count%)
    Local l_count%
    l_count = p_count
    BasicPlayer__uset_loopCountP(this, l_count)
    Return 0
    Return 0
End Function
Function BasicPlayer__m_getLoopCount_0%(this%)
    Return BasicPlayer__uget_loopCountP(this)
    Return 0
    Return 0
End Function
Function BasicPlayer__m_setMediaTime_1__pL%(this%, p_now%)
    Local l_now%
    l_now = p_now
    Return 0
    Return 0
    Return 0
End Function
Function BasicPlayer__m_start_0%(this%)
    jm_setState_1__hU(this, Player__sget_STARTED())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPlayer__m_stop_0%(this%)
    jm_setState_1__hI(this, Player__sget_PREFETCHED())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPlayer__m_setVolume_2__pII%(this%, p_leftVolume%, p_rightVolume%)
    Local l_leftVolume%, l_rightVolume%
    l_leftVolume = p_leftVolume
    l_rightVolume = p_rightVolume
    Return 0
    Return 0
End Function
; jstr jls_600070ed8a96e3c0 "ToneControl"

