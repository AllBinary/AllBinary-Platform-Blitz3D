; jpackage org.allbinary.time
; jclass TimeDelayHelper extends Object
; jfield TimeDelayHelper startTime elapsedTimeAtPause delay
Global TimeDelayHelper__sinit% = 0
Function TimeDelayHelper__clinit%()
    If (TimeDelayHelper__sinit <> 0) Then
        Return 0
    EndIf
    TimeDelayHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TimeDelayHelper__initFields%(this%)
    TimeDelayHelper__uset_startTime(this, ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeDelayHelper__uset_elapsedTimeAtPause(this, Long__sget_MIN_VALUE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeDelayHelper__init_1%(this%, p_delay%)
    Local l_delay%
    l_delay = p_delay
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeDelayHelper__initFields(this)
    TimeDelayHelper__uset_delay(this, l_delay)
    jm_setStartTimeTNT_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeDelayHelper__new_1%(p_delay%)
    Local this%
    TimeDelayHelper__clinit()
    this = jnew(jcid_TimeDelayHelper, jsize_TimeDelayHelper)
    TimeDelayHelper__init_1(this, p_delay)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeDelayHelper__m_isTimeTNT_0%(this%)
    Local l_currentTime%
    l_currentTime = System__s_currentTimeMillis_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((l_currentTime - TimeDelayHelper__uget_startTime(this)) > TimeDelayHelper__uget_delay(this)) Then
        TimeDelayHelper__uset_startTime(this, l_currentTime)
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function TimeDelayHelper__m_isTimeSinceTNT_1__pI%(this%, p_delay%)
    Local l_delay%, l_currentTime%
    l_delay = p_delay
    l_currentTime = System__s_currentTimeMillis_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((l_currentTime - TimeDelayHelper__uget_startTime(this)) > l_delay) Then
        TimeDelayHelper__uset_startTime(this, l_currentTime)
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function TimeDelayHelper__m_isTime_1__pL%(this%, p_currentTime%)
    Local l_currentTime%
    l_currentTime = p_currentTime
    If ((l_currentTime - TimeDelayHelper__uget_startTime(this)) > TimeDelayHelper__uget_delay(this)) Then
        TimeDelayHelper__uset_startTime(this, l_currentTime)
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function TimeDelayHelper__m_isTimeWithoutReset_1__pL%(this%, p_currentTime%)
    Local l_currentTime%
    l_currentTime = p_currentTime
    If ((l_currentTime - TimeDelayHelper__uget_startTime(this)) > TimeDelayHelper__uget_delay(this)) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function TimeDelayHelper__m_isTimeSince_2__pIL%(this%, p_delay%, p_currentTime%)
    Local l_delay%, l_currentTime%
    l_delay = p_delay
    l_currentTime = p_currentTime
    If ((l_currentTime - TimeDelayHelper__uget_startTime(this)) > TimeDelayHelper__uget_delay(this)) Then
        TimeDelayHelper__uset_startTime(this, l_currentTime)
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function TimeDelayHelper__m_getElapsedTNT_0%(this%)
    Return (System__s_currentTimeMillis_0() - TimeDelayHelper__uget_startTime(this))
    Return 0
    Return 0
End Function
Function TimeDelayHelper__m_getElapsed_1__pL%(this%, p_currentTime%)
    Local l_currentTime%
    l_currentTime = p_currentTime
    Return (l_currentTime - TimeDelayHelper__uget_startTime(this))
    Return 0
    Return 0
End Function
Function TimeDelayHelper__m_isElapsed_2__pLL%(this%, p_currentTime%, p_time%)
    Local l_currentTime%, l_time%
    l_currentTime = p_currentTime
    l_time = p_time
    If (jm_getElapsed_1__hL(this, l_currentTime) > l_time) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeDelayHelper__m_isElapsedTNT_1__pL%(this%, p_time%)
    Local l_time%
    l_time = p_time
    If (jm_getElapsedTNT_0(this) > l_time) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeDelayHelper__m_setStartTime_1__pL%(this%, p_startTime%)
    Local l_startTime%
    l_startTime = p_startTime
    TimeDelayHelper__uset_startTime(this, l_startTime)
    Return 0
    Return 0
End Function
Function TimeDelayHelper__m_getStartTime_0%(this%)
    Return TimeDelayHelper__uget_startTime(this)
    Return 0
    Return 0
End Function
Function TimeDelayHelper__m_setStartTimeTNT_0%(this%)
    TimeDelayHelper__uset_startTime(this, System__s_currentTimeMillis_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeDelayHelper__m_pause_0%(this%)
    TimeDelayHelper__uset_elapsedTimeAtPause(this, jm_getElapsedTNT_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeDelayHelper__uset_startTime(this, Long__sget_MAX_VALUE())
    Return 0
    Return 0
End Function
Function TimeDelayHelper__m_resume_0%(this%)
    If (TimeDelayHelper__uget_elapsedTimeAtPause(this) <> Long__sget_MIN_VALUE()) Then
        TimeDelayHelper__uset_startTime(this, (System__s_currentTimeMillis_0() + TimeDelayHelper__uget_elapsedTimeAtPause(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        TimeDelayHelper__uset_elapsedTimeAtPause(this, Long__sget_MIN_VALUE())
        jm_setStartTimeTNT_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function TimeDelayHelper__m_toStringAt_1__pL%(this%, p_currentTime%)
    Local l_currentTime%, l_elapsed%, l_commonLabels%, l_elapsedAsString%
    l_currentTime = p_currentTime
    l_elapsed = jm_getElapsed_1__hL(this, l_currentTime)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_elapsed > 0) Then
        l_commonLabels = CommonLabels__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_elapsedAsString = jr_strOfLong(l_elapsed)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_appendlong_1__hL(jm_append_1__hS(jm_appendlong_1__hL(jm_append_1__hS(StringMaker__new_0(), jgetf_START(l_commonLabels)), TimeDelayHelper__uget_startTime(this)), jgetf_CURRENT(l_commonLabels)), l_currentTime), jgetf_ELAPSED(l_commonLabels)), l_elapsedAsString))
    Else
        Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    EndIf
    Return 0
    Return 0
End Function
Function TimeDelayHelper__m_toString_0%(this%)
    Local l_currentTime%, l_elapsed%, l_commonLabels%, l_elapsedAsString%
    l_currentTime = System__s_currentTimeMillis_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_elapsed = jm_getElapsed_1__hL(this, l_currentTime)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_elapsed > 0) Then
        l_commonLabels = CommonLabels__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_elapsedAsString = jr_strOfLong(l_elapsed)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_appendlong_1__hL(jm_append_1__hS(jm_appendlong_1__hL(jm_append_1__hS(StringMaker__new_0(), jgetf_START(l_commonLabels)), TimeDelayHelper__uget_startTime(this)), jgetf_CURRENT(l_commonLabels)), l_currentTime), jgetf_ELAPSED(l_commonLabels)), l_elapsedAsString))
    Else
        Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    EndIf
    Return 0
    Return 0
End Function

