; jpackage org.allbinary.canvas
; jclass ProfilingRefreshHelper extends AndroidGameStatistics
; jfield ProfilingRefreshHelper firstTime bestFrameProcessingTime worstFrameProcessingTime frameProcessingTimeElapsed
Global ProfilingRefreshHelper__sinit% = 0
Global ProfilingRefreshHelper__sv_instance% = 0
Function ProfilingRefreshHelper__sget_instance%()
    ProfilingRefreshHelper__clinit()
    Return ProfilingRefreshHelper__sv_instance
    Return 0
End Function
Function ProfilingRefreshHelper__sset_instance%(v%)
    ProfilingRefreshHelper__clinit()
    ProfilingRefreshHelper__sv_instance = v
    Return v
    Return 0
End Function
Function ProfilingRefreshHelper__clinit%()
    If (ProfilingRefreshHelper__sinit <> 0) Then
        Return 0
    EndIf
    ProfilingRefreshHelper__sinit = 1
    AndroidGameStatistics__clinit()
    ProfilingRefreshHelper__sv_instance = ProfilingRefreshHelper__new_0()
    Return 0
    Return 0
End Function
Function ProfilingRefreshHelper__initFields%(this%)
    ProfilingRefreshHelper__uset_firstTime(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ProfilingRefreshHelper__s_getInstance_0%()
    ProfilingRefreshHelper__clinit()
    Return ProfilingRefreshHelper__sget_instance()
    Return 0
    Return 0
End Function
Function ProfilingRefreshHelper__init_0%(this%)
    AndroidGameStatistics__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProfilingRefreshHelper__initFields(this)
    Return 0
    Return 0
End Function
Function ProfilingRefreshHelper__new_0%()
    Local this%
    ProfilingRefreshHelper__clinit()
    this = jnew(jcid_ProfilingRefreshHelper, jsize_ProfilingRefreshHelper)
    ProfilingRefreshHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProfilingRefreshHelper__m_initView_1__pO%(this%, p_view%)
    Local l_view%
    l_view = p_view
    AndroidGameStatistics__m_initView_1__hO(this, l_view)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProfilingRefreshHelper__uset_frameProcessingTimeElapsed(this, jm_getStartTime_0(jm_getTimeDelayHelper_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProfilingRefreshHelper__uset_bestFrameProcessingTime(this, Integer__sget_MAX_VALUE())
    ProfilingRefreshHelper__uset_worstFrameProcessingTime(this, 0)
    Return 0
    Return 0
End Function
Function ProfilingRefreshHelper__m_nextFrame_0%(this%)
    ProfilingRefreshHelper__uset_frameProcessingTimeElapsed(this, (System__s_currentTimeMillis_0() - ProfilingRefreshHelper__uget_frameProcessingTimeElapsed(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (ProfilingRefreshHelper__uget_firstTime(this) <> 1) Then
        If (ProfilingRefreshHelper__uget_frameProcessingTimeElapsed(this) > ProfilingRefreshHelper__uget_worstFrameProcessingTime(this)) Then
            ProfilingRefreshHelper__uset_worstFrameProcessingTime(this, ProfilingRefreshHelper__uget_frameProcessingTimeElapsed(this))
        EndIf
        If (ProfilingRefreshHelper__uget_frameProcessingTimeElapsed(this) < ProfilingRefreshHelper__uget_bestFrameProcessingTime(this)) Then
            ProfilingRefreshHelper__uset_bestFrameProcessingTime(this, ProfilingRefreshHelper__uget_frameProcessingTimeElapsed(this))
        EndIf
    Else
        ProfilingRefreshHelper__uset_firstTime(this, 0)
    EndIf
    AndroidGameStatistics__m_nextFrame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ProfilingRefreshHelper__m_toString_0%(this%)
    Return jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), AndroidGameStatistics__m_toString_0(this)), jr_str(jls_492618c654f70eba)), ProfilingRefreshHelper__uget_worstFrameProcessingTime(this)), jr_str(jls_ec2b84f6d813c196)), ProfilingRefreshHelper__uget_bestFrameProcessingTime(this)))
    Return 0
    Return 0
End Function
; jstr jls_492618c654f70eba " Worst: "
; jstr jls_ec2b84f6d813c196 " Best: "

