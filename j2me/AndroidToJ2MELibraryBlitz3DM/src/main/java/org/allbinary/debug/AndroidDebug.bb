; jpackage org.allbinary.debug
; jclass AndroidDebug extends Object implements DebugInterface
; jfield AndroidDebug startTime running bufferSize
Global AndroidDebug__sinit% = 0
Function AndroidDebug__clinit%()
    If (AndroidDebug__sinit <> 0) Then
        Return 0
    EndIf
    AndroidDebug__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AndroidDebug__initFields%(this%)
    AndroidDebug__uset_startTime(this, Long__sget_MAX_VALUE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidDebug__uset_running(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidDebug__uset_bufferSize(this, ((32 * 1024) * 1024))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidDebug__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AndroidDebug__initFields(this)
    Return 0
End Function
Function AndroidDebug__new_0%()
    Local this%
    AndroidDebug__clinit()
    this = jnew(jcid_AndroidDebug, jsize_AndroidDebug)
    AndroidDebug__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidDebug__m_start_0%(this%)
    jm_setStartTime_1__hL(this, System__s_currentTimeMillis_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Debug__s_startMethodTracing_2__hSI(jr_str(jls_04a75036e9d520bb), AndroidDebug__uget_bufferSize(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRunning_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidDebug__m_stop_0%(this%)
    AndroidDebug__uset_startTime(this, Long__sget_MAX_VALUE())
    Debug__s_stopMethodTracing_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRunning_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidDebug__m_getMaxTime_0%(this%)
    Return 120000
    Return 0
    Return 0
End Function
Function AndroidDebug__m_setStartTime_1__pL%(this%, p_startTime%)
    Local l_startTime%
    l_startTime = p_startTime
    AndroidDebug__uset_startTime(this, l_startTime)
    Return 0
    Return 0
End Function
Function AndroidDebug__m_getStartTime_0%(this%)
    Return AndroidDebug__uget_startTime(this)
    Return 0
    Return 0
End Function
Function AndroidDebug__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    AndroidDebug__uset_running(this, l_running)
    Return 0
    Return 0
End Function
Function AndroidDebug__m_isRunning_0%(this%)
    Return AndroidDebug__uget_running(this)
    Return 0
    Return 0
End Function
; jstr jls_04a75036e9d520bb "trace"

