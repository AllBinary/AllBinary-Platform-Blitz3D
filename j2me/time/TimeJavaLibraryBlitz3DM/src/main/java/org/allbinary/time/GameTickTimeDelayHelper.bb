; jpackage org.allbinary.time
; jclass GameTickTimeDelayHelper extends Object
; jfield GameTickTimeDelayHelper timeDelta startTime lastStartTime
Global GameTickTimeDelayHelper__sinit% = 0
Function GameTickTimeDelayHelper__clinit%()
    If (GameTickTimeDelayHelper__sinit <> 0) Then
        Return 0
    EndIf
    GameTickTimeDelayHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameTickTimeDelayHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameTickTimeDelayHelper__init_1%(this%, p_startTime%)
    Local l_startTime%
    l_startTime = p_startTime
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameTickTimeDelayHelper__initFields(this)
    GameTickTimeDelayHelper__uset_startTime(this, l_startTime)
    GameTickTimeDelayHelper__uset_lastStartTime(this, 0)
    Return 0
    Return 0
End Function
Function GameTickTimeDelayHelper__new_1%(p_startTime%)
    Local this%
    GameTickTimeDelayHelper__clinit()
    this = jnew(jcid_GameTickTimeDelayHelper, jsize_GameTickTimeDelayHelper)
    GameTickTimeDelayHelper__init_1(this, p_startTime)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameTickTimeDelayHelper__m_setStartTime_0%(this%)
    GameTickTimeDelayHelper__uset_startTime(this, System__s_currentTimeMillis_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameTickTimeDelayHelper__uget_startTime(this)
    Return 0
    Return 0
End Function
Function GameTickTimeDelayHelper__m_loop_0%(this%)
    If (GameTickTimeDelayHelper__uget_lastStartTime(this) = Long__sget_MIN_VALUE()) Then
        GameTickTimeDelayHelper__uset_timeDelta(this, 0)
    Else
        GameTickTimeDelayHelper__uset_timeDelta(this, (System__s_currentTimeMillis_0() - GameTickTimeDelayHelper__uget_lastStartTime(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameTickTimeDelayHelper__m_getTimeFromStart_0%(this%)
    Return (GameTickTimeDelayHelper__uget_startTime(this) - GameTickTimeDelayHelper__uget_lastStartTime(this))
    Return 0
    Return 0
End Function

