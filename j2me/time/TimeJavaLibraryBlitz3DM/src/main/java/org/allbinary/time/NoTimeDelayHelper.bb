; jpackage org.allbinary.time
; jclass NoTimeDelayHelper extends TimeDelayHelper
Global NoTimeDelayHelper__sinit% = 0
Global NoTimeDelayHelper__sv_SINGLETON% = 0
Function NoTimeDelayHelper__sget_SINGLETON%()
    NoTimeDelayHelper__clinit()
    Return NoTimeDelayHelper__sv_SINGLETON
    Return 0
End Function
Function NoTimeDelayHelper__sset_SINGLETON%(v%)
    NoTimeDelayHelper__clinit()
    NoTimeDelayHelper__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function NoTimeDelayHelper__clinit%()
    If (NoTimeDelayHelper__sinit <> 0) Then
        Return 0
    EndIf
    NoTimeDelayHelper__sinit = 1
    TimeDelayHelper__clinit()
    NoTimeDelayHelper__sv_SINGLETON = NoTimeDelayHelper__new_0()
    Return 0
    Return 0
End Function
Function NoTimeDelayHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoTimeDelayHelper__init_0%(this%)
    TimeDelayHelper__init_1(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoTimeDelayHelper__initFields(this)
    Return 0
    Return 0
End Function
Function NoTimeDelayHelper__new_0%()
    Local this%
    NoTimeDelayHelper__clinit()
    this = jnew(jcid_NoTimeDelayHelper, jsize_NoTimeDelayHelper)
    NoTimeDelayHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoTimeDelayHelper__m_isTimeTNT_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function NoTimeDelayHelper__m_isTimeSinceTNT_1__pI%(this%, p_delay%)
    Local l_delay%
    l_delay = p_delay
    Return 1
    Return 0
    Return 0
End Function
Function NoTimeDelayHelper__m_isTime_1__pL%(this%, p_currentTime%)
    Local l_currentTime%
    l_currentTime = p_currentTime
    Return 1
    Return 0
    Return 0
End Function
Function NoTimeDelayHelper__m_isTimeSince_2__pIL%(this%, p_delay%, p_currentTime%)
    Local l_delay%, l_currentTime%
    l_delay = p_delay
    l_currentTime = p_currentTime
    Return 1
    Return 0
    Return 0
End Function

